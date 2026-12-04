package nexus.libs.kyori.adventure.nbt;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.NonExtendable;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;

@NonExtendable
public interface ByteArrayBinaryTag extends Iterable<Byte>, ArrayBinaryTag {
   @NotNull
   static ByteArrayBinaryTag byteArrayBinaryTag(byte... var0) {
      return new ByteArrayBinaryTagImpl(var0);
   }

   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   @NotNull
   static ByteArrayBinaryTag of(byte... var0) {
      return new ByteArrayBinaryTagImpl(var0);
   }

   @NotNull
   @Override
   default BinaryTagType<ByteArrayBinaryTag> type() {
      return BinaryTagTypes.BYTE_ARRAY;
   }

   byte[] value();

   int size();

   byte get(int var1);
}
