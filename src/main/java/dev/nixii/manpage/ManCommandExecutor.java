package dev.nixii.manpage;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

public class ManCommandExecutor implements CommandExecutor {
	@Override
	public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s,
				 @NotNull String[] strings) {

		// Must be a player to run the command
		if (!(sender instanceof Player)) {
			CommandLog.error(sender, "You must be a player to run this command.");
			return true;
		}

		// Get the ID
		String id;
		if (strings.length > 1) {
			CommandLog.error(sender, "Invalid usage");
			return false;
		} else if (strings.length == 0) {
			id = "manpage:man";
		} else {
			id = strings[0];
		}

		// check the id
		Consumer<Player> lambda = ManPage.getKey(id);
		sender.sendMessage("");
		if (lambda == null) {
			CommandLog.error(sender, "The manual page for `" + id + "` does not exist.");
			return true;
		}

		// run
		lambda.accept((Player) sender);
		return true;
	}
}
