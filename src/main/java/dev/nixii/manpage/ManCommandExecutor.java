package dev.nixii.manpage;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class ManCommandExecutor implements CommandExecutor {
	@Override
	public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String[] strings) {

		// Must be a player to run the command
		if (!(commandSender instanceof Player)) {
			CommandLog.error(commandSender, "You must be a player to run this command.");
			return true;
		}

		// Get the page
		String page;
		if (strings.length > 1) {
			CommandLog.error(commandSender, "Invalid usage");
			return false;
		} else if (strings.length == 1) {
			page = strings[0];
		} else {
			page = "man";
		}

		// Get the manual
		Manual m = ManualRegistry.getManPage(page);
		if (m == null) {
			CommandLog.error(commandSender, "Manual page `" + page + "` does not exist.");
			return true;
		}

		// Display the page
		if (!m.hasPermission((Player) commandSender)) {
			CommandLog.error(commandSender, "You don't have permission to view this manual page.");
			return true;
		} else {
			m.run((Player) commandSender);
		}

		return true;
	}
}
