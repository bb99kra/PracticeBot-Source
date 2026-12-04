/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  javax.annotation.Nullable
 *  org.bukkit.ChatColor
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 */
package com.sheldera.practicebot.x;

import com.mojang.authlib.GameProfile;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.DespawnReason;
import com.sheldera.nexusnpc.api.event.SpawnReason;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerTask;
import com.sheldera.nexusnpc.core.trait.SkinTrait;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.hZ;
import com.sheldera.practicebot.x.ia;
import com.sheldera.practicebot.x.if;
import com.sheldera.practicebot.x.ig;
import com.sheldera.practicebot.x.kY;
import com.sheldera.practicebot.x.ln;
import com.sheldera.practicebot.x.nL;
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
    private final Map<hZ, Void> blF = Collections.synchronizedMap(new WeakHashMap(15));
    private SchedulerTask blG;
    private volatile ln blH;
    private volatile UUID blI;
    private final String blJ;
    private static final Map<String, hQ> blK;
    public static final String blL;
    public static final String blM;
    private static final /* synthetic */ String blN;
    private static final /* synthetic */ String blO;
    private static final /* synthetic */ String blP;
    private static final /* synthetic */ String blQ;
    private static final /* synthetic */ String blR;
    private static final /* synthetic */ String blS;
    private static final /* synthetic */ String blT;
    private static final /* synthetic */ String blU;
    private static final /* synthetic */ String blV;
    private static final /* synthetic */ String blW;
    private static final /* synthetic */ String blX;
    private static final /* synthetic */ String blY;
    private static final /* synthetic */ String blZ;
    private static final /* synthetic */ String bma;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    hQ(String string) {
        this.blJ = string.toLowerCase(Locale.ROOT);
        Map<String, hQ> map = blK;
        synchronized (map) {
            if (blK.containsKey(this.blJ)) {
                throw new IllegalArgumentException(blN + string);
            }
            blK.put(this.blJ, this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean a(hZ hZ2) {
        Objects.requireNonNull(hZ2);
        NPC nPC = hZ2.getNPC();
        SkinTrait skinTrait = nPC.l(SkinTrait.class);
        String string = (String)nPC.mU().l1(blO);
        String string2 = skinTrait.getTexture();
        if (this.blJ.equals(string) && string2 != null && !string2.equals(blP)) {
            hQ.a(hZ2, new ln(blQ, string2, skinTrait.getSignature()));
            if (!skinTrait.shouldUpdateSkins()) {
                return true;
            }
        }
        if (!this.qe()) {
            String string3 = ChatColor.stripColor((String)nPC.jx()).toLowerCase(Locale.ROOT);
            if (!skinTrait.shouldUpdateSkins() && !skinTrait.fetchDefaultSkin() && this.blJ.equals(string3)) {
                return false;
            }
            if (this.blD) {
                return true;
            }
            if (!this.blB) {
                this.qb();
            }
            Map<hZ, Void> map = this.blF;
            synchronized (map) {
                this.blF.put(hZ2, null);
            }
            return false;
        }
        hQ.a(hZ2, this.blJ, this.blI, this.blH);
        return true;
    }

    public void b(hZ hZ2) {
        Objects.requireNonNull(hZ2);
        NPC nPC = hZ2.getNPC();
        Entity entity = nPC.jw();
        if (entity == null || !this.a(nPC, hZ2)) {
            return;
        }
        NexusCoreAPI.in().b(entity, () -> {
            if (nPC.jw() != entity || !this.a(nPC, hZ2) || !this.a(hZ2)) {
                return;
            }
            Location location = entity.getLocation().clone();
            if (!nPC.a(DespawnReason.PENDING_RESPAWN)) {
                return;
            }
            NexusCoreAPI.in().a(location, () -> {
                if (nPC.jw() == null) {
                    nPC.a(location, SpawnReason.RESPAWN);
                }
            }, 1L);
        });
    }

    private boolean a(NPC nPC, hZ hZ2) {
        Entity entity = nPC.getCosmeticEntity();
        if (!(entity instanceof hZ)) {
            return false;
        }
        return hQ.d((hZ)entity) == hQ.d(hZ2);
    }

    private synchronized void qb() {
        if (this.blB) {
            return;
        }
        int n2 = gw.MAX_NPC_SKIN_RETRIES.asInt();
        if (n2 > -1 && this.blC >= n2) {
            Messaging.m(() -> blZ + this.blJ + bma);
            return;
        }
        if (this.blJ.length() < 3 || this.blJ.length() > 16) {
            return;
        }
        if (this.blJ.toLowerCase(Locale.ROOT).startsWith(blR)) {
            return;
        }
        this.blB = true;
        if.a(this.blJ, (ig ig2) -> {
            switch (ig2.qp()) {
                case NOT_FOUND: {
                    this.blE = false;
                    this.blD = true;
                    this.blB = false;
                    break;
                }
                case TOO_MANY_REQUESTS: {
                    if (n2 == 0) {
                        this.blD = true;
                        this.blB = false;
                        break;
                    }
                    ++this.blC;
                    long l2 = gw.NPC_SKIN_RETRY_DELAY.asTicks();
                    this.blG = NexusCoreAPI.in().a(() -> {
                        this.blB = false;
                        this.qb();
                    }, l2);
                    Messaging.m(() -> blW + this.blJ + blX + l2 + blY);
                    break;
                }
                case SUCCESS: {
                    this.blD = true;
                    this.blB = false;
                    GameProfile gameProfile = ig2.qo();
                    this.a(gameProfile);
                    break;
                }
                default: {
                    this.blD = true;
                    this.blB = false;
                }
            }
        });
    }

    private synchronized void qc() {
        if (this.blB) {
            return;
        }
        int n2 = gw.MAX_NPC_SKIN_RETRIES.asInt();
        if (n2 > -1 && this.blC >= n2) {
            Messaging.m(() -> blZ + this.blJ + bma);
            return;
        }
        if (this.blJ.length() < 3 || this.blJ.length() > 16) {
            return;
        }
        if (this.blJ.toLowerCase(Locale.ROOT).startsWith(blR)) {
            return;
        }
        this.blB = true;
        if.b(this.blJ, ig2 -> {
            switch (ig2.qp()) {
                case NOT_FOUND: {
                    this.blE = false;
                    this.blD = true;
                    this.blB = false;
                    break;
                }
                case TOO_MANY_REQUESTS: {
                    if (n2 == 0) {
                        this.blD = true;
                        this.blB = false;
                        break;
                    }
                    ++this.blC;
                    int n3 = gw.NPC_SKIN_RETRY_DELAY.asTicks();
                    this.blG = NexusCoreAPI.in().a(() -> {
                        this.blB = false;
                        this.qc();
                    }, n3);
                    Messaging.m(() -> blW + this.blJ + blX + n3 + blY);
                    break;
                }
                case SUCCESS: {
                    this.blD = true;
                    this.blB = false;
                    GameProfile gameProfile = ig2.qo();
                    this.a(gameProfile);
                    break;
                }
                default: {
                    this.blD = true;
                    this.blB = false;
                }
            }
        });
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

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void a(@Nullable GameProfile gameProfile) {
        ArrayList<hZ> arrayList;
        if (gameProfile == null) {
            this.blE = false;
            return;
        }
        kY kY2 = kY.aq(gameProfile);
        if (!kY2.bzt.toLowerCase(Locale.ROOT).equals(this.blJ)) {
            Messaging.d(blS + kY2.bzt + blT + this.blJ + blU);
        }
        this.blI = kY2.bzv;
        this.blH = ln.aw(gameProfile);
        Map<hZ, Void> map = this.blF;
        synchronized (map) {
            arrayList = new ArrayList<hZ>(this.blF.keySet());
            this.blF.clear();
        }
        for (hZ hZ2 : arrayList) {
            this.b(hZ2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void qg() {
        Map<String, hQ> map = blK;
        synchronized (map) {
            for (hQ hQ2 : blK.values()) {
                Map<hZ, Void> map2 = hQ2.blF;
                synchronized (map2) {
                    hQ2.blF.clear();
                }
                if (hQ2.blG == null) continue;
                hQ2.blG.cancel();
            }
            blK.clear();
        }
    }

    public static hQ c(hZ hZ2) {
        return hQ.a(hZ2, false);
    }

    public static hQ a(hZ hZ2, boolean bl2) {
        Objects.requireNonNull(hZ2);
        return hQ.a(hZ2.getSkinName(), bl2);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static hQ a(String string, boolean bl2) {
        hQ hQ2;
        Objects.requireNonNull(string);
        string = string.toLowerCase(Locale.ROOT);
        Map<String, hQ> map = blK;
        synchronized (map) {
            hQ2 = blK.get(string);
            if (hQ2 == null) {
                return new hQ(string);
            }
        }
        if (bl2) {
            hQ2.qc();
        }
        return hQ2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static boolean aK(String string) {
        Map<String, hQ> map = blK;
        synchronized (map) {
            return blK.containsKey(string);
        }
    }

    private static void a(hZ hZ2, String string, UUID uUID, ln ln2) {
        NPC nPC = hZ2.getNPC();
        SkinTrait skinTrait = nPC.l(SkinTrait.class);
        nPC.mU().f(blO, string);
        nPC.mU().f(blV, uUID.toString());
        if (ln2.bMB != null) {
            skinTrait.applyTextureInternal(ln2.bMA == null ? "" : ln2.bMA, ln2.bMB);
            hQ.a(hZ2, ln2);
        } else {
            skinTrait.clearTexture();
        }
    }

    private static void a(hZ hZ2, ln ln2) {
        GameProfile gameProfile = hZ2.gameProfile();
        ln ln3 = ln.aw(gameProfile);
        if (ln3 != null && ln3.bMB.equals(ln2.bMB) && ln3.bMA != null && ln3.bMA.equals(ln2.bMA)) {
            return;
        }
        hZ2.applyTexture(ln2);
    }

    private static hZ d(hZ hZ2) {
        hZ hZ3;
        while (hZ2 instanceof ia && (hZ3 = ((ia)hZ2).getUnderlying()) != hZ2) {
            hZ2 = hZ3;
        }
        return hZ2;
    }

    static {
        blL = nL.h("sLK+Pm6vEZ29j6A5xO3uUw==", -341280175);
        blM = nL.h("EQO/Pn/b6BKOU8jT8d0OpRMIgq/K", -1318167465);
        blN = nL.h("1GXDCy8nF7nUIG2UUJVCcHeWpmn/5QXK4nKaK5RI", -1296269837);
        blO = nL.h("+0KFAUkGpSaRByzXueV0eCDE4t8e", 1855616640);
        blP = nL.h("KbDcTUo=", -1027885681);
        blQ = nL.h("s0gywsZzJbs=", 1941913677);
        blR = nL.h("3vPAOA==", -328719596);
        blS = nL.h("13lfi/ZQylLKfp1IvCD3HGCU", -2086111752);
        blT = nL.h("bDep7jzFQGCJB4y0cES3CKM=", -1691630174);
        blU = nL.h("W0pQ2OyhEOMwXag6u1Z3z5AvyoD4Qq5TtdcBByyveYMbGicS9D6Nir5n9HoCrQ==", 947615331);
        blV = nL.h("URocNs4rv1gaIaXGuPbLZg==", 1824622284);
        blW = nL.h("rsodh2nSEJw9uNf/O6bow4332JgLKcpuVw==", 1480916140);
        blX = nL.h("gLg1V7E=", 1153388843);
        blY = nL.h("7eXiK4TeMQ==", 951258792);
        blZ = nL.h("f7dmagNIDQ8ld4Yja0HLCHoW7mod7wcHtURoh/nZ87PlBvOg", -2119898570);
        bma = nL.h("6g==", 325839765);
        blK = new HashMap<String, hQ>(20);
    }
}

