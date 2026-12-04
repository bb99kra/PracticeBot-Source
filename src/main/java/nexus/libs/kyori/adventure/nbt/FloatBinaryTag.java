package nexus.libs.kyori.adventure.nbt;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.NonExtendable;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;

@NonExtendable
public interface FloatBinaryTag extends NumberBinaryTag {
   @NotNull
   static FloatBinaryTag floatBinaryTag(float var0) {
      return new FloatBinaryTagImpl(var0);
   }

   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   @NotNull
   static FloatBinaryTag of(float var0) {
      return new FloatBinaryTagImpl(var0);
   }

   @NotNull
   @Override
   default BinaryTagType<FloatBinaryTag> type() {
      return BinaryTagTypes.FLOAT;
   }

   float value();
}
