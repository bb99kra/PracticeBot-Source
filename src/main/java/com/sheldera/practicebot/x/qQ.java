/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.qR;
import com.sheldera.practicebot.x.qS;
import com.sheldera.practicebot.x.qT;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.logging.Logger;

public class qQ {
    private static final List<String> cLk = Arrays.asList("EASY", "MEDIUM", "HARD", "PRO");
    private qT cLl = qT.MEDIUM;
    private String cLm = null;
    private double aggressionWeight = 1.3;
    private double riskWeight = 1.5;
    private boolean usePearls = true;
    private boolean useMace = false;
    private boolean useGoldenApples = false;
    private boolean placeObsidian = true;
    private boolean breakBlocks = false;
    private boolean strafingEnabled = true;
    private boolean anchoringMode = false;
    private double healThreshold = 0.4;
    private double lowHpCrystalLethalReserve = 0.0;
    private long pearlCooldownMs = 1800L;
    private double cLn = 100.0;
    private long cLo = 500L;
    private long cLp = 450L;
    private long cLq = 500L;
    private long cLr = 500L;
    private long cLs = 450L;
    private long cLt = 450L;
    private long cLu = 800L;
    private int cLv = 0;
    private long cLw = 0L;
    private long cLx = 0L;
    private int cLy = 0;
    private long cLz = 0L;
    private long cLA = 0L;
    private int cLB = 0;
    private static Map<String, qS> cLC = new LinkedHashMap<String, qS>();
    private static volatile boolean cLD = false;
    private static final Logger cLE = Logger.getLogger("PracticeBot");

    public static void f(Map<String, qS> map) {
        if (map != null && !map.isEmpty()) {
            cLC.clear();
            cLC.putAll(map);
            cLD = true;
            cLE.fine("Loaded " + cLC.size() + " CPVP difficulty levels from config");
            for (Map.Entry<String, qS> entry : cLC.entrySet()) {
                cLE.fine("  - " + entry.getKey() + ": " + String.valueOf(entry.getValue()));
            }
        }
    }

    public static boolean Hq() {
        return cLD;
    }

    public static Set<String> Hr() {
        return new LinkedHashSet<String>(cLC.keySet());
    }

    public static boolean dN(String string) {
        return cLC.containsKey(string.toUpperCase());
    }

    public static qS dO(String string) {
        return cLC.get(string.toUpperCase());
    }

    public qQ() {
        this.dQ("MEDIUM");
    }

    public qQ(qQ qQ2) {
        if (qQ2 != null) {
            this.cLl = qQ2.cLl;
            this.cLm = qQ2.cLm;
            this.aggressionWeight = qQ2.aggressionWeight;
            this.riskWeight = qQ2.riskWeight;
            this.usePearls = qQ2.usePearls;
            this.useMace = qQ2.useMace;
            this.useGoldenApples = qQ2.useGoldenApples;
            this.placeObsidian = qQ2.placeObsidian;
            this.breakBlocks = qQ2.breakBlocks;
            this.strafingEnabled = qQ2.strafingEnabled;
            this.anchoringMode = qQ2.anchoringMode;
            this.healThreshold = qQ2.healThreshold;
            this.lowHpCrystalLethalReserve = qQ2.lowHpCrystalLethalReserve;
            this.pearlCooldownMs = qQ2.pearlCooldownMs;
            this.cLn = qQ2.cLn;
            this.cLo = qQ2.cLo;
            this.cLp = qQ2.cLp;
            this.cLq = qQ2.cLq;
            this.cLr = qQ2.cLr;
            this.cLs = qQ2.cLs;
            this.cLt = qQ2.cLt;
            this.cLu = qQ2.cLu;
            this.cLv = qQ2.cLv;
            this.cLw = qQ2.cLw;
            this.cLx = qQ2.cLx;
            this.cLy = qQ2.cLy;
            this.cLz = qQ2.cLz;
            this.cLA = qQ2.cLA;
            this.cLB = qQ2.cLB;
        }
    }

    public qT Hs() {
        return this.cLl;
    }

    public String Ht() {
        if (this.cLl == qT.CUSTOM && this.cLm != null) {
            return this.cLm;
        }
        return this.cLl.name();
    }

    public void a(qT qT2) {
        this.cLl = qT2;
        this.cLm = null;
        this.dQ(qT2.name());
    }

    public void dP(String string) {
        if (string == null || string.isEmpty()) {
            this.a(qT.EASY);
            return;
        }
        String string2 = string.toUpperCase();
        try {
            qT qT2 = qT.valueOf(string2);
            if (qT2 != qT.CUSTOM) {
                this.cLl = qT2;
                this.cLm = null;
                this.dQ(string2);
                return;
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            // empty catch block
        }
        if (cLC.containsKey(string2)) {
            this.cLl = qT.CUSTOM;
            this.cLm = string2;
            this.dQ(string2);
        } else {
            this.a(qT.EASY);
        }
    }

    public void Hu() {
        int n2;
        ArrayList<String> arrayList = new ArrayList<String>();
        for (String string : cLk) {
            if (!cLC.containsKey(string)) continue;
            arrayList.add(string);
        }
        Object object = cLC.keySet().iterator();
        while (object.hasNext()) {
            String string;
            string = object.next();
            if (cLk.contains(string)) continue;
            arrayList.add(string);
        }
        if (arrayList.isEmpty()) {
            arrayList.add("EASY");
        }
        if ((n2 = arrayList.indexOf(object = this.Ht())) == -1) {
            n2 = 0;
        }
        int n3 = (n2 + 1) % arrayList.size();
        String string = (String)arrayList.get(n3);
        this.dP(string);
    }

    public double Hv() {
        return this.aggressionWeight;
    }

    public void ai(double d2) {
        this.aggressionWeight = Math.max(0.5, Math.min(2.5, d2));
    }

    public double Hw() {
        return this.riskWeight;
    }

    public boolean Hx() {
        return this.usePearls;
    }

    public void G(boolean bl2) {
        this.usePearls = bl2;
    }

    public boolean Hy() {
        return this.useMace;
    }

    public void H(boolean bl2) {
        this.useMace = bl2;
    }

    public boolean Hz() {
        return this.useGoldenApples;
    }

    public void I(boolean bl2) {
        this.useGoldenApples = bl2;
    }

    public boolean HA() {
        return this.placeObsidian;
    }

    public void J(boolean bl2) {
        this.placeObsidian = bl2;
    }

    public boolean HB() {
        return this.breakBlocks;
    }

    public void K(boolean bl2) {
        this.breakBlocks = bl2;
    }

    public boolean HC() {
        return this.strafingEnabled;
    }

    public void L(boolean bl2) {
        this.strafingEnabled = bl2;
    }

    public boolean HD() {
        return this.anchoringMode;
    }

    public void M(boolean bl2) {
        this.anchoringMode = bl2;
    }

    public double HE() {
        return this.healThreshold;
    }

    public void aj(double d2) {
        this.healThreshold = Math.max(0.2, Math.min(0.8, d2));
    }

    public double HF() {
        return 0.0;
    }

    public void ak(double d2) {
        this.lowHpCrystalLethalReserve = 0.0;
    }

    public long HG() {
        return this.pearlCooldownMs;
    }

    public void bn(long l2) {
        this.pearlCooldownMs = Math.max(1000L, Math.min(3000L, l2));
    }

    public double HH() {
        return this.cLn;
    }

    public void al(double d2) {
        this.cLn = Math.max(1.0, Math.min(360.0, d2));
    }

    public long HI() {
        return this.cLr;
    }

    public long HJ() {
        return this.cLq;
    }

    public long HK() {
        return this.cLr;
    }

    public void bo(long l2) {
        this.w(l2, l2);
    }

    public void w(long l2, long l3) {
        long l4 = Math.max(1L, Math.min(l2, l3));
        long l5 = Math.max(1L, Math.max(l2, l3));
        this.cLq = l4;
        this.cLr = l5;
        this.cLo = l5;
    }

    public long HL() {
        return this.cLt;
    }

    public long HM() {
        return this.cLs;
    }

    public long HN() {
        return this.cLt;
    }

    public void bp(long l2) {
        this.x(l2, l2);
    }

    public void x(long l2, long l3) {
        long l4 = Math.max(1L, Math.min(l2, l3));
        long l5 = Math.max(1L, Math.max(l2, l3));
        this.cLs = l4;
        this.cLt = l5;
        this.cLp = l5;
    }

    public long a(Random random) {
        return this.a(random, this.cLq, this.cLr);
    }

    public long b(Random random) {
        return this.a(random, this.cLs, this.cLt);
    }

    private long a(Random random, long l2, long l3) {
        long l4 = Math.max(1L, Math.min(l2, l3));
        long l5 = Math.max(1L, Math.max(l2, l3));
        if (l5 <= l4) {
            return l4;
        }
        Random random2 = random == null ? new Random() : random;
        long l6 = l5 - l4 + 1L;
        return l4 + Math.floorMod(random2.nextLong(), l6);
    }

    private long b(Random random, long l2, long l3) {
        long l4 = Math.max(0L, Math.min(l2, l3));
        long l5 = Math.max(0L, Math.max(l2, l3));
        if (l5 <= l4) {
            return l4;
        }
        Random random2 = random == null ? new Random() : random;
        long l6 = l5 - l4 + 1L;
        return l4 + Math.floorMod(random2.nextLong(), l6);
    }

    public void cH(int n2) {
        this.cLv = qQ.cK(n2);
    }

    public void y(long l2, long l3) {
        this.cLw = qQ.aa(l2, l3);
        this.cLx = qQ.ab(l2, l3);
    }

    public void cI(int n2) {
        this.cLy = qQ.cK(n2);
    }

    public void z(long l2, long l3) {
        this.cLz = qQ.aa(l2, l3);
        this.cLA = qQ.ab(l2, l3);
    }

    public void cJ(int n2) {
        this.cLB = qQ.cK(n2);
    }

    private static int cK(int n2) {
        return Math.max(0, Math.min(100, n2));
    }

    private static long aa(long l2, long l3) {
        long l4 = Math.max(0L, l2);
        long l5 = Math.max(0L, l3);
        return Math.min(l4, l5);
    }

    private static long ab(long l2, long l3) {
        long l4 = Math.max(0L, l2);
        long l5 = Math.max(0L, l3);
        return Math.max(l4, l5);
    }

    public int HO() {
        return this.cLv;
    }

    public long HP() {
        return this.cLw;
    }

    public long HQ() {
        return this.cLx;
    }

    public long c(Random random) {
        return this.b(random, this.cLw, this.cLx);
    }

    public int HR() {
        return this.cLy;
    }

    public long HS() {
        return this.cLz;
    }

    public long HT() {
        return this.cLA;
    }

    public long d(Random random) {
        return this.b(random, this.cLz, this.cLA);
    }

    public int HU() {
        return this.cLB;
    }

    public boolean HV() {
        return this.cLv > 0 || this.cLy > 0 || this.cLB > 0;
    }

    public long HW() {
        return this.cLu;
    }

    public void bq(long l2) {
        this.cLu = Math.max(100L, l2);
    }

    public void HX() {
        this.cLl = qT.MEDIUM;
        this.cLm = null;
        this.dQ("MEDIUM");
        this.usePearls = true;
        this.useMace = false;
        this.useGoldenApples = false;
        this.placeObsidian = true;
        this.breakBlocks = false;
        this.strafingEnabled = true;
        this.anchoringMode = false;
        this.healThreshold = 0.4;
        this.lowHpCrystalLethalReserve = 0.0;
        this.pearlCooldownMs = 1800L;
        this.cLn = 100.0;
    }

    public void a(qR qR2) {
        if (qR2 == null) {
            return;
        }
        this.dP(qR2.skillLevel);
        this.usePearls = qR2.usePearls;
        this.useMace = qR2.useMace;
        this.useGoldenApples = qR2.useGoldenApples;
        this.placeObsidian = qR2.placeObsidian;
        this.breakBlocks = qR2.breakBlocks;
        this.strafingEnabled = qR2.strafingEnabled;
        this.anchoringMode = qR2.anchoringMode;
        this.healThreshold = qR2.healThreshold;
        this.ak(qR2.lowHpCrystalLethalReserve);
        this.bn(qR2.pearlCooldownMs);
        this.al(qR2.cLn);
    }

    private void dQ(String string) {
        qS qS2 = cLC.get(string.toUpperCase());
        if (qS2 != null) {
            this.aggressionWeight = qS2.cLF;
            this.riskWeight = qS2.cLG;
            this.cLq = qS2.cLJ;
            this.cLr = qS2.cLK;
            this.cLs = qS2.cLL;
            this.cLt = qS2.cLM;
            this.cLo = qS2.cLK;
            this.cLp = qS2.cLM;
            this.cLu = qS2.cLN;
            this.cLv = qS2.cLO;
            this.cLw = qS2.cLP;
            this.cLx = qS2.cLQ;
            this.cLy = qS2.cLR;
            this.cLz = qS2.cLS;
            this.cLA = qS2.cLT;
            this.cLB = qS2.cLU;
        } else {
            this.aggressionWeight = 1.3;
            this.riskWeight = 1.0;
            this.w(120L, 190L);
            this.x(80L, 135L);
            this.cLu = 600L;
            this.cLv = 14;
            this.cLw = 70L;
            this.cLx = 160L;
            this.cLy = 7;
            this.cLz = 90L;
            this.cLA = 210L;
            this.cLB = 18;
        }
    }

    static {
        cLC.put("EASY", new qS(0.7, 1.5, 220L, 320L, 130L, 190L, 800L, 35, 180L, 380L, 18, 160L, 360L, 45));
        cLC.put("MEDIUM", new qS(1.3, 1.0, 120L, 190L, 80L, 135L, 600L, 14, 70L, 160L, 7, 90L, 210L, 18));
        cLC.put("HARD", new qS(1.5, 0.8, 15L, 35L, 13L, 45L, 500L, 4, 20L, 55L, 2, 40L, 90L, 5));
        cLC.put("PRO", new qS(2.0, 0.5, 3L, 14L, 2L, 18L, 500L, 0, 0L, 0L, 0, 0L, 0L, 0));
    }
}

