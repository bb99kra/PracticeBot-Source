package nexus.libs.kyori.adventure.pointer;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;
import org.jetbrains.annotations.NotNull;

final class PointersImpl$BuilderImpl implements Pointers$Builder {
   private final Map<Pointer<?>, Supplier<?>> pointers;

   PointersImpl$BuilderImpl() {
      this.pointers = new HashMap<>();
   }

   PointersImpl$BuilderImpl(@NotNull PointersImpl var1) {
      this.pointers = new HashMap<>(PointersImpl.access$100(var1));
   }

   @NotNull
   @Override
   public <T> Pointers$Builder withDynamic(@NotNull Pointer<T> var1, @NotNull Supplier<T> var2) {
      this.pointers.put(Objects.requireNonNull(var1, "pointer"), Objects.requireNonNull(var2, "value"));
      return this;
   }

   @NotNull
   public Pointers build() {
      return new PointersImpl(this);
   }
}
