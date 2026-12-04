package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import java.util.HashMap;
import java.util.Map;
import nexus.libs.kyori.adventure.text.format.NamedTextColor;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.text.format.TextColor;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver$Single;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.StyleClaim;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class ColorTagResolver implements SerializableResolver$Single, TagResolver {
   private static final String COLOR_3 = "c";
   private static final String COLOR_2 = "colour";
   private static final String COLOR = "color";
   static final TagResolver INSTANCE = new ColorTagResolver();
   private static final StyleClaim<TextColor> STYLE = StyleClaim.claim("color", Style::color, (var0, var1) -> {
      if (var0 instanceof NamedTextColor) {
         var1.tag(NamedTextColor.NAMES.key((NamedTextColor)var0));
      } else {
         var1.tag(var0.asHexString());
      }
   });
   private static final Map<String, TextColor> COLOR_ALIASES = new HashMap<>();

   private static boolean isColorOrAbbreviation(String var0) {
      return var0.equals("color") || var0.equals("colour") || var0.equals("c");
   }

   @Nullable
   @Override
   public Tag resolve(@NotNull String var1, @NotNull ArgumentQueue var2, @NotNull Context var3) {
      if (!this.has(var1)) {
         return null;
      } else {
         String var4;
         if (isColorOrAbbreviation(var1)) {
            var4 = var2.popOr("Expected to find a color parameter: <name>|#RRGGBB").lowerValue();
         } else {
            var4 = var1;
         }

         TextColor var5 = resolveColor(var4, var3);
         return Tag.styling(var5);
      }
   }

   @Nullable
   static TextColor resolveColorOrNull(String var0) {
      TextColor var1;
      if (COLOR_ALIASES.containsKey(var0)) {
         var1 = COLOR_ALIASES.get(var0);
      } else if (var0.charAt(0) == '#') {
         var1 = TextColor.fromHexString(var0);
      } else {
         var1 = NamedTextColor.NAMES.value(var0);
      }

      return var1;
   }

   @NotNull
   static TextColor resolveColor(@NotNull String var0, @NotNull Context var1) {
      return resolveColorOrNull(var0);
   }

   @Override
   public boolean has(@NotNull String var1) {
      return isColorOrAbbreviation(var1)
         || NamedTextColor.NAMES.value(var1) != null
         || COLOR_ALIASES.containsKey(var1)
         || TextColor.fromHexString(var1) != null;
   }

   @Nullable
   @Override
   public StyleClaim<?> claimStyle() {
      return STYLE;
   }

   static {
      COLOR_ALIASES.put("dark_grey", NamedTextColor.DARK_GRAY);
      COLOR_ALIASES.put("grey", NamedTextColor.GRAY);
   }
}
