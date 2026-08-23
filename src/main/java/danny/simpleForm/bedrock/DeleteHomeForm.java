package danny.simpleForm.bedrock;

import net.ess3.api.IUser;
import org.bukkit.entity.Player;
import org.geysermc.cumulus.form.CustomForm;
import org.geysermc.cumulus.form.Form;
import org.geysermc.floodgate.api.FloodgateApi;

import java.util.List;

public class DeleteHomeForm {
    private Form form;
    private HomeForm homeForm;
    private final IUser iUser;
    private final Player player;

    public DeleteHomeForm(HomeForm homeForm, IUser iUser) {
        this.homeForm = homeForm;
        this.iUser = iUser;
        this.player = iUser.getBase();

        List<String> homeList = iUser.getHomes();

        form = CustomForm.builder()
                .title("刪除家點")
                .dropdown("選擇要刪除的家", homeList)
                // 處理結果
                .validResultHandler(result -> {
                    int homeIndex = result.asDropdown();
                    String homeName = homeList.get(homeIndex);
                    try {
                        iUser.delHome(homeName);
                        player.sendMessage("成功刪除" + homeName + "點");
                        homeForm.reload();
                        FloodgateApi.getInstance().sendForm(player.getUniqueId(), homeForm.getForm());
                    } catch (Exception e) {
                        player.sendMessage("§c刪除失敗未知原因");
                    }
                })
                .build();
    }

    public Form getForm() {
        return this.form;
    }
}