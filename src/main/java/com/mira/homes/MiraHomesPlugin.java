package com.mira.homes;

import com.mira.homes.gui.HomeGuiListener;
import com.mira.homes.gui.HomeGuiService;
import com.mira.homes.listener.HomeCommandBridgeListener;
import net.ess3.api.IEssentials;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

public class MiraHomesPlugin extends JavaPlugin {
    private static final LegacyComponentSerializer LEGACY =
            LegacyComponentSerializer.legacyAmpersand();
    private static final String CHAT_PREFIX = "&5&lValkyria &8>> &r";

    @Override
    public void onEnable() {
        saveDefaultConfig();

        Plugin essentialsPlugin = getServer().getPluginManager().getPlugin("Essentials");
        if (!(essentialsPlugin instanceof IEssentials essentials)) {
            getLogger().severe("EssentialsX 2.22.0+ is required. Disabling ValkyriaHomes.");
            getServer().getPluginManager().disablePlugin(this);
            return;
        }

        HomeGuiService gui = new HomeGuiService(this, essentials);

        getServer().getPluginManager().registerEvents(new HomeGuiListener(gui), this);
        getServer().getPluginManager().registerEvents(new HomeCommandBridgeListener(gui), this);

        PluginCommand command = getCommand("valkyriahomes");
        if (command != null) {
            command.setExecutor((sender, cmd, label, args) -> {
                if (!(sender instanceof org.bukkit.entity.Player player)) {
                    sender.sendMessage(LEGACY.deserialize(
                            CHAT_PREFIX + "&cValkyriaHomes can only be opened by a player."));
                    return true;
                }
                gui.open(player);
                return true;
            });
        }

        getLogger().info("ValkyriaHomes v" + getPluginMeta().getVersion()
                + " enabled. Successful home teleports are visualized by MiraCosmetics when installed.");
    }

    public void validateSeasonReset(String target,String season)throws Exception{
        if(!"HOMES".equals(target)||season==null||!season.matches("[A-Za-z0-9_-]{1,48}")||!org.bukkit.Bukkit.isPrimaryThread()||!getServer().getOnlinePlayers().isEmpty())throw new IllegalStateException("Invalid seasonal reset");
        var ess = (IEssentials)getServer().getPluginManager().getPlugin("Essentials");
        if(ess==null||!((Plugin)ess).isEnabled())throw new IllegalStateException("Essentials unavailable");
        for(var player: getServer().getOfflinePlayers()){
            var user=ess.getUser(player.getUniqueId());
            if(user!=null){user.getClass().getMethod("delHome",String.class);user.getClass().getMethod("getHomes");}
        }
    }
    public void resetSeasonData(String target,String season)throws Exception{
        validateSeasonReset(target,season);
        var ess=(IEssentials)getServer().getPluginManager().getPlugin("Essentials");
        for(var player:getServer().getOfflinePlayers()){
            var user=ess.getUser(player.getUniqueId());
            if(user==null)continue;
            for(String home:new java.util.ArrayList<>(user.getHomes()))user.getClass().getMethod("delHome",String.class).invoke(user,home);
            if(!user.getHomes().isEmpty())throw new IllegalStateException("Homes remain for "+player.getUniqueId());
        }
    }
}
