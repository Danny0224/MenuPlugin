package danny.simpleForm.bedrock;

import net.ess3.api.IEssentials;
import net.ess3.api.IUser;
import org.bukkit.entity.Player;
import org.geysermc.cumulus.form.Form;
import org.geysermc.cumulus.form.SimpleForm;
import org.geysermc.cumulus.util.FormImage;
import org.geysermc.floodgate.api.FloodgateApi;

public class MainForm {
    private final Form form;
    private final IEssentials essentials;
    private final danny.simpleForm.SimpleForm simpleForm;
    private final Player player;

    public MainForm(danny.simpleForm.SimpleForm simpleForm, IEssentials essentials, Player player) {
        this.simpleForm = simpleForm;
        this.essentials = essentials;
        this.player = player;
        this.form = SimpleForm.builder()
                .title("伺服器選單")
                .button("家", FormImage.Type.URL, "https://map.danny0224.com/image/home.png")
                .button("玩家傳送", FormImage.Type.URL, "https://map.danny0224.com/image/tp.png")
                .button("返回上一個位置", FormImage.Type.URL, "https://map.danny0224.com/image/back.png")
                .button("連鎖砍樹", FormImage.Type.URL, "https://map.danny0224.com/image/tree.png")
                .button("資訊面板顯示", FormImage.Type.URL, "https://map.danny0224.com/image/information.png")
                .button("撥放音樂", FormImage.Type.URL, "https://map.danny0224.com/image/music.png")
                .button("傳送至重生點", FormImage.Type.URL, "https://map.danny0224.com/image/spawn.png")
                .validResultHandler(result -> {
                    int botton = result.clickedButtonId();
                    IUser user = essentials.getUser(this.player);

                    switch (botton) {
                        case 0 -> {
                            HomeForm homeForm = new HomeForm(this, user);
                            FloodgateApi.getInstance().sendForm(player.getUniqueId(), homeForm.getForm());
                        }
                        case 1 -> {
                            TpForm tpForm = new TpForm(simpleForm, this, user);
                            FloodgateApi.getInstance().sendForm(player.getUniqueId(), tpForm.getForm());
                        }
                        case 2 -> {
                            player.performCommand("back");
                        }
                        case 3 -> {
                            player.performCommand("atc");
                        }
                        case 4 -> {
                            player.performCommand("sb");
                        }
                        case 5 -> {
                            player.performCommand("music");
                        }
                        case 6 -> {
                            player.performCommand("spawn");
                        }
                    }
                })
                .build();
    }

    public Form getForm() {
        return form;
    }
}