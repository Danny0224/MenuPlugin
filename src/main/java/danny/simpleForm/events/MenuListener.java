package danny.simpleForm.java;

import danny.simpleForm.SimpleForm;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;

public class MenuListener implements Listener {
    private final SimpleForm simpleForm;

    public MenuListener(SimpleForm simpleForm) {
        this.simpleForm = simpleForm;
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        Inventory topInventory = event.getView().getTopInventory();

        if (!(topInventory.getHolder(false) instanceof MainMenu)) {
            return;
        }

        event.setCancelled(true);

        if (event.getClickedInventory() == null) {
            return;
        }

        if (event.getClickedInventory() != topInventory) {
            return;
        }

        Player player = (Player) event.getWhoClicked();
        int slot = event.getRawSlot();

        if (slot == 20) {
            player.performCommand("spawn");
            player.closeInventory();
        }

        if (slot == 22) {
            player.performCommand("back");
            player.closeInventory();
        }

        if (slot == 38) {
            player.performCommand("atc");
            player.closeInventory();
        }

        if (slot == 40) {
            player.performCommand("co i");
            player.closeInventory();
        }

        if (slot == 42) {
            player.performCommand("sb");
            player.closeInventory();
        }
    }
}
