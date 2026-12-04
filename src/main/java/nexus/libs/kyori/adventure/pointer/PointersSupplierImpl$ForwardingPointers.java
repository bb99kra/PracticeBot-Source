package nexus.libs.kyori.adventure.pointer;

import java.util.Objects;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.function.Function;
import org.jetbrains.annotations.NotNull;

final class PointersSupplierImpl$ForwardingPointers<U> implements Pointers {
   private final U instance;
   private final PointersSupplierImpl<U> supplier;

   PointersSupplierImpl$ForwardingPointers(@NotNull U var1, @NotNull PointersSupplierImpl<U> var2) {
      this.instance = (U)var1;
      this.supplier = var2;
   }

   @NotNull
   @Override
   public <T> Optional<T> get(@NotNull Pointer<T> var1) {
      Function var2 = (Function)PointersSupplierImpl.access$200(this.supplier).get(Objects.requireNonNull(var1, "pointer"));
      if (var2 == null) {
         PointersSupplier var3 = PointersSupplierImpl.access$300(this.supplier);
         if (var3 != null) {
            var2 = var3.resolver(var1);
         }
      }

      return var2 == null ? Optional.empty() : Optional.ofNullable((T)var2.apply(this.instance));
   }

   @Override
   public <T> boolean supports(@NotNull Pointer<T> var1) {
      return this.supplier.supports(var1);
   }

   public Pointers$Builder toBuilder() {
      Pointers$Builder var1 = PointersSupplierImpl.access$300(this.supplier) == null
         ? Pointers.builder()
         : PointersSupplierImpl.access$300(this.supplier).view(this.instance).toBuilder();

      for (Entry var3 : PointersSupplierImpl.access$200(this.supplier).entrySet()) {
         var1.withDynamic((Pointer)var3.getKey(), () -> ((Function)var3.getValue()).apply(this.instance));
      }

      return var1;
   }
}
