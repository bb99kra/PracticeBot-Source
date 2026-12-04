package nexus.libs.kyori.adventure.pointer;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;
import org.jetbrains.annotations.NotNull;

final class PointersImpl implements Pointers {
   static final Pointers EMPTY = new PointersImpl$1();
   private final Map<Pointer<?>, Supplier<?>> pointers;

   PointersImpl(@NotNull PointersImpl$BuilderImpl var1) {
      this.pointers = new HashMap<>(PointersImpl$BuilderImpl.access$000(var1));
   }

   @NotNull
   @Override
   public <T> Optional<T> get(@NotNull Pointer<T> var1) {
      Objects.requireNonNull(var1, "pointer");
      Supplier var2 = this.pointers.get(var1);
      return var2 == null ? Optional.empty() : Optional.ofNullable((T)var2.get());
   }

   @Override
   public <T> boolean supports(@NotNull Pointer<T> var1) {
      Objects.requireNonNull(var1, "pointer");
      return this.pointers.containsKey(var1);
   }

   public Pointers$Builder toBuilder() {
      return new PointersImpl$BuilderImpl(this);
   }
}
