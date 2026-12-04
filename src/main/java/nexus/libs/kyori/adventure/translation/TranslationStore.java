package nexus.libs.kyori.adventure.translation;

import java.text.MessageFormat;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

public interface TranslationStore<T> extends Translator {
   @NotNull
   static TranslationStore<Component> component(@NotNull Key var0) {
      return new ComponentTranslationStore(Objects.requireNonNull(var0, "name"));
   }

   static TranslationStore$StringBased<MessageFormat> messageFormat(@NotNull Key var0) {
      return new MessageFormatTranslationStore(Objects.requireNonNull(var0, "name"));
   }

   boolean contains(@NotNull String var1);

   boolean contains(@NotNull String var1, @NotNull Locale var2);

   @Override
   default boolean canTranslate(@NotNull String var1, @NotNull Locale var2) {
      return Translator.super.canTranslate(var1, var2);
   }

   void defaultLocale(@NotNull Locale var1);

   void register(@NotNull String var1, @NotNull Locale var2, T var3);

   void registerAll(@NotNull Locale var1, @NotNull Map<String, T> var2);

   void registerAll(@NotNull Locale var1, @NotNull Set<String> var2, Function<String, T> var3);

   void unregister(@NotNull String var1);
}
