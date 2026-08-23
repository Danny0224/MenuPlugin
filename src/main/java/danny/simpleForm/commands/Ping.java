package danny.simpleForm.commands;

import net.ess3.api.IEssentials;
import net.ess3.api.IUser;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class Ping implements CommandExecutor {

    private IEssentials essentials;

    public Ping(IEssentials essentials) {
        this.essentials = essentials;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {

        if (!(sender instanceof Player player)) {
            sender.sendMessage("該指令只能由玩家執行!");
            return true;
        }

        IUser user = essentials.getUser(player);

        List<String> homes =  user.getHomes();
        if (homes.isEmpty()) {
            sender.sendMessage("你目前沒有home點");
            return true;
        }
        homes.forEach(sender::sendMessage);

        sender.sendMessage("Hello World!");
        return true;
    }
}
