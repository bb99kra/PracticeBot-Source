package nexus.libs.kyori.adventure.nbt;

import java.io.InputStream;
import java.io.OutputStream;
import org.jetbrains.annotations.NotNull;

class BinaryTagIO$Compression$1 extends BinaryTagIO$Compression {
   @NotNull
   @Override
   InputStream decompress(@NotNull InputStream var1) {
      return var1;
   }

   @NotNull
   @Override
   OutputStream compress(@NotNull OutputStream var1) {
      return var1;
   }

   @Override
   public String toString() {
      return "Compression.NONE";
   }
}
