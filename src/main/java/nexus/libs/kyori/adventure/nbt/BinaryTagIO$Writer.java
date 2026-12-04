package nexus.libs.kyori.adventure.nbt;

import java.io.DataOutput;
import java.io.OutputStream;
import java.nio.file.Path;
import java.util.Map.Entry;
import org.jetbrains.annotations.NotNull;

public interface BinaryTagIO$Writer {
   default void write(@NotNull CompoundBinaryTag var1, @NotNull Path var2) {
      this.write(var1, var2, BinaryTagIO$Compression.NONE);
   }

   void write(@NotNull CompoundBinaryTag var1, @NotNull Path var2, @NotNull BinaryTagIO$Compression var3);

   default void write(@NotNull CompoundBinaryTag var1, @NotNull OutputStream var2) {
      this.write(var1, var2, BinaryTagIO$Compression.NONE);
   }

   void write(@NotNull CompoundBinaryTag var1, @NotNull OutputStream var2, @NotNull BinaryTagIO$Compression var3);

   void write(@NotNull CompoundBinaryTag var1, @NotNull DataOutput var2);

   default void writeNameless(@NotNull CompoundBinaryTag var1, @NotNull Path var2) {
      this.writeNameless(var1, var2, BinaryTagIO$Compression.NONE);
   }

   void writeNameless(@NotNull CompoundBinaryTag var1, @NotNull Path var2, @NotNull BinaryTagIO$Compression var3);

   default void writeNameless(@NotNull CompoundBinaryTag var1, @NotNull OutputStream var2) {
      this.writeNameless(var1, var2, BinaryTagIO$Compression.NONE);
   }

   void writeNameless(@NotNull CompoundBinaryTag var1, @NotNull OutputStream var2, @NotNull BinaryTagIO$Compression var3);

   void writeNameless(@NotNull CompoundBinaryTag var1, @NotNull DataOutput var2);

   default void writeNamed(Entry<String, CompoundBinaryTag> var1, @NotNull Path var2) {
      this.writeNamed(var1, var2, BinaryTagIO$Compression.NONE);
   }

   void writeNamed(Entry<String, CompoundBinaryTag> var1, @NotNull Path var2, @NotNull BinaryTagIO$Compression var3);

   default void writeNamed(Entry<String, CompoundBinaryTag> var1, @NotNull OutputStream var2) {
      this.writeNamed(var1, var2, BinaryTagIO$Compression.NONE);
   }

   void writeNamed(Entry<String, CompoundBinaryTag> var1, @NotNull OutputStream var2, @NotNull BinaryTagIO$Compression var3);

   void writeNamed(Entry<String, CompoundBinaryTag> var1, @NotNull DataOutput var2);
}
