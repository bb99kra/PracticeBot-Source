package nexus.libs.kyori.adventure.text;

import java.util.stream.Stream;
import nexus.libs.kyori.adventure.util.ShadyPines;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class BlockNBTComponentImpl$LocalPosImpl implements BlockNBTComponent$LocalPos {
   private final double left;
   private final double up;
   private final double forwards;

   BlockNBTComponentImpl$LocalPosImpl(double var1, double var3, double var5) {
      this.left = var1;
      this.up = var3;
      this.forwards = var5;
   }

   @Override
   public double left() {
      return this.left;
   }

   @Override
   public double up() {
      return this.up;
   }

   @Override
   public double forwards() {
      return this.forwards;
   }

   @NotNull
   @Override
   public Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("left", this.left), ExaminableProperty.of("up", this.up), ExaminableProperty.of("forwards", this.forwards));
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof BlockNBTComponent$LocalPos)) {
         return false;
      } else {
         BlockNBTComponent$LocalPos var2 = (BlockNBTComponent$LocalPos)var1;
         return ShadyPines.equals(var2.left(), this.left()) && ShadyPines.equals(var2.up(), this.up()) && ShadyPines.equals(var2.forwards(), this.forwards());
      }
   }

   @Override
   public int hashCode() {
      int var1 = Double.hashCode(this.left);
      var1 = 31 * var1 + Double.hashCode(this.up);
      return 31 * var1 + Double.hashCode(this.forwards);
   }

   @Override
   public String toString() {
      return String.format("^%f ^%f ^%f", this.left, this.up, this.forwards);
   }

   @NotNull
   @Override
   public String asString() {
      return BlockNBTComponentImpl$Tokens.serializeLocal(this.left)
         + ' '
         + BlockNBTComponentImpl$Tokens.serializeLocal(this.up)
         + ' '
         + BlockNBTComponentImpl$Tokens.serializeLocal(this.forwards);
   }
}
