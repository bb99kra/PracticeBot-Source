package nexus.libs.kyori.adventure.nbt;

import java.io.BufferedInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.Map.Entry;
import org.jetbrains.annotations.NotNull;

final class BinaryTagReaderImpl implements BinaryTagIO$Reader {
   private final long maxBytes;
   static final BinaryTagIO$Reader UNLIMITED = new BinaryTagReaderImpl(-1L);
   static final BinaryTagIO$Reader DEFAULT_LIMIT = new BinaryTagReaderImpl(131082L);

   BinaryTagReaderImpl(long var1) {
      this.maxBytes = var1;
   }

   @NotNull
   @Override
   public CompoundBinaryTag read(@NotNull Path var1, BinaryTagIO$Compression var2) {
      InputStream var3 = Files.newInputStream(var1);

      CompoundBinaryTag var4;
      try {
         var4 = this.read(var3, var2);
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

      return var4;
   }

   @NotNull
   @Override
   public CompoundBinaryTag read(@NotNull InputStream var1, BinaryTagIO$Compression var2) {
      DataInputStream var3 = new DataInputStream(new BufferedInputStream(var2.decompress(IOStreamUtil.closeShield(var1))));

      CompoundBinaryTag var4;
      try {
         var4 = this.read(var3);
      } catch (Throwable var7) {
         try {
            var3.close();
         } catch (Throwable var6) {
            var7.addSuppressed(var6);
         }

         throw var7;
      }

      var3.close();
      return var4;
   }

   @NotNull
   @Override
   public CompoundBinaryTag read(@NotNull DataInput var1) {
      return this.read(var1, true);
   }

   @NotNull
   private CompoundBinaryTag read(@NotNull DataInput var1, boolean var2) {
      if (!(var1 instanceof TrackingDataInput)) {
         var1 = new TrackingDataInput((DataInput)var1, this.maxBytes);
      }

      BinaryTagType var3 = BinaryTagType.binaryTagType(var1.readByte());
      requireCompound(var3);
      if (var2) {
         var1.skipBytes(var1.readUnsignedShort());
      }

      return BinaryTagTypes.COMPOUND.read((DataInput)var1);
   }

   @NotNull
   @Override
   public CompoundBinaryTag readNameless(@NotNull Path var1, BinaryTagIO$Compression var2) {
      InputStream var3 = Files.newInputStream(var1);

      CompoundBinaryTag var4;
      try {
         var4 = this.readNameless(var3, var2);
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

      return var4;
   }

   @NotNull
   @Override
   public CompoundBinaryTag readNameless(@NotNull InputStream var1, BinaryTagIO$Compression var2) {
      DataInputStream var3 = new DataInputStream(new BufferedInputStream(var2.decompress(IOStreamUtil.closeShield(var1))));

      CompoundBinaryTag var4;
      try {
         var4 = this.readNameless(var3);
      } catch (Throwable var7) {
         try {
            var3.close();
         } catch (Throwable var6) {
            var7.addSuppressed(var6);
         }

         throw var7;
      }

      var3.close();
      return var4;
   }

   @NotNull
   @Override
   public CompoundBinaryTag readNameless(@NotNull DataInput var1) {
      return this.read(var1, false);
   }

   @Override
   public Entry<String, CompoundBinaryTag> readNamed(@NotNull Path var1, BinaryTagIO$Compression var2) {
      InputStream var3 = Files.newInputStream(var1);

      Entry var4;
      try {
         var4 = this.readNamed(var3, var2);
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

      return var4;
   }

   @Override
   public Entry<String, CompoundBinaryTag> readNamed(@NotNull InputStream var1, BinaryTagIO$Compression var2) {
      DataInputStream var3 = new DataInputStream(new BufferedInputStream(var2.decompress(IOStreamUtil.closeShield(var1))));

      Entry var4;
      try {
         var4 = this.readNamed(var3);
      } catch (Throwable var7) {
         try {
            var3.close();
         } catch (Throwable var6) {
            var7.addSuppressed(var6);
         }

         throw var7;
      }

      var3.close();
      return var4;
   }

   @Override
   public Entry<String, CompoundBinaryTag> readNamed(@NotNull DataInput var1) {
      BinaryTagType var2 = BinaryTagType.binaryTagType(var1.readByte());
      requireCompound(var2);
      String var3 = var1.readUTF();
      return new SimpleImmutableEntry<>(var3, BinaryTagTypes.COMPOUND.read(var1));
   }

   private static void requireCompound(BinaryTagType<? extends BinaryTag> var0) {
      if (var0 != BinaryTagTypes.COMPOUND) {
         throw new IOException(String.format("Expected root tag to be a %s, was %s", BinaryTagTypes.COMPOUND, var0));
      }
   }
}
