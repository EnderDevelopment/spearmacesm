package com.enderdevelopment.plugin;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;

/**
 * Formats config messages. Supports hex colours like "&#FF5555" and
 * simple colour codes like "&a" via MiniMessage conversion, plus the
 * {player} placeholder.
 */
public final class Messages {

    private Messages() {
    }

    /** Converts legacy/hex codes to MiniMessage tags. */
    private static String convert(String raw) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < raw.length(); i++) {
            char c = raw.charAt(i);
            if ((c == '&' || c == '\u00A7') && i + 1 < raw.length()) {
                char next = Character.toLowerCase(raw.charAt(i + 1));
                String hex = null;
                if (next == '#') {
                    int end = i + 8;
                    if (end <= raw.length() && raw.charAt(i + 2) == '#') {
                        // Pattern: &#RRGGBB
                        hex = raw.substring(i + 2, end);
                        i = end - 1;
                    }
                } else {
                    hex = namedToTag(next);
                    i++;
                }
                if (hex != null) {
                    sb.append('<').append(hex).append('>');
                    continue;
                }
            }
            sb.append(c);
        }
        return sb.toString();
    }

    private static String namedToTag(char code) {
        return switch (code) {
            case '0' -> "black";
            case '1' -> "dark_blue";
            case '2' -> "dark_green";
            case '3' -> "dark_aqua";
            case '4' -> "dark_red";
            case '5' -> "dark_purple";
            case '6' -> "gold";
            case '7' -> "gray";
            case '8' -> "dark_gray";
            case '9' -> "blue";
            case 'a' -> "green";
            case 'b' -> "aqua";
            case 'c' -> "red";
            case 'd' -> "light_purple";
            case 'e' -> "yellow";
            case 'f' -> "white";
            case 'l' -> "bold";
            case 'o' -> "italic";
            case 'n' -> "underlined";
            case 'm' -> "strikethrough";
            case 'k' -> "obfuscated";
            case 'r' -> "reset";
            default -> null;
        };
    }

    /** Builds a coloured component from a config string, replacing {player}. */
    public static Component format(String raw, String playerName) {
        String text = raw.replace("{player}", playerName == null ? "" : playerName);
        return MiniMessage.miniMessage().deserialize(convert(text));
    }
}
