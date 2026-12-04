package nexus.libs.kyori.adventure.text.event;

import java.util.Objects;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.dialog.DialogLike;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;

final class PayloadImpl$DialogImpl extends PayloadImpl implements ClickEvent$Payload$Dialog {
   private final DialogLike dialogLike;

   PayloadImpl$DialogImpl(@NotNull DialogLike var1) {
      this.dialogLike = var1;
   }

   @NotNull
   @Override
   public DialogLike dialog() {
      return this.dialogLike;
   }

   @NotNull
   @Override
   public Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("dialog", this.dialogLike));
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         PayloadImpl$DialogImpl var2 = (PayloadImpl$DialogImpl)var1;
         return Objects.equals(this.dialogLike, var2.dialogLike);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.dialogLike.hashCode();
   }
}
