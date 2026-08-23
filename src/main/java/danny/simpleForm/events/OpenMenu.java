package danny.simpleForm.java;

import danny.simpleForm.bedrock.MainForm;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.geysermc.floodgate.api.FloodgateApi;
import org.geysermc.geyser.api.GeyserApi;

public class OpenMenu {
    Player player;

    public OpenMenu(Player player) {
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
        MainForm mainForm = new MainForm();
        FloodgateApi.getInstance().sendForm(player.getUniqueId(), mainForm.getForm());
    }
}
