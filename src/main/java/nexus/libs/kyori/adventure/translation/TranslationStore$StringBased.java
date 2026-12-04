package nexus.libs.kyori.adventure.translation;

import java.nio.file.Path;
import java.util.Locale;
import java.util.ResourceBundle;
import org.jetbrains.annotations.NotNull;

public interface TranslationStore$StringBased<T> extends TranslationStore<T> {
   void registerAll(@NotNull Locale var1, @NotNull Path var2, boolean var3);

   void registerAll(@NotNull Locale var1, @NotNull ResourceBundle var2, boolean var3);
}
