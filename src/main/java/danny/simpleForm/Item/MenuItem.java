package danny.simpleForm.Item;

import danny.simpleForm.SimpleForm;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

public class MenuItem {
    private static SimpleForm simpleForm;
    private static ItemStack itemStack;

    public MenuItem(SimpleForm simpleForm) {
        MenuItem.simpleForm = simpleForm;

        itemStack = new ItemStack(Material.CLOCK);
        ItemMeta itemMeta = itemStack.getItemMeta();

        itemMeta.displayName(Component.text("伺服器選單", NamedTextColor.GOLD).decoration(TextDecoration.ITALIC, false));

        NamespacedKey customItemKey = new NamespacedKey(simpleForm, "custom_item_id");
        itemMeta.getPersistentDataContainer().set(customItemKey, PersistentDataType.STRING, "server_menu");

        itemStack.setItemMeta(itemMeta);
    }

    public static ItemStack getItem() {
        if (simpleForm==null) throw new NullPointerException("錯誤! simpleForm不能為空");
        return itemStack;
    }
}