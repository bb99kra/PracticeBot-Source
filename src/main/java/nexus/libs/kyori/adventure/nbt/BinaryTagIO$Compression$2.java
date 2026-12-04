package nexus.libs.kyori.adventure.nbt;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.jetbrains.annotations.NotNull;

class BinaryTagIO$Compression$2 extends BinaryTagIO$Compression {
   @NotNull
   @Override
   InputStream decompress(@NotNull InputStream var1) {
      return new GZIPInputStream(var1);
   }

   @NotNull
   @Override
   OutputStream compress(@NotNull OutputStream var1) {
      return new GZIPOutputStream(var1);
   }

   @Override
   public String toString() {
      return "Compression.GZIP";
   }
}
