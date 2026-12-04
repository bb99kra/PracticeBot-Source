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

final class TranslatableFallbackTag {
   private static final String TR_OR = "tr_or";
   private static final String TRANSLATE_OR = "translate_or";
   private static final String LANG_OR = "lang_or";
   static final TagResolver RESOLVER = SerializableResolver.claimingComponent(
      StandardTags.names("lang_or", "translate_or", "tr_or"), TranslatableFallbackTag::create, TranslatableFallbackTag::claim
   );

   private TranslatableFallbackTag() {
   }

   static Tag create(ArgumentQueue var0, Context var1) {
      String var2 = var0.popOr("A translation key is required").value();
      String var3 = var0.popOr("A fallback messages is required").value();
      Object var4;
      if (var0.hasNext()) {
         var4 = new ArrayList();

         while (var0.hasNext()) {
            var4.add(var1.deserialize(var0.pop().value()));
         }
      } else {
         var4 = Collections.emptyList();
      }

      return Tag.inserting((Component)Component.translatable(var2, var3, (List<? extends ComponentLike>)var4));
   }

   @Nullable
   static Emitable claim(Component var0) {
      if (var0 instanceof TranslatableComponent && ((TranslatableComponent)var0).fallback() != null) {
         TranslatableComponent var1 = (TranslatableComponent)var0;
         return var1x -> {
            var1x.tag("lang_or");
            var1x.argument(var1.key());
            var1x.argument(var1.fallback());

            for (TranslationArgument var3 : var1.arguments()) {
               var1x.argument(var3.asComponent());
            }
         };
      } else {
         return null;
      }
   }
}
