package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.SelectorComponent;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.Emitable;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.jetbrains.annotations.Nullable;

final class SelectorTag {
   private static final String SEL = "sel";
   private static final String SELECTOR = "selector";
   static final TagResolver RESOLVER = SerializableResolver.claimingComponent(StandardTags.names("sel", "selector"), SelectorTag::create, SelectorTag::claim);

   private SelectorTag() {
   }

   static Tag create(ArgumentQueue var0, Context var1) {
      String var2 = var0.popOr("A selection key is required").value();
      Component var3 = null;
      if (var0.hasNext()) {
         var3 = var1.deserialize(var0.pop().value());
      }

      return Tag.inserting((Component)Component.selector(var2, var3));
   }

   @Nullable
   static Emitable claim(Component var0) {
      if (!(var0 instanceof SelectorComponent)) {
         return null;
      } else {
         SelectorComponent var1 = (SelectorComponent)var0;
         return var1x -> {
            var1x.tag("sel");
            var1x.argument(var1.pattern());
            if (var1.separator() != null) {
               var1x.argument(var1.separator());
            }
         };
      }
   }
}
