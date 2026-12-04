package nexus.libs.kyori.adventure.text;

import java.util.List;
import java.util.Objects;
import nexus.libs.kyori.adventure.translation.Translatable;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface TranslatableComponent$Builder extends ComponentBuilder<TranslatableComponent, TranslatableComponent$Builder> {
   @Contract(
      pure = true
   )
   @NotNull
   default TranslatableComponent$Builder key(@NotNull Translatable var1) {
      return this.key(Objects.requireNonNull(var1, "translatable").translationKey());
   }

   @Contract("_ -> this")
   @NotNull
   TranslatableComponent$Builder key(@NotNull String var1);

   @Deprecated
   @Contract("_ -> this")
   @NotNull
   default TranslatableComponent$Builder args(@NotNull ComponentBuilder<?, ?> var1) {
      return this.arguments(var1);
   }

   @Deprecated
   @Contract("_ -> this")
   @NotNull
   default TranslatableComponent$Builder args(@NotNull ComponentBuilder<?, ?>... var1) {
      return this.arguments(var1);
   }

   @Deprecated
   @Contract("_ -> this")
   @NotNull
   default TranslatableComponent$Builder args(@NotNull Component var1) {
      return this.arguments(var1);
   }

   @Deprecated
   @Contract("_ -> this")
   @NotNull
   default TranslatableComponent$Builder args(@NotNull ComponentLike... var1) {
      return this.arguments(var1);
   }

   @Deprecated
   @Contract("_ -> this")
   @NotNull
   default TranslatableComponent$Builder args(@NotNull List<? extends ComponentLike> var1) {
      return this.arguments(var1);
   }

   @Contract("_ -> this")
   @NotNull
   TranslatableComponent$Builder arguments(@NotNull ComponentLike... var1);

   @Contract("_ -> this")
   @NotNull
   TranslatableComponent$Builder arguments(@NotNull List<? extends ComponentLike> var1);

   @Contract("_ -> this")
   @NotNull
   TranslatableComponent$Builder fallback(@Nullable String var1);
}
