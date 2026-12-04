package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.TranslatableComponent;
import nexus.libs.kyori.adventure.text.TranslationArgument;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.Emitable;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.jetbrains.annotations.Nullable;

final class TranslatableTag {
   private static final String TR = "tr";
   private static final String TRANSLATE = "translate";
   private static final String LANG = "lang";
   static final TagResolver RESOLVER = SerializableResolver.claimingComponent(
      StandardTags.names("lang", "translate", "tr"), TranslatableTag::create, TranslatableTag::claim
   );

   private TranslatableTag() {
   }

   static Tag create(ArgumentQueue var0, Context var1) {
      String var2 = var0.popOr("A translation key is required").value();
      Object var3;
      if (var0.hasNext()) {
         var3 = new ArrayList();

         while (var0.hasNext()) {
            var3.add(var1.deserialize(var0.pop().value()));
         }
      } else {
         var3 = Collections.emptyList();
      }

      return Tag.inserting((Component)Component.translatable(var2, (List<? extends ComponentLike>)var3));
   }

   @Nullable
   static Emitable claim(Component var0) {
      if (var0 instanceof TranslatableComponent && ((TranslatableComponent)var0).fallback() == null) {
         TranslatableComponent var1 = (TranslatableComponent)var0;
         return var1x -> {
            var1x.tag("lang");
            var1x.argument(var1.key());

            for (TranslationArgument var3 : var1.arguments()) {
               var1x.argument(var3.asComponent());
            }
         };
      } else {
         return null;
      }
   }
}
