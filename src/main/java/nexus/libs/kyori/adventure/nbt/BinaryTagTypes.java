package nexus.libs.kyori.adventure.nbt;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map.Entry;

public final class BinaryTagTypes {
   public static final BinaryTagType<EndBinaryTag> END = BinaryTagType.register(EndBinaryTag.class, (byte)0, var0 -> EndBinaryTag.endBinaryTag(), null);
   public static final BinaryTagType<ByteBinaryTag> BYTE = BinaryTagType.registerNumeric(
      ByteBinaryTag.class, (byte)1, var0 -> ByteBinaryTag.byteBinaryTag(var0.readByte()), (var0, var1) -> var1.writeByte(var0.value())
   );
   public static final BinaryTagType<ShortBinaryTag> SHORT = BinaryTagType.registerNumeric(
      ShortBinaryTag.class, (byte)2, var0 -> ShortBinaryTag.shortBinaryTag(var0.readShort()), (var0, var1) -> var1.writeShort(var0.value())
   );
   public static final BinaryTagType<IntBinaryTag> INT = BinaryTagType.registerNumeric(
      IntBinaryTag.class, (byte)3, var0 -> IntBinaryTag.intBinaryTag(var0.readInt()), (var0, var1) -> var1.writeInt(var0.value())
   );
   public static final BinaryTagType<LongBinaryTag> LONG = BinaryTagType.registerNumeric(
      LongBinaryTag.class, (byte)4, var0 -> LongBinaryTag.longBinaryTag(var0.readLong()), (var0, var1) -> var1.writeLong(var0.value())
   );
   public static final BinaryTagType<FloatBinaryTag> FLOAT = BinaryTagType.registerNumeric(
      FloatBinaryTag.class, (byte)5, var0 -> FloatBinaryTag.floatBinaryTag(var0.readFloat()), (var0, var1) -> var1.writeFloat(var0.value())
   );
   public static final BinaryTagType<DoubleBinaryTag> DOUBLE = BinaryTagType.registerNumeric(
      DoubleBinaryTag.class, (byte)6, var0 -> DoubleBinaryTag.doubleBinaryTag(var0.readDouble()), (var0, var1) -> var1.writeDouble(var0.value())
   );
   public static final BinaryTagType<ByteArrayBinaryTag> BYTE_ARRAY = BinaryTagType.register(ByteArrayBinaryTag.class, (byte)7, var0 -> {
      int var1 = var0.readInt();
      BinaryTagScope var2 = TrackingDataInput.enter(var0, var1);

      ByteArrayBinaryTag var4;
      try {
         byte[] var3 = new byte[var1];
         var0.readFully(var3);
         var4 = ByteArrayBinaryTag.byteArrayBinaryTag(var3);
      } catch (Throwable var6) {
         if (var2 != null) {
            try {
               var2.close();
            } catch (Throwable var5) {
               var6.addSuppressed(var5);
            }
         }

         throw var6;
      }

      if (var2 != null) {
         var2.close();
      }

      return var4;
   }, (var0, var1) -> {
      byte[] var2 = ByteArrayBinaryTagImpl.value(var0);
      var1.writeInt(var2.length);
      var1.write(var2);
   });
   public static final BinaryTagType<StringBinaryTag> STRING = BinaryTagType.register(
      StringBinaryTag.class, (byte)8, var0 -> StringBinaryTag.stringBinaryTag(var0.readUTF()), (var0, var1) -> var1.writeUTF(var0.value())
   );
   public static final BinaryTagType<ListBinaryTag> LIST = BinaryTagType.register(ListBinaryTag.class, (byte)9, var0 -> {
      BinaryTagType var1 = BinaryTagType.binaryTagType(var0.readByte());
      int var2 = var0.readInt();
      BinaryTagScope var3 = TrackingDataInput.enter(var0, var2 * 8L);

      ListBinaryTag var8;
      try {
         ArrayList var4 = new ArrayList(var2);

         for (int var5 = 0; var5 < var2; var5++) {
            var4.add(var1.read(var0));
         }

         var8 = ListBinaryTag.listBinaryTag(var1, var4);
      } catch (Throwable var7) {
         if (var3 != null) {
            try {
               var3.close();
            } catch (Throwable var6) {
               var7.addSuppressed(var6);
            }
         }

         throw var7;
      }

      if (var3 != null) {
         var3.close();
      }

      return var8;
   }, (var0, var1) -> {
      ListBinaryTag var2 = var0.wrapHeterogeneity();
      var1.writeByte(var2.elementType().id());
      int var3 = var2.size();
      var1.writeInt(var3);

      for (BinaryTag var5 : var2) {
         BinaryTagType.writeUntyped(var5.type(), var5, var1);
      }
   });
   public static final BinaryTagType<CompoundBinaryTag> COMPOUND = BinaryTagType.register(CompoundBinaryTag.class, (byte)10, var0 -> {
      BinaryTagScope var1 = TrackingDataInput.enter(var0);

      CompoundBinaryTagImpl var8;
      try {
         HashMap var2 = new HashMap();

         BinaryTagType var3;
         while ((var3 = BinaryTagType.binaryTagType(var0.readByte())) != END) {
            String var4 = var0.readUTF();
            BinaryTag var5 = var3.read(var0);
            var2.put(var4, var5);
         }

         var8 = new CompoundBinaryTagImpl(var2);
      } catch (Throwable var7) {
         if (var1 != null) {
            try {
               var1.close();
            } catch (Throwable var6) {
               var7.addSuppressed(var6);
            }
         }

         throw var7;
      }

      if (var1 != null) {
         var1.close();
      }

      return var8;
   }, (var0, var1) -> {
      for (Entry var3 : var0) {
         BinaryTag var4 = (BinaryTag)var3.getValue();
         if (var4 != null) {
            BinaryTagType var5 = var4.type();
            var1.writeByte(var5.id());
            if (var5 != END) {
               var1.writeUTF((String)var3.getKey());
               BinaryTagType.writeUntyped(var5, var4, var1);
            }
         }
      }

      var1.writeByte(END.id());
   });
   public static final BinaryTagType<IntArrayBinaryTag> INT_ARRAY = BinaryTagType.register(IntArrayBinaryTag.class, (byte)11, var0 -> {
      int var1 = var0.readInt();
      BinaryTagScope var2 = TrackingDataInput.enter(var0, var1 * 4L);

      IntArrayBinaryTag var7;
      try {
         int[] var3 = new int[var1];

         for (int var4 = 0; var4 < var1; var4++) {
            var3[var4] = var0.readInt();
         }

         var7 = IntArrayBinaryTag.intArrayBinaryTag(var3);
      } catch (Throwable var6) {
         if (var2 != null) {
            try {
               var2.close();
            } catch (Throwable var5) {
               var6.addSuppressed(var5);
            }
         }

         throw var6;
      }

      if (var2 != null) {
         var2.close();
      }

      return var7;
   }, (var0, var1) -> {
      int[] var2 = IntArrayBinaryTagImpl.value(var0);
      int var3 = var2.length;
      var1.writeInt(var3);

      for (int var4 = 0; var4 < var3; var4++) {
         var1.writeInt(var2[var4]);
      }
   });
   public static final BinaryTagType<LongArrayBinaryTag> LONG_ARRAY = BinaryTagType.register(LongArrayBinaryTag.class, (byte)12, var0 -> {
      int var1 = var0.readInt();
      BinaryTagScope var2 = TrackingDataInput.enter(var0, var1 * 8L);

      LongArrayBinaryTag var7;
      try {
         long[] var3 = new long[var1];

         for (int var4 = 0; var4 < var1; var4++) {
            var3[var4] = var0.readLong();
         }

         var7 = LongArrayBinaryTag.longArrayBinaryTag(var3);
      } catch (Throwable var6) {
         if (var2 != null) {
            try {
               var2.close();
            } catch (Throwable var5) {
               var6.addSuppressed(var5);
            }
         }

         throw var6;
      }

      if (var2 != null) {
         var2.close();
      }

      return var7;
   }, (var0, var1) -> {
      long[] var2 = LongArrayBinaryTagImpl.value(var0);
      int var3 = var2.length;
      var1.writeInt(var3);

      for (int var4 = 0; var4 < var3; var4++) {
         var1.writeLong(var2[var4]);
      }
   });
   public static final BinaryTagType<BinaryTag> LIST_WILDCARD = new BinaryTagType$Impl<>(BinaryTag.class, (byte)127, var0 -> {
      throw new IllegalArgumentException("Unable to read values of placeholder type. This tag type exists only to indicate heterogeneous lists");
   }, (var0, var1) -> {
      throw new IllegalArgumentException("Unable to write values of placeholder type. This tag type exists only to indicate heterogeneous lists");
   });

   private BinaryTagTypes() {
   }
}
