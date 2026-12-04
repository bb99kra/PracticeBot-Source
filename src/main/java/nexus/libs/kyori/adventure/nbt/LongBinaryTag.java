package nexus.libs.kyori.adventure.nbt;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.NonExtendable;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;

@NonExtendable
public interface LongBinaryTag extends NumberBinaryTag {
   @NotNull
   static LongBinaryTag longBinaryTag(long var0) {
      return new LongBinaryTagImpl(var0);
   }

   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   @NotNull
   static LongBinaryTag of(long var0) {
      return new LongBinaryTagImpl(var0);
   }

   @NotNull
   @Override
   default BinaryTagType<LongBinaryTag> type() {
      return BinaryTagTypes.LONG;
   }

   long value();
}
