package danny.simpleForm.events;

import net.ess3.api.IUser;
import net.kyori.adventure.text.Component;
import net.ess3.api.events.TPARequestEvent;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import java.awt.*;

public class Tps implements Listener {
    @EventHandler(ignoreCancelled = true)
    public void onTpaRequest(TPARequestEvent event) {
        IUser user = event.getTarget();
        Player player = user.getBase();
        Component message = Component.text()
                .append(Component.text("你有一個傳送請求", NamedTextColor.WHITE))
                .append(Component.text(" §f[§2點擊接受§f]")
                        .clickEvent(ClickEvent.runCommand("/tpaccept"))
                        .hoverEvent(HoverEvent.showText(Component.text("點擊接受傳送請求")))
                .append(Component.text(" §f[§c點擊拒絕§f]"))
                        .clickEvent(ClickEvent.runCommand("//tpdeny")))
                        .hoverEvent(HoverEvent.showText(Component.text("點擊拒絕傳送請求"))).build();

        player.sendMessage(message);
    }
}
