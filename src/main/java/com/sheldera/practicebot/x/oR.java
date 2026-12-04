package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SplittableRandom;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Vector;

final class oR {
   final int czL;
   final UUID czM;
   final oW czN;
   final SplittableRandom czO;
   int czI;
   long czP;
   final oC czQ;
   final tY czR = new tY();
   final Map<Material, ItemStack> czS = new EnumMap<>(Material.class);
   final Set<UUID> czT = ConcurrentHashMap.newKeySet();
   final Set<UUID> czU = ConcurrentHashMap.newKeySet();
   final Set<UUID> czV = ConcurrentHashMap.newKeySet();
   final Map<UUID, Long> czW = new ConcurrentHashMap<>();
   final Set<Long> czX = ConcurrentHashMap.newKeySet();
   final EnumMap<pO, Long> czY = new EnumMap<>(pO.class);
   final EnumMap<oQ, List<oG>> czZ = new EnumMap<>(oQ.class);
   final EnumMap<pO, oN> cAa = new EnumMap<>(pO.class);
   final EnumSet<pO> cAb = EnumSet.noneOf(pO.class);
   final Map<Block, Boolean> cAc = new HashMap<>();
   private oP cAd;
   private int cAe = Integer.MIN_VALUE;
   boolean cAf;
   boolean cAg;
   boolean cAh;
   boolean cAi;
   pL cAj = new pL();
   pO cAk;
   UUID cyL;
   long cyM;
   int skillLevel;
   int aggression;
   volatile oS cAl;
   long cAm;
   long cAn;
   long cAo;
   long cAp;
   long cAq;
   long cAr;
   long cAs;
   long cAt;
   long cAu;
   long cAv;
   long cAw;
   long cAx;
   Block cAy;
   long cAz;
   long cAA;
   Block cAB;
   long cAC;
   long cAD;
   long cAE;
   long cAF;
   UUID cAG;
   long cAH;
   long cAI;
   long cAJ;
   boolean cAK;
   boolean adaptiveMindGames = true;
   long cAL;
   long cAM;
   long cAN;
   long cAO;
   long cAP;
   long cAQ;
   long cAR;
   int cAS;
   boolean cAT;
   boolean eating;
   boolean cAU;
   boolean cAV;
   long cAW;
   long cAX;
   long cAY;
   int cAZ;
   double cBa;
   long cBb;
   long cBc;
   long cBd;
   long cBe;
   boolean cBf;
   PotionEffectType cBg;
   long cBh;
   long cBi;
   float cBj;
   float cBk;
   int cBl;
   UUID cBm;
   PotionEffect cBn;
   long cBo;
   long cBp;
   double cBq;
   long cBr;
   List<PotionEffectType> cBs = List.of();
   List<ItemStack> cBt = List.of();
   final List<PotionEffect> cBu = new ArrayList<>();
   int cBv;
   long cBw;
   long cBx;
   boolean cBy;
   int cBz = -1;
   ItemStack cBA;
   long cBB = Long.MAX_VALUE;
   long cBC;
   long cBD;
   boolean czJ;
   long cBE;
   Location cBF;
   long cBG;
   long cBH;
   Location cBI;
   long cBJ;
   double cBK;
   Location cBL;
   Block cBM;
   long cBN;
   long cBO;
   long cBP;
   long cBQ;
   int cBR;
   Location cBS;
   long cBT;
   long cBU;
   long cBV;
   Location cBW;

   oR(int var1, Player var2) {
      this.czL = var1;
      this.czM = var2.getUniqueId();
      this.czN = oW.a(this.czM, var1);
      long var3 = this.czN.Em() ^ this.czM.getLeastSignificantBits() ^ Long.rotateLeft(this.czM.getMostSignificantBits(), 11) ^ var1 * -3335678366873096957L;
      this.czO = new SplittableRandom(var3);
      this.czQ = new oC(var3 ^ 4846245196356208973L);
      this.czI = this.czN.Ef();
      this.bt(var2);
   }

   void c(UUID var1, long var2) {
      this.cyL = var1;
      this.cyM++;
      this.cAj = new pL();
      this.czQ.reset();
      this.cAl = null;
      this.czV.clear();
      this.czW.clear();
      this.czY.clear();
      this.cAk = null;
      this.cAK = false;
      this.cAL = 0L;
      this.cAM = 0L;
      this.cAN = 0L;
      this.cAO = 0L;
      this.cAS = 0;
      this.cAT = false;
      this.cAR = 0L;
      this.eating = false;
      this.cAV = false;
      this.cBd = 0L;
      this.cBe = 0L;
      this.cBf = false;
      this.cBc = var2;
      this.cBg = null;
      this.cBr = 0L;
      this.cBs = List.of();
      this.cBt = List.of();
      this.cBu.clear();
      this.cBv = 0;
      this.cBw = 0L;
      this.cBx = 0L;
      this.cBy = false;
      this.cBz = -1;
      this.cBA = null;
      this.cBh = 0L;
      this.cBi = 0L;
      this.cBj = 0.0F;
      this.cBk = 0.0F;
      this.cBl = 0;
      this.cBB = Long.MAX_VALUE;
      this.czR.reset();
      this.cBC = 0L;
      this.cBD = 0L;
      this.czJ = false;
      this.cBE = 0L;
      this.cBF = null;
      this.cBG = 0L;
      this.cBH = 0L;
      this.cBI = null;
      this.cBJ = 0L;
      this.cBK = 0.0;
      this.cBL = null;
      this.cBV = 0L;
      this.cBW = null;
      this.cAB = null;
      this.cAA = 0L;
      this.cAy = null;
      this.cAx = 0L;
      this.cAw = 0L;
      this.cAv = var2 + this.czN.a(260L, 480L, this.czO.nextDouble());
      this.cAz = var2 + this.czN.a(340L, 560L, this.czO.nextDouble());
      this.cAC = var2 + this.czN.a(80L, 260L, this.czO.nextDouble());
      this.cAE = var2;
      this.cAF = var2;
      this.cAG = null;
      this.cAH = 0L;
      this.cBM = null;
      this.cBN = 0L;
      this.cBO = 0L;
      this.cBP = 0L;
      this.cBQ = 0L;
      this.cBR = 0;
      this.cBS = null;
      this.cBT = 0L;
      this.cBU = 0L;
      this.cAs = var2 + this.czN.a(90L, 170L, this.czO.nextDouble());
      this.cAt = var2 + this.czN.a(180L, 380L, this.czO.nextDouble());
      this.cAP = var2;
      this.cAQ = var2 + this.czN.a(100L, 300L, this.czO.nextDouble());
      this.cAn = 0L;
      this.cAo = var2 - 900L - 1L;
      this.cAp = 0L;
      this.cAq = 0L;
      this.cAr = var2 + this.czN.a(160L, 360L, this.czO.nextDouble());
      this.czI = this.czN.Ef();
      this.czP = var2 + this.czN.a(650L, 1450L, this.czO.nextDouble());
      this.DW();
      this.DV();
   }

   void DV() {
      this.cAc.clear();
      this.cAf = false;
      this.cAh = false;
   }

   void a(Player var1, Player var2, long var3) {
      Location var5 = var1.getLocation();
      Location var6 = var2.getLocation();
      Vector var7 = var2.getVelocity();
      int var8 = Bukkit.getCurrentTick();
      oP var9 = new oP(
         var5.getWorld().getUID(),
         v(var5.getX()),
         v(var5.getY()),
         v(var5.getZ()),
         v(var6.getX()),
         v(var6.getY()),
         v(var6.getZ()),
         w(var7.getX()),
         w(var7.getY()),
         w(var7.getZ()),
         this.czI,
         this.czJ,
         var3
      );
      if (this.cAd == null || !this.cAd.equals(var9) || var8 != this.cAe) {
         this.cAd = var9;
         this.cAe = var8;
         this.czZ.clear();
         this.cAa.clear();
         this.cAb.clear();
      }
   }

   void DW() {
      this.cAd = null;
      this.cAe = Integer.MIN_VALUE;
      this.czZ.clear();
      this.cAa.clear();
      this.cAb.clear();
   }

   private static int v(double var0) {
      return (int)Math.floor(var0 * 4.0);
   }

   private static int w(double var0) {
      return (int)Math.round(var0 * 20.0);
   }

   private void bt(Player var1) {
      for (ItemStack var5 : var1.getInventory().getContents()) {
         this.v(var5);
      }

      this.v(var1.getInventory().getItemInOffHand());
   }

   void v(ItemStack var1) {
      if (var1 != null && var1.getType() != Material.AIR && !this.czS.containsKey(var1.getType())) {
         this.czS.putIfAbsent(var1.getType(), var1.clone());
      }
   }

   ItemStack g(Player var1, Material var2) {
      ItemStack var3 = this.czS.get(var2);
      if (var3 != null) {
         return var3;
      } else {
         for (ItemStack var7 : var1.getInventory().getContents()) {
            if (var7 != null && var7.getType() == var2) {
               this.v(var7);
               return this.czS.get(var2);
            }
         }

         ItemStack var8 = var1.getInventory().getItemInOffHand();
         if (var8.getType() == var2) {
            this.v(var8);
            return this.czS.get(var2);
         } else {
            return null;
         }
      }
   }
}
