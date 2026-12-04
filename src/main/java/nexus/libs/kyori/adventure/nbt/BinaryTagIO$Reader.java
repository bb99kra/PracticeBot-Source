package nexus.libs.kyori.adventure.nbt;

import java.io.DataInput;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.Map.Entry;
import org.jetbrains.annotations.NotNull;

public interface BinaryTagIO$Reader {
   @NotNull
   default CompoundBinaryTag read(@NotNull Path var1) {
      return this.read(var1, BinaryTagIO$Compression.NONE);
   }

   @NotNull
   CompoundBinaryTag read(@NotNull Path var1, @NotNull BinaryTagIO$Compression var2);

   @NotNull
   default CompoundBinaryTag read(@NotNull InputStream var1) {
      return this.read(var1, BinaryTagIO$Compression.NONE);
   }

   @NotNull
   CompoundBinaryTag read(@NotNull InputStream var1, @NotNull BinaryTagIO$Compression var2);

   @NotNull
   CompoundBinaryTag read(@NotNull DataInput var1);

   @NotNull
   default CompoundBinaryTag readNameless(@NotNull Path var1) {
      return this.readNameless(var1, BinaryTagIO$Compression.NONE);
   }

   @NotNull
   CompoundBinaryTag readNameless(@NotNull Path var1, @NotNull BinaryTagIO$Compression var2);

   @NotNull
   default CompoundBinaryTag readNameless(@NotNull InputStream var1) {
      return this.readNameless(var1, BinaryTagIO$Compression.NONE);
   }

   @NotNull
   CompoundBinaryTag readNameless(@NotNull InputStream var1, @NotNull BinaryTagIO$Compression var2);

   @NotNull
   CompoundBinaryTag readNameless(@NotNull DataInput var1);

   default Entry<String, CompoundBinaryTag> readNamed(@NotNull Path var1) {
      return this.readNamed(var1, BinaryTagIO$Compression.NONE);
   }

   Entry<String, CompoundBinaryTag> readNamed(@NotNull Path var1, @NotNull BinaryTagIO$Compression var2);

   default Entry<String, CompoundBinaryTag> readNamed(@NotNull InputStream var1) {
      return this.readNamed(var1, BinaryTagIO$Compression.NONE);
   }

   Entry<String, CompoundBinaryTag> readNamed(@NotNull InputStream var1, @NotNull BinaryTagIO$Compression var2);

   Entry<String, CompoundBinaryTag> readNamed(@NotNull DataInput var1);
}
