package nexus.libs.kyori.adventure.nbt;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Path;
import org.jetbrains.annotations.NotNull;

public final class BinaryTagIO {
   private BinaryTagIO() {
   }

   @NotNull
   public static BinaryTagIO$Reader unlimitedReader() {
      return BinaryTagReaderImpl.UNLIMITED;
   }

   @NotNull
   public static BinaryTagIO$Reader reader() {
      return BinaryTagReaderImpl.DEFAULT_LIMIT;
   }

   @NotNull
   public static BinaryTagIO$Reader reader(long var0) {
      if (var0 <= 0L) {
         throw new IllegalArgumentException("The size limit must be greater than zero");
      } else {
         return new BinaryTagReaderImpl(var0);
      }
   }

   @NotNull
   public static BinaryTagIO$Writer writer() {
      return BinaryTagWriterImpl.INSTANCE;
   }

   @Deprecated
   @NotNull
   public static CompoundBinaryTag readPath(@NotNull Path var0) {
      return reader().read(var0);
   }

   @Deprecated
   @NotNull
   public static CompoundBinaryTag readInputStream(@NotNull InputStream var0) {
      return reader().read(var0);
   }

   @Deprecated
   @NotNull
   public static CompoundBinaryTag readCompressedPath(@NotNull Path var0) {
      return reader().read(var0, BinaryTagIO$Compression.GZIP);
   }

   @Deprecated
   @NotNull
   public static CompoundBinaryTag readCompressedInputStream(@NotNull InputStream var0) {
      return reader().read(var0, BinaryTagIO$Compression.GZIP);
   }

   @Deprecated
   @NotNull
   public static CompoundBinaryTag readDataInput(@NotNull DataInput var0) {
      return reader().read(var0);
   }

   @Deprecated
   public static void writePath(@NotNull CompoundBinaryTag var0, @NotNull Path var1) {
      writer().write(var0, var1);
   }

   @Deprecated
   public static void writeOutputStream(@NotNull CompoundBinaryTag var0, @NotNull OutputStream var1) {
      writer().write(var0, var1);
   }

   @Deprecated
   public static void writeCompressedPath(@NotNull CompoundBinaryTag var0, @NotNull Path var1) {
      writer().write(var0, var1, BinaryTagIO$Compression.GZIP);
   }

   @Deprecated
   public static void writeCompressedOutputStream(@NotNull CompoundBinaryTag var0, @NotNull OutputStream var1) {
      writer().write(var0, var1, BinaryTagIO$Compression.GZIP);
   }

   @Deprecated
   public static void writeDataOutput(@NotNull CompoundBinaryTag var0, @NotNull DataOutput var1) {
      writer().write(var0, var1);
   }

   static {
      BinaryTagTypes.COMPOUND.id();
   }
}
