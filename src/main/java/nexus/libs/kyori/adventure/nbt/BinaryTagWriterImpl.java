package nexus.libs.kyori.adventure.nbt;

import java.io.BufferedOutputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map.Entry;
import org.jetbrains.annotations.NotNull;

final class BinaryTagWriterImpl implements BinaryTagIO$Writer {
   static final BinaryTagIO$Writer INSTANCE = new BinaryTagWriterImpl();

   @Override
   public void write(@NotNull CompoundBinaryTag var1, @NotNull Path var2, BinaryTagIO$Compression var3) {
      OutputStream var4 = Files.newOutputStream(var2);

      try {
         this.write(var1, var4, var3);
      } catch (Throwable var8) {
         if (var4 != null) {
            try {
               var4.close();
            } catch (Throwable var7) {
               var8.addSuppressed(var7);
            }
         }

         throw var8;
      }

      if (var4 != null) {
         var4.close();
      }
   }

   @Override
   public void write(@NotNull CompoundBinaryTag var1, @NotNull OutputStream var2, BinaryTagIO$Compression var3) {
      DataOutputStream var4 = new DataOutputStream(new BufferedOutputStream(var3.compress(IOStreamUtil.closeShield(var2))));

      try {
         this.write(var1, var4);
      } catch (Throwable var8) {
         try {
            var4.close();
         } catch (Throwable var7) {
            var8.addSuppressed(var7);
         }

         throw var8;
      }

      var4.close();
   }

   @Override
   public void write(@NotNull CompoundBinaryTag var1, @NotNull DataOutput var2) {
      this.write(var1, var2, true);
   }

   private void write(@NotNull CompoundBinaryTag var1, @NotNull DataOutput var2, boolean var3) {
      var2.writeByte(BinaryTagTypes.COMPOUND.id());
      if (var3) {
         var2.writeUTF("");
      }

      BinaryTagTypes.COMPOUND.write(var1, var2);
   }

   @Override
   public void writeNameless(@NotNull CompoundBinaryTag var1, @NotNull Path var2, BinaryTagIO$Compression var3) {
      OutputStream var4 = Files.newOutputStream(var2);

      try {
         this.writeNameless(var1, var4, var3);
      } catch (Throwable var8) {
         if (var4 != null) {
            try {
               var4.close();
            } catch (Throwable var7) {
               var8.addSuppressed(var7);
            }
         }

         throw var8;
      }

      if (var4 != null) {
         var4.close();
      }
   }

   @Override
   public void writeNameless(@NotNull CompoundBinaryTag var1, @NotNull OutputStream var2, BinaryTagIO$Compression var3) {
      DataOutputStream var4 = new DataOutputStream(new BufferedOutputStream(var3.compress(IOStreamUtil.closeShield(var2))));

      try {
         this.writeNameless(var1, var4);
      } catch (Throwable var8) {
         try {
            var4.close();
         } catch (Throwable var7) {
            var8.addSuppressed(var7);
         }

         throw var8;
      }

      var4.close();
   }

   @Override
   public void writeNameless(@NotNull CompoundBinaryTag var1, @NotNull DataOutput var2) {
      this.write(var1, var2, false);
   }

   @Override
   public void writeNamed(Entry<String, CompoundBinaryTag> var1, @NotNull Path var2, BinaryTagIO$Compression var3) {
      OutputStream var4 = Files.newOutputStream(var2);

      try {
         this.writeNamed(var1, var4, var3);
      } catch (Throwable var8) {
         if (var4 != null) {
            try {
               var4.close();
            } catch (Throwable var7) {
               var8.addSuppressed(var7);
            }
         }

         throw var8;
      }

      if (var4 != null) {
         var4.close();
      }
   }

   @Override
   public void writeNamed(Entry<String, CompoundBinaryTag> var1, @NotNull OutputStream var2, BinaryTagIO$Compression var3) {
      DataOutputStream var4 = new DataOutputStream(new BufferedOutputStream(var3.compress(IOStreamUtil.closeShield(var2))));

      try {
         this.writeNamed(var1, var4);
      } catch (Throwable var8) {
         try {
            var4.close();
         } catch (Throwable var7) {
            var8.addSuppressed(var7);
         }

         throw var8;
      }

      var4.close();
   }

   @Override
   public void writeNamed(Entry<String, CompoundBinaryTag> var1, @NotNull DataOutput var2) {
      var2.writeByte(BinaryTagTypes.COMPOUND.id());
      var2.writeUTF((String)var1.getKey());
      BinaryTagTypes.COMPOUND.write((CompoundBinaryTag)var1.getValue(), var2);
   }
}
