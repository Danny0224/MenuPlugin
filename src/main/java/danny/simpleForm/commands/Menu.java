package danny.simpleForm.commands;

import danny.simpleForm.SimpleForm;
import danny.simpleForm.events.OpenMenu;
import net.ess3.api.IEssentials;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class Menu implements CommandExecutor {
    private final SimpleForm simpleForm;
    private final IEssentials essentials;

    public Menu(SimpleForm simpleForm, IEssentials essentials) {
        this.simpleForm = simpleForm;
        this.essentials = essentials;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {

        if(!(sender instanceof Player player)) {
            sender.sendMessage("只有玩家才可使用");
            return true;
        }

        OpenMenu openMenu = new OpenMenu(simpleForm, essentials, player);
        openMenu.open();
        return true;
    }
}