package danny.simpleForm.bedrock;

import net.ess3.api.IUser;
import org.bukkit.entity.Player;
import org.geysermc.cumulus.form.CustomForm;
import org.geysermc.cumulus.form.Form;
import org.geysermc.floodgate.api.FloodgateApi;

import java.util.Objects;

public class CreateHomeForm {
    private Form form;
    private HomeForm homeForm;
    private final IUser iUser;
    private final Player player;

    public CreateHomeForm(HomeForm homeForm, IUser iUser) {
        this.homeForm = homeForm;
        this.iUser = iUser;
        this.player = this.iUser.getBase();

        this.form = CustomForm.builder()
                .title("創造家點")
                .input("在你目前位置創造家點", "輸入家的名稱")
                // 處理結果
                .validResultHandler(result -> {
                    String homeName = result.asInput();
                    if (Objects.equals(homeName, "")) {
                        player.sendMessage("§c[錯誤]你沒有輸入名稱!");
                        return;
                    }
                    this.iUser.setHome(homeName, player.getLocation());
                    player.sendMessage("成功創建家" + homeName);
                    homeForm.reload();
                    FloodgateApi.getInstance().sendForm(player.getUniqueId(), homeForm.getForm());
                })
                .build();
    }

    public Form getForm() {
        return this.form;
    }
}