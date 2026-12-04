package nexus.libs.kyori.adventure.pointer;

import java.util.function.Function;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface PointersSupplier<T> {
   @NotNull
   static <T> PointersSupplier$Builder<T> builder() {
      return new PointersSupplierImpl$BuilderImpl<>();
   }

   @NotNull
   Pointers view(@NotNull T var1);

   <P> boolean supports(@NotNull Pointer<P> var1);

   @Nullable
   <P> Function<? super T, P> resolver(@NotNull Pointer<P> var1);
}
