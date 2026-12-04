package nexus.libs.kyori.adventure.text;

import java.util.Objects;
import java.util.stream.Stream;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class BlockNBTComponentImpl$WorldPosImpl$CoordinateImpl implements BlockNBTComponent$WorldPos$Coordinate {
   private final int value;
   private final BlockNBTComponent$WorldPos$Coordinate$Type type;

   BlockNBTComponentImpl$WorldPosImpl$CoordinateImpl(int var1, @NotNull BlockNBTComponent$WorldPos$Coordinate$Type var2) {
      this.value = var1;
      this.type = Objects.requireNonNull(var2, "type");
   }

   @Override
   public int value() {
      return this.value;
   }

   @NotNull
   @Override
   public BlockNBTComponent$WorldPos$Coordinate$Type type() {
      return this.type;
   }

   @NotNull
   @Override
   public Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("value", this.value), ExaminableProperty.of("type", this.type));
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof BlockNBTComponent$WorldPos$Coordinate)) {
         return false;
      } else {
         BlockNBTComponent$WorldPos$Coordinate var2 = (BlockNBTComponent$WorldPos$Coordinate)var1;
         return this.value() == var2.value() && this.type() == var2.type();
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.value;
      return 31 * var1 + this.type.hashCode();
   }

   @Override
   public String toString() {
      return (this.type == BlockNBTComponent$WorldPos$Coordinate$Type.RELATIVE ? "~" : "") + this.value;
   }
}
