package nexus.libs.kyori.adventure.text.minimessage.translation;

import java.text.MessageFormat;
import java.util.Locale;
import java.util.Objects;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.TranslatableComponent;
import nexus.libs.kyori.adventure.text.minimessage.MiniMessage;
import nexus.libs.kyori.adventure.translation.AbstractTranslationStore$StringBased;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class MiniMessageTranslationStoreImpl extends AbstractTranslationStore$StringBased<String> implements MiniMessageTranslationStore {
   private final MiniMessageTranslationStoreImpl$Translator translator;

   MiniMessageTranslationStoreImpl(@NotNull Key var1, @NotNull MiniMessage var2) {
      super(var1);
      this.translator = new MiniMessageTranslationStoreImpl$Translator(this, Objects.requireNonNull(var2, "miniMessage"), null);
   }

   @NotNull
   protected String parse(@NotNull String var1, @NotNull Locale var2) {
      return var1;
   }

   @Nullable
   @Override
   public MessageFormat translate(@NotNull String var1, @NotNull Locale var2) {
      return null;
   }

   @Nullable
   @Override
   public Component translate(@NotNull TranslatableComponent var1, @NotNull Locale var2) {
      return this.translator.translate(var1, var2);
   }
}
