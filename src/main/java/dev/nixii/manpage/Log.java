package dev.nixii.manpage;

public final class Log {

	private static String prefix;
	public static void setPrefix(String p) { prefix = p; }
	public static String getPrefix() { return prefix; }

	// Info log
	public static void info(String txt) {
		ManPage.get().getLogger().info(" [" + prefix + " // INFO] $  " + txt);
	}
	public static void warn(String txt) {
		ManPage.get().getLogger().warning(" [" + prefix + " // WARN] $  " + txt);
	}
	public static void error(String txt) {
		ManPage.get().getLogger().severe(" [" + prefix + " // ERROR] $  " + txt);
	}

}
