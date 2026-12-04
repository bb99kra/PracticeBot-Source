package com.sheldera.practicebot.x;

import java.util.Arrays;
import java.util.stream.Collectors;

public class fZ {
   private StringBuilder builder = new StringBuilder();
   private boolean hasAtLeastOneField = false;

   public fZ() {
      this.builder.append(aQe);
   }

   public fZ g(String var1, int var2) {
      this.appendFieldUnescaped(var1, String.valueOf(var2));
      return this;
   }

   public fZ a(String var1, int[] var2) {
      if (var2 == null) {
         throw new IllegalArgumentException(aQf);
      } else {
         String var3 = Arrays.stream(var2).mapToObj(String::valueOf).collect(Collectors.joining(aQg));
         this.appendFieldUnescaped(var1, aQh + var3 + aQi);
         return this;
      }
   }

   public fZ a(String var1, ga var2) {
      if (var2 == null) {
         throw new IllegalArgumentException(aQj);
      } else {
         this.appendFieldUnescaped(var1, var2.toString());
         return this;
      }
   }

   public fZ a(String var1, ga[] var2) {
      if (var2 == null) {
         throw new IllegalArgumentException(aQf);
      } else {
         String var3 = Arrays.stream(var2).map(ga::toString).collect(Collectors.joining(aQg));
         this.appendFieldUnescaped(var1, aQh + var3 + aQi);
         return this;
      }
   }

   public fZ s(String var1, String var2) {
      if (var2 == null) {
         throw new IllegalArgumentException(aQk);
      } else {
         this.appendFieldUnescaped(var1, aQl + escape(var2) + aQl);
         return this;
      }
   }

   public fZ a(String var1, String[] var2) {
      if (var2 == null) {
         throw new IllegalArgumentException(aQf);
      } else {
         String var3 = Arrays.stream(var2).map(var0 -> aQl + escape(var0) + aQl).collect(Collectors.joining(aQg));
         this.appendFieldUnescaped(var1, aQh + var3 + aQi);
         return this;
      }
   }

   private void appendFieldUnescaped(String var1, String var2) {
      if (this.builder == null) {
         throw new IllegalStateException(aQm);
      } else if (var1 == null) {
         throw new IllegalArgumentException(aQn);
      } else {
         if (this.hasAtLeastOneField) {
            this.builder.append(aQg);
         }

         this.builder.append(aQl).append(escape(var1)).append(aQo).append(var2);
         this.hasAtLeastOneField = true;
      }
   }

   public fZ aD(String var1) {
      this.appendFieldUnescaped(var1, aQp);
      return this;
   }

   public ga oV() {
      if (this.builder == null) {
         throw new IllegalStateException(aQm);
      } else {
         ga var1 = new ga(this.builder.append(aQq).toString());
         this.builder = null;
         return var1;
      }
   }

   private static String escape(String var0) {
      StringBuilder var1 = new StringBuilder();

      for (int var2 = 0; var2 < var0.length(); var2++) {
         char var3 = var0.charAt(var2);
         if (var3 == '"') {
            var1.append(aQr);
         } else if (var3 == '\\') {
            var1.append(aQs);
         } else if (var3 <= 15) {
            var1.append(aQt).append(Integer.toHexString(var3));
         } else if (var3 <= 31) {
            var1.append(aQu).append(Integer.toHexString(var3));
         } else {
            var1.append(var3);
         }
      }

      return var1.toString();
   }
}
