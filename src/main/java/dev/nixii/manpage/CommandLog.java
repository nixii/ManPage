package dev.nixii.manpage;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public final class CommandLog {

	public static void info(CommandSender sender, String msg) {
		if (sender instanceof Player) {
			sender.sendMessage(Component.text(msg));
		} else {
			Log.info(msg);
		}
	}

	public static void warn(CommandSender sender, String msg) {
		if (sender instanceof Player) {
			sender.sendMessage(Component.text(msg).color(TextColor.color(0xDDB61C)));
		} else {
			Log.warn(msg);
		}
	}

	public static void error(CommandSender sender, String msg) {
		if (sender instanceof Player) {
			sender.sendMessage(Component.text(msg).color(TextColor.color(0xFF0000)));
		} else {
			Log.error(msg);
		}
	}
}
