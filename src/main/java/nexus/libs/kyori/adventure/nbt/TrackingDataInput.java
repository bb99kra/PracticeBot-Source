package nexus.libs.kyori.adventure.nbt;

import java.io.DataInput;
import java.io.IOException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class TrackingDataInput implements DataInput, BinaryTagScope {
   private static final int MAX_DEPTH = 512;
   private final DataInput input;
   private final long maxLength;
   private long counter;
   private int depth;

   TrackingDataInput(DataInput var1, long var2) {
      this.input = var1;
      this.maxLength = var2;
   }

   public static BinaryTagScope enter(DataInput var0) {
      return (BinaryTagScope)(var0 instanceof TrackingDataInput ? ((TrackingDataInput)var0).enter() : BinaryTagScope$NoOp.INSTANCE);
   }

   public static BinaryTagScope enter(DataInput var0, long var1) {
      return (BinaryTagScope)(var0 instanceof TrackingDataInput ? ((TrackingDataInput)var0).enter(var1) : BinaryTagScope$NoOp.INSTANCE);
   }

   public DataInput input() {
      return this.input;
   }

   public TrackingDataInput enter(long var1) {
      if (this.depth++ > 512) {
         throw new IOException("NBT read exceeded maximum depth of 512");
      } else {
         this.ensureMaxLength(var1);
         return this;
      }
   }

   public TrackingDataInput enter() {
      return this.enter(0L);
   }

   public void exit() {
      this.depth--;
      this.ensureMaxLength(0L);
   }

   private void ensureMaxLength(long var1) {
      if (this.maxLength > 0L && this.counter + var1 > this.maxLength) {
         throw new IOException("The read NBT was longer than the maximum allowed size of " + this.maxLength + " bytes!");
      }
   }

   @Override
   public void readFully(byte[] var1) {
      this.counter += var1.length;
      this.input.readFully(var1);
   }

   @Override
   public void readFully(byte[] var1, int var2, int var3) {
      this.counter += var3;
      this.input.readFully(var1, var2, var3);
   }

   @Override
   public int skipBytes(int var1) {
      return this.input.skipBytes(var1);
   }

   @Override
   public boolean readBoolean() {
      this.counter++;
      return this.input.readBoolean();
   }

   @Override
   public byte readByte() {
      this.counter++;
      return this.input.readByte();
   }

   @Override
   public int readUnsignedByte() {
      this.counter++;
      return this.input.readUnsignedByte();
   }

   @Override
   public short readShort() {
      this.counter += 2L;
      return this.input.readShort();
   }

   @Override
   public int readUnsignedShort() {
      this.counter += 2L;
      return this.input.readUnsignedShort();
   }

   @Override
   public char readChar() {
      this.counter += 2L;
      return this.input.readChar();
   }

   @Override
   public int readInt() {
      this.counter += 4L;
      return this.input.readInt();
   }

   @Override
   public long readLong() {
      this.counter += 8L;
      return this.input.readLong();
   }

   @Override
   public float readFloat() {
      this.counter += 4L;
      return this.input.readFloat();
   }

   @Override
   public double readDouble() {
      this.counter += 8L;
      return this.input.readDouble();
   }

   @Nullable
   @Override
   public String readLine() {
      String var1 = this.input.readLine();
      if (var1 != null) {
         this.counter = this.counter + (var1.length() + 1);
      }

      return var1;
   }

   @NotNull
   @Override
   public String readUTF() {
      String var1 = this.input.readUTF();
      this.counter = this.counter + var1.length() * 2L + 2L;
      return var1;
   }

   @Override
   public void close() {
      this.exit();
   }
}
