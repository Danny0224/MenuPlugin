package danny.simpleForm.bedrock;

import danny.simpleForm.SimpleForm;
import net.ess3.api.IUser;
import org.bukkit.entity.Player;
import org.geysermc.cumulus.form.Form;
import org.geysermc.cumulus.util.FormImage;
import org.geysermc.floodgate.api.FloodgateApi;

import java.util.ArrayList;
import java.util.function.Consumer;

public class TpForm {
    private final IUser iUser;
    private final Player player;
    private final MainForm mainForm;
    private final SimpleForm simpleForm;
    private Form form;


    public TpForm(SimpleForm simpleForm, MainForm mainForm, IUser iUser) {
        this.simpleForm = simpleForm;
        this.mainForm = mainForm;
        this.iUser = iUser;
        this.player = iUser.getBase();

        form = org.geysermc.cumulus.form.SimpleForm.builder()
                .button("傳送到對方那")
                .button("對方傳送到這")
                .button("返回上一頁", FormImage.Type.URL, "https://map.danny0224.com/image/previous_page.png")
                .validResultHandler(result -> {
                    int button = result.clickedButtonId();

                    switch (button) {
                        case 0 -> {
                            FloodgateApi.getInstance().sendForm(player.getUniqueId(), playerListForm(targetPlayer -> {
                                player.performCommand("tpa " + targetPlayer.getName());
                            }));
                        }
                        case 1 -> {
                            FloodgateApi.getInstance().sendForm(player.getUniqueId(), playerListForm(targetPlayer -> {
                                player.performCommand("tpahere " + targetPlayer.getName());
                            }));
                        }
                        case 2 -> {
                            FloodgateApi.getInstance().sendForm(player.getUniqueId(), this.mainForm.getForm());
                        }
                    }
                })
                .build();
    }

    private Form playerListForm(Consumer<Player> code) {
        org.geysermc.cumulus.form.SimpleForm.Builder playerList = org.geysermc.cumulus.form.SimpleForm.builder()
                .title("玩家列表")
                .content("點選目標");

        ArrayList<Player> playersArr = new ArrayList<Player>(simpleForm.getServer().getOnlinePlayers());

        playersArr.removeIf(e -> e.getUniqueId().equals(player.getUniqueId()));

        playersArr.forEach(player -> {
            playerList.button(player.getName(), FormImage.Type.URL, "https://map.danny0224.com/api/" + player.getUniqueId());
        });

        playerList.button("返回上一頁", FormImage.Type.URL, "https://map.danny0224.com/image/previous_page.png");
        playerList.validResultHandler(result -> {
           int button = result.clickedButtonId();
           if (button < playersArr.size()) {
               code.accept(playersArr.get(button));
           }
           if (button == result.clickedButtonId()) {
               FloodgateApi.getInstance().sendForm(player.getUniqueId(), this.form);
           }
        });
        return playerList.build();
    }

    public Form getForm() {
        return form;
    }
}