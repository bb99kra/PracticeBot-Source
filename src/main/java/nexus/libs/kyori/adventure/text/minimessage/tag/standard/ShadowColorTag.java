package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import nexus.libs.kyori.adventure.text.format.NamedTextColor;
import nexus.libs.kyori.adventure.text.format.ShadowColor;
import nexus.libs.kyori.adventure.text.format.StyleGetter;
import nexus.libs.kyori.adventure.text.format.TextColor;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.StyleClaim;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.TokenEmitter;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.jetbrains.annotations.NotNull;

final class ShadowColorTag {
   private static final String SHADOW_COLOR = "shadow";
   private static final String SHADOW_NONE = "!shadow";
   private static final float DEFAULT_ALPHA = 0.25F;
   static final TagResolver RESOLVER = TagResolver.resolver(
      SerializableResolver.claimingStyle("shadow", ShadowColorTag::create, StyleClaim.claim("shadow", StyleGetter::shadowColor, ShadowColorTag::emit)),
      TagResolver.resolver("!shadow", Tag.styling(ShadowColor.none()))
   );

   static Tag create(@NotNull ArgumentQueue var0, @NotNull Context var1) {
      String var2 = var0.popOr("Expected to find a color parameter: #RRGGBBAA").lowerValue();
      ShadowColor var3;
      if (var2.startsWith("#") && var2.length() == 9) {
         var3 = ShadowColor.fromHexString(var2);
         if (var3 == null) {
            throw var1.newException(String.format("Unable to parse a shadow color from '%s'. Please use #RRGGBBAA formatting.", var2));
         }
      } else {
         TextColor var4 = ColorTagResolver.resolveColor(var2, var1);
         float var5 = var0.hasNext() ? (float)var0.pop().asDouble().orElseThrow(() -> var1.newException("Number was expected to be a double")) : 0.25F;
         var3 = ShadowColor.shadowColor(var4, (int)(var5 * 255.0F));
      }

      return Tag.styling(var3);
   }

   static void emit(@NotNull ShadowColor var0, @NotNull TokenEmitter var1) {
      if (ShadowColor.none().equals(var0)) {
         var1.tag("!shadow");
      } else {
         var1.tag("shadow");
         NamedTextColor var2 = NamedTextColor.namedColor(TextColor.color(var0).value());
         if (var2 != null) {
            var1.argument(NamedTextColor.NAMES.key(var2)).argument(Float.toString(var0.alpha() / 255.0F));
         } else {
            var1.argument(var0.asHexString());
         }
      }
   }

   private ShadowColorTag() {
   }
}
