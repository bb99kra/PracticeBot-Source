package nexus.libs.kyori.adventure.platform.facet;

import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.TranslatableComponent;
import nexus.libs.kyori.adventure.text.flattener.ComponentFlattener;
import nexus.libs.kyori.adventure.text.flattener.ComponentFlattener$Builder;
import nexus.libs.kyori.adventure.translation.GlobalTranslator;
import nexus.libs.kyori.adventure.translation.TranslationRegistry;
import nexus.libs.kyori.adventure.translation.Translator;
import org.jetbrains.annotations.ApiStatus.Internal;

@Internal
public final class FacetComponentFlattener {
   private static final Pattern LOCALIZATION_PATTERN = Pattern.compile("%(?:(\\d+)\\$)?s");

   private FacetComponentFlattener() {
   }

   public static <V> ComponentFlattener get(V var0, Collection<? extends FacetComponentFlattener$Translator<V>> var1) {
      FacetComponentFlattener$Translator var2 = Facet.of(var1, var0);
      ComponentFlattener$Builder var3 = ComponentFlattener.basic().toBuilder();
      var3.complexMapper(TranslatableComponent.class, (var2x, var3x) -> {
         String var4 = var2x.key();

         for (Translator var6 : GlobalTranslator.translator().sources()) {
            if (var6 instanceof TranslationRegistry && ((TranslationRegistry)var6).contains(var4)) {
               var3x.accept(GlobalTranslator.render(var2x, Locale.getDefault()));
               return;
            }
         }

         String var13 = var2 == null ? var4 : var2.valueOrDefault(var0, var4);
         Matcher var14 = LOCALIZATION_PATTERN.matcher(var13);
         List var7 = var2x.args();
         int var8 = 0;
         int var9 = 0;

         while (var14.find()) {
            if (var9 < var14.start()) {
               var3x.accept(Component.text(var13.substring(var9, var14.start())));
            }

            var9 = var14.end();
            String var10 = var14.group(1);
            if (var10 != null) {
               try {
                  int var11 = Integer.parseInt(var10) - 1;
                  if (var11 < var7.size()) {
                     var3x.accept((Component)var7.get(var11));
                  }
               } catch (NumberFormatException var12) {
               }
            } else {
               int var15 = var8++;
               if (var15 < var7.size()) {
                  var3x.accept((Component)var7.get(var15));
               }
            }
         }

         if (var9 < var13.length()) {
            var3x.accept(Component.text(var13.substring(var9)));
         }
      });
      return var3.build();
   }
}
