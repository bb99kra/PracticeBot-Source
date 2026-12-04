package nexus.libs.kyori.adventure.pointer;

import java.util.Optional;
import java.util.function.Supplier;
import nexus.libs.kyori.adventure.util.Buildable;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface Pointers extends Buildable<Pointers, Pointers$Builder> {
   @Contract(
      pure = true
   )
   @NotNull
   static Pointers empty() {
      return PointersImpl.EMPTY;
   }

   @Contract(
      pure = true
   )
   @NotNull
   static Pointers$Builder builder() {
      return new PointersImpl$BuilderImpl();
   }

   @NotNull
   <T> Optional<T> get(@NotNull Pointer<T> var1);

   @Contract("_, null -> _; _, !null -> !null")
   @Nullable
   default <T> T getOrDefault(@NotNull Pointer<T> var1, @Nullable T var2) {
      return this.<T>get(var1).orElse((T)var2);
   }

   default <T> T getOrDefaultFrom(@NotNull Pointer<T> var1, @NotNull Supplier<? extends T> var2) {
      return this.<T>get(var1).orElseGet(var2);
   }

   <T> boolean supports(@NotNull Pointer<T> var1);
}
