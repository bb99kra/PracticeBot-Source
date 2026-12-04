package nexus.libs.kyori.adventure.text.event;

import java.util.Objects;
import java.util.stream.Stream;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;

final class PayloadImpl$TextImpl extends PayloadImpl implements ClickEvent$Payload$Text {
   private final String value;

   PayloadImpl$TextImpl(@NotNull String var1) {
      this.value = var1;
   }

   @NotNull
   @Override
   public String value() {
      return this.value;
   }

   @NotNull
   @Override
   public Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("value", this.value));
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         PayloadImpl$TextImpl var2 = (PayloadImpl$TextImpl)var1;
         return Objects.equals(this.value, var2.value);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.value.hashCode();
   }
}
