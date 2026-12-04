package nexus.libs.kyori.adventure.nbt;

import java.util.Map;
import java.util.function.Consumer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface CompoundTagSetter<R> {
   @NotNull
   R put(@NotNull String var1, @NotNull BinaryTag var2);

   @NotNull
   R put(@NotNull CompoundBinaryTag var1);

   @NotNull
   R put(@NotNull Map<String, ? extends BinaryTag> var1);

   @NotNull
   default R remove(@NotNull String var1) {
      return this.remove(var1, null);
   }

   @NotNull
   R remove(@NotNull String var1, @Nullable Consumer<? super BinaryTag> var2);

   @NotNull
   default R putBoolean(@NotNull String var1, boolean var2) {
      return this.put(var1, var2 ? ByteBinaryTag.ONE : ByteBinaryTag.ZERO);
   }

   @NotNull
   default R putByte(@NotNull String var1, byte var2) {
      return this.put(var1, ByteBinaryTag.byteBinaryTag(var2));
   }

   @NotNull
   default R putShort(@NotNull String var1, short var2) {
      return this.put(var1, ShortBinaryTag.shortBinaryTag(var2));
   }

   @NotNull
   default R putInt(@NotNull String var1, int var2) {
      return this.put(var1, IntBinaryTag.intBinaryTag(var2));
   }

   @NotNull
   default R putLong(@NotNull String var1, long var2) {
      return this.put(var1, LongBinaryTag.longBinaryTag(var2));
   }

   @NotNull
   default R putFloat(@NotNull String var1, float var2) {
      return this.put(var1, FloatBinaryTag.floatBinaryTag(var2));
   }

   @NotNull
   default R putDouble(@NotNull String var1, double var2) {
      return this.put(var1, DoubleBinaryTag.doubleBinaryTag(var2));
   }

   @NotNull
   default R putByteArray(@NotNull String var1, byte[] var2) {
      return this.put(var1, ByteArrayBinaryTag.byteArrayBinaryTag(var2));
   }

   @NotNull
   default R putString(@NotNull String var1, @NotNull String var2) {
      return this.put(var1, StringBinaryTag.stringBinaryTag(var2));
   }

   @NotNull
   default R putIntArray(@NotNull String var1, int[] var2) {
      return this.put(var1, IntArrayBinaryTag.intArrayBinaryTag(var2));
   }

   @NotNull
   default R putLongArray(@NotNull String var1, long[] var2) {
      return this.put(var1, LongArrayBinaryTag.longArrayBinaryTag(var2));
   }
}
