package nexus.libs.kyori.adventure.pointer;

import java.util.function.Supplier;
import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import nexus.libs.kyori.adventure.util.Buildable$Builder;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface Pointers$Builder extends AbstractBuilder<Pointers>, Buildable$Builder<Pointers> {
   @Contract("_, _ -> this")
   @NotNull
   default <T> Pointers$Builder withStatic(@NotNull Pointer<T> var1, @Nullable T var2) {
      return this.withDynamic(var1, () -> (T)var2);
   }

   @Contract("_, _ -> this")
   @NotNull
   <T> Pointers$Builder withDynamic(@NotNull Pointer<T> var1, @NotNull Supplier<T> var2);
}
