package nexus.libs.kyori.adventure.pointer;

import java.util.Optional;
import org.jetbrains.annotations.NotNull;

class PointersImpl$1 implements Pointers {
   @NotNull
   @Override
   public <T> Optional<T> get(@NotNull Pointer<T> var1) {
      return Optional.empty();
   }

   @Override
   public <T> boolean supports(@NotNull Pointer<T> var1) {
      return false;
   }

   public Pointers$Builder toBuilder() {
      return new PointersImpl$BuilderImpl();
   }

   @Override
   public String toString() {
      return "EmptyPointers";
   }
}
