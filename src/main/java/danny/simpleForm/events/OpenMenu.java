package danny.simpleForm.events;

import danny.simpleForm.SimpleForm;
import danny.simpleForm.bedrock.MainForm;
import danny.simpleForm.java.MainMenu;
import net.ess3.api.IEssentials;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.geysermc.floodgate.api.FloodgateApi;
import org.geysermc.geyser.api.GeyserApi;

public class OpenMenu {
    private final SimpleForm simpleForm;
    private final Player player;
    private final IEssentials essentials;

    public OpenMenu(SimpleForm simpleForm, IEssentials essentials, Player player) {
        this.simpleForm = simpleForm;
        this.essentials = essentials;
        this.player = player;
    }

    public void open() {

        if (GeyserApi.api().isBedrockPlayer(player.getUniqueId())) {
            handleBedrock();
        } else {
            handleJava();
        }
    }

    public void handleJava() {
        player.playSound(player.getLocation(), Sound.ITEM_BOOK_PAGE_TURN, 0.5f, 1.0f);
        MainMenu menu = new MainMenu();
        player.openInventory(menu.getInventory());
    }

    public void handleBedrock() {
        MainForm mainForm = new MainForm(simpleForm, essentials ,player);
        FloodgateApi.getInstance().sendForm(player.getUniqueId(), mainForm.getForm());
    }
}