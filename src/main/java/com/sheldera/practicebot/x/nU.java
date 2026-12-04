package com.sheldera.practicebot.x;

import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.time.Instant;
import java.time.format.DateTimeParseException;
import java.util.Base64;

final class nU {
   private static final long coZ = 300L;

   private nU() {
   }

   static nV a(String var0, String var1, String var2, String var3, long var4, String var6, String var7, String var8, String var9, long var10) {
      try {
         if (!cG(var0)) {
            String var27 = x(var0, cpa);
            return nV.cH(var27 != null ? var27 : cpb);
         } else {
            String var12 = x(var0, cpc);
            String var13 = x(var0, cpd);
            String var14 = x(var0, cpe);
            if (var13 == null || var14 == null) {
               return nV.cH(cpf);
            } else if (!var8.equals(var12)) {
               return nV.cH(cpg);
            } else if (!b(var14, var13, var9)) {
               return nV.cH(cph);
            } else {
               String[] var15 = var14.split(cpi, -1);
               boolean var16 = cpj.equals(var1);
               int var17 = var16 ? 9 : 7;
               if (var15.length == var17 && cpk.equals(var15[0]) && var1.equals(var15[1])) {
                  if (!var15[2].equals(var2)) {
                     return nV.cH(cpm);
                  } else {
                     byte var18;
                     byte var19;
                     byte var20;
                     byte var21;
                     if (var16) {
                        if (var15[3].isBlank()) {
                           return nV.cH(cpn);
                        }

                        if (!var15[4].isBlank() && d(var15[4], var10)) {
                           return nV.cH(cpo);
                        }

                        var18 = 5;
                        var19 = 6;
                        var20 = 7;
                        var21 = 8;
                     } else {
                        var21 = 3;
                        var18 = 4;
                        var19 = 5;
                        var20 = 6;
                     }

                     if (!var15[var21].equals(var7)) {
                        return nV.cH(cpp);
                     } else {
                        boolean var22 = !var16 && cpq.equals(var15[var20]);
                        if (!var22 && !var15[var20].equals(var6)) {
                           return nV.cH(cpr);
                        } else {
                           long var23 = e(var15[var18], -1L);
                           if (var23 <= 0L) {
                              return nV.cH(cps);
                           } else {
                              String var25 = x(var0, cpt);
                              if (var25 != null && e(var25, var23) != var23) {
                                 return nV.cH(cpu);
                              } else if (var23 > var10 + 300L) {
                                 return nV.cH(cpv);
                              } else if (var4 > 0L && var10 - var23 > var4) {
                                 return nV.cH(cpw);
                              } else {
                                 return var3 != null && !var3.isBlank() && !var15[var19].equals(var3) ? nV.cH(cpx) : nV.c(var23 * 1000L, w(var14, var13));
                              }
                           }
                        }
                     }
                  }
               } else {
                  return nV.cH(cpl);
               }
            }
         }
      } catch (Exception var26) {
         return nV.cH("parse_error:" + var26.getMessage());
      }
   }

   static boolean b(String var0, String var1, String var2) {
      try {
         byte[] var3 = Base64.getDecoder().decode(var2.replaceAll(cpy, ""));
         PublicKey var4 = KeyFactory.getInstance(cpz).generatePublic(new X509EncodedKeySpec(var3));
         Signature var5 = Signature.getInstance(cpA);
         var5.initVerify(var4);
         var5.update(var0.getBytes(StandardCharsets.UTF_8));
         return var5.verify(Base64.getDecoder().decode(var1));
      } catch (Exception var6) {
         return false;
      }
   }

   private static String w(String var0, String var1) {
      try {
         MessageDigest var2 = MessageDigest.getInstance(cpB);
         var2.update(var0.getBytes(StandardCharsets.UTF_8));
         var2.update((byte)0);
         var2.update(var1.getBytes(StandardCharsets.US_ASCII));
         return Base64.getUrlEncoder().withoutPadding().encodeToString(var2.digest());
      } catch (Exception var3) {
         return "";
      }
   }

   private static boolean cG(String var0) {
      return var0 != null && (var0.contains(cpC) || var0.contains(cpD));
   }

   private static String x(String var0, String var1) {
      if (var0 == null) {
         return null;
      } else {
         String var2 = "\"" + var1 + "\":\"";
         String var3 = "\"" + var1 + "\": \"";
         int var4 = var0.indexOf(var2);
         int var5 = var2.length();
         if (var4 < 0) {
            var4 = var0.indexOf(var3);
            var5 = var3.length();
         }

         if (var4 < 0) {
            return null;
         } else {
            int var6 = var4 + var5;
            int var7 = var0.indexOf(34, var6);
            return var7 < 0 ? null : var0.substring(var6, var7);
         }
      }
   }

   private static boolean d(String var0, long var1) {
      try {
         return Instant.ofEpochSecond(var1).isAfter(Instant.parse(var0));
      } catch (DateTimeParseException var6) {
         try {
            return Instant.ofEpochSecond(var1).isAfter(Instant.parse(var0 + "T00:00:00Z"));
         } catch (Exception var5) {
            return false;
         }
      }
   }

   private static long e(String var0, long var1) {
      try {
         return Long.parseLong(var0);
      } catch (Exception var4) {
         return var1;
      }
   }
}
