package danny.simpleForm.bedrock;

import net.ess3.api.events.TPARequestEvent;
import org.bukkit.entity.Player;
import org.geysermc.cumulus.form.Form;
import org.geysermc.cumulus.form.ModalForm;

public class TpaReplyForm {
    private final Form form;

    public TpaReplyForm(TPARequestEvent event) {
        Player requesterPlayer = event.getRequester().getPlayer();
        Player targetPlayer = event.getTarget().getBase();

        form = ModalForm.builder()
                .title("傳送請求")
                .content(requesterPlayer.getName() + "向你發送一個傳送請求\n是否同意" + (event.isTeleportHere() ? "§f[§4你傳送到他那§f]":"§f[§6他傳送到你這§f]"))
                .button1("§2接受")
                .button2("§c拒絕")
                .validResultHandler(result -> {
                    int button = result.clickedButtonId();
                    switch (button) {
                        case 0 -> {
                            targetPlayer.performCommand("tpaccept");
                        }
                        case 1 -> {
                            targetPlayer.performCommand("tpdeny");
                        }
                    }
                })
                .build();
    }

    public Form getForm() {
        return form;
    }
}