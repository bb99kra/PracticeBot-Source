/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.block.Block
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.oN;
import com.sheldera.practicebot.x.oT;
import com.sheldera.practicebot.x.pO;
import com.sheldera.practicebot.x.pT;
import com.sheldera.practicebot.x.po;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.util.Vector;

final class oS {
    final pO cBX;
    oN cBY;
    final List<oT> cBZ;
    final po cCa;
    final boolean cCb;
    final boolean cCc;
    boolean cCd;
    private final long cCe;
    final long cCf;
    final List<UUID> cCg = new CopyOnWriteArrayList<UUID>();
    int index;
    long cCh;
    long cCi;
    long cCj;
    long cCk;
    long cCl;
    long cCm;
    long cCn;
    int cCo;
    boolean cCp;
    boolean cCq;
    volatile boolean cCr;
    boolean cCs;
    boolean cCt;
    volatile long cCu;
    volatile UUID cCv;
    UUID cCw;
    UUID cCx;
    long cCy;
    Location cCz;
    volatile UUID cCA;
    volatile boolean cCB;
    volatile boolean cCC;
    volatile boolean cCD;
    boolean cCE;
    boolean cCF;
    volatile long cCG;
    volatile Location cCH;
    volatile Location cCI;
    volatile Vector cCJ;
    Block cCK;
    pT cCL;

    oS(pO pO2, oN oN2, List<oT> list, po po2, boolean bl2, boolean bl3, boolean bl4, long l2, long l3) {
        this.cBX = pO2;
        this.cBY = oN2;
        this.cBZ = List.copyOf(list);
        this.cCa = po2;
        this.cCb = bl2;
        this.cCc = bl3;
        this.cCd = bl4;
        this.cCe = l2;
        this.cCf = l3;
        this.cCK = oN2.czl;
    }

    oT DX() {
        return this.index >= 0 && this.index < this.cBZ.size() ? this.cBZ.get(this.index) : oT.EVADE;
    }
}

