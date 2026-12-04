/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.potion.PotionEffect
 *  org.bukkit.potion.PotionEffectType
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.oC;
import com.sheldera.practicebot.x.oG;
import com.sheldera.practicebot.x.oN;
import com.sheldera.practicebot.x.oP;
import com.sheldera.practicebot.x.oQ;
import com.sheldera.practicebot.x.oS;
import com.sheldera.practicebot.x.oW;
import com.sheldera.practicebot.x.pL;
import com.sheldera.practicebot.x.pO;
import com.sheldera.practicebot.x.tY;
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
    final Map<Material, ItemStack> czS = new EnumMap<Material, ItemStack>(Material.class);
    final Set<UUID> czT = ConcurrentHashMap.newKeySet();
    final Set<UUID> czU = ConcurrentHashMap.newKeySet();
    final Set<UUID> czV = ConcurrentHashMap.newKeySet();
    final Map<UUID, Long> czW = new ConcurrentHashMap<UUID, Long>();
    final Set<Long> czX = ConcurrentHashMap.newKeySet();
    final EnumMap<pO, Long> czY = new EnumMap(pO.class);
    final EnumMap<oQ, List<oG>> czZ = new EnumMap(oQ.class);
    final EnumMap<pO, oN> cAa = new EnumMap(pO.class);
    final EnumSet<pO> cAb = EnumSet.noneOf(pO.class);
    final Map<Block, Boolean> cAc = new HashMap<Block, Boolean>();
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
    final List<PotionEffect> cBu = new ArrayList<PotionEffect>();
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

    oR(int n2, Player player) {
        this.czL = n2;
        this.czM = player.getUniqueId();
        this.czN = oW.a(this.czM, n2);
        long l2 = this.czN.Em() ^ this.czM.getLeastSignificantBits() ^ Long.rotateLeft(this.czM.getMostSignificantBits(), 11) ^ (long)n2 * -3335678366873096957L;
        this.czO = new SplittableRandom(l2);
        this.czQ = new oC(l2 ^ 0x434152545F41494DL);
        this.czI = this.czN.Ef();
        this.bt(player);
    }

    void c(UUID uUID, long l2) {
        this.cyL = uUID;
        ++this.cyM;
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
        this.cBc = l2;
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
        this.cBj = 0.0f;
        this.cBk = 0.0f;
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
        this.cAv = l2 + this.czN.a(260L, 480L, this.czO.nextDouble());
        this.cAz = l2 + this.czN.a(340L, 560L, this.czO.nextDouble());
        this.cAC = l2 + this.czN.a(80L, 260L, this.czO.nextDouble());
        this.cAE = l2;
        this.cAF = l2;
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
        this.cAs = l2 + this.czN.a(90L, 170L, this.czO.nextDouble());
        this.cAt = l2 + this.czN.a(180L, 380L, this.czO.nextDouble());
        this.cAP = l2;
        this.cAQ = l2 + this.czN.a(100L, 300L, this.czO.nextDouble());
        this.cAn = 0L;
        this.cAo = l2 - 900L - 1L;
        this.cAp = 0L;
        this.cAq = 0L;
        this.cAr = l2 + this.czN.a(160L, 360L, this.czO.nextDouble());
        this.czI = this.czN.Ef();
        this.czP = l2 + this.czN.a(650L, 1450L, this.czO.nextDouble());
        this.DW();
        this.DV();
    }

    void DV() {
        this.cAc.clear();
        this.cAf = false;
        this.cAh = false;
    }

    void a(Player player, Player player2, long l2) {
        Location location = player.getLocation();
        Location location2 = player2.getLocation();
        Vector vector = player2.getVelocity();
        int n2 = Bukkit.getCurrentTick();
        oP oP2 = new oP(location.getWorld().getUID(), oR.v(location.getX()), oR.v(location.getY()), oR.v(location.getZ()), oR.v(location2.getX()), oR.v(location2.getY()), oR.v(location2.getZ()), oR.w(vector.getX()), oR.w(vector.getY()), oR.w(vector.getZ()), this.czI, this.czJ, l2);
        if (this.cAd != null && this.cAd.equals(oP2) && n2 == this.cAe) {
            return;
        }
        this.cAd = oP2;
        this.cAe = n2;
        this.czZ.clear();
        this.cAa.clear();
        this.cAb.clear();
    }

    void DW() {
        this.cAd = null;
        this.cAe = Integer.MIN_VALUE;
        this.czZ.clear();
        this.cAa.clear();
        this.cAb.clear();
    }

    private static int v(double d2) {
        return (int)Math.floor(d2 * 4.0);
    }

    private static int w(double d2) {
        return (int)Math.round(d2 * 20.0);
    }

    private void bt(Player player) {
        for (ItemStack itemStack : player.getInventory().getContents()) {
            this.v(itemStack);
        }
        this.v(player.getInventory().getItemInOffHand());
    }

    void v(ItemStack itemStack) {
        if (itemStack == null || itemStack.getType() == Material.AIR || this.czS.containsKey(itemStack.getType())) {
            return;
        }
        this.czS.putIfAbsent(itemStack.getType(), itemStack.clone());
    }

    ItemStack g(Player player, Material material) {
        ItemStack itemStack = this.czS.get(material);
        if (itemStack != null) {
            return itemStack;
        }
        for (ItemStack itemStack2 : player.getInventory().getContents()) {
            if (itemStack2 == null || itemStack2.getType() != material) continue;
            this.v(itemStack2);
            return this.czS.get(material);
        }
        ItemStack itemStack3 = player.getInventory().getItemInOffHand();
        if (itemStack3.getType() == material) {
            this.v(itemStack3);
            return this.czS.get(material);
        }
        return null;
    }
}

