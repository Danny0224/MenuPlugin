package danny.simpleForm.java;

import com.earth2me.essentials.Essentials;
import net.ess3.api.IEssentials;
import net.ess3.api.IUser;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class HomeMenu implements InventoryHolder {

    private Inventory inventory;
    private Player player;
    private IEssentials essentials;

    public HomeMenu(IEssentials essentials, Player player) {
        this.player = player;
        this.essentials = essentials;
        IUser iUser = essentials.getUser(player);
        List<String> homeList = iUser.getHomes();

        inventory = Bukkit.createInventory(this, 27 , Component.text("家", NamedTextColor.BLUE));

        inventory.setItem(0,
                itemButton(Material.BELL,
                        "§e◆ 使用方法",
                        List.of("§8─────────────────────",
                                "§f點選下方營火在你目前位置創建家",
                                "§f點選下方床可以傳送回家",
                                "§8─────────────────────")
                        ));

        inventory.setItem(8,
                itemButton(Material.ARROW,
                        "§f返回主選單",
                        List.of("",
                                "§a[點擊]回到主選單")
                        ));

        ItemStack separator = itemButton(Material.BLUE_STAINED_GLASS_PANE,
                "§f分隔",
                List.of("§8這只是裝飾")
        );

        // 分隔物品
        for (int i = 9; i<=17; i++) {
            inventory.setItem(i, separator);
        }

        // 家列表
        for (int i = 0; i<homeList.size(); i++) {
            int index = 18 +i;
            String homeName = homeList.get(i);

            inventory.setItem(index, itemButton(
                    Material.RED_BED,
                    "§f" + homeName,
                    List.of("",
                            "§a[點擊]回到 §f" + homeName + " §a點",
                            "§6[Shift + 左鍵] 刪除 §f" + homeName + " §6點")
            ));
        }

        inventory.setItem(18+homeList.size(),
                itemButton(Material.CAMPFIRE,
                        "§e創建家",
                        List.of("",
                                "§a[點擊]在目前所在位置創建家")));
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

    public void render() {
        player.closeInventory();

        for (int i = 18; i <= 26; i++) {
            inventory.setItem(i, new ItemStack(Material.AIR));
        }
        IUser iUser = essentials.getUser(player);
        List<String> homeList = iUser.getHomes();

        for (int i = 0; i<homeList.size(); i++) {
            int index = 18 +i;
            String homeName = homeList.get(i);

            inventory.setItem(index, itemButton(
                    Material.RED_BED,
                    "§f" + homeName,
                    List.of("",
                            "§a[點擊]回到 §f" + homeName + " §a點",
                            "§6[Shift + 左鍵] 刪除 §f" + homeName + " §6點")
            ));
        }

        inventory.setItem(18+homeList.size(),
                itemButton(Material.CAMPFIRE,
                        "§e創建家",
                        List.of("",
                                "§a[點擊]在目前所在位置創建家")));

        player.openInventory(getInventory());
    }

    @Override
    public @NotNull Inventory getInventory() {
        return inventory;
    }
}