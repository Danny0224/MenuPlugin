package danny.simpleForm.events;

import danny.simpleForm.Item.MenuItem;
import danny.simpleForm.SimpleForm;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

public class PlayerJoin implements Listener {
    private final SimpleForm simpleForm;
    private final String itemId;
    private NamespacedKey customItemKey;

    public PlayerJoin(SimpleForm simpleForm) {
        this.simpleForm = simpleForm;
        customItemKey = new NamespacedKey(this.simpleForm, "custom_item_id");

        itemId = MenuItem.getItem().getPersistentDataContainer().get(
                customItemKey,
                PersistentDataType.STRING
        );
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();

        boolean isMenuItem = false;
        for (ItemStack item : player.getInventory().getStorageContents()) {
            if (item==null || item.getType().isAir() || !item.hasItemMeta()) {
                continue;
            }
            ItemMeta meta = item.getItemMeta();

            String storedId = meta.getPersistentDataContainer().get(
                    customItemKey,
                    PersistentDataType.STRING
            );

            if (itemId.equals(storedId)) {
                isMenuItem = true;
                break;
            }
        }
        if (!isMenuItem) {
            player.getInventory().addItem(MenuItem.getItem());
        }
    }
}
