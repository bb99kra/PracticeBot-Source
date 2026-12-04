package nexus.libs.kyori.adventure.nbt;

import java.io.InputStream;

class IOStreamUtil$1 extends InputStream {
   IOStreamUtil$1(InputStream var1) {
      this.val$stream = var1;
   }

   @Override
   public int read() {
      return this.val$stream.read();
   }

   @Override
   public int read(byte[] var1) {
      return this.val$stream.read(var1);
   }

   @Override
   public int read(byte[] var1, int var2, int var3) {
      return this.val$stream.read(var1, var2, var3);
   }
}
