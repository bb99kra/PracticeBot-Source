package com.sheldera.practicebot.x;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

final class nW {
   static final String cpI = nL.h("xdotetHRTQ==", -1300093065);
   static final String cpJ = nL.h("cndyMAS2c84=", 665790904);
   private static final int cpK = 512;
   private static final int cpL = 4096;

   private nW() {
   }

   static String c(String var0, String var1, String var2) {
      String var3 = nP.normalize(var0);
      String var4 = var1 == null ? "" : var1.trim().toLowerCase();
      String var5 = var2 == null ? "" : var2.trim();
      if (!var3.matches(cpM)) {
         throw new IllegalArgumentException(cpN);
      } else if (!var4.matches(cpO)) {
         throw new IllegalArgumentException(cpP);
      } else if (!var5.matches(cpQ)) {
         throw new IllegalArgumentException(cpR);
      } else {
         String var6 = "PB2REQ|" + var3 + "|" + var4 + "|" + var5;
         return "PBREQ1." + Base64.getUrlEncoder().withoutPadding().encodeToString(var6.getBytes(StandardCharsets.UTF_8));
      }
   }

   static nX cI(String var0) {
      String var1 = var0 == null ? "" : var0.trim();
      if (var1.startsWith(cpS) && var1.length() <= 512) {
         try {
            String var2 = new String(Base64.getUrlDecoder().decode(var1.substring(cpS.length())), StandardCharsets.UTF_8);
            String[] var3 = var2.split(cpU, -1);
            if (var3.length == 4 && cpV.equals(var3[0])) {
               c(var3[1], var3[2], var3[3]);
               return new nX(var3[1], var3[2], var3[3]);
            } else {
               throw new IllegalArgumentException(cpW);
            }
         } catch (IllegalArgumentException var4) {
            throw var4;
         } catch (Exception var5) {
            throw new IllegalArgumentException(cpT, var5);
         }
      } else {
         throw new IllegalArgumentException(cpT);
      }
   }

   static String cJ(String var0) {
      String var1 = var0 == null ? "" : var0.trim();
      if (var1.length() > 4096) {
         throw new IllegalArgumentException(cpX);
      } else {
         String[] var2 = var1.split(cpY, -1);
         if (var2.length == 4 && cpZ.equals(var2[0])) {
            String var3 = var2[1];
            if (!var3.matches(cqb)) {
               throw new IllegalArgumentException(cqc);
            } else {
               try {
                  byte[] var4 = Base64.getUrlDecoder().decode(var2[2]);
                  byte[] var5 = Base64.getUrlDecoder().decode(var2[3]);
                  if (var4.length != 0 && var4.length <= 1024 && var5.length >= 128 && var5.length <= 1024) {
                     String var6 = new String(var4, StandardCharsets.UTF_8);
                     String var7 = Base64.getEncoder().encodeToString(var5);
                     return "{\"valid\":true,\"keyId\":\"" + cD(var3) + "\",\"payloadV2\":\"" + cD(var6) + "\",\"signatureV2\":\"" + var7 + "\"}";
                  } else {
                     throw new IllegalArgumentException(cqd);
                  }
               } catch (IllegalArgumentException var8) {
                  throw var8;
               } catch (Exception var9) {
                  throw new IllegalArgumentException(cqa, var9);
               }
            }
         } else {
            throw new IllegalArgumentException(cqa);
         }
      }
   }

   private static String cD(String var0) {
      return var0.replace(cqe, cqf).replace(cqg, cqh);
   }
}
