package com.sheldera.practicebot.x;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.Base64.Decoder;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.zip.ZipEntry;

public final class ux {
   static final String dps = nL.h("hrdxjmQIJP+ujSHC2q3L0LhDC1IhtY3PxAdUvg==", -936950149);
   private static final String dpt = nL.h("wXfqIFQkn55j+nPBG5Q=", -1201396297);
   private static final String dpu = nL.h("su4O5Uj2fP0V61S1Up0iPg==", -515603504);
   private static final String dpv = nL.h(
      "wNGOox76bqaWFYe8F//ZDtNyz8o+RlWPMIxZXmpwsI9+eUGUZQ5ETj2kLlqeL3F0l6p5L0XBItiv4N/0LVQiruJAAtApKNo9q5CE7hSGbTg5qOyT36aGhAI7uBUhiGvwPkZ9HtsFnS9wz3Yfg2IyrpNc0NmSXw3ktSAkrTEjJtUwr25Tn27lrU9sgDuubzQLUxSfjcqde1UiPdKkofS4OOj2lDSz02DsGDdKZvzTSI3hv/vSOqp6FJBjpOT3RUwzb8+39CUZFG0aFOO7YnlcaSc5uUqgZYQzQcua8UGUvFIP7SRcDPYXE7TVlDY+T6z4qBlgfy2i9/YXHKX4qnGLVnxS3zgzifdj4a/D7xGAEw3F2My1LrKvkAP42+Ndv3/YcCyWD1aQBJ08BPkBHEIIklFkJ7ftVOIlOd9Bx3pKmm/DQUkRb9kURtDmikLz5n2xV2LjShXdhli4vDBZRbCwNIGp9xOpRem+eX2NGtoPDOY4Jpo/ekYV4p7Zrc7+/UTvS/ksPxZDWwdOSozexC/iVPTQIP8Eak3MgxZqdyVyEd3OcOMeKqKebu0r4VamOe/CB5F/01fwA8Z1HoFsb9E5ZfABWHVp7QMUWW7WGNFrZ1vTpWVHmBtoTRE/4IAWc89HmvWA6vvtRrqN/nKvJK6GOo+rlRtAhwrPN0UQic9rpvNdj5l17EHfTwJc94Jglz71WRmSsWwrpCpkhsYFMBo1CldPdEapkUYiqueP6x6HCzIO6oqr",
      -2088103856
   );
   private static final Decoder dpw = Base64.getUrlDecoder();

   private ux() {
   }

   public static uz j(File var0) {
      return b(var0, dpx);
   }

   static uz b(File var0, String var1) {
      if (var0 != null && var0.isFile()) {
         try {
            uz var8;
            try (JarFile var2 = new JarFile(var0)) {
               JarEntry var3 = var2.getJarEntry(dpz);
               if (var3 == null) {
                  return uz.eM(dpA);
               }

               String var4;
               try (InputStream var5 = var2.getInputStream(var3)) {
                  var4 = new String(var5.readAllBytes(), StandardCharsets.UTF_8);
               }

               uy var15 = eL(var4);
               if (var15 == null) {
                  return uz.eM(dpB);
               }

               if (!b(var15.Op(), var15.signature(), var1)) {
                  return uz.eM(dpC);
               }

               String var6 = Base64.getUrlEncoder().withoutPadding().encodeToString(a(var2));
               if (!MessageDigest.isEqual(var6.getBytes(StandardCharsets.US_ASCII), var15.On().getBytes(StandardCharsets.US_ASCII))) {
                  return uz.eM(dpD);
               }

               String var7 = new String(dpw.decode(var15.Oo()), StandardCharsets.UTF_8);
               if (!var7.matches(dpE)) {
                  return uz.eM(dpF);
               }

               var8 = uz.ak(var6, var7);
            }

            return var8;
         } catch (Exception var13) {
            return uz.eM(dpG);
         }
      } else {
         return uz.eM(dpy);
      }
   }

   static byte[] a(JarFile var0) {
      MessageDigest var1 = MessageDigest.getInstance(dpH);
      ArrayList var2 = new ArrayList();
      Enumeration var3 = var0.entries();

      while (var3.hasMoreElements()) {
         JarEntry var4 = (JarEntry)var3.nextElement();
         if (!var4.isDirectory() && !dpz.equals(var4.getName())) {
            var2.add(var4);
         }
      }

      var2.sort(Comparator.comparing(ZipEntry::getName));

      for (JarEntry var5 : var2) {
         byte[] var6 = var5.getName().getBytes(StandardCharsets.UTF_8);
         MessageDigest var7 = MessageDigest.getInstance(dpH);
         long var8 = 0L;

         try (InputStream var10 = var0.getInputStream(var5)) {
            byte[] var11 = new byte[16384];

            int var12;
            while ((var12 = var10.read(var11)) != -1) {
               var7.update(var11, 0, var12);
               var8 += var12;
            }
         }

         a(var1, var6.length);
         var1.update(var6);
         a(var1, var8);
         var1.update(var7.digest());
      }

      return var1.digest();
   }

   private static uy eL(String var0) {
      String[] var1 = var0.replace(dpI, "").split(dpJ);
      if (var1.length == 5 && dpK.equals(var1[0]) && var1[1].equals(dpL) && var1[2].startsWith(dpM) && var1[3].startsWith(dpN) && var1[4].startsWith(dpO)) {
         String var2 = var1[2].substring(dpM.length());
         String var3 = var1[3].substring(dpN.length());
         String var4 = var1[4].substring(dpO.length());
         if (var2.matches(dpP) && var3.matches(dpQ) && var4.matches(dpR)) {
            String var5 = "PB-INTEGRITY-1\n" + var1[1] + "\n" + var1[2] + "\n" + var1[3] + "\n";
            return new uy(var2, var3, var4, var5);
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static boolean b(String var0, String var1, String var2) {
      try {
         byte[] var3 = Base64.getDecoder().decode(var2.replaceAll(dpS, ""));
         PublicKey var4 = KeyFactory.getInstance(dpT).generatePublic(new X509EncodedKeySpec(var3));
         Signature var5 = Signature.getInstance(dpU);
         var5.initVerify(var4);
         var5.update(var0.getBytes(StandardCharsets.UTF_8));
         return var5.verify(dpw.decode(var1));
      } catch (Exception var6) {
         return false;
      }
   }

   private static void a(MessageDigest var0, int var1) {
      ByteArrayOutputStream var2 = new ByteArrayOutputStream(4);

      try (DataOutputStream var3 = new DataOutputStream(var2)) {
         var3.writeInt(var1);
      }

      var0.update(var2.toByteArray());
   }

   private static void a(MessageDigest var0, long var1) {
      ByteArrayOutputStream var3 = new ByteArrayOutputStream(8);

      try (DataOutputStream var4 = new DataOutputStream(var3)) {
         var4.writeLong(var1);
      }

      var0.update(var3.toByteArray());
   }
}
