package dev.nixii.manpage.manuals;

import dev.nixii.manpage.Manual;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.entity.Player;

public class Man extends Manual {

	// To show the manual
	@Override
	public void run(Player runner) {

		// Send the person who ran the man command the manual
		runner.sendMessage(
			Component.text("/man manpage:man")
				.decoration(TextDecoration.BOLD, true)
				.color(TextColor.color(0x00ff00))
				.appendNewline().appendNewline()
				.append(
					Component.text("To use this command, type /man <page>.")
						.decoration(TextDecoration.BOLD, false)
						.color(TextColor.color(0xffffff))
				)
				.appendNewline()
				.append(
					Component.text("It'll show a manual about that specific topic.")
						.decoration(TextDecoration.BOLD, false)
				)
				.appendNewline().appendNewline()
				.append(
					Component.text("See: list")
						.decoration(TextDecoration.BOLD, false)
						.decoration(TextDecoration.ITALIC, true)
						.color(TextColor.color(0xbbbbbb))
				)
		);
	}

	// Check permissions
}
