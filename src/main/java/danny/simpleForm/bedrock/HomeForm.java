package danny.simpleForm.bedrock;

import net.ess3.api.IUser;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.geysermc.cumulus.form.Form;
import org.geysermc.cumulus.form.SimpleForm;
import org.geysermc.cumulus.util.FormImage;
import org.geysermc.floodgate.api.FloodgateApi;

import java.util.List;

public class HomeForm {
    private Form form;
    private MainForm mainForm;
    private final IUser iUser;
    private final Player player;

    public HomeForm(MainForm mainForm, IUser iUser) {
        this.mainForm = mainForm;
        this.iUser = iUser;
        this.player = this.iUser.getBase();
        createForm();
    }

    public Form getForm() {
        return form;
    }

    public void reload() {
        createForm();
    }

    private void createForm() {
        SimpleForm.Builder simpleForm = SimpleForm.builder()
                .title("家選單");


        List<String> homeList = this.iUser.getHomes();
        for (String home : homeList) {
            try {
                Location location = iUser.getHome(home);
                World world = location.getWorld();
                switch (world.getEnvironment()) {
                    case NORMAL -> {
                        simpleForm.button(home, FormImage.Type.URL, "https://map.danny0224.com/image/world.png");
                    }
                    case NETHER -> {
                        simpleForm.button(home, FormImage.Type.URL, "https://map.danny0224.com/image/the_nether.png");
                    }
                    case THE_END -> {
                        simpleForm.button(home, FormImage.Type.URL, "https://map.danny0224.com/image/the_end.png");
                    }
                }
            } catch (Exception _) {

            }
        }

        simpleForm.button("創建家", FormImage.Type.URL, "https://map.danny0224.com/image/new.png");
        simpleForm.button("刪除家", FormImage.Type.URL, "https://map.danny0224.com/image/delete.png");
        simpleForm.button("返回主選單", FormImage.Type.URL, "https://map.danny0224.com/image/previous_page.png");

        // 處裡按鈕
        simpleForm.validResultHandler(result -> {
            int button = result.clickedButtonId();

            if (button < homeList.size()) {
                player.performCommand("home " + homeList.get(button));
                return;
            }

            if (button == homeList.size()) {
                CreateHomeForm createHomeForm = new CreateHomeForm(this, this.iUser);
                FloodgateApi.getInstance().sendForm(player.getUniqueId(), createHomeForm.getForm());
                return;
            }

            if (button == homeList.size()+1) {
                if (homeList.isEmpty()) {
                    player.sendMessage("你目前沒有創建任何一個家");
                    return;
                }

                DeleteHomeForm deleteHomeForm = new DeleteHomeForm(this, this.iUser);
                FloodgateApi.getInstance().sendForm(player.getUniqueId(), deleteHomeForm.getForm());
                return;
            }

            if (button == homeList.size()+2) {
                FloodgateApi.getInstance().sendForm(player.getUniqueId(), this.mainForm.getForm());
            }
        });

        this.form = simpleForm.build();
    }
}