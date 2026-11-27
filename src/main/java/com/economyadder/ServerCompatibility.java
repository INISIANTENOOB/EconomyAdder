package com.economyadder;

import org.bukkit.Bukkit;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Compilada para Java 8 (ver build.gradle): só use classes do Java e do Bukkit que existem desde a 1.8.
 *
 * @author INISIANTENOOB
 */
public final class ServerCompatibility {

    public static final String SUPPORTED_RANGE = "1.21.x até 26.x (Java 21 ou mais novo)";

    private static final Pattern LEADING_VERSION = Pattern.compile("^(\\d+)\\.(\\d+)");
    private static final Pattern MC_VERSION = Pattern.compile("MC: (\\d+)\\.(\\d+)");

    private ServerCompatibility() {}

    public static String serverVersion() {
        try {
            return Bukkit.getBukkitVersion().split("-")[0];
        } catch (Throwable ignored) {
            return "desconhecida";
        }
    }

    public static String javaVersion() {
        return System.getProperty("java.specification.version", "desconhecida");
    }

    public static boolean isSupported() {
        String bukkitVersion;
        String fullVersion;
        try {
            bukkitVersion = Bukkit.getBukkitVersion();
            fullVersion = Bukkit.getVersion();
        } catch (Throwable ignored) {
            return false;
        }

        return isSupported(bukkitVersion, fullVersion, javaVersion());
    }

    static boolean isSupported(String bukkitVersion, String fullVersion, String javaVersion) {
        if (parseJava(javaVersion) < 21) return false;

        int[] version = parse(LEADING_VERSION, bukkitVersion);
        if (version == null) version = parse(MC_VERSION, fullVersion);
        if (version == null) return false;

        int major = version[0];
        int minor = version[1];

        if (major == 1) return minor == 21;
        return major == 26;
    }

    private static int[] parse(Pattern pattern, String text) {
        if (text == null) return null;

        Matcher matcher = pattern.matcher(text.trim());
        if (!matcher.find()) return null;

        try {
            return new int[]{Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2))};
        } catch (NumberFormatException ignored) {
            return null;
        }
    }

    private static int parseJava(String javaVersion) {
        if (javaVersion == null) return -1;

        String version = javaVersion.startsWith("1.") ? javaVersion.substring(2) : javaVersion;
        int end = 0;
        while (end < version.length() && Character.isDigit(version.charAt(end))) end++;

        try {
            return Integer.parseInt(version.substring(0, end));
        } catch (NumberFormatException ignored) {
            return -1;
        }
    }

}
