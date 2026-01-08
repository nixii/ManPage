package dev.nixii.manpage;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.NamespacedKey;
import org.bukkit.command.PluginCommand;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Stream;

/*
        This plugin is designed to easily add in manual pages and tutorials for your server.
        They are not for the server console, but rather for the players & admins.

        The manual pages don't have to tie themselves to commands; if you have a system
        in your server that might require a tutorial, you can make a man page for it.

        By default, all man pages are namespaced on your plugin, so they won't clash. However,
        you sometimes want a nicer name for your page, and in that case you can request an
        alias for it which won't be namespaced. I do not recommend this unless you know nobody
        will use your plugin but you, as it can cause clashes with poorly written code, and
        prevent other plugins from using aliases, as they are given on a first-come first-serve
        basis.
*/

public final class ManPage extends JavaPlugin {

	/////////////
        // API REFERENCE
	private static final HashMap<String, Consumer<Player>> manPages = new HashMap<>();
	private static final HashMap<String, String> aliasList = new HashMap<>();
	private static final HashMap<String, String> aliasListBack = new HashMap<>();

	public static void addManPage(NamespacedKey key, Consumer<Player> lambda) {
		if (manPages.containsKey(key.asString())) {
			Log.error("Tried to register `" + key.asString() + "` multiple times.");
			return;
		}

		manPages.put(key.asString(), lambda);
	}
	public static void addManPage(JavaPlugin plugin, String name, Consumer<Player> lambda) {
		addManPage(new NamespacedKey(plugin, name), lambda);
	}


	public static boolean alias(NamespacedKey key, String a) {
		if (aliasList.containsKey(a)) {
			Log.error("Tried to alias to `" + a + "` multiple times.");
			return false;
		}
		aliasList.put(a, key.asString());
		aliasListBack.put(key.asString(), a);
		return true;
	}
	public static boolean alias(JavaPlugin plugin, String key, String a) {
		return alias(new NamespacedKey(plugin, key), a);
	}
	@Nullable
	public static String alias(NamespacedKey key, String... aliasTries) {
		for (String a : aliasTries) {
			if (alias(key, a)) return a;
		}
		return null;
	}
	@Nullable
	public static String alias(JavaPlugin plugin, String name, String... aliasTries) {
		return alias(new NamespacedKey(plugin, name), aliasTries);
	}

        /////////////
        // BACKEND
	@Nullable
	static Consumer<Player> getKey(String key) {
		if (aliasList.containsKey(key)) {
			return manPages.get(aliasList.get(key));
		}
		return manPages.get(key);
	}

	// the plugin
	private static ManPage page;

	// plugin startup logic
	@Override
	public void onEnable() {

                // load the plugin
		page = this;
		Log.setPrefix("man");

                // register commands
		PluginCommand c = this.getCommand("man");
		if (c == null) {
			Log.error("Command does not exist.");
		} else {
			c.setExecutor(new ManCommandExecutor());
		}

		// alias itself
		addManPage(this, "man", (Player p) -> {
			p.sendMessage(
				Component.text("/man manpage:man")
					.appendNewline()
					.append(Component.text("Type /man <page> to view its manual page."))
					.appendNewline()
					.append(Component.text("To see a list of pages, type /man list."))
			);
		});
		alias(this, "man", "man", "manual");

		// list everything
		addManPage(this, "list", (Player p) -> {
			Iterator<String> pages = manPages.keySet().stream().sorted().iterator();
			p.sendMessage(Component.text("List of man commands").color(TextColor.color(0x90F5FF)));
			while (pages.hasNext()) {
				StringBuilder result = new StringBuilder();
				for (int i = 0; i < 10; i++) {
					if (!pages.hasNext()) break;
					String next = pages.next();
					String alias = aliasListBack.get(next);
					result.append(next);
					if (alias != null) {
						result.append(" (").append(alias).append(")");
					}
					result.append(", ");
				}

				p.sendMessage(Component.text("| " + result.toString() + ", ").appendNewline());
			}
		});
		alias(this, "list", "list", "pages");

                // Successfully loaded
		Log.info("Successfully loaded.");
	}

	// plugin shutdown logic
	@Override
	public void onDisable() {

		// Let the server know it is shut down
		Log.info("Shut down.");
	}

	// get the plugin instance
	public static ManPage get() {
		return page;
	}
}
