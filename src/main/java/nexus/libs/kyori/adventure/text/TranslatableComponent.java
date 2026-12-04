package nexus.libs.kyori.adventure.text;

import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.translation.Translatable;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface TranslatableComponent extends BuildableComponent<TranslatableComponent, TranslatableComponent$Builder>, ScopedComponent<TranslatableComponent> {
   @NotNull
   String key();

   @Contract(
      pure = true
   )
   @NotNull
   default TranslatableComponent key(@NotNull Translatable var1) {
      return this.key(Objects.requireNonNull(var1, "translatable").translationKey());
   }

   @Contract(
      pure = true
   )
   @NotNull
   TranslatableComponent key(@NotNull String var1);

   @Deprecated
   @NotNull
   List<Component> args();

   @Deprecated
   @Contract(
      pure = true
   )
   @NotNull
   default TranslatableComponent args(@NotNull ComponentLike... var1) {
      return this.arguments(var1);
   }

   @Deprecated
   @Contract(
      pure = true
   )
   @NotNull
   default TranslatableComponent args(@NotNull List<? extends ComponentLike> var1) {
      return this.arguments(var1);
   }

   @NotNull
   List<TranslationArgument> arguments();

   @Contract(
      pure = true
   )
   @NotNull
   TranslatableComponent arguments(@NotNull ComponentLike... var1);

   @Contract(
      pure = true
   )
   @NotNull
   TranslatableComponent arguments(@NotNull List<? extends ComponentLike> var1);

   @Nullable
   String fallback();

   @Contract(
      pure = true
   )
   @NotNull
   TranslatableComponent fallback(@Nullable String var1);

   @NotNull
   @Override
   default Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.concat(
         Stream.of(
            ExaminableProperty.of("key", this.key()), ExaminableProperty.of("arguments", this.arguments()), ExaminableProperty.of("fallback", this.fallback())
         ),
         BuildableComponent.super.examinableProperties()
      );
   }
}
