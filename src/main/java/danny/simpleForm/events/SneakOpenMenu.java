package danny.simpleForm.events;

import danny.simpleForm.java.MainMenu;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;

public class OpenMenu implements Listener {

    @EventHandler
    public void OpenJavaMenu(PlayerSwapHandItemsEvent event) {
        Player player = event.getPlayer();

        if (!player.isSneaking()) {
            return;
        }

        player.playSound(player.getLocation(), Sound.ITEM_BOOK_PAGE_TURN, 0.5f, 1.0f);
        MainMenu menu = new MainMenu();
        player.openInventory(menu.getInventory());
    }
}
