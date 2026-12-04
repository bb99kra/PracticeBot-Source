package nexus.libs.kyori.adventure.pointer;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class PointersSupplierImpl<T> implements PointersSupplier<T> {
   @Nullable
   private final PointersSupplier<? super T> parent;
   private final Map<Pointer<?>, Function<T, ?>> resolvers;

   PointersSupplierImpl(@NotNull PointersSupplierImpl$BuilderImpl<T> var1) {
      this.parent = PointersSupplierImpl$BuilderImpl.access$000(var1);
      this.resolvers = new HashMap<>(PointersSupplierImpl$BuilderImpl.access$100(var1));
   }

   @NotNull
   @Override
   public Pointers view(@NotNull T var1) {
      return new PointersSupplierImpl$ForwardingPointers<>(var1, this);
   }

   @Override
   public <P> boolean supports(@NotNull Pointer<P> var1) {
      if (this.resolvers.containsKey(Objects.requireNonNull(var1, "pointer"))) {
         return true;
      } else {
         return this.parent == null ? false : this.parent.supports(var1);
      }
   }

   @Nullable
   @Override
   public <P> Function<? super T, P> resolver(@NotNull Pointer<P> var1) {
      Function var2 = this.resolvers.get(Objects.requireNonNull(var1, "pointer"));
      if (var2 != null) {
         return var2;
      } else {
         return this.parent == null ? null : this.parent.resolver(var1);
      }
   }
}
