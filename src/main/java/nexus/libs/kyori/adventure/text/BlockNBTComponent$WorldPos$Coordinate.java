package nexus.libs.kyori.adventure.text;

import nexus.libs.kyori.examination.Examinable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;

public interface BlockNBTComponent$WorldPos$Coordinate extends Examinable {
   @NotNull
   static BlockNBTComponent$WorldPos$Coordinate absolute(int var0) {
      return coordinate(var0, BlockNBTComponent$WorldPos$Coordinate$Type.ABSOLUTE);
   }

   @NotNull
   static BlockNBTComponent$WorldPos$Coordinate relative(int var0) {
      return coordinate(var0, BlockNBTComponent$WorldPos$Coordinate$Type.RELATIVE);
   }

   @NotNull
   static BlockNBTComponent$WorldPos$Coordinate coordinate(int var0, @NotNull BlockNBTComponent$WorldPos$Coordinate$Type var1) {
      return new BlockNBTComponentImpl$WorldPosImpl$CoordinateImpl(var0, var1);
   }

   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   @NotNull
   static BlockNBTComponent$WorldPos$Coordinate of(int var0, @NotNull BlockNBTComponent$WorldPos$Coordinate$Type var1) {
      return new BlockNBTComponentImpl$WorldPosImpl$CoordinateImpl(var0, var1);
   }

   int value();

   @NotNull
   BlockNBTComponent$WorldPos$Coordinate$Type type();
}
