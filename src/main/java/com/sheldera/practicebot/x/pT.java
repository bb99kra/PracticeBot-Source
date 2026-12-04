/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.block.Block
 *  org.bukkit.block.BlockFace
 *  org.bukkit.block.data.BlockData
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.pS;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.data.BlockData;

final class pT
extends Record {
    private final pS cFL;
    private final int cFM;
    private final UUID cFN;
    private final Block cFO;
    private final Block cFP;
    private final BlockFace cFQ;
    private final Location cFR;
    private final Material cFS;
    private final BlockData cFT;
    private final BlockData cFU;
    private final BlockData cFV;

    pT(pS pS2, int n2, UUID uUID, Block block, Block block2, BlockFace blockFace, Location location, Material material, BlockData blockData, BlockData blockData2, BlockData blockData3) {
        location = location == null ? null : location.clone();
        blockData = blockData == null ? null : blockData.clone();
        blockData2 = blockData2 == null ? null : blockData2.clone();
        blockData3 = blockData3 == null ? null : blockData3.clone();
        this.cFL = pS2;
        this.cFM = n2;
        this.cFN = uUID;
        this.cFO = block;
        this.cFP = block2;
        this.cFQ = blockFace;
        this.cFR = location;
        this.cFS = material;
        this.cFT = blockData;
        this.cFU = blockData2;
        this.cFV = blockData3;
    }

    public Location Ge() {
        return this.cFR == null ? null : this.cFR.clone();
    }

    public BlockData Gf() {
        return this.cFT == null ? null : this.cFT.clone();
    }

    public BlockData Gg() {
        return this.cFU == null ? null : this.cFU.clone();
    }

    public BlockData Gh() {
        return this.cFV == null ? null : this.cFV.clone();
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{pT.class, "kind;npcId;actorId;target;clickedBlock;clickedFace;aimPoint;requiredItem;originalTargetData;proposedData;originalSupportData", "cFL", "cFM", "cFN", "cFO", "cFP", "cFQ", "cFR", "cFS", "cFT", "cFU", "cFV"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{pT.class, "kind;npcId;actorId;target;clickedBlock;clickedFace;aimPoint;requiredItem;originalTargetData;proposedData;originalSupportData", "cFL", "cFM", "cFN", "cFO", "cFP", "cFQ", "cFR", "cFS", "cFT", "cFU", "cFV"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{pT.class, "kind;npcId;actorId;target;clickedBlock;clickedFace;aimPoint;requiredItem;originalTargetData;proposedData;originalSupportData", "cFL", "cFM", "cFN", "cFO", "cFP", "cFQ", "cFR", "cFS", "cFT", "cFU", "cFV"}, this, object);
    }

    public pS Gi() {
        return this.cFL;
    }

    public int Gj() {
        return this.cFM;
    }

    public UUID Gk() {
        return this.cFN;
    }

    public Block Gl() {
        return this.cFO;
    }

    public Block Gm() {
        return this.cFP;
    }

    public BlockFace Gn() {
        return this.cFQ;
    }

    public Material Go() {
        return this.cFS;
    }
}

