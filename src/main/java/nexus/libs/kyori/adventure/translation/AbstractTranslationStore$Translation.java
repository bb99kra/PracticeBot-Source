package nexus.libs.kyori.adventure.translation;

import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.examination.Examinable;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class AbstractTranslationStore$Translation implements Examinable {
   private final String key;
   private final Map<Locale, T> translations;

   private AbstractTranslationStore$Translation(@NotNull AbstractTranslationStore var1, String var2) {
      this.this$0 = var1;
      this.key = Objects.requireNonNull(var2, "key");
      this.translations = new ConcurrentHashMap<>();
   }

   @Nullable
   private T translate(@NotNull Locale var1) {
      Object var2 = this.translations.get(Objects.requireNonNull(var1, "locale"));
      if (var2 == null) {
         var2 = this.translations.get(new Locale(var1.getLanguage()));
         if (var2 == null) {
            var2 = this.translations.get(AbstractTranslationStore.access$300(this.this$0));
            if (var2 == null) {
               var2 = this.translations.get(TranslationLocales.global());
            }
         }
      }

      return (T)var2;
   }

   private void register(@NotNull Locale var1, @NotNull T var2) {
      if (this.translations.putIfAbsent(Objects.requireNonNull(var1, "locale"), Objects.requireNonNull(var2, "translation")) != null) {
         throw new IllegalArgumentException(String.format("Translation already exists: %s for %s", this.key, var1));
      }
   }

   @NotNull
   @Override
   public Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("key", this.key), ExaminableProperty.of("translations", this.translations));
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof AbstractTranslationStore$Translation)) {
         return false;
      } else {
         AbstractTranslationStore$Translation var2 = (AbstractTranslationStore$Translation)var1;
         return this.key.equals(var2.key) && this.translations.equals(var2.translations);
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.key, this.translations);
   }

   @Override
   public String toString() {
      return Internals.toString(this);
   }
}
