package danny.simpleForm.events;

import danny.simpleForm.SimpleForm;
import net.ess3.api.IEssentials;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;

public class SneakOpenMenu implements Listener {

    private final SimpleForm simpleForm;
    private final IEssentials essentials;

    public SneakOpenMenu(SimpleForm simpleForm, IEssentials essentials) {
        this.simpleForm = simpleForm;
        this.essentials = essentials;
    }

    @EventHandler
    public void OpenJavaMenu(PlayerSwapHandItemsEvent event) {
        Player player = event.getPlayer();

        if (!player.isSneaking()) {
            return;
        }

        OpenMenu openMenu = new OpenMenu(simpleForm, essentials, player);
        openMenu.open();
    }
}