package dev.nixii.manpage;

import dev.nixii.manpage.manuals.Man;
import org.bukkit.NamespacedKey;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;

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

        // Add a new namespaced man page.
	public static void addPage(@NotNull JavaPlugin plugin, @NotNull String name, Manual m) {
		ManualRegistry.addManPage(new NamespacedKey(plugin, name), m);
	}

        // Try to alias a command. Returns true if it aliases it, and false if it doesn't.
        // You can check this value to attempt multiple aliases.
	public static boolean alias(@NotNull JavaPlugin plugin, @NotNull String name, @NotNull String alias) {
		return ManualRegistry.alias(new NamespacedKey(plugin, name), alias);
	}

        /////////////
        // BACKEND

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

                // register its own page
                addPage(this, "man", new Man());
		alias(this, "man", "man");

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
