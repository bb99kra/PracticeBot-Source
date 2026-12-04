package nexus.libs.kyori.adventure.pointer;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class PointersSupplierImpl$BuilderImpl<T> implements PointersSupplier$Builder<T> {
   @Nullable
   private PointersSupplier<? super T> parent = null;
   private final Map<Pointer<?>, Function<T, ?>> resolvers = new HashMap<>();

   @NotNull
   @Override
   public PointersSupplier$Builder<T> parent(@Nullable PointersSupplier<? super T> var1) {
      this.parent = var1;
      return this;
   }

   @NotNull
   @Override
   public <P> PointersSupplier$Builder<T> resolving(@NotNull Pointer<P> var1, @NotNull Function<T, P> var2) {
      this.resolvers.put(var1, var2);
      return this;
   }

   @NotNull
   public PointersSupplier<T> build() {
      return new PointersSupplierImpl<>(this);
   }
}
