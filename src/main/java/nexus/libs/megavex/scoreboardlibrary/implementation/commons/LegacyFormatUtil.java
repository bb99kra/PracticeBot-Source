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

   public static String limitLegacyText(String var0, int var1) {
      if (var0.length() <= var1) {
         return var0;
      } else {
         int var2 = var1 - 1;

         while (var0.charAt(var2) == 167) {
            var2--;
         }

         return var0.substring(0, var2 + 1);
      }
   }

   public static String serialize(@Nullable Component var0, @Nullable Locale var1) {
      if (var0 != null && var0 != Component.empty()) {
         Component var2;
         if (var1 != null) {
            var2 = GlobalTranslator.render(var0, var1);
         } else {
            var2 = var0;
         }

         return LegacyComponentSerializer.legacySection().serialize(var2);
      } else {
         return "";
      }
   }

   public static char getChar(@Nullable NamedTextColor var0) {
      if (var0 == null) {
         return 'r';
      } else {
         ChatColor var1 = chatColorMap.getOrDefault(var0, ChatColor.WHITE);
         return var1.getChar();
      }
   }

   public static int getIndex(@Nullable NamedTextColor var0) {
      ChatColor var1 = chatColorMap.getOrDefault(var0 == null ? NamedTextColor.WHITE : var0, ChatColor.WHITE);
      return var1.ordinal();
   }

   static {
      ChatColor[] var0 = ChatColor.values();
      chatColorMap = new HashMap<>(var0.length);

      for (ChatColor var4 : var0) {
         if (var4.isColor()) {
            LegacyFormat var5 = Objects.requireNonNull(LegacyComponentSerializer.parseChar(var4.getChar()));
            chatColorMap.put((NamedTextColor)var5.color(), var4);
         }
      }
   }
}
