/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.qQ;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;
import org.bukkit.Material;

final class rR
extends Record {
    private final int cTq;
    private final UUID cTr;
    private final int cTs;
    private final int cTt;
    private final int cTu;
    private final Material cTv;
    private final Material cTw;
    private final Material cTx;
    private final UUID cTy;
    private final long cTz;
    private final long cTA;
    private final long cTB;
    private final int cTC;
    private final int cTD;
    private final UUID cTE;
    private final long cTF;
    private final long cTG;
    private final long cTH;
    private final qQ cTI;
    private final long cTJ;
    private final boolean cTK;
    private final boolean cTL;
    private final boolean cTM;

    rR(int n2, UUID uUID, int n3, int n4, int n5, Material material, Material material2, Material material3, UUID uUID2, long l2, long l3, long l4, int n6, int n7, UUID uUID3, long l5, long l6, long l7, qQ qQ2, long l8, boolean bl2, boolean bl3, boolean bl4) {
        this.cTq = n2;
        this.cTr = uUID;
        this.cTs = n3;
        this.cTt = n4;
        this.cTu = n5;
        this.cTv = material;
        this.cTw = material2;
        this.cTx = material3;
        this.cTy = uUID2;
        this.cTz = l2;
        this.cTA = l3;
        this.cTB = l4;
        this.cTC = n6;
        this.cTD = n7;
        this.cTE = uUID3;
        this.cTF = l5;
        this.cTG = l6;
        this.cTH = l7;
        this.cTI = qQ2;
        this.cTJ = l8;
        this.cTK = bl2;
        this.cTL = bl3;
        this.cTM = bl4;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{rR.class, "mode;worldId;blockX;blockY;blockZ;blockType;aboveOneType;aboveTwoType;botId;botX;botY;botZ;botYaw;botPitch;targetId;targetX;targetY;targetZ;settings;minimumEnemyDamage;allowPostMeleeLegBase;allowAirbornePressureBase;requireExecutionAim", "cTq", "cTr", "cTs", "cTt", "cTu", "cTv", "cTw", "cTx", "cTy", "cTz", "cTA", "cTB", "cTC", "cTD", "cTE", "cTF", "cTG", "cTH", "cTI", "cTJ", "cTK", "cTL", "cTM"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{rR.class, "mode;worldId;blockX;blockY;blockZ;blockType;aboveOneType;aboveTwoType;botId;botX;botY;botZ;botYaw;botPitch;targetId;targetX;targetY;targetZ;settings;minimumEnemyDamage;allowPostMeleeLegBase;allowAirbornePressureBase;requireExecutionAim", "cTq", "cTr", "cTs", "cTt", "cTu", "cTv", "cTw", "cTx", "cTy", "cTz", "cTA", "cTB", "cTC", "cTD", "cTE", "cTF", "cTG", "cTH", "cTI", "cTJ", "cTK", "cTL", "cTM"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{rR.class, "mode;worldId;blockX;blockY;blockZ;blockType;aboveOneType;aboveTwoType;botId;botX;botY;botZ;botYaw;botPitch;targetId;targetX;targetY;targetZ;settings;minimumEnemyDamage;allowPostMeleeLegBase;allowAirbornePressureBase;requireExecutionAim", "cTq", "cTr", "cTs", "cTt", "cTu", "cTv", "cTw", "cTx", "cTy", "cTz", "cTA", "cTB", "cTC", "cTD", "cTE", "cTF", "cTG", "cTH", "cTI", "cTJ", "cTK", "cTL", "cTM"}, this, object);
    }

    public int JO() {
        return this.cTq;
    }

    public UUID Da() {
        return this.cTr;
    }

    public int IL() {
        return this.cTs;
    }

    public int IM() {
        return this.cTt;
    }

    public int IN() {
        return this.cTu;
    }

    public Material JP() {
        return this.cTv;
    }

    public Material JQ() {
        return this.cTw;
    }

    public Material JR() {
        return this.cTx;
    }

    public UUID Jd() {
        return this.cTy;
    }

    public long JS() {
        return this.cTz;
    }

    public long JT() {
        return this.cTA;
    }

    public long JU() {
        return this.cTB;
    }

    public int JV() {
        return this.cTC;
    }

    public int JW() {
        return this.cTD;
    }

    public UUID IR() {
        return this.cTE;
    }

    public long JX() {
        return this.cTF;
    }

    public long JY() {
        return this.cTG;
    }

    public long JZ() {
        return this.cTH;
    }

    public qQ Ka() {
        return this.cTI;
    }

    public long Kb() {
        return this.cTJ;
    }

    public boolean Kc() {
        return this.cTK;
    }

    public boolean Kd() {
        return this.cTL;
    }

    public boolean Ke() {
        return this.cTM;
    }
}

