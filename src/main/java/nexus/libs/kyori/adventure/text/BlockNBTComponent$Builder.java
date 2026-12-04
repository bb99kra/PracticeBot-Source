package nexus.libs.kyori.adventure.text;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public interface BlockNBTComponent$Builder extends NBTComponentBuilder<BlockNBTComponent, BlockNBTComponent$Builder> {
   @Contract("_ -> this")
   @NotNull
   BlockNBTComponent$Builder pos(@NotNull BlockNBTComponent$Pos var1);

   @Contract("_, _, _ -> this")
   @NotNull
   default BlockNBTComponent$Builder localPos(double var1, double var3, double var5) {
      return this.pos(BlockNBTComponent$LocalPos.localPos(var1, var3, var5));
   }

   @Contract("_, _, _ -> this")
   @NotNull
   default BlockNBTComponent$Builder worldPos(
      BlockNBTComponent$WorldPos$Coordinate var1, BlockNBTComponent$WorldPos$Coordinate var2, BlockNBTComponent$WorldPos$Coordinate var3
   ) {
      return this.pos(BlockNBTComponent$WorldPos.worldPos(var1, var2, var3));
   }

   @Contract("_, _, _ -> this")
   @NotNull
   default BlockNBTComponent$Builder absoluteWorldPos(int var1, int var2, int var3) {
      return this.worldPos(
         BlockNBTComponent$WorldPos$Coordinate.absolute(var1),
         BlockNBTComponent$WorldPos$Coordinate.absolute(var2),
         BlockNBTComponent$WorldPos$Coordinate.absolute(var3)
      );
   }

   @Contract("_, _, _ -> this")
   @NotNull
   default BlockNBTComponent$Builder relativeWorldPos(int var1, int var2, int var3) {
      return this.worldPos(
         BlockNBTComponent$WorldPos$Coordinate.relative(var1),
         BlockNBTComponent$WorldPos$Coordinate.relative(var2),
         BlockNBTComponent$WorldPos$Coordinate.relative(var3)
      );
   }
}
