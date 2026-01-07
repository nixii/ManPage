package dev.nixii.manpage;

import org.bukkit.NamespacedKey;

import javax.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

public final class ManualRegistry {

	// The man pages
	private static final Map<String, Manual> manPages = new HashMap<>();
	private static final Map<String, String> aliases = new HashMap<>();

	// Register a new page
	static void addManPage(NamespacedKey key, Manual manual) {
		String k = key.asString();

		// errors
		if (manPages.containsKey(k)) {
			Log.error("Tried to register man page with id `" + k + "` multiple times.");
		} else if (aliases.containsKey(k)) {
			Log.error("Tried to register man page `" + k + "`, but it is already registered as an alias.");
		} else {
			manPages.put(k, manual);
		}
	}

	// Register an alias
	static boolean alias(NamespacedKey key, String alias) {
		String k = key.asString();

		// errors
		if (aliases.containsKey(alias)) {
			Log.error("Tried to register the alias `" + alias + "` multiple times.");
			return false;
		} else if (manPages.containsKey(alias)) {
			Log.error("Tried to register the alias `" + alias + "`, which is the same as an existing man page");
			return false;
		} else if (!manPages.containsKey(k)) {
			Log.error("Command `" + alias + "` failed because the original, `" + k + "`, does not exist");
			return false;
		}

		// Make sure the alias is good. It errors if not.
		new NamespacedKey(ManPage.get(), alias);

		// Put it in!
		aliases.put(alias, k);
		return true;
	}

	// Get a manual page
	@Nullable
	static Manual getManPage(String key) {

		// First off... try to get the alias
		if (aliases.containsKey(key)) {
			return manPages.get(aliases.get(key));
		}

		// Nothing else.
		return manPages.getOrDefault(key, null);
	}
}
