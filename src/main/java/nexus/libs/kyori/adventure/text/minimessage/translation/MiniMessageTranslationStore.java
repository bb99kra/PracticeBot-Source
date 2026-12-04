package nexus.libs.kyori.adventure.text.minimessage.translation;

import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.minimessage.MiniMessage;
import nexus.libs.kyori.adventure.translation.TranslationStore$StringBased;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface MiniMessageTranslationStore extends TranslationStore$StringBased<String> {
   @NotNull
   static MiniMessageTranslationStore create(@NotNull Key var0) {
      return create(var0, MiniMessage.miniMessage());
   }

   @NotNull
   static MiniMessageTranslationStore create(@NotNull Key var0, @NotNull MiniMessage var1) {
      return new MiniMessageTranslationStoreImpl(var0, var1);
   }
}
