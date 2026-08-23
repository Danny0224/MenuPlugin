package danny.simpleForm.java;

import danny.simpleForm.SimpleForm;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.inventory.PrepareAnvilEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.MenuType;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.view.AnvilView;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Consumer;

public final class AnvilInputMenu implements Listener {

    private final SimpleForm simpleForm;
    private final Map<UUID, InputSession> sessions = new HashMap<>();

    public AnvilInputMenu(SimpleForm simpleForm) {
        this.simpleForm = simpleForm;
    }

    public void open(
            Player player,
            String initialText,
            Consumer<String> onConfirm
    ) {
        // 防止同一位玩家同時存在兩個輸入工作階段
        InputSession oldSession = sessions.remove(player.getUniqueId());

        if (oldSession != null) {
            oldSession.view().getTopInventory().clear();
            oldSession.view().close();
        }

        AnvilView view = MenuType.ANVIL.create(
                player,
                Component.text("請輸入文字")
        );

        sessions.put(
                player.getUniqueId(),
                new InputSession(view, onConfirm)
        );

        // 鐵砧必須放入物品，文字輸入框才會出現
        ItemStack inputItem = new ItemStack(Material.PAPER);
        ItemMeta meta = inputItem.getItemMeta();

        meta.displayName(Component.text(initialText));
        inputItem.setItemMeta(meta);

        view.setItem(0, inputItem);
        view.setRepairCost(0);
        view.open();
    }

    /**
     * 玩家修改文字時，更新右邊的確認按鈕。
     */
    @EventHandler
    public void onPrepareAnvil(PrepareAnvilEvent event) {
        if (!(event.getView().getPlayer() instanceof Player player)) {
            return;
        }

        InputSession session = sessions.get(player.getUniqueId());

        if (session == null || session.view() != event.getView()) {
            return;
        }

        String text = event.getView().getRenameText();

        ItemStack confirmButton = new ItemStack(Material.LIME_DYE);
        ItemMeta meta = confirmButton.getItemMeta();

        meta.displayName(Component.text(
                "確認輸入",
                NamedTextColor.GREEN
        ));

        meta.lore(List.of(
                Component.text(
                        "目前輸入：" + (text == null ? "" : text),
                        NamedTextColor.GRAY
                )
        ));

        confirmButton.setItemMeta(meta);

        event.getView().setRepairCost(0);
        event.setResult(confirmButton);
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player player)) {
            return;
        }

        InputSession session = sessions.get(player.getUniqueId());

        if (session == null || session.view() != event.getView()) {
            return;
        }

        // 不允許玩家拿走選單內的物品
        event.setCancelled(true);

        // 鐵砧第 2 格是輸出格
        if (event.getRawSlot() != 2) {
            return;
        }

        String input = session.view().getRenameText();

        if (input == null || input.isBlank()) {
            player.sendMessage(Component.text(
                    "輸入內容不能是空白。",
                    NamedTextColor.RED
            ));
            return;
        }

        input = input.trim();

        if (input.length() > 32) {
            player.sendMessage(Component.text(
                    "輸入內容不能超過 32 個字。",
                    NamedTextColor.RED
            ));
            return;
        }

        String finalInput = input;

        sessions.remove(player.getUniqueId());

        // InventoryClickEvent 中不能直接關閉或切換選單
        Bukkit.getScheduler().runTask(simpleForm, () -> {
            session.view().getTopInventory().clear();
            session.view().close();

            session.onConfirm().accept(finalInput);
        });
    }

    @EventHandler
    public void onInventoryDrag(InventoryDragEvent event) {
        if (!(event.getWhoClicked() instanceof Player player)) {
            return;
        }

        InputSession session = sessions.get(player.getUniqueId());

        if (session != null && session.view() == event.getView()) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onInventoryClose(InventoryCloseEvent event) {
        if (!(event.getPlayer() instanceof Player player)) {
            return;
        }

        InputSession session = sessions.get(player.getUniqueId());

        if (session == null || session.view() != event.getView()) {
            return;
        }

        // 避免選單用的紙張被退回玩家背包
        event.getView().getTopInventory().clear();
        sessions.remove(player.getUniqueId());
    }

    private record InputSession(
            AnvilView view,
            Consumer<String> onConfirm
    ) {
    }
}