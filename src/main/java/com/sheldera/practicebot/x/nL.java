package com.sheldera.practicebot.x;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public final class nL {
   private static final byte[] caq = new byte[]{45, 113, 6, 74, 85, 25, 99, 15, 52, 108, 34, 94, 122, 19, 72, 1};
   private static final byte[] car = new byte[]{-45, 78, 88, 82, 1};
   private static final int cas = 12;

   private nL() {
   }

   public static String h(String var0, int var1) {
      byte[] var2 = Base64.getDecoder().decode(var0);
      b(var2, var1);
      return new String(var2, StandardCharsets.UTF_8);
   }

   public static InputStream a(InputStream var0) {
      if (var0 == null) {
         return null;
      } else {
         InputStream var2 = var0;

         byte[] var1;
         try {
            var1 = var0.readAllBytes();
         } catch (Throwable var7) {
            if (var0 != null) {
               try {
                  var2.close();
               } catch (Throwable var5) {
                  var7.addSuppressed(var5);
               }
            }

            throw var7;
         }

         if (var0 != null) {
            var0.close();
         }

         if (!d(var1)) {
            return new ByteArrayInputStream(var1);
         } else {
            try {
               byte[] var8 = Arrays.copyOfRange(var1, car.length, car.length + 12);
               byte[] var3 = Arrays.copyOfRange(var1, car.length + 12, var1.length);
               Cipher var4 = Cipher.getInstance("AES/GCM/NoPadding");
               var4.init(2, new SecretKeySpec(caq, "AES"), new GCMParameterSpec(128, var8));
               return new ByteArrayInputStream(var4.doFinal(var3));
            } catch (GeneralSecurityException var6) {
               throw new IOException("Invalid protected resource", var6);
            }
         }
      }
   }

   private static void b(byte[] var0, int var1) {
      int var2 = var1;

      for (int var3 = 0; var3 < var0.length; var3++) {
         int var4 = var2 ^ var2 << 13;
         int var5 = var4 ^ var4 >>> 17;
         var2 = var5 ^ var5 << 5;
         var0[var3] ^= (byte)(var2 ^ var2 >>> 8 ^ var2 >>> 16 ^ var2 >>> 24);
      }
   }

   private static boolean d(byte[] var0) {
      if (var0.length < car.length + 12 + 16) {
         return false;
      } else {
         for (int var1 = 0; var1 < car.length; var1++) {
            if (var0[var1] != car[var1]) {
               return false;
            }
         }

         return true;
      }
   }
}
