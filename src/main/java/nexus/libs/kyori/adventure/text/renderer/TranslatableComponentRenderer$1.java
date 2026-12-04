package nexus.libs.kyori.adventure.text.renderer;

import java.text.MessageFormat;
import java.util.Locale;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.TranslatableComponent;
import nexus.libs.kyori.adventure.translation.Translator;
import nexus.libs.kyori.adventure.util.TriState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class TranslatableComponentRenderer$1 extends TranslatableComponentRenderer<Locale> {
   TranslatableComponentRenderer$1(Translator var1) {
      this.val$source = var1;
   }

   @Nullable
   protected MessageFormat translate(@NotNull String var1, @NotNull Locale var2) {
      return this.val$source.translate(var1, var2);
   }

   @NotNull
   protected Component renderTranslatableInner(@NotNull TranslatableComponent var1, @NotNull Locale var2) {
      TriState var3 = this.val$source.hasAnyTranslations();
      if (var3 == TriState.FALSE) {
         return var1;
      } else {
         Component var4;
         if (this.val$source.canTranslate(var1.key(), var2)) {
            var4 = this.val$source.translate(var1, var2);
         } else {
            var4 = null;
         }

         return var4 != null ? this.render(var4, var2) : super.renderTranslatableInner(var1, var2);
      }
   }
}
