package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import nexus.libs.kyori.adventure.key.InvalidKeyException;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.StyleClaim;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.TokenEmitter;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;

final class FontTag {
   static final String FONT = "font";
   static final TagResolver RESOLVER = SerializableResolver.claimingStyle("font", FontTag::create, StyleClaim.claim("font", Style::font, FontTag::emit));

   private FontTag() {
   }

   static Tag create(ArgumentQueue var0, Context var1) {
      String var3 = var0.popOr("A font tag must have either arguments of either <value> or <namespace:value>").value();

      Key var2;
      try {
         if (!var0.hasNext()) {
            var2 = Key.key(var3);
         } else {
            String var4 = var0.pop().value();
            var2 = Key.key(var3, var4);
         }
      } catch (InvalidKeyException var5) {
         throw var1.newException(var5.getMessage(), var0);
      }

      return Tag.styling(var1x -> var1x.font(var2));
   }

   static void emit(Key var0, TokenEmitter var1) {
      var1.tag("font");
      if (var0.namespace().equals("minecraft")) {
         var1.argument(var0.value());
      } else {
         var1.arguments(var0.namespace(), var0.value());
      }
   }
}
