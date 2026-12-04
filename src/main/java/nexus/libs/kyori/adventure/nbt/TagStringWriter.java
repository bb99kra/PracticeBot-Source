package nexus.libs.kyori.adventure.nbt;

import java.io.IOException;
import java.io.Writer;
import java.util.Map.Entry;

final class TagStringWriter implements AutoCloseable {
   private final Appendable out;
   private final String indent;
   private int level;
   private boolean needsSeparator;
   private boolean legacy;
   private boolean heterogeneousLists;

   TagStringWriter(Appendable var1, String var2) {
      this.out = var1;
      this.indent = var2;
   }

   public TagStringWriter legacy(boolean var1) {
      this.legacy = var1;
      return this;
   }

   public TagStringWriter heterogeneousLists(boolean var1) {
      this.heterogeneousLists = var1;
      return this;
   }

   public TagStringWriter writeTag(BinaryTag var1) {
      BinaryTagType var2 = var1.type();
      if (var2 == BinaryTagTypes.COMPOUND) {
         return this.writeCompound((CompoundBinaryTag)var1);
      } else if (var2 == BinaryTagTypes.LIST) {
         return this.writeList((ListBinaryTag)var1);
      } else if (var2 == BinaryTagTypes.BYTE_ARRAY) {
         return this.writeByteArray((ByteArrayBinaryTag)var1);
      } else if (var2 == BinaryTagTypes.INT_ARRAY) {
         return this.writeIntArray((IntArrayBinaryTag)var1);
      } else if (var2 == BinaryTagTypes.LONG_ARRAY) {
         return this.writeLongArray((LongArrayBinaryTag)var1);
      } else if (var2 == BinaryTagTypes.STRING) {
         return this.value(((StringBinaryTag)var1).value(), '\u0000');
      } else if (var2 == BinaryTagTypes.BYTE) {
         return this.value(Byte.toString(((ByteBinaryTag)var1).value()), 'b');
      } else if (var2 == BinaryTagTypes.SHORT) {
         return this.value(Short.toString(((ShortBinaryTag)var1).value()), 's');
      } else if (var2 == BinaryTagTypes.INT) {
         return this.value(Integer.toString(((IntBinaryTag)var1).value()), 'i');
      } else if (var2 == BinaryTagTypes.LONG) {
         return this.value(Long.toString(((LongBinaryTag)var1).value()), Character.toUpperCase('l'));
      } else if (var2 == BinaryTagTypes.FLOAT) {
         return this.value(Float.toString(((FloatBinaryTag)var1).value()), 'f');
      } else if (var2 == BinaryTagTypes.DOUBLE) {
         return this.value(Double.toString(((DoubleBinaryTag)var1).value()), 'd');
      } else {
         throw new IOException("Unknown tag type: " + var2);
      }
   }

   private TagStringWriter writeCompound(CompoundBinaryTag var1) {
      this.beginCompound();

      for (Entry var3 : var1) {
         this.key((String)var3.getKey());
         this.writeTag((BinaryTag)var3.getValue());
      }

      this.endCompound();
      return this;
   }

   private TagStringWriter writeList(ListBinaryTag var1) {
      ListBinaryTag var2 = this.heterogeneousLists ? var1.unwrapHeterogeneity() : var1.wrapHeterogeneity();
      this.beginList();
      int var3 = 0;
      boolean var4 = this.prettyPrinting() && this.breakListElement(var2.elementType());

      for (BinaryTag var6 : var2) {
         this.printAndResetSeparator(!var4);
         if (var4) {
            this.newlineIndent();
         }

         if (this.legacy) {
            this.out.append(String.valueOf(var3++));
            this.appendSeparator(':');
         }

         this.writeTag(var6);
      }

      this.endList(var4);
      return this;
   }

   private TagStringWriter writeByteArray(ByteArrayBinaryTag var1) {
      if (this.legacy) {
         throw new IOException("Legacy Mojangson only supports integer arrays!");
      } else {
         this.beginArray('b');
         char var2 = Character.toUpperCase('b');
         byte[] var3 = ByteArrayBinaryTagImpl.value(var1);
         int var4 = 0;

         for (int var5 = var3.length; var4 < var5; var4++) {
            this.printAndResetSeparator(true);
            this.value(Byte.toString(var3[var4]), var2);
         }

         this.endArray();
         return this;
      }
   }

   private TagStringWriter writeIntArray(IntArrayBinaryTag var1) {
      if (this.legacy) {
         this.beginList();
      } else {
         this.beginArray('i');
      }

      int[] var2 = IntArrayBinaryTagImpl.value(var1);
      int var3 = 0;

      for (int var4 = var2.length; var3 < var4; var3++) {
         this.printAndResetSeparator(true);
         this.value(Integer.toString(var2[var3]), 'i');
      }

      this.endArray();
      return this;
   }

   private TagStringWriter writeLongArray(LongArrayBinaryTag var1) {
      if (this.legacy) {
         throw new IOException("Legacy Mojangson only supports integer arrays!");
      } else {
         this.beginArray('l');
         long[] var2 = LongArrayBinaryTagImpl.value(var1);
         int var3 = 0;

         for (int var4 = var2.length; var3 < var4; var3++) {
            this.printAndResetSeparator(true);
            this.value(Long.toString(var2[var3]), 'l');
         }

         this.endArray();
         return this;
      }
   }

   public TagStringWriter beginCompound() {
      this.printAndResetSeparator(false);
      this.level++;
      this.out.append('{');
      return this;
   }

   public TagStringWriter endCompound() {
      this.level--;
      this.newlineIndent();
      this.out.append('}');
      this.needsSeparator = true;
      return this;
   }

   public TagStringWriter key(String var1) {
      this.printAndResetSeparator(false);
      this.newlineIndent();
      this.writeMaybeQuoted(var1, false);
      this.appendSeparator(':');
      return this;
   }

   public TagStringWriter value(String var1, char var2) {
      if (var2 == 0) {
         this.writeMaybeQuoted(var1, true);
      } else {
         this.out.append(var1);
         if (var2 != 'i') {
            this.out.append(var2);
         }
      }

      this.needsSeparator = true;
      return this;
   }

   public TagStringWriter beginList() {
      this.printAndResetSeparator(false);
      this.level++;
      this.out.append('[');
      return this;
   }

   public TagStringWriter endList(boolean var1) {
      this.level--;
      if (var1) {
         this.newlineIndent();
      }

      this.out.append(']');
      this.needsSeparator = true;
      return this;
   }

   private TagStringWriter beginArray(char var1) {
      this.beginList().out.append(Character.toUpperCase(var1)).append(';');
      if (this.prettyPrinting()) {
         this.out.append(' ');
      }

      return this;
   }

   private TagStringWriter endArray() {
      return this.endList(false);
   }

   private void writeMaybeQuoted(String var1, boolean var2) {
      if (!var2) {
         for (int var3 = 0; var3 < var1.length(); var3++) {
            if (!Tokens.id(var1.charAt(var3))) {
               var2 = true;
               break;
            }
         }
      }

      if (var2) {
         this.out.append('"');
         this.out.append(escape(var1, '"'));
         this.out.append('"');
      } else {
         this.out.append(var1);
      }
   }

   private static String escape(String var0, char var1) {
      StringBuilder var2 = new StringBuilder(var0.length());

      for (int var3 = 0; var3 < var0.length(); var3++) {
         char var4 = var0.charAt(var3);
         if (var4 == var1 || var4 == '\\') {
            var2.append('\\');
         }

         var2.append(var4);
      }

      return var2.toString();
   }

   private void printAndResetSeparator(boolean var1) {
      if (this.needsSeparator) {
         this.out.append(',');
         if (var1 && this.prettyPrinting()) {
            this.out.append(' ');
         }

         this.needsSeparator = false;
      }
   }

   private boolean breakListElement(BinaryTagType<?> var1) {
      return var1 == BinaryTagTypes.COMPOUND
         || var1 == BinaryTagTypes.LIST
         || var1 == BinaryTagTypes.BYTE_ARRAY
         || var1 == BinaryTagTypes.INT_ARRAY
         || var1 == BinaryTagTypes.LONG_ARRAY;
   }

   private boolean prettyPrinting() {
      return this.indent.length() > 0;
   }

   private void newlineIndent() {
      if (this.prettyPrinting()) {
         this.out.append(Tokens.NEWLINE);

         for (int var1 = 0; var1 < this.level; var1++) {
            this.out.append(this.indent);
         }
      }
   }

   private Appendable appendSeparator(char var1) {
      this.out.append(var1);
      if (this.prettyPrinting()) {
         this.out.append(' ');
      }

      return this.out;
   }

   @Override
   public void close() {
      if (this.level != 0) {
         throw new IllegalStateException("Document finished with unbalanced start and end objects");
      } else {
         if (this.out instanceof Writer) {
            ((Writer)this.out).flush();
         }
      }
   }
}
