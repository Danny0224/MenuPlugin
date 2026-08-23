package danny.simpleForm.events;

import danny.simpleForm.Item.MenuItem;
import danny.simpleForm.SimpleForm;
import net.ess3.api.IEssentials;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;

public class MenuItemListener implements Listener {
    private final SimpleForm simpleForm;
    private final IEssentials essentials;
    private final NamespacedKey customItemKey;

    public MenuItemListener(SimpleForm simpleForm, IEssentials essentials) {
        this.simpleForm = simpleForm;
        this.essentials = essentials;
        customItemKey = new NamespacedKey(this.simpleForm, "custom_item_id");
    }

    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent event) {
        Player player = event.getPlayer();

        // 確認不是副手
        if (event.getHand() != EquipmentSlot.HAND) {
            return;
        }

        Action action = event.getAction();

        // 不是右鍵
        if (!action.isRightClick()) {
            return;
        }

        ItemStack item = event.getItem();

        if (item == null || item.getType().isAir()) {
            return;
        }

        String itemID = item.getPersistentDataContainer().get(
                customItemKey,
                PersistentDataType.STRING
        );

        String menuItemID = MenuItem.getItem().getPersistentDataContainer().get(
                customItemKey,
                PersistentDataType.STRING
        );

        if (!menuItemID.equals(itemID)) {
            return;
        }

        event.setCancelled(true);

        OpenMenu openMenu = new OpenMenu(simpleForm, essentials, player);
        openMenu.open();
    }
}
