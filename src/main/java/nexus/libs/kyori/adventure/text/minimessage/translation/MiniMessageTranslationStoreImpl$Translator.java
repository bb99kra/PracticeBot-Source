package nexus.libs.kyori.adventure.text.minimessage.translation;

import java.util.Locale;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.minimessage.MiniMessage;
import nexus.libs.kyori.adventure.util.TriState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class MiniMessageTranslationStoreImpl$Translator extends MiniMessageTranslator {
   private MiniMessageTranslationStoreImpl$Translator(@NotNull MiniMessageTranslationStoreImpl var1, MiniMessage var2) {
      super(var2);
      this.this$0 = var1;
   }

   @Nullable
   @Override
   protected String getMiniMessageString(@NotNull String var1, @NotNull Locale var2) {
      return (String)MiniMessageTranslationStoreImpl.access$100(this.this$0, var1, var2);
   }

   @NotNull
   @Override
   public Key name() {
      return this.this$0.name();
   }

   @NotNull
   @Override
   public TriState hasAnyTranslations() {
      return this.this$0.hasAnyTranslations();
   }
}
