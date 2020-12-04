package ua.darkphantom1337.oldank;

import java.util.HashMap;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class AnkCMD implements CommandExecutor {

	private Main plugin;

	public AnkCMD(Main plugin) {
		this.plugin = plugin;
	}

	HashMap<UUID, Integer> nextcmd = new HashMap<UUID, Integer>();
	HashMap<UUID, Integer> run_cmd = new HashMap<UUID, Integer>();

	HashMap<UUID, Integer> msg_send = new HashMap<UUID, Integer>();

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
				UUID id = ((Player) sender).getUniqueId();
				run_cmd.put(id, 0);
				msg_send.put(id, 0);
				if (plugin.cfg.getEnabledCommands().contains(command_name)) {
					if (sender.hasPermission(plugin.cfg.getCommandPerm(command_name))) {
						if (plugin.cfg.getTime(command_name) == 0) {
							for (String cmd : plugin.cfg.getCommadsList(command_name)) {

								try {
									Bukkit.dispatchCommand(
											(cmd.split(";")[0].equals("PLAYER") ? sender : Bukkit.getConsoleSender()),
											cmd.split(";")[1].replaceAll("%player%", sender.getName()).replaceAll(
													"%player_display_name%", ((Player) sender).getDisplayName()));
									run_cmd.put(id, run_cmd.get(id) + 1);
								} catch (Exception e) {
									e.printStackTrace();
								}

							}
							nextcmd.put(id, 1337);
						} else {
							int time = plugin.cfg.getTime(command_name);
							nextcmd.put(id, 0);
							List<String> cmdlist = plugin.cfg.getCommadsList(command_name);
							try {
								new BukkitRunnable() {

									@Override
									public void run() {
										if (nextcmd.get(id) < cmdlist.size()) {
											try {
												Bukkit.dispatchCommand(
														(cmdlist.get(nextcmd.get(id)).split(";")[0].equals("PLAYER")
																? sender
																: Bukkit.getConsoleSender()),
														cmdlist.get(nextcmd.get(id)).split(";")[1]
																.replaceAll("%player%", sender.getName())
																.replaceAll("%player_display_name%",
																		((Player) sender).getDisplayName()));
											} catch (Exception e) {
												e.printStackTrace();
											}
											nextcmd.put(id, nextcmd.get(id) + 1);
											run_cmd.put(id, run_cmd.get(id) + 1);
										} else {
											nextcmd.put(id, 1337);
											this.cancel();
										}

									}
								}.runTaskTimer(plugin, 5, 20 * time);
							} catch (Exception e) {
								e.printStackTrace();
							}
						}

						new Timer().schedule(new TimerTask() {

							@Override
							public void run() {
								if (plugin.cfg.isSendInfo(command_name)) {
									if (nextcmd.get(id) == 1337) {
										for (String msg : plugin.cfg.getMessageList(command_name)) {
											try {
												if (msg.split(";")[0].equals("SERVER")) {
													Bukkit.broadcastMessage(msg.split(";")[1].replaceAll("&", "§")
															.replaceAll("%player%", sender.getName())
															.replaceAll("%player_display_name%",
																	((Player) sender).getDisplayName()));
													msg_send.put(id, msg_send.get(id) + 1);
												}
												if (msg.split(";")[0].equals("PLAYER")) {
													sender.sendMessage(msg.split(";")[1].replaceAll("&", "§")
															.replaceAll("%player%", sender.getName())
															.replaceAll("%player_display_name%",
																	((Player) sender).getDisplayName()));
													msg_send.put(id, msg_send.get(id) + 1);
												}
											} catch (Exception e) {
												e.printStackTrace();
											}
										}
										sender.sendMessage("§f[§eANK§f] -> §aВыполнено команд: §e" + run_cmd.get(id)
												+ "§a Отправлено собщений: " + msg_send.get(id));
										this.cancel();
									}
								} else
									this.cancel();

							}
						}, 5, 20);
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
