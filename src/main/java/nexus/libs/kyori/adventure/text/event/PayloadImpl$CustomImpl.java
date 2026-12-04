package nexus.libs.kyori.adventure.text.event;

import java.util.Objects;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.nbt.api.BinaryTagHolder;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;

final class PayloadImpl$CustomImpl extends PayloadImpl implements ClickEvent$Payload$Custom {
   private final Key key;
   private final BinaryTagHolder nbt;

   PayloadImpl$CustomImpl(@NotNull Key var1, @NotNull BinaryTagHolder var2) {
      this.key = var1;
      this.nbt = var2;
   }

   @NotNull
   @Override
   public Key key() {
      return this.key;
   }

   @NotNull
   @Override
   public String data() {
      return this.nbt.string();
   }

   @NotNull
   @Override
   public BinaryTagHolder nbt() {
      return this.nbt;
   }

   @NotNull
   @Override
   public Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("key", this.key), ExaminableProperty.of("nbt", this.nbt));
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         PayloadImpl$CustomImpl var2 = (PayloadImpl$CustomImpl)var1;
         return Objects.equals(this.key, var2.key) && Objects.equals(this.nbt, var2.nbt);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.key.hashCode();
      return 31 * var1 + this.nbt.hashCode();
   }
}
