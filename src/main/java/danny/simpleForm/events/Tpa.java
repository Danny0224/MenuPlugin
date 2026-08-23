package danny.simpleForm.events;

import danny.simpleForm.SimpleForm;
import danny.simpleForm.bedrock.TpaReplyForm;
import net.ess3.api.IUser;
import net.kyori.adventure.text.Component;
import net.ess3.api.events.TPARequestEvent;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.geysermc.floodgate.api.FloodgateApi;
import org.geysermc.geyser.api.GeyserApi;

public class Tpa implements Listener {

    private final SimpleForm simpleForm;

    public Tpa(SimpleForm simpleForm) {
        this.simpleForm = simpleForm;
    }

    @EventHandler(ignoreCancelled = true)
    public void onTpaRequest(TPARequestEvent event) {
        IUser user = event.getTarget();
        Player player = user.getBase();

        if (GeyserApi.api().isBedrockPlayer(player.getUniqueId())) {
            player.sendMessage("向你發送表單");
            TpaReplyForm homeForm = new TpaReplyForm(event);
            FloodgateApi.getInstance().sendForm(player.getUniqueId(), homeForm.getForm());
            return;
        }

        Component message = Component.text()
                .append(Component.text("你有一個傳送請求", NamedTextColor.WHITE))

                .append(Component.text(" §f[§2點擊接受§f]")
                        .clickEvent(ClickEvent.runCommand("/tpaccept"))
                        .hoverEvent(HoverEvent.showText(Component.text("點擊接受傳送請求"))))
                .append(Component.text(" §f[§c點擊拒絕§f]")
                        .clickEvent(ClickEvent.runCommand("/tpdeny"))
                        .hoverEvent(HoverEvent.showText(Component.text("點擊拒絕傳送請求")))).build();

        Bukkit.getScheduler().runTaskLater(simpleForm, () -> player.sendMessage(message), 5L);
    }
}