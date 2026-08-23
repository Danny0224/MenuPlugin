package danny.simpleForm;

import danny.simpleForm.Item.MenuItem;
import danny.simpleForm.commands.Menu;
import danny.simpleForm.commands.Ping;
import danny.simpleForm.events.*;
import danny.simpleForm.java.AnvilInputMenu;
import net.ess3.api.IEssentials;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

public final class SimpleForm extends JavaPlugin {

    private IEssentials essentials;
    private static SimpleForm instance;

    @Override
    public void onEnable() {
        // Plugin startup logic
        System.out.println("SimpleForm 載入中...");


        Plugin plugin = getServer()
                .getPluginManager()
                .getPlugin("Essentials");

        if (!(plugin instanceof IEssentials api) || !plugin.isEnabled()) {
            getLogger().severe("找不到 EssentialsX，插件將停止運作。");
            getServer().getPluginManager().disablePlugin(this);
            return;
        }

        if (!Bukkit.getPluginManager().isPluginEnabled("Geyser-Spigot")) {
            getLogger().severe("找不到 Geyser-Spigot，插件將停止運作。");
            getServer().getPluginManager().disablePlugin(this);
            return;
        }

        this.essentials = api;
        getLogger().info("已成功連接 EssentialsX API");

        MenuItem menuItem = new MenuItem(this);
        Bukkit.getPluginCommand("menu").setExecutor(new Menu(this, essentials));
        Bukkit.getPluginCommand("ping").setExecutor(new Ping(essentials));
        getServer().getPluginManager().registerEvents(new Tpa(this), this);
        AnvilInputMenu anvilInputMenu = new AnvilInputMenu(this);
        getServer().getPluginManager().registerEvents(anvilInputMenu, this);
        getServer().getPluginManager().registerEvents(new MenuListener(this, essentials, anvilInputMenu), this);
        getServer().getPluginManager().registerEvents(new SneakOpenMenu(this,essentials), this);
        getServer().getPluginManager().registerEvents(new PlayerJoin(this), this);
        getServer().getPluginManager().registerEvents(new MenuItemListener(this, essentials), this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
        System.out.println("SimpleForm 關閉中...");
    }
}