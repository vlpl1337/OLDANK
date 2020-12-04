package ua.darkphantom1337.oldank;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

public class ConfigFile {

	private Main plugin;

	public ConfigFile(Main plugin) {
		this.plugin = plugin;
		setupCfgFile();
		if (getCfgFile().isSet("OLDANK"))
			saveCfgFile();
		else
			firstFill();
	}

	public FileConfiguration filecfg;
	public File file;

	public void setupCfgFile() {
		if (!plugin.getDataFolder().exists()) {
			plugin.getDataFolder().mkdir();
		}
		file = new File(plugin.getDataFolder(), "config.yml");
		if (!file.exists()) {
			try {
				file.createNewFile();
			} catch (IOException localIOException) {
			}
		}
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	public FileConfiguration getCfgFile() {
		return filecfg;
	}

	public void saveCfgFile() {
		try {
			filecfg.save(file);
		} catch (IOException localIOException) {
		}
	}

	public void reloadCfgFile() {
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	public void firstFill() {
		getCfgFile().set("OLDANK", " File: config.yml || Author: DarkPhantom1337");
		getCfgFile().set("EnableCommands", Arrays.asList(new String[] { "police" }));
		getCfgFile().set("Commands.police.Permission", "ankcmd.police");
		getCfgFile().set("Commands.police.SendInfo", true);
		getCfgFile().set("Commands.police.Time", 2);
		getCfgFile().set("Commands.police.Commands",
				Arrays.asList(new String[] { "PLAYER;heal %player%", "SERVER;give %player% stone 64" }));
		getCfgFile().set("Commands.police.Messages",
				Arrays.asList(new String[] { "PLAYER;&aРеген + камень :_) Живи и радуйся." }));
		getCfgFile().set("Commands.weather.Permission", "ankcmd.weather");
		getCfgFile().set("Commands.weather.SendInfo", true);
		getCfgFile().set("Commands.weather.Commands", Arrays.asList(new String[] { "SERVER;weather clear" }));
		getCfgFile().set("Commands.weather.Messages",
				Arrays.asList(new String[] { "SERVER;&aПогода на сервере стала нормальной благодаря %player_display_name% :-)" ,
						"PLAYER;&aВы очистили погоду для всего сервера :-)"}));
		getCfgFile().set("CommandsNoPermMsg", "&4У вас нет доступа к этой команде :-(");
		saveCfgFile();
	}
	
	public Integer getTime(String cmdname) {
		return getCfgFile().getInt("Commands." + cmdname + ".Time");
	}
 
	public String getCommandPerm(String cmdname) {
		return getCfgFile().getString("Commands." + cmdname + ".Permission");
	}
	
	public String getCommandNoPermMsg() {
		return getCfgFile().getString("CommandsNoPermMsg");
	}
	
	public Boolean isSendInfo(String cmdname) {
		return getCfgFile().getBoolean("Commands." + cmdname + ".SendInfo");
	}

	public List<String> getL(String path) {
		return getCfgFile().getStringList(path);
	}
	
	public List<String> getEnabledCommands(){
		return getL("EnableCommands");
	}
	
	public List<String> getCommadsList(String cmdname) {
		return getL("Commands." + cmdname + ".Commands");
	}
	
	public List<String> getMessageList(String cmdname) {
		return getL("Commands." + cmdname + ".Messages");
	}

}
