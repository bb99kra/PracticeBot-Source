package nexus.libs.kyori.adventure.nbt;

import java.util.ArrayList;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.IntStream.Builder;
import org.jetbrains.annotations.Nullable;

final class TagStringReader {
   private static final int MAX_DEPTH = 512;
   private static final int HEX_RADIX = 16;
   private static final int BINARY_RADIX = 2;
   private static final int DECIMAL_RADIX = 10;
   private static final byte[] EMPTY_BYTE_ARRAY = new byte[0];
   private static final int[] EMPTY_INT_ARRAY = new int[0];
   private static final long[] EMPTY_LONG_ARRAY = new long[0];
   private final CharBuffer buffer;
   private boolean acceptLegacy;
   private boolean acceptHeterogeneousLists;
   private int depth;

   TagStringReader(CharBuffer var1) {
      this.buffer = var1;
   }

   public CompoundBinaryTag compound() {
      this.buffer.expect('{');
      if (this.buffer.takeIf('}')) {
         return CompoundBinaryTag.empty();
      } else {
         CompoundBinaryTag$Builder var1 = CompoundBinaryTag.builder();

         while (this.buffer.hasMore()) {
            var1.put(this.key(), this.tag());
            if (this.separatorOrCompleteWith('}')) {
               return var1.build();
            }
         }

         throw this.buffer.makeError("Unterminated compound tag!");
      }
   }

   public ListBinaryTag list() {
      ListBinaryTag$Builder var1 = this.acceptHeterogeneousLists ? ListBinaryTag.heterogeneousListBinaryTag() : ListBinaryTag.builder();
      this.buffer.expect('[');
      boolean var2 = this.acceptLegacy && this.buffer.peek() == '0' && this.buffer.peek(1) == ':';
      if (!var2 && this.buffer.takeIf(']')) {
         return ListBinaryTag.empty();
      } else {
         while (this.buffer.hasMore()) {
            if (var2) {
               this.buffer.takeUntil(':');
            }

            BinaryTag var3 = this.tag();
            var1.add(var3);
            if (this.separatorOrCompleteWith(']')) {
               return var1.build();
            }
         }

         throw this.buffer.makeError("Reached end of file without end of list tag!");
      }
   }

   public BinaryTag array(char var1) {
      this.buffer.expect('[').expect(var1).expect(';');
      var1 = Character.toLowerCase(var1);
      if (var1 == 'b') {
         return ByteArrayBinaryTag.byteArrayBinaryTag(this.byteArray());
      } else if (var1 == 'i') {
         return IntArrayBinaryTag.intArrayBinaryTag(this.intArray());
      } else if (var1 == 'l') {
         return LongArrayBinaryTag.longArrayBinaryTag(this.longArray());
      } else {
         throw this.buffer.makeError("Type " + var1 + " is not a valid element type in an array!");
      }
   }

   private byte[] byteArray() {
      if (this.buffer.takeIf(']')) {
         return EMPTY_BYTE_ARRAY;
      } else {
         ArrayList var1 = new ArrayList();

         while (this.buffer.hasMore()) {
            CharSequence var2 = this.buffer.skipWhitespace().takeUntil('b');

            try {
               var1.add(Byte.valueOf(var2.toString()));
            } catch (NumberFormatException var5) {
               throw this.buffer.makeError("All elements of a byte array must be bytes!");
            }

            if (this.separatorOrCompleteWith(']')) {
               byte[] var3 = new byte[var1.size()];

               for (int var4 = 0; var4 < var1.size(); var4++) {
                  var3[var4] = (Byte)var1.get(var4);
               }

               return var3;
            }
         }

         throw this.buffer.makeError("Reached end of document without array close");
      }
   }

   private int[] intArray() {
      if (this.buffer.takeIf(']')) {
         return EMPTY_INT_ARRAY;
      } else {
         Builder var1 = IntStream.builder();

         while (this.buffer.hasMore()) {
            BinaryTag var2 = this.tag();
            if (!(var2 instanceof IntBinaryTag)) {
               throw this.buffer.makeError("All elements of an int array must be ints!");
            }

            var1.add(((IntBinaryTag)var2).intValue());
            if (this.separatorOrCompleteWith(']')) {
               return var1.build().toArray();
            }
         }

         throw this.buffer.makeError("Reached end of document without array close");
      }
   }

   private long[] longArray() {
      if (this.buffer.takeIf(']')) {
         return EMPTY_LONG_ARRAY;
      } else {
         java.util.stream.LongStream.Builder var1 = LongStream.builder();

         while (this.buffer.hasMore()) {
            CharSequence var2 = this.buffer.skipWhitespace().takeUntil('l');

            try {
               var1.add(Long.parseLong(var2.toString()));
            } catch (NumberFormatException var4) {
               throw this.buffer.makeError("All elements of a long array must be longs!");
            }

            if (this.separatorOrCompleteWith(']')) {
               return var1.build().toArray();
            }
         }

         throw this.buffer.makeError("Reached end of document without array close");
      }
   }

   public String key() {
      this.buffer.skipWhitespace();
      char var1 = this.buffer.peek();

      String var8;
      try {
         if (var1 == '\'' || var1 == '"') {
            return unescape(this.buffer.takeUntil(this.buffer.take()).toString());
         }

         StringBuilder var2 = new StringBuilder();

         while (this.buffer.hasMore()) {
            char var3 = this.buffer.peek();
            if (!Tokens.id(var3)) {
               if (!this.acceptLegacy) {
                  break;
               }

               if (var3 == '\\') {
                  this.buffer.take();
               } else {
                  if (var3 == ':') {
                     break;
                  }

                  var2.append(this.buffer.take());
               }
            } else {
               var2.append(this.buffer.take());
            }
         }

         var8 = var2.toString();
      } finally {
         this.buffer.expect(':');
      }

      return var8;
   }

   public BinaryTag tag() {
      if (this.depth++ > 512) {
         throw this.buffer.makeError("Exceeded maximum allowed depth of 512 when reading tag");
      } else {
         try {
            char var1 = this.buffer.skipWhitespace().peek();
            switch (var1) {
               case '"':
               case '\'':
                  this.buffer.advance();
                  return StringBinaryTag.stringBinaryTag(unescape(this.buffer.takeUntil(var1).toString()));
               case '[':
                  if (!this.buffer.hasMore(2) || this.buffer.peek(2) != ';') {
                     return this.list();
                  }

                  return this.array(this.buffer.peek(1));
               case '{':
                  return this.compound();
               default:
                  return this.scalar();
            }
         } finally {
            this.depth--;
         }
      }
   }

   private BinaryTag scalar() {
      StringBuilder var1 = new StringBuilder();

      while (this.buffer.hasMore()) {
         char var2 = this.buffer.peek();
         if (var2 == '\\') {
            this.buffer.advance();
            var2 = this.buffer.take();
         } else {
            if (!Tokens.id(var2)) {
               break;
            }

            this.buffer.advance();
         }

         var1.append(var2);
      }

      if (var1.length() == 0) {
         throw this.buffer.makeError("Expected a value but got nothing");
      } else {
         String var15 = var1.toString();
         int var3 = this.extractRadix(var1, var15);
         if (var1.length() == 0) {
            throw this.buffer.makeError("Input is a radix, not a number");
         } else {
            char var4 = var1.charAt(var1.length() - 1);
            boolean var5 = false;
            boolean var6 = var3 != 16;
            if (var1.length() > 2) {
               char var7 = var1.charAt(var1.length() - 2);
               if (var7 == 's' || var7 == 'u') {
                  var5 = true;
                  var6 = var7 == 's';
                  var1.deleteCharAt(var1.length() - 2);
               }
            }

            boolean var16 = false;
            char var8 = 'i';
            if (Tokens.numericType(var4) && (var5 || var3 != 16)) {
               var16 = true;
               var8 = Character.toLowerCase(var4);
               var1.deleteCharAt(var1.length() - 1);
            }

            if (var6 || var8 != 'f' && var8 != 'd') {
               String var9 = var1.toString().replace("_", "");
               if (var16) {
                  try {
                     NumberBinaryTag var10 = this.parseNumberTag(var9, var8, var3, var6);
                     if (var10 != null) {
                        return var10;
                     }
                  } catch (NumberFormatException var12) {
                  }
               } else {
                  try {
                     return IntBinaryTag.intBinaryTag(this.parseInt(var9, var3, var6));
                  } catch (NumberFormatException var14) {
                     if (var9.indexOf(46) != -1) {
                        try {
                           return DoubleBinaryTag.doubleBinaryTag(Double.parseDouble(var9));
                        } catch (NumberFormatException var13) {
                        }
                     }
                  }
               }

               if (var15.equalsIgnoreCase("true")) {
                  return ByteBinaryTag.ONE;
               } else {
                  return (BinaryTag)(var15.equalsIgnoreCase("false") ? ByteBinaryTag.ZERO : StringBinaryTag.stringBinaryTag(var15));
               }
            } else {
               throw this.buffer.makeError("Cannot create unsigned floating point numbers");
            }
         }
      }
   }

   private int extractRadix(StringBuilder var1, String var2) {
      byte var3 = 0;
      char var5 = var1.charAt(0);
      if (var5 == '+' || var5 == '-') {
         var3 = 1;
      }

      int var6 = 2 + var3;
      byte var4;
      if (var2.length() <= var6 || !var2.startsWith("0b", var3) && !var2.startsWith("0B", var3)) {
         if (!var2.startsWith("0x", var3) && !var2.startsWith("0X", var3)) {
            var4 = 10;
         } else {
            var4 = 16;
         }
      } else {
         var4 = 2;
      }

      if (var4 != 10) {
         var1.delete(var3, var6);
      }

      return var4;
   }

   @Nullable
   private NumberBinaryTag parseNumberTag(String var1, char var2, int var3, boolean var4) {
      switch (var2) {
         case 'b':
            return ByteBinaryTag.byteBinaryTag(this.parseByte(var1, var3, var4));
         case 'c':
         case 'e':
         case 'g':
         case 'h':
         case 'j':
         case 'k':
         case 'm':
         case 'n':
         case 'o':
         case 'p':
         case 'q':
         case 'r':
         default:
            break;
         case 'd':
            double var6 = Double.parseDouble(var1);
            if (Double.isFinite(var6)) {
               return DoubleBinaryTag.doubleBinaryTag(var6);
            }
            break;
         case 'f':
            float var5 = Float.parseFloat(var1);
            if (Float.isFinite(var5)) {
               return FloatBinaryTag.floatBinaryTag(var5);
            }
            break;
         case 'i':
            return IntBinaryTag.intBinaryTag(this.parseInt(var1, var3, var4));
         case 'l':
            return LongBinaryTag.longBinaryTag(this.parseLong(var1, var3, var4));
         case 's':
            return ShortBinaryTag.shortBinaryTag(this.parseShort(var1, var3, var4));
      }

      return null;
   }

   private byte parseByte(String var1, int var2, boolean var3) {
      if (var3) {
         return Byte.parseByte(var1, var2);
      } else {
         int var4 = Integer.parseInt(var1, var2);
         if (var4 >> 8 == 0) {
            return (byte)var4;
         } else {
            throw new NumberFormatException();
         }
      }
   }

   private short parseShort(String var1, int var2, boolean var3) {
      if (var3) {
         return Short.parseShort(var1, var2);
      } else {
         int var4 = Integer.parseInt(var1, var2);
         if (var4 >> 16 == 0) {
            return (short)var4;
         } else {
            throw new NumberFormatException();
         }
      }
   }

   private int parseInt(String var1, int var2, boolean var3) {
      return var3 ? Integer.parseInt(var1, var2) : Integer.parseUnsignedInt(var1, var2);
   }

   private long parseLong(String var1, int var2, boolean var3) {
      return var3 ? Long.parseLong(var1, var2) : Long.parseUnsignedLong(var1, var2);
   }

   private boolean separatorOrCompleteWith(char var1) {
      if (this.buffer.takeIf(var1)) {
         return true;
      } else {
         this.buffer.expect(',');
         return this.buffer.takeIf(var1);
      }
   }

   private static String unescape(String var0) {
      int var1 = var0.indexOf(92);
      if (var1 == -1) {
         return var0;
      } else {
         int var2 = 0;
         StringBuilder var3 = new StringBuilder(var0.length());

         do {
            var3.append(var0, var2, var1);
            var2 = var1 + 1;
         } while ((var1 = var0.indexOf(92, var2 + 1)) != -1);

         var3.append(var0.substring(var2));
         return var3.toString();
      }
   }

   public void legacy(boolean var1) {
      this.acceptLegacy = var1;
   }

   public void heterogeneousLists(boolean var1) {
      this.acceptHeterogeneousLists = var1;
   }
}
