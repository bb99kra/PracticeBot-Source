/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChatColor
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.commons;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.format.NamedTextColor;
import nexus.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import nexus.libs.kyori.adventure.text.serializer.legacy.LegacyFormat;
import nexus.libs.kyori.adventure.translation.GlobalTranslator;
import org.bukkit.ChatColor;
import org.jetbrains.annotations.Nullable;

public final class LegacyFormatUtil {
    private static final Map<NamedTextColor, ChatColor> chatColorMap;

    private LegacyFormatUtil() {
    }

    public static String limitLegacyText(String string, int n2) {
        if (string.length() <= n2) {
            return string;
        }
        int n3 = n2 - 1;
        while (string.charAt(n3) == '\u00a7') {
            --n3;
        }
        return string.substring(0, n3 + 1);
    }

    public static String serialize(@Nullable Component component, @Nullable Locale locale) {
        if (component == null || component == Component.empty()) {
            return "";
        }
        Component component2 = locale != null ? GlobalTranslator.render(component, locale) : component;
        return LegacyComponentSerializer.legacySection().serialize(component2);
    }

    public static char getChar(@Nullable NamedTextColor namedTextColor) {
        if (namedTextColor == null) {
            return 'r';
        }
        ChatColor chatColor = chatColorMap.getOrDefault(namedTextColor, ChatColor.WHITE);
        return chatColor.getChar();
    }

    public static int getIndex(@Nullable NamedTextColor namedTextColor) {
        ChatColor chatColor = chatColorMap.getOrDefault(namedTextColor == null ? NamedTextColor.WHITE : namedTextColor, ChatColor.WHITE);
        return chatColor.ordinal();
    }

    static {
        ChatColor[] chatColorArray = ChatColor.values();
        chatColorMap = new HashMap<NamedTextColor, ChatColor>(chatColorArray.length);
        for (ChatColor chatColor : chatColorArray) {
            if (!chatColor.isColor()) continue;
            LegacyFormat legacyFormat = Objects.requireNonNull(LegacyComponentSerializer.parseChar(chatColor.getChar()));
            chatColorMap.put((NamedTextColor)legacyFormat.color(), chatColor);
        }
    }
}

