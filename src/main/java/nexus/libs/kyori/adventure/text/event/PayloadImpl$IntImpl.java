package nexus.libs.kyori.adventure.text.event;

import java.util.Objects;
import java.util.stream.Stream;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;

final class PayloadImpl$IntImpl extends PayloadImpl implements ClickEvent$Payload$Int {
   private final int integer;

   PayloadImpl$IntImpl(int var1) {
      this.integer = var1;
   }

   @Override
   public int integer() {
      return this.integer;
   }

   @NotNull
   @Override
   public Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("integer", this.integer));
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         PayloadImpl$IntImpl var2 = (PayloadImpl$IntImpl)var1;
         return Objects.equals(this.integer, var2.integer);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.integer;
   }
}
