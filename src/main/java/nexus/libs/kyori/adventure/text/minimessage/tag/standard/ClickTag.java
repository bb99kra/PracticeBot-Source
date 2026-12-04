package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import nexus.libs.kyori.adventure.text.event.ClickEvent;
import nexus.libs.kyori.adventure.text.event.ClickEvent$Action;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.QuotingOverride;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.StyleClaim;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;

final class ClickTag {
   private static final String CLICK = "click";
   static final TagResolver RESOLVER = SerializableResolver.claimingStyle(
      "click",
      ClickTag::create,
      StyleClaim.claim(
         "click",
         Style::clickEvent,
         (var0, var1) -> var1.tag("click").argument(ClickEvent$Action.NAMES.key(var0.action())).argument(var0.value(), QuotingOverride.QUOTED)
      )
   );

   private ClickTag() {
   }

   static Tag create(ArgumentQueue var0, Context var1) {
      String var2 = var0.popOr(() -> "A click tag requires an action of one of " + ClickEvent$Action.NAMES.keys()).lowerValue();
      ClickEvent$Action var3 = ClickEvent$Action.NAMES.value(var2);
      if (var3 == null) {
         throw var1.newException("Unknown click event action '" + var2 + "'", var0);
      } else {
         String var4 = var0.popOr("Click event actions require a value").value();
         return Tag.styling(ClickEvent.clickEvent(var3, var4));
      }
   }
}
