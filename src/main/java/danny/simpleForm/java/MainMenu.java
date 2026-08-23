package danny.simpleForm.java;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class JavaMenu implements InventoryHolder {

    private final Inventory inventory;

    public JavaMenu() {
        inventory = Bukkit.createInventory(this, 54, Component.text("伺服器選單", NamedTextColor.BLUE));

        inventory.setItem(20,
                itemButton(Material.BEACON,
                "§f返回重生點",
                List.of("",
                        "§a[點擊]傳送至重生點")
        ));

        inventory.setItem(22,
                itemButton(Material.ENDER_PEARL,
                        "§f返回到上一個位置",
                        List.of("",
                                "§a[點擊]回到死亡點或回到上次傳送位置")
                ));

        inventory.setItem(24,
                itemButton(Material.CAMPFIRE,
                        "§f家",
                        List.of("",
                                "§a[點擊]查看更多")
                ));

        inventory.setItem(38,
                itemButton(Material.GOLDEN_AXE,
                        "§f連鎖砍樹",
                        List.of("",
                                "§a[點擊]切換開關",
                                "",
                                "§6注意! 該功能容易把建築物的柱子拆了",
                                "§6請記得隨時關閉")
                ));

        inventory.setItem(40,
                itemButton(Material.OBSERVER,
                        "§f方塊紀錄",
                        List.of("",
                                "§a[點擊]開啟或關閉方塊紀錄查詢")
                ));

        inventory.setItem(42,
                itemButton(Material.PAINTING,
                        "§f資訊板",
                        List.of("",
                                "§a[點擊]顯示或關閉資訊板")
                ));

        ItemStack frame = itemButton(Material.BLUE_STAINED_GLASS_PANE,
                "§f外框",
                List.of("§8這只是裝飾")
        );

        for (int i = 0; i<=8; i++) {
            inventory.setItem(i, frame);
        }

        for (int i = 1; i<=5; i++) {
            inventory.setItem(i*9, frame);
            inventory.setItem(i*9+8, frame);
        }
    }

    public ItemStack itemButton(Material material, String name, List<String> description) {
        ItemStack itemStack = new ItemStack(material);
        ItemMeta itemMeta = itemStack.getItemMeta();

        itemMeta.displayName(Component.text(name));

        List<Component> lore = new ArrayList<>();
        description.forEach(text -> {
            lore.add(Component.text(text));
        });

        itemMeta.lore(lore);

        itemStack.setItemMeta(itemMeta);

        return itemStack;
    }

    @Override
    public @NotNull Inventory getInventory() {
        return inventory;
    }
}
