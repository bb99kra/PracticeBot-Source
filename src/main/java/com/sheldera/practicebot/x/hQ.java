package com.sheldera.practicebot.x;

import com.mojang.authlib.GameProfile;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.DespawnReason;
import com.sheldera.nexusnpc.api.event.SpawnReason;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerTask;
import com.sheldera.nexusnpc.core.trait.SkinTrait;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.WeakHashMap;
import javax.annotation.Nullable;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.entity.Entity;

public class hQ {
   private volatile boolean blB;
   private int blC = -1;
   private volatile boolean blD;
   private volatile boolean blE = true;
   private final Map<hZ, Void> blF = Collections.synchronizedMap(new WeakHashMap<>(15));
   private SchedulerTask blG;
   private volatile ln blH;
   private volatile UUID blI;
   private final String blJ;
   private static final Map<String, hQ> blK = new HashMap<>(20);
   public static final String blL = nL.h("sLK+Pm6vEZ29j6A5xO3uUw==", -341280175);
   public static final String blM = nL.h("EQO/Pn/b6BKOU8jT8d0OpRMIgq/K", -1318167465);

   hQ(String var1) {
      this.blJ = var1.toLowerCase(Locale.ROOT);
      synchronized (blK) {
         if (blK.containsKey(this.blJ)) {
            throw new IllegalArgumentException(blN + var1);
         } else {
            blK.put(this.blJ, this);
         }
      }
   }

   public boolean a(hZ var1) {
      Objects.requireNonNull(var1);
      NPC var2 = var1.getNPC();
      SkinTrait var3 = var2.l(SkinTrait.class);
      String var4 = var2.mU().l1(blO);
      String var5 = var3.getTexture();
      if (this.blJ.equals(var4) && var5 != null && !var5.equals(blP)) {
         a(var1, new ln(blQ, var5, var3.getSignature()));
         if (!var3.shouldUpdateSkins()) {
            return true;
         }
      }

      if (!this.qe()) {
         String var6 = ChatColor.stripColor(var2.jx()).toLowerCase(Locale.ROOT);
         if (!var3.shouldUpdateSkins() && !var3.fetchDefaultSkin() && this.blJ.equals(var6)) {
            return false;
         } else if (this.blD) {
            return true;
         } else {
            if (!this.blB) {
               this.qb();
            }

            synchronized (this.blF) {
               this.blF.put(var1, null);
               return false;
            }
         }
      } else {
         a(var1, this.blJ, this.blI, this.blH);
         return true;
      }
   }

   public void b(hZ var1) {
      Objects.requireNonNull(var1);
      NPC var2 = var1.getNPC();
      Entity var3 = var2.jw();
      if (var3 != null && this.a(var2, var1)) {
         NexusCoreAPI.in().b(var3, () -> {
            if (var2.jw() == var3 && this.a(var2, var1) && this.a(var1)) {
               Location var4 = var3.getLocation().clone();
               if (var2.a(DespawnReason.PENDING_RESPAWN)) {
                  NexusCoreAPI.in().a(var4, () -> {
                     if (var2.jw() == null) {
                        var2.a(var4, SpawnReason.RESPAWN);
                     }
                  }, 1L);
               }
            }
         });
      }
   }

   private boolean a(NPC var1, hZ var2) {
      Entity var3 = var1.getCosmeticEntity();
      return !(var3 instanceof hZ) ? false : d((hZ)var3) == d(var2);
   }

   private synchronized void qb() {
      if (!this.blB) {
         int var1 = gw.MAX_NPC_SKIN_RETRIES.asInt();
         if (var1 > -1 && this.blC >= var1) {
            Messaging.m(() -> blZ + this.blJ + bma);
         } else if (this.blJ.length() >= 3 && this.blJ.length() <= 16) {
            if (!this.blJ.toLowerCase(Locale.ROOT).startsWith(blR)) {
               this.blB = true;
               IfHelper.a(this.blJ, var2 -> {
                  switch (var2.qp()) {
                     case NOT_FOUND:
                        this.blE = false;
                        this.blD = true;
                        this.blB = false;
                        break;
                     case TOO_MANY_REQUESTS:
                        if (var1 == 0) {
                           this.blD = true;
                           this.blB = false;
                        } else {
                           this.blC++;
                           long var3 = gw.NPC_SKIN_RETRY_DELAY.asTicks();
                           this.blG = NexusCoreAPI.in().a(() -> {
                              this.blB = false;
                              this.qb();
                           }, var3);
                           Messaging.m(() -> blW + this.blJ + blX + var3 + blY);
                        }
                        break;
                     case SUCCESS:
                        this.blD = true;
                        this.blB = false;
                        GameProfile var5 = var2.qo();
                        this.a(var5);
                        break;
                     default:
                        this.blD = true;
                        this.blB = false;
                  }
               });
            }
         }
      }
   }

   private synchronized void qc() {
      if (!this.blB) {
         int var1 = gw.MAX_NPC_SKIN_RETRIES.asInt();
         if (var1 > -1 && this.blC >= var1) {
            Messaging.m(() -> blZ + this.blJ + bma);
         } else if (this.blJ.length() >= 3 && this.blJ.length() <= 16) {
            if (!this.blJ.toLowerCase(Locale.ROOT).startsWith(blR)) {
               this.blB = true;
               IfHelper.b(this.blJ, var2 -> {
                  switch (var2.qp()) {
                     case NOT_FOUND:
                        this.blE = false;
                        this.blD = true;
                        this.blB = false;
                        break;
                     case TOO_MANY_REQUESTS:
                        if (var1 == 0) {
                           this.blD = true;
                           this.blB = false;
                        } else {
                           this.blC++;
                           int var3 = gw.NPC_SKIN_RETRY_DELAY.asTicks();
                           this.blG = NexusCoreAPI.in().a(() -> {
                              this.blB = false;
                              this.qc();
                           }, var3);
                           Messaging.m(() -> blW + this.blJ + blX + var3 + blY);
                        }
                        break;
                     case SUCCESS:
                        this.blD = true;
                        this.blB = false;
                        GameProfile var4 = var2.qo();
                        this.a(var4);
                        break;
                     default:
                        this.blD = true;
                        this.blB = false;
                  }
               });
            }
         }
      }
   }

   @Nullable
   public UUID qd() {
      return this.blI;
   }

   public String getSkinName() {
      return this.blJ;
   }

   public boolean qe() {
      return this.blH != null;
   }

   public boolean qf() {
      return this.blE;
   }

   private void a(@Nullable GameProfile var1) {
      if (var1 == null) {
         this.blE = false;
      } else {
         kY var2 = kY.aq(var1);
         if (!var2.bzt.toLowerCase(Locale.ROOT).equals(this.blJ)) {
            Messaging.d(blS + var2.bzt + blT + this.blJ + blU);
         }

         this.blI = var2.bzv;
         this.blH = ln.aw(var1);
         ArrayList var3;
         synchronized (this.blF) {
            var3 = new ArrayList<>(this.blF.keySet());
            this.blF.clear();
         }

         for (hZ var5 : var3) {
            this.b(var5);
         }
      }
   }

   public static void qg() {
      synchronized (blK) {
         for (hQ var2 : blK.values()) {
            synchronized (var2.blF) {
               var2.blF.clear();
            }

            if (var2.blG != null) {
               var2.blG.cancel();
            }
         }

         blK.clear();
      }
   }

   public static hQ c(hZ var0) {
      return a(var0, false);
   }

   public static hQ a(hZ var0, boolean var1) {
      Objects.requireNonNull(var0);
      return a(var0.getSkinName(), var1);
   }

   public static hQ a(String var0, boolean var1) {
      Objects.requireNonNull(var0);
      var0 = var0.toLowerCase(Locale.ROOT);
      hQ var2;
      synchronized (blK) {
         var2 = blK.get(var0);
         if (var2 == null) {
            return new hQ(var0);
         }
      }

      if (var1) {
         var2.qc();
      }

      return var2;
   }

   public static boolean aK(String var0) {
      synchronized (blK) {
         return blK.containsKey(var0);
      }
   }

   private static void a(hZ var0, String var1, UUID var2, ln var3) {
      NPC var4 = var0.getNPC();
      SkinTrait var5 = var4.l(SkinTrait.class);
      var4.mU().f(blO, var1);
      var4.mU().f(blV, var2.toString());
      if (var3.bMB != null) {
         var5.applyTextureInternal(var3.bMA == null ? "" : var3.bMA, var3.bMB);
         a(var0, var3);
      } else {
         var5.clearTexture();
      }
   }

   private static void a(hZ var0, ln var1) {
      GameProfile var2 = var0.gameProfile();
      ln var3 = ln.aw(var2);
      if (var3 == null || !var3.bMB.equals(var1.bMB) || var3.bMA == null || !var3.bMA.equals(var1.bMA)) {
         var0.applyTexture(var1);
      }
   }

   private static hZ d(hZ var0) {
      while (var0 instanceof ia) {
         hZ var1 = ((ia)var0).getUnderlying();
         if (var1 != var0) {
            var0 = var1;
            continue;
         }
         break;
      }

      return var0;
   }
}
