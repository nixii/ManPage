package dev.nixii.manpage;

import org.bukkit.entity.Player;

public abstract class Manual {
	public abstract void run(Player runner);
	public boolean hasPermission(Player runner) { return true; }
}
