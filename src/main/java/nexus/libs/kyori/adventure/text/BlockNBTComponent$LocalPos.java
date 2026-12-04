package nexus.libs.kyori.adventure.text;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;

public interface BlockNBTComponent$LocalPos extends BlockNBTComponent$Pos {
   @NotNull
   static BlockNBTComponent$LocalPos localPos(double var0, double var2, double var4) {
      return new BlockNBTComponentImpl$LocalPosImpl(var0, var2, var4);
   }

   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   @NotNull
   static BlockNBTComponent$LocalPos of(double var0, double var2, double var4) {
      return new BlockNBTComponentImpl$LocalPosImpl(var0, var2, var4);
   }

   double left();

   double up();

   double forwards();
}
