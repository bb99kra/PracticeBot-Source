package nexus.libs.kyori.adventure.text;

import java.util.stream.Stream;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public interface BlockNBTComponent extends NBTComponent<BlockNBTComponent, BlockNBTComponent$Builder>, ScopedComponent<BlockNBTComponent> {
   @NotNull
   BlockNBTComponent$Pos pos();

   @Contract(
      pure = true
   )
   @NotNull
   BlockNBTComponent pos(@NotNull BlockNBTComponent$Pos var1);

   @Contract(
      pure = true
   )
   @NotNull
   default BlockNBTComponent localPos(double var1, double var3, double var5) {
      return this.pos(BlockNBTComponent$LocalPos.localPos(var1, var3, var5));
   }

   @Contract(
      pure = true
   )
   @NotNull
   default BlockNBTComponent worldPos(
      BlockNBTComponent$WorldPos$Coordinate var1, BlockNBTComponent$WorldPos$Coordinate var2, BlockNBTComponent$WorldPos$Coordinate var3
   ) {
      return this.pos(BlockNBTComponent$WorldPos.worldPos(var1, var2, var3));
   }

   @Contract(
      pure = true
   )
   @NotNull
   default BlockNBTComponent absoluteWorldPos(int var1, int var2, int var3) {
      return this.worldPos(
         BlockNBTComponent$WorldPos$Coordinate.absolute(var1),
         BlockNBTComponent$WorldPos$Coordinate.absolute(var2),
         BlockNBTComponent$WorldPos$Coordinate.absolute(var3)
      );
   }

   @Contract(
      pure = true
   )
   @NotNull
   default BlockNBTComponent relativeWorldPos(int var1, int var2, int var3) {
      return this.worldPos(
         BlockNBTComponent$WorldPos$Coordinate.relative(var1),
         BlockNBTComponent$WorldPos$Coordinate.relative(var2),
         BlockNBTComponent$WorldPos$Coordinate.relative(var3)
      );
   }

   @NotNull
   @Override
   default Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.concat(Stream.of(ExaminableProperty.of("pos", this.pos())), NBTComponent.super.examinableProperties());
   }
}
