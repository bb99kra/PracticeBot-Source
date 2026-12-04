package nexus.libs.kyori.adventure.nbt;

import java.io.OutputStream;

class IOStreamUtil$2 extends OutputStream {
   IOStreamUtil$2(OutputStream var1) {
      this.val$stream = var1;
   }

   @Override
   public void write(int var1) {
      this.val$stream.write(var1);
   }

   @Override
   public void write(byte[] var1) {
      this.val$stream.write(var1);
   }

   @Override
   public void write(byte[] var1, int var2, int var3) {
      this.val$stream.write(var1, var2, var3);
   }
}
