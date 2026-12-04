package nexus.libs.kyori.adventure.translation;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.PropertyResourceBundle;
import java.util.ResourceBundle;
import java.util.regex.Pattern;
import nexus.libs.kyori.adventure.key.Key;
import org.jetbrains.annotations.NotNull;

public abstract class AbstractTranslationStore$StringBased<T> extends AbstractTranslationStore<T> implements TranslationStore$StringBased<T> {
   private static final Pattern SINGLE_QUOTE_PATTERN = Pattern.compile("'");

   public AbstractTranslationStore$StringBased(@NotNull Key var1) {
      super(var1);
   }

   @NotNull
   protected abstract T parse(@NotNull String var1, @NotNull Locale var2);

   @Override
   public final void registerAll(@NotNull Locale var1, @NotNull Path var2, boolean var3) {
      try {
         BufferedReader var4 = Files.newBufferedReader(var2, StandardCharsets.UTF_8);

         try {
            this.registerAll(var1, new PropertyResourceBundle(var4), var3);
         } catch (Throwable var8) {
            if (var4 != null) {
               try {
                  var4.close();
               } catch (Throwable var7) {
                  var8.addSuppressed(var7);
               }
            }

            throw var8;
         }

         if (var4 != null) {
            var4.close();
         }
      } catch (IOException var9) {
      }
   }

   @Override
   public final void registerAll(@NotNull Locale var1, @NotNull ResourceBundle var2, boolean var3) {
      this.registerAll(var1, var2.keySet(), var4 -> {
         String var5 = var2.getString(var4);
         return this.parse(var3 ? SINGLE_QUOTE_PATTERN.matcher(var5).replaceAll("''") : var5, var1);
      });
   }
}
