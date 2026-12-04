package nexus.libs.kyori.adventure.text;

import java.util.Objects;
import java.util.stream.Stream;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class BlockNBTComponentImpl$WorldPosImpl implements BlockNBTComponent$WorldPos {
   private final BlockNBTComponent$WorldPos$Coordinate x;
   private final BlockNBTComponent$WorldPos$Coordinate y;
   private final BlockNBTComponent$WorldPos$Coordinate z;

   BlockNBTComponentImpl$WorldPosImpl(
      BlockNBTComponent$WorldPos$Coordinate var1, BlockNBTComponent$WorldPos$Coordinate var2, BlockNBTComponent$WorldPos$Coordinate var3
   ) {
      this.x = Objects.requireNonNull(var1, "x");
      this.y = Objects.requireNonNull(var2, "y");
      this.z = Objects.requireNonNull(var3, "z");
   }

   @NotNull
   @Override
   public BlockNBTComponent$WorldPos$Coordinate x() {
      return this.x;
   }

   @NotNull
   @Override
   public BlockNBTComponent$WorldPos$Coordinate y() {
      return this.y;
   }

   @NotNull
   @Override
   public BlockNBTComponent$WorldPos$Coordinate z() {
      return this.z;
   }

   @NotNull
   @Override
   public Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("x", this.x), ExaminableProperty.of("y", this.y), ExaminableProperty.of("z", this.z));
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof BlockNBTComponent$WorldPos)) {
         return false;
      } else {
         BlockNBTComponent$WorldPos var2 = (BlockNBTComponent$WorldPos)var1;
         return this.x.equals(var2.x()) && this.y.equals(var2.y()) && this.z.equals(var2.z());
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.x.hashCode();
      var1 = 31 * var1 + this.y.hashCode();
      return 31 * var1 + this.z.hashCode();
   }

   @Override
   public String toString() {
      return this.x.toString() + ' ' + this.y.toString() + ' ' + this.z.toString();
   }

   @NotNull
   @Override
   public String asString() {
      return BlockNBTComponentImpl$Tokens.serializeCoordinate(this.x())
         + ' '
         + BlockNBTComponentImpl$Tokens.serializeCoordinate(this.y())
         + ' '
         + BlockNBTComponentImpl$Tokens.serializeCoordinate(this.z());
   }
}
