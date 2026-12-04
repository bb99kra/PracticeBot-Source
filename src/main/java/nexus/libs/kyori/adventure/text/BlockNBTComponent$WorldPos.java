package nexus.libs.kyori.adventure.text;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;

public interface BlockNBTComponent$WorldPos extends BlockNBTComponent$Pos {
   @NotNull
   static BlockNBTComponent$WorldPos worldPos(
      @NotNull BlockNBTComponent$WorldPos$Coordinate var0,
      @NotNull BlockNBTComponent$WorldPos$Coordinate var1,
      @NotNull BlockNBTComponent$WorldPos$Coordinate var2
   ) {
      return new BlockNBTComponentImpl$WorldPosImpl(var0, var1, var2);
   }

   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   @NotNull
   static BlockNBTComponent$WorldPos of(
      @NotNull BlockNBTComponent$WorldPos$Coordinate var0,
      @NotNull BlockNBTComponent$WorldPos$Coordinate var1,
      @NotNull BlockNBTComponent$WorldPos$Coordinate var2
   ) {
      return new BlockNBTComponentImpl$WorldPosImpl(var0, var1, var2);
   }

   @NotNull
   BlockNBTComponent$WorldPos$Coordinate x();

   @NotNull
   BlockNBTComponent$WorldPos$Coordinate y();

   @NotNull
   BlockNBTComponent$WorldPos$Coordinate z();
}
