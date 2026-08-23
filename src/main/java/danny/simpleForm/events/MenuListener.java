package danny.simpleForm.events;

import danny.simpleForm.SimpleForm;
import danny.simpleForm.java.AnvilInputMenu;
import danny.simpleForm.java.HomeMenu;
import danny.simpleForm.java.MainMenu;
import net.ess3.api.IEssentials;
import net.ess3.api.IUser;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public class MenuListener implements Listener {
    private final SimpleForm simpleForm;
    private final IEssentials essentials;
    private final AnvilInputMenu anvilInputMenu;
    private final Set<UUID> clickCooldown = new HashSet<>();

    public MenuListener(SimpleForm simpleForm, IEssentials essentials, AnvilInputMenu anvilInputMenu) {
        this.essentials = essentials;
        this.simpleForm = simpleForm;
        this.anvilInputMenu = anvilInputMenu;
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        Inventory topInventory = event.getView().getTopInventory();
        InventoryHolder holder = topInventory.getHolder(false);

        if (holder instanceof MainMenu) {
            handleMainMenu(event);
        }

        if (holder instanceof HomeMenu homeMenu) {
            handleHomeMenu(event, homeMenu);
        }
    }

    private void handleMainMenu(InventoryClickEvent event) {
        event.setCancelled(true);

        if (event.getClickedInventory() == null) {
            return;
        }

        if (event.getClickedInventory() != event.getView().getTopInventory()) {
            return;
        }

        Player player = (Player) event.getWhoClicked();
        int slot = event.getRawSlot();

        switch (slot) {
            case 20 -> {
                player.performCommand("spawn");
                player.closeInventory();
                // 對玩家播放音效
                player.playSound(player.getLocation(),  Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0f, 1.0f);
            }
            case 22 -> {
                player.performCommand("back");
                player.closeInventory();
                // 對玩家播放音效
                player.playSound(player.getLocation(),  Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0f, 1.0f);
            }
            case 24 -> {
                HomeMenu homeMenu = new HomeMenu(essentials, player);
                player.openInventory(homeMenu.getInventory());
                // 對玩家播放音效
                player.playSound(player.getLocation(),  Sound.BLOCK_BARREL_OPEN, 0.5f, 1.0f);
            }
            case 38 -> {
                player.performCommand("atc");
                player.closeInventory();
                // 對玩家播放音效
                player.playSound(player.getLocation(),  Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0f, 1.0f);
            }
            case 40 -> {
                player.performCommand("co i");
                player.closeInventory();
                // 對玩家播放音效
                player.playSound(player.getLocation(),  Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0f, 1.0f);
            }
            case 42 -> {
                player.performCommand("sb");
                player.closeInventory();
                // 對玩家播放音效
                player.playSound(player.getLocation(),  Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0f, 1.0f);
            }
        }
    }

    private void handleHomeMenu(InventoryClickEvent event, HomeMenu homeMenu) {
        event.setCancelled(true);

        if (event.getClickedInventory() == null) {
            return;
        }

        if (event.getClickedInventory() != event.getView().getTopInventory()) {
            return;
        }

        Player player = (Player) event.getWhoClicked();
        IUser iUser = essentials.getUser(player);
        List<String> homeList = iUser.getHomes();
        UUID playerUUID = player.getUniqueId();
        int slot = event.getRawSlot();

        if (slot == 0) {
            player.playSound(player.getLocation(), Sound.BLOCK_BELL_USE, 1.0f, 1.0f);
            return;
        }

        if (slot == 8) {
            MainMenu mainMenu = new MainMenu();
            player.openInventory(mainMenu.getInventory());
            // 對玩家播放音效
            player.playSound(player.getLocation(),  Sound.BLOCK_BARREL_CLOSE, 0.5f, 1.0f);
            return;
        }

        if (slot == 18 + homeList.size()) {

            if (homeList.size() >= 8) {
                player.closeInventory();
                player.sendMessage(Component.text("你的家數量達到最大上限！", NamedTextColor.RED));
                player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_BASS, 0.8f, 0.5f);
                return;
            }

            if (clickCooldown.contains(playerUUID)) {
                return;
            }
            clickCooldown.add(playerUUID);

            // 對玩家播放音效
            player.playSound(player.getLocation(),  Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0f, 1.0f);

            // 開啟命名選單
            Bukkit.getScheduler().runTask(simpleForm, () -> {
                anvilInputMenu.open(player, "家的名稱",
                        input -> {
                            iUser.setHome(input, player.getLocation());
                            homeMenu.render();
                            player.openInventory(homeMenu.getInventory());
                            player.playSound(player.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1.0f, 1.0f);
                        });
            });
            Bukkit.getScheduler().runTaskLater(
                    simpleForm,
                    () -> clickCooldown.remove(playerUUID),
                    10L
            );
            return;
        }

        if(!homeList.isEmpty() && slot>=18 && slot<=17+homeList.size()) {
            int index = slot - 18;
            String homeName = homeList.get(index);

            if (event.getClick() == ClickType.SHIFT_LEFT) {

                if (clickCooldown.contains(playerUUID)) {
                    return;
                }
                clickCooldown.add(playerUUID);

                try{
                    iUser.delHome(homeName);
                    homeMenu.render();
                    HomeMenu homeMenu1 = new HomeMenu(essentials, player);
                } catch (Exception e) {
                    player.sendMessage(e.getMessage());
                    player.sendMessage("§c發生錯誤! 無法刪除" + homeName + "點");

                }

                Bukkit.getScheduler().runTaskLater(simpleForm, () -> clickCooldown.remove(playerUUID), 10L);
                return;
            }

            player.performCommand("home " + homeName);
            player.closeInventory();
            player.playSound(player.getLocation(),  Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0f, 1.0f);
        }
    }
}