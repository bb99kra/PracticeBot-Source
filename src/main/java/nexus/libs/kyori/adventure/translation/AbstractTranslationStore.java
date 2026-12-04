package nexus.libs.kyori.adventure.translation;

import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.util.TriState;
import nexus.libs.kyori.examination.Examinable;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class AbstractTranslationStore<T> implements TranslationStore<T>, Examinable {
   @NotNull
   private final Key name;
   private final Map<String, AbstractTranslationStore<T>.Translation> translations = new ConcurrentHashMap<>();
   @NotNull
   private volatile Locale defaultLocale = Locale.US;

   protected AbstractTranslationStore(@NotNull Key var1) {
      this.name = Objects.requireNonNull(var1, "name");
   }

   @Nullable
   public T translationValue(@NotNull String var1, @NotNull Locale var2) {
      AbstractTranslationStore$Translation var3 = this.translations.get(Objects.requireNonNull(var1, "key"));
      return (T)(var3 == null ? null : AbstractTranslationStore$Translation.access$000(var3, Objects.requireNonNull(var2, "locale")));
   }

   @Override
   public final boolean contains(@NotNull String var1) {
      return this.translations.containsKey(var1);
   }

   @Override
   public final boolean contains(@NotNull String var1, @NotNull Locale var2) {
      AbstractTranslationStore$Translation var3 = this.translations.get(Objects.requireNonNull(var1, "key"));
      return var3 == null ? false : AbstractTranslationStore$Translation.access$100(var3).get(Objects.requireNonNull(var2, "locale")) != null;
   }

   @Override
   public final boolean canTranslate(@NotNull String var1, @NotNull Locale var2) {
      AbstractTranslationStore$Translation var3 = this.translations.get(Objects.requireNonNull(var1, "key"));
      return var3 == null ? false : AbstractTranslationStore$Translation.access$000(var3, Objects.requireNonNull(var2, "locale")) != null;
   }

   @Override
   public final void defaultLocale(@NotNull Locale var1) {
      this.defaultLocale = Objects.requireNonNull(var1, "locale");
   }

   @Override
   public final void register(@NotNull String var1, @NotNull Locale var2, @NotNull T var3) {
      AbstractTranslationStore$Translation.access$200(
         this.translations.computeIfAbsent(var1, var1x -> new AbstractTranslationStore$Translation(this, var1x, null)), var2, var3
      );
   }

   @Override
   public final void registerAll(@NotNull Locale var1, @NotNull Map<String, T> var2) {
      this.registerAll(var1, var2.keySet(), var2::get);
   }

   @Override
   public final void registerAll(@NotNull Locale var1, @NotNull Set<String> var2, Function<String, T> var3) {
      IllegalArgumentException var4 = null;
      int var5 = 0;

      for (String var7 : var2) {
         try {
            this.register(var7, var1, (T)var3.apply(var7));
         } catch (IllegalArgumentException var9) {
            if (var4 == null) {
               var4 = var9;
            }

            var5++;
         }
      }

      if (var4 != null) {
         if (var5 == 1) {
            throw var4;
         }

         if (var5 > 1) {
            throw new IllegalArgumentException(String.format("Invalid key (and %d more)", var5 - 1), var4);
         }
      }
   }

   @Override
   public final void unregister(@NotNull String var1) {
      this.translations.remove(var1);
   }

   @NotNull
   @Override
   public final Key name() {
      return this.name;
   }

   @NotNull
   @Override
   public final TriState hasAnyTranslations() {
      return TriState.byBoolean(!this.translations.isEmpty());
   }

   @NotNull
   @Override
   public final Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("translations", this.translations));
   }

   @Override
   public final boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof AbstractTranslationStore)) {
         return false;
      } else {
         AbstractTranslationStore var2 = (AbstractTranslationStore)var1;
         return this.name.equals(var2.name);
      }
   }

   @Override
   public final int hashCode() {
      return this.name.hashCode();
   }

   @NotNull
   @Override
   public final String toString() {
      return Internals.toString(this);
   }
}
