package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.event.HoverEvent;
import nexus.libs.kyori.adventure.text.event.HoverEvent$Action;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.StyleClaim;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.TokenEmitter;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class HoverTag {
   private static final String HOVER = "hover";
   static final TagResolver RESOLVER = SerializableResolver.claimingStyle(
      "hover", HoverTag::create, StyleClaim.claim("hover", Style::hoverEvent, HoverTag::emit)
   );

   private HoverTag() {
   }

   static Tag create(ArgumentQueue var0, Context var1) {
      String var2 = var0.popOr("Hover event requires an action as its first argument").value();
      HoverEvent$Action var3 = HoverEvent$Action.NAMES.value(var2);
      HoverTag$ActionHandler var4 = actionHandler(var3);
      if (var4 == null) {
         throw var1.newException("Don't know how to turn '" + var0 + "' into a hover event", var0);
      } else {
         return Tag.styling(HoverEvent.hoverEvent(var3, var4.parse(var0, var1)));
      }
   }

   static void emit(HoverEvent<?> var0, TokenEmitter var1) {
      HoverTag$ActionHandler var2 = actionHandler(var0.action());
      var1.tag("hover").argument(HoverEvent$Action.NAMES.key(var0.action()));
      var2.emit(var0.value(), var1);
   }

   @Nullable
   static <V> HoverTag$ActionHandler<V> actionHandler(HoverEvent$Action<V> var0) {
      Object var1 = null;
      if (var0 == HoverEvent$Action.SHOW_TEXT) {
         var1 = HoverTag$ShowText.access$000();
      } else if (var0 == HoverEvent$Action.SHOW_ITEM) {
         var1 = HoverTag$ShowItem.access$100();
      } else if (var0 == HoverEvent$Action.SHOW_ENTITY) {
         var1 = HoverTag$ShowEntity.INSTANCE;
      }

      return (HoverTag$ActionHandler<V>)var1;
   }

   @NotNull
   static String compactAsString(@NotNull Key var0) {
      return var0.namespace().equals("minecraft") ? var0.value() : var0.asString();
   }
}
