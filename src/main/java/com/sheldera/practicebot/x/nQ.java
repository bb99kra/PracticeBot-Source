package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import java.io.File;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Base64;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

public class nQ {
   private static final int cmA = 4;
   private static final long cmB = 300L;
   private static final long cmC = 604800L;
   private static final int cmD = 3;
   private static final int cmE = 256;
   private static final int cmF = 120000;
   private static final int cmG = 128;
   private static final SecureRandom cmH = new SecureRandom();
   private static final byte[] cmI = nQ.coNN.getBytes(StandardCharsets.UTF_8);
   private static final String cmJ = nL.h("vYUqiow=", 1385358750);
   private static final String cmK = nL.h("mg==", -487529285);
   private static final String cmL = nL.h("l+yO11CMtMELaA==", 742031842);
   private static final String cmM = nL.h(
      "eWySGjAwI59H6RA3KIx9AOs+WDpSvpCAFGDU6vFZ3Xhjat1PMvhSa6kMJaURJ56H3Sgze0l/ykZ1a5s1ry34DX6wks/T9VFH/zyCduWAmkE05TNK7ZlTfsRlHG3KAv10KR/sc+1aMUlqrih/pzMljNbCNPXMQbxdQHLIpY9KrX/anCz/kALAquJWlm5yk40hRBj7zkFVdl5E3EMefDZcq+C7KldjhUPDvKB1u1v8bVAM6O1ifoBPp4su47V/+j1m3WP0NPGUinZnh4nlHhkcN+0q7XYlfplqzvU4ipqOxPU0Q0gyAMYTEOeos0KKvd7MZXVvQhjKtA0tgV27WC5/wnJrjm6UXZGzr8cKcCbY303BCBkY795rw0qpMTtTnRtfyV4caLhcp6KnuZ5gjlnACKIraqx7k9RcnTyZS5HdgwlzTYmse/C/3RtUgVzv/vx8EqeEM/o3wNv2I9Vq+v9xNarn4DYnuh9ZhxktNQlMWsJyAOygRrN842dXFX1VgbZh1LvtyxiCnubsoOL3P51zGMMd/7hRfSHIFxstshggdiDBUgpCz1v0V+wGLV3XODZ7GQH0V35LWYV2FNTQWoekabzYTKbuYKgDtEm3AUYwkn5sdOlj9ciGdnbF08gtsZA4N0wWg0/eJYmEyMWfD44BNbaOkA0OavlySS5p0EA3OFHO3re5Xp+kylatwotuPFofET9Y0mxvf3QScy1xYLtCdCg38gkGheX+vxHgBat3YRUr9Ydd",
      1290589305
   );
   private final PracticeBotPlugin cmN;
   private final nO cmO;
   private final uw cmP = new uw();
   private ScheduledTask cmQ;
   private volatile boolean cmR;
   private volatile long cmS;
   private volatile String cmT;
   private volatile uz cmU;

   public nQ(PracticeBotPlugin var1, nO var2) {
      this.cmT = cmV;
      this.cmN = var1;
      this.cmO = var2;
   }

   public void zS() {
      uz var1 = ux.j(this.Ai());
      if (!var1.Ao()) {
         this.d("Release integrity verification failed: " + var1.hk(), false);
      } else {
         this.cmU = var1;
         String var2 = this.Ag();
         if (var2.isEmpty()) {
            this.d(cmW, false);
         } else if (this.cA(var2)) {
            nR var4 = this.a(var2, cmX, 0L);
            if (var4.Ao()) {
               this.a(null, var4.Aq(), cmY);
            } else {
               this.a(false, null, cmZ);
            }
         } else {
            nR var3 = this.a(var2, cna, 604800L);
            if (var3.Ao()) {
               if (!this.cC(var3.Aq())) {
                  this.d(cnb, false);
               } else {
                  this.cmR = true;
                  this.cmS = var3.Ap();
                  this.cmT = cnc;
                  this.cmN.a(true, cnd);
                  this.cmN.cj(cne);
                  this.zW();
               }
            } else {
               this.b(false, null, cmZ);
            }
         }
      }
   }

   public boolean zT() {
      return this.cj(324508639);
   }

   public boolean cj(int var1) {
      return this.cmR && this.cmP.cj(var1);
   }

   public String zU() {
      return this.cmT;
   }

   public long zV() {
      return this.cmS;
   }

   public void r(CommandSender var1) {
      if (!this.t(var1)) {
         this.l(var1, nY.cK(cnf));
      } else if (!this.cmN.Bf() && !this.zT()) {
         String var2 = this.Ag();
         if (var2.isEmpty()) {
            this.l(var1, nY.cK(cnh));
            this.d(cmW, false);
         } else {
            this.l(var1, nY.cK(cni));
            if (this.cA(var2)) {
               this.a(true, var1, cnj);
            } else {
               this.b(true, var1, cnj);
            }
         }
      } else {
         this.l(var1, nY.cK(cng));
      }
   }

   public void j(CommandSender var1, String var2) {
      if (!this.t(var1)) {
         this.l(var1, nY.cK(cnf));
      } else {
         String var3 = nP.normalize(var2);
         if (var3.isEmpty()) {
            this.l(var1, nY.cK(cnk));
         } else {
            this.cmO.ct(var3);
            this.l(var1, nY.cK(cnl));
            if (this.cA(var3)) {
               this.a(true, var1, cnm);
            } else {
               this.b(true, var1, cnm);
            }
         }
      }
   }

   public void s(CommandSender var1) {
      if (!this.t(var1)) {
         this.l(var1, nY.cK(cnf));
      } else {
         String var2 = this.Ag();
         if (!this.cA(var2)) {
            this.l(var1, nY.cK(cnn));
         } else {
            try {
               String var3 = nW.c(var2, this.Af(), this.cmN.getDescription().getVersion());
               this.l(var1, nY.cK(cno));
               this.l(var1, var3);
            } catch (IllegalArgumentException var4) {
               this.l(var1, nY.cK(cnp));
            }
         }
      }
   }

   public void k(CommandSender var1, String var2) {
      if (!this.t(var1)) {
         this.l(var1, nY.cK(cnf));
      } else {
         String var3 = this.Ag();
         if (!this.cA(var3)) {
            this.l(var1, nY.cK(cnn));
         } else if (!this.Ah()) {
            this.l(var1, nY.cK(cnq));
         } else {
            try {
               String var4 = nW.cJ(var2);
               nT var5 = this.a(var4, cmX, var3, null, 0L);
               if (!var5.Ao()) {
                  this.cmN.getLogger().warning("Rejected manual offline lease: " + var5.hk());
                  this.l(var1, nY.cK(cnr));
                  return;
               }

               if (this.a(var4, var5.Aq(), cns)) {
                  this.l(var1, nY.cK(cnt));
               } else {
                  this.l(var1, nY.cK(cnr));
               }
            } catch (IllegalArgumentException var6) {
               this.l(var1, nY.cK(cnr));
            }
         }
      }
   }

   public void shutdown() {
      if (this.cmQ != null) {
         this.cmQ.cancel();
         this.cmQ = null;
      }

      this.cmP.clear();
   }

   private void a(boolean var1, CommandSender var2, String var3) {
      String var4 = this.Ag();
      if (!this.cA(var4)) {
         this.cmN.BD().n(() -> {
            this.a(coM, true, var2);
            this.l(var2, nY.cK(cnq));
         });
      } else if (!this.Ah()) {
         this.cmN.BD().n(() -> {
            this.a(coM, true, var2);
            this.l(var2, nY.cK(cnq));
         });
      } else {
         this.cmN.BD().o(() -> {
            nS var4x = this.cw(var4);
            this.cmN.BD().n(() -> {
               if (var4x.Ar()) {
                  if (this.a(var4x.At(), var4x.Aq(), var3)) {
                     this.l(var2, nY.cK(coI));
                  } else {
                     this.l(var2, nY.cK(cnq));
                  }
               } else {
                  this.a("Offline license activation failed: " + var4x.As(), true, var2);
                  this.l(var2, nY.cK(cnq));
               }
            });
         });
      }
   }

   private boolean a(String var1, String var2, String var3) {
      if (!this.cC(var2)) {
         this.d(cnu, true);
         return false;
      } else {
         if (this.cmQ != null) {
            this.cmQ.cancel();
            this.cmQ = null;
         }

         this.cmR = true;
         this.cmS = System.currentTimeMillis();
         this.cmT = var3 == null ? cnv : "valid:" + var3;
         if (var1 != null && !var1.isBlank()) {
            this.cx(var1);
         }

         this.cmN.a(true, cnw);
         this.cmN.cj(cnw);
         return this.cmN.Bf();
      }
   }

   private void b(boolean var1, CommandSender var2, String var3) {
      if (!var1 && !this.zX()) {
         this.zW();
      } else if (!this.Ah()) {
         this.cmN.BD().n(() -> {
            this.d(coL, true);
            if (var2 != null) {
               this.l(var2, nY.cK(cnq));
            }
         });
      } else {
         String var4 = this.Ag();
         if (var4.isEmpty()) {
            this.cmN.BD().n(() -> {
               this.d(cmW, false);
               if (var2 != null) {
                  this.l(var2, nY.cK(cnh));
               }
            });
         } else {
            this.cmN.BD().o(() -> {
               nS var5 = this.cv(var4);
               this.cmN.BD().n(() -> {
                  if (!var5.Ar()) {
                     if (!var1 && this.cmR && !this.cu(var5.As()) && System.currentTimeMillis() - this.cmS <= 604800000L) {
                        this.cmT = coJ;
                        this.cmN.getLogger().warning(coK);
                        this.A(true);
                     } else {
                        this.zY();
                        this.a("License validation failed: " + var5.As(), true, var2);
                        if (var2 != null) {
                           this.l(var2, nY.cK(cnq));
                        }
                     }
                  } else {
                     boolean var5x = this.a(var5.At(), var5.Aq(), System.currentTimeMillis(), var3);
                     if (var5x && var2 != null) {
                        this.l(var2, nY.cK(coI));
                     } else if (!var5x && var2 != null) {
                        this.l(var2, nY.cK(cnq));
                     }
                  }
               });
            });
         }
      }
   }

   private boolean a(String var1, String var2, long var3, String var5) {
      if (!this.cC(var2)) {
         this.d(cnx, true);
         return false;
      } else {
         this.cmR = true;
         this.cmS = var3;
         this.cmT = var5 == null ? cnv : "valid:" + var5;
         this.cx(var1);
         this.cmN.a(true, cnw);
         this.cmN.cj(cnw);
         this.zW();
         return this.cmN.Bf();
      }
   }

   private void d(String var1, boolean var2) {
      this.a(var1, var2, null);
   }

   private void a(String var1, boolean var2, CommandSender var3) {
      this.cmR = false;
      this.cmP.clear();
      this.cmT = var1 == null ? cny : var1;
      this.cmN.getLogger().severe("LICENSE ERROR: " + this.cmT);
      this.cmN.a(false, this.cmT);
      if (var2) {
         for (Player var5 : Bukkit.getOnlinePlayers()) {
            if (var3 == null || !var5.equals(var3)) {
               this.cmN.BD().c(var5, () -> {
                  if (this.t(var5)) {
                     var5.sendMessage(nY.cK(cnq));
                  }
               });
            }
         }
      }
   }

   private void zW() {
      this.A(false);
   }

   private void A(boolean var1) {
      if (this.cmQ != null) {
         this.cmQ.cancel();
         this.cmQ = null;
      }

      if (this.cmN.isEnabled()) {
         long var2 = a(this.cmR, this.cmS, System.currentTimeMillis(), this.Ae(), var1);
         long var4 = this.cmR ? ThreadLocalRandom.current().nextLong(0L, Math.max(1L, this.cmO.zR())) : 0L;
         long var6 = Math.max(20L, (var2 + var4) / 50L);
         this.cmQ = this.cmN.BD().d(() -> {
            if (this.cmN.isEnabled()) {
               this.cmN.BD().n(() -> this.b(false, null, coH));
            }
         }, var6);
      }
   }

   static long a(boolean var0, long var1, long var3, long var5, boolean var7) {
      if (!var0 || var1 <= 0L) {
         return 20000L;
      } else if (var7) {
         return var5;
      } else {
         long var8 = var3 - var1;
         return Math.max(20000L, var5 - var8);
      }
   }

   private boolean zX() {
      return this.cmR && this.cmS > 0L ? System.currentTimeMillis() - this.cmS >= this.Ae() : true;
   }

   private boolean cu(String var1) {
      return var1 == null
         ? false
         : var1.contains(cnz)
            || var1.contains(cnA)
            || var1.contains(cnB)
            || var1.contains(cnC)
            || var1.contains(cnD)
            || var1.contains(cnE)
            || var1.contains(cnF)
            || var1.contains(cnG)
            || var1.contains(cnH)
            || var1.contains(cnI);
   }

   private nS cv(String var1) {
      if (var1 != null && !var1.isBlank()) {
         List var2 = this.Ac();
         if (var2.isEmpty()) {
            return nS.cE(cnK);
         } else {
            long var3 = Instant.now().getEpochSecond();
            String var5 = this.Ak();
            String var6 = cnL;

            for (String var8 : var2) {
               nS var9 = this.b(var8, var1.trim(), var3, var5);
               if (var9.Ar()) {
                  return var9;
               }

               var6 = var9.As();
            }

            return nS.cE(var6);
         }
      } else {
         return nS.cE(cnJ);
      }
   }

   private nS b(String var1, String var2, long var3, String var5) {
      try {
         String var6 = "{\"code\":\""
            + this.cD(var2)
            + "\",\"ts\":\""
            + var3
            + "\",\"nonce\":\""
            + this.cD(var5)
            + "\",\"plugin\":\"practicebot\",\"version\":\""
            + this.cD(this.cmN.getDescription().getVersion())
            + "\",\"protocol\":\"2\",\"installation\":\""
            + this.Af()
            + "\",\"artifact\":\""
            + this.Aj()
            + "\"}";
         HttpClient var7 = HttpClient.newBuilder().connectTimeout(Duration.ofMillis(this.cmO.zP())).build();
         HttpRequest var8 = HttpRequest.newBuilder()
            .uri(URI.create(var1))
            .timeout(Duration.ofMillis(this.cmO.zP()))
            .header(cnM, "PracticeBot/" + this.cmN.getDescription().getVersion())
            .header(cnN, cnO)
            .POST(BodyPublishers.ofString(var6, StandardCharsets.UTF_8))
            .build();
         HttpResponse var9 = var7.send(var8, BodyHandlers.ofString());
         if (var9.statusCode() != 200) {
            return nS.cE("HTTP " + var9.statusCode() + " from " + this.cz(var1));
         } else {
            nT var10 = this.a((String)var9.body(), cna, var2, var5, 300L);
            return !var10.Ao() ? nS.cE(var10.hk() + " from " + this.cz(var1)) : nS.v((String)var9.body(), var10.Aq());
         }
      } catch (Exception var11) {
         return nS.cE(var11.getClass().getSimpleName() + ": " + var11.getMessage());
      }
   }

   private nS cw(String var1) {
      List var2 = this.Ac();
      if (var2.isEmpty()) {
         return nS.cE(cnK);
      } else {
         long var3 = Instant.now().getEpochSecond();
         String var5 = this.Ak();
         String var6 = cnL;

         for (String var8 : var2) {
            try {
               String var9 = var8.replaceFirst(cnP, cnQ).replaceFirst(cnR, cnQ);
               String var10 = "{\"code\":\""
                  + this.cD(var1)
                  + "\",\"installation\":\""
                  + this.Af()
                  + "\",\"version\":\""
                  + this.cD(this.cmN.getDescription().getVersion())
                  + "\",\"artifact\":\""
                  + this.Aj()
                  + "\",\"ts\":\""
                  + var3
                  + "\",\"nonce\":\""
                  + this.cD(var5)
                  + "\"}";
               HttpClient var11 = HttpClient.newBuilder().connectTimeout(Duration.ofMillis(this.cmO.zP())).build();
               HttpRequest var12 = HttpRequest.newBuilder()
                  .uri(URI.create(var9))
                  .timeout(Duration.ofMillis(this.cmO.zP()))
                  .header(cnM, "PracticeBot/" + this.cmN.getDescription().getVersion())
                  .header(cnN, cnO)
                  .POST(BodyPublishers.ofString(var10, StandardCharsets.UTF_8))
                  .build();
               HttpResponse var13 = var11.send(var12, BodyHandlers.ofString());
               if (var13.statusCode() != 200) {
                  var6 = "HTTP " + var13.statusCode() + " from " + this.cz(var9);
               } else {
                  nT var14 = this.a((String)var13.body(), cmX, var1, var5, 300L);
                  if (var14.Ao()) {
                     return nS.v((String)var13.body(), var14.Aq());
                  }

                  var6 = var14.hk() + " from " + this.cz(var9);
               }
            } catch (Exception var15) {
               var6 = var15.getClass().getSimpleName() + ": " + var15.getMessage();
            }
         }

         return nS.cE(var6);
      }
   }

   nT a(String var1, String var2, String var3, String var4, long var5) {
      nV var7 = nU.a(var1, var2, var3, var4, var5, this.cmN.getDescription().getVersion(), this.Af(), cnS, cnT, Instant.now().getEpochSecond());
      return new nT(var7.Ao(), var7.hk(), var7.Ap(), var7.Aq());
   }

   private nR a(String var1, String var2, long var3) {
      File var5 = this.zZ();
      if (!var5.isFile()) {
         return nR.An();
      } else {
         try {
            YamlConfiguration var6 = YamlConfiguration.loadConfiguration(var5);
            String var7 = this.b(var6, var1);
            if (var7 != null && !var7.isBlank()) {
               nT var8 = this.a(var7, var2, var1, null, var3);
               if (!var8.Ao()) {
                  this.cmN.getLogger().warning("Ignoring stale/invalid license cache: " + var8.hk());
                  return nR.An();
               } else {
                  if (var6.getInt(cnU, 1) != 3 || var5.equals(this.Ab())) {
                     this.cx(var7);
                     if (var5.equals(this.Ab()) && var5.isFile() && !var5.delete()) {
                        this.cmN.getLogger().warning("Could not delete legacy license cache: " + var5.getName());
                     }
                  }

                  return new nR(true, var8.Ap(), var8.Aq());
               }
            } else {
               return nR.An();
            }
         } catch (Exception var9) {
            this.cmN.getLogger().warning("Failed to read license cache: " + var9.getMessage());
            return nR.An();
         }
      }
   }

   private String b(YamlConfiguration var1, String var2) {
      return var1.getInt(cnU, 1) >= 3 ? this.c(var1, var2) : var1.getString(cnV, "");
   }

   private void cx(String var1) {
      try {
         File var2 = this.Aa();
         File var3 = var2.getParentFile();
         if (var3 != null && !var3.exists()) {
            var3.mkdirs();
         }

         byte[] var4 = new byte[16];
         byte[] var5 = new byte[12];
         SecureRandom var6 = new SecureRandom();
         var6.nextBytes(var4);
         var6.nextBytes(var5);
         SecretKeySpec var7 = this.a(this.Ag(), var4);
         Cipher var8 = Cipher.getInstance(cnW);
         var8.init(1, var7, new GCMParameterSpec(128, var5));
         var8.updateAAD(cmI);
         byte[] var9 = var8.doFinal(var1.getBytes(StandardCharsets.UTF_8));
         YamlConfiguration var10 = new YamlConfiguration();
         var10.set(cnU, 3);
         var10.set(cnX, cnY);
         var10.set(cnZ, coa);
         var10.set(cob, 120000);
         var10.set(coc, Base64.getEncoder().encodeToString(var4));
         var10.set(cod, Base64.getEncoder().encodeToString(var5));
         var10.set(coe, Base64.getEncoder().encodeToString(var9));
         var10.save(var2);
      } catch (Exception var11) {
         this.cmN.getLogger().warning("Failed to save encrypted license cache: " + var11.getMessage());
      }
   }

   private String c(YamlConfiguration var1, String var2) {
      try {
         String var3 = var1.getString(coc, "");
         String var4 = var1.getString(cod, "");
         String var5 = var1.getString(coe, "");
         if (!var3.isBlank() && !var4.isBlank() && !var5.isBlank()) {
            byte[] var6 = Base64.getDecoder().decode(var3);
            byte[] var7 = Base64.getDecoder().decode(var4);
            byte[] var8 = Base64.getDecoder().decode(var5);
            SecretKeySpec var9 = this.a(var2, var6);
            Cipher var10 = Cipher.getInstance(cnW);
            var10.init(2, var9, new GCMParameterSpec(128, var7));
            var10.updateAAD(cmI);
            return new String(var10.doFinal(var8), StandardCharsets.UTF_8);
         } else {
            return "";
         }
      } catch (Exception var11) {
         this.cmN.getLogger().warning("Failed to decrypt license cache: " + var11.getMessage());
         return "";
      }
   }

   private SecretKeySpec a(String var1, byte[] var2) {
      String var3 = String.join(
         cof,
         var1 == null ? "" : var1.trim(),
         this.cmN.getName(),
         this.cmN.getDataFolder().getAbsolutePath(),
         this.e(MessageDigest.getInstance(cog).digest(cnT.getBytes(StandardCharsets.UTF_8)))
      );
      PBEKeySpec var4 = new PBEKeySpec(var3.toCharArray(), var2, 120000, 256);
      byte[] var5 = SecretKeyFactory.getInstance(coa).generateSecret(var4).getEncoded();
      return new SecretKeySpec(var5, coh);
   }

   private void zY() {
      this.f(this.Aa());
      this.f(this.Ab());
   }

   private void f(File var1) {
      if (var1.isFile() && !var1.delete()) {
         this.cmN.getLogger().warning("Could not delete stale license cache: " + var1.getName());
      }
   }

   private File zZ() {
      File var1 = this.Aa();
      if (var1.isFile()) {
         return var1;
      } else {
         File var2 = this.Ab();
         return var2.isFile() ? var2 : var1;
      }
   }

   private File Aa() {
      return new File(this.cmN.getDataFolder(), coi);
   }

   private File Ab() {
      return new File(this.cmN.getDataFolder(), coj);
   }

   private List<String> Ac() {
      LinkedHashSet var1 = new LinkedHashSet();
      this.a(var1, this.cmO.zM());

      for (String var3 : this.cmO.zN()) {
         this.a(var1, var3);
      }

      ArrayList var4 = new ArrayList(var1);
      return (List<String>)(var4.size() > 4 ? var4.subList(0, 4) : var4);
   }

   private void a(Set<String> var1, String var2) {
      String var3 = this.cy(var2);
      if (var3 != null) {
         var1.add(var3);
      }
   }

   private String cy(String var1) {
      if (var1 == null) {
         return null;
      } else {
         String var2 = var1.trim();
         if (var2.isEmpty()) {
            return null;
         } else if (!var2.startsWith(cok) && !var2.startsWith(col)) {
            this.cmN.getLogger().warning("Ignoring invalid license endpoint without http/https scheme: " + var2);
            return null;
         } else {
            while (var2.endsWith(com)) {
               var2 = var2.substring(0, var2.length() - 1);
            }

            if (!var2.endsWith(conn) && !var2.endsWith(coo)) {
               var2 = String.join("", var2, this.Ad());
            }

            return var2;
         }
      }
   }

   private String Ad() {
      return String.join("", cop, coq);
   }

   private String cz(String var1) {
      try {
         URI var2 = URI.create(var1);
         String var3 = var2.getHost() != null ? var2.getHost() : var1;
         int var4 = var2.getPort();
         return var2.getScheme() + "://" + var3 + (var4 > 0 ? ":" + var4 : "") + var2.getPath();
      } catch (Exception var5) {
         return cor;
      }
   }

   private long Ae() {
      return this.cmO.zQ();
   }

   private boolean cA(String var1) {
      return var1 != null && var1.trim().toUpperCase(Locale.ROOT).startsWith(cos);
   }

   String Af() {
      String var1 = String.join(
         cof,
         this.cmN.getName(),
         this.cmN.getDataFolder().getAbsolutePath(),
         Bukkit.getIp() == null ? "" : Bukkit.getIp(),
         String.valueOf(Bukkit.getPort()),
         System.getProperty(cot, ""),
         System.getProperty(cou, "")
      );
      return this.cB(var1);
   }

   private String cB(String var1) {
      try {
         return this.e(MessageDigest.getInstance(cog).digest(var1.getBytes(StandardCharsets.UTF_8)));
      } catch (Exception var3) {
         return "";
      }
   }

   private String Ag() {
      String var1 = nP.normalize(this.cmO.zL());
      return var1.equalsIgnoreCase(cov) ? "" : var1;
   }

   private boolean t(CommandSender var1) {
      return !(var1 instanceof Player) || var1.hasPermission(cow) || var1.hasPermission(cox) || var1.hasPermission(this.cmO.yJ());
   }

   private boolean Ah() {
      if (this.cmU != null && this.cmU.Ao()) {
         try {
            File var1 = this.Ai();
            if (var1 != null && var1.isFile()) {
               uz var2 = ux.j(var1);
               return var2.Ao()
                  && MessageDigest.isEqual(var2.Or().getBytes(StandardCharsets.US_ASCII), this.cmU.Or().getBytes(StandardCharsets.US_ASCII))
                  && MessageDigest.isEqual(var2.Oo().getBytes(StandardCharsets.UTF_8), this.cmU.Oo().getBytes(StandardCharsets.UTF_8));
            } else {
               return false;
            }
         } catch (Exception var3) {
            return false;
         }
      } else {
         return false;
      }
   }

   private File Ai() {
      return this.cmN.Bp();
   }

   private boolean cC(String var1) {
      uz var2 = this.cmU;
      if (var2 != null && var2.Ao() && var1 != null && !var1.isBlank()) {
         this.cmP.a(var1, this.Af(), var2.Or(), var2.Oq());
         return this.cmP.Ol();
      } else {
         return false;
      }
   }

   private String Aj() {
      uz var1 = this.cmU;
      return var1 != null && var1.Ao() ? var1.Oq() : "";
   }

   private String Ak() {
      byte[] var1 = new byte[16];
      cmH.nextBytes(var1);
      return Base64.getUrlEncoder().withoutPadding().encodeToString(var1);
   }

   private String cD(String var1) {
      StringBuilder var2 = new StringBuilder(var1.length() + 16);

      for (int var3 = 0; var3 < var1.length(); var3++) {
         char var4 = var1.charAt(var3);
         switch (var4) {
            case '\b':
               var2.append(coA);
               break;
            case '\t':
               var2.append(coE);
               break;
            case '\n':
               var2.append(coC);
               break;
            case '\f':
               var2.append(coB);
               break;
            case '\r':
               var2.append(coD);
               break;
            case '"':
               var2.append(coy);
               break;
            case '\\':
               var2.append(coz);
               break;
            default:
               if (var4 < ' ') {
                  var2.append(String.format(Locale.ROOT, coF, Integer.valueOf(var4)));
               } else {
                  var2.append(var4);
               }
         }
      }

      return var2.toString();
   }

   private String e(byte[] var1) {
      StringBuilder var2 = new StringBuilder(var1.length * 2);

      for (byte var6 : var1) {
         var2.append(String.format(coG, var6));
      }

      return var2.toString();
   }

   private void l(CommandSender var1, String var2) {
      if (var1 != null) {
         if (var1 instanceof Player var3 && !Bukkit.isOwnedByCurrentRegion(var3)) {
            this.cmN.BD().c(var3, () -> var3.sendMessage(var2));
         } else {
            var1.sendMessage(var2);
         }
      }
   }
}
