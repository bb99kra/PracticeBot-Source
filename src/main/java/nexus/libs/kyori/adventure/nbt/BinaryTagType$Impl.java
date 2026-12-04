package nexus.libs.kyori.adventure.nbt;

import java.io.DataInput;
import java.io.DataOutput;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class BinaryTagType$Impl<T extends BinaryTag> extends BinaryTagType<T> {
   final Class<T> type;
   final byte id;
   private final BinaryTagType$Reader<T> reader;
   @Nullable
   private final BinaryTagType$Writer<T> writer;

   BinaryTagType$Impl(Class<T> var1, byte var2, BinaryTagType$Reader<T> var3, @Nullable BinaryTagType$Writer<T> var4) {
      this.type = var1;
      this.id = var2;
      this.reader = var3;
      this.writer = var4;
   }

   @NotNull
   @Override
   public final T read(@NotNull DataInput var1) {
      return this.reader.read(var1);
   }

   @Override
   public final void write(@NotNull T var1, @NotNull DataOutput var2) {
      if (this.writer != null) {
         this.writer.write((T)var1, var2);
      }
   }

   @Override
   public final byte id() {
      return this.id;
   }

   @Override
   boolean numeric() {
      return false;
   }

   @Override
   public String toString() {
      return BinaryTagType.class.getSimpleName() + '[' + this.type.getSimpleName() + " " + this.id + "]";
   }
}
