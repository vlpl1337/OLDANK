package ua.darkphantom1337.oldank;

import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {
	
	public ConfigFile cfg;
	 
	public void onEnable() {
		cfg = new ConfigFile(this);
		this.getCommand("ank").setExecutor(new AnkCMD(this));
		this.getLogger().info("Plugin enabled!");
	}

	public void onDisable() {
		
	}
	
}
