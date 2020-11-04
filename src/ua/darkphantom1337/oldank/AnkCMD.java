package ua.darkphantom1337.oldank;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class AnkCMD implements CommandExecutor {

	private Main plugin;

	public AnkCMD(Main plugin) {
		this.plugin = plugin;
	}

	@Override
	public boolean onCommand(CommandSender sender, Command arg1, String arg2, String[] args) {
		if (args.length == 0) {
			sender.sendMessage("§aИспользуйте /ank §eимя_команды");
			return false;
		}
		if (args.length == 1) {
			if (args[0].equals("reload") && sender.hasPermission("ank.reload")) {
				plugin.cfg.reloadCfgFile();
				sender.sendMessage("§f[§eANK§f] -> §aКонфигурация плагина перезагружена!");
				return true;
			} else {
				String command_name = args[0];
				if (plugin.cfg.getEnabledCommands().contains(command_name)) {
					if (sender.hasPermission(plugin.cfg.getCommandPerm(command_name))) {
						int n = 0, m = 0;
						for (String cmd : plugin.cfg.getCommadsList(command_name)) {
							try {
								Bukkit.dispatchCommand(
										(cmd.split(";")[0].equals("PLAYER") ? sender : Bukkit.getConsoleSender()),
										cmd.split(";")[1].replaceAll("%player%", sender.getName()).replaceAll("%player_display_name%", ((Player) sender).getDisplayName()));
								n++;
							} catch (Exception e) {
								e.printStackTrace();
							}
						}
						for (String msg : plugin.cfg.getMessageList(command_name)) {
							try {
								if (msg.split(";")[0].equals("SERVER")) {
									Bukkit.broadcastMessage(msg.split(";")[1].replaceAll("&", "§").replaceAll("%player%", sender.getName()).replaceAll("%player_display_name%", ((Player) sender).getDisplayName()));
									m++;
								}
								if (msg.split(";")[0].equals("PLAYER")) {
									sender.sendMessage(msg.split(";")[1].replaceAll("&", "§").replaceAll("%player%", sender.getName()).replaceAll("%player_display_name%", ((Player) sender).getDisplayName()));
									m++;
								}
							} catch (Exception e) {
								e.printStackTrace();
							}
						}
						if (plugin.cfg.isSendInfo(command_name)) 
						sender.sendMessage("§f[§eANK§f] -> §aВыполнено команд: §e" + n + "§a Отправлено собщений: " + m);
						return true;
					} else {
						sender.sendMessage(plugin.cfg.getCommandNoPermMsg().replaceAll("&", "§"));
						return false;
					}
				} else {
					sender.sendMessage(
							"§f[§eANK§f] -> §cК сожалению такой команды не существует :-( Повторите попытку!");
					return false;
				}
			}
		}
		return false;
	}

}
