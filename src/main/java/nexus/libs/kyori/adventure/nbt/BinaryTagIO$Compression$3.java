package nexus.libs.kyori.adventure.nbt;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.InflaterInputStream;
import org.jetbrains.annotations.NotNull;

class BinaryTagIO$Compression$3 extends BinaryTagIO$Compression {
   @NotNull
   @Override
   InputStream decompress(@NotNull InputStream var1) {
      return new InflaterInputStream(var1);
   }

   @NotNull
   @Override
   OutputStream compress(@NotNull OutputStream var1) {
      return new DeflaterOutputStream(var1);
   }

   @Override
   public String toString() {
      return "Compression.ZLIB";
   }
}
