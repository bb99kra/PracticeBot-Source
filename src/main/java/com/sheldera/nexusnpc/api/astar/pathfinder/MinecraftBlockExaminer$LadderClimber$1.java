/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.block.Block
 *  org.bukkit.block.BlockFace
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer$LadderClimber;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.practicebot.x.nL;
import java.util.List;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;

class MinecraftBlockExaminer$LadderClimber$1
implements Runnable {
    Location avF = new Location(null, 0.0, 0.0, 0.0);
    boolean avG;
    final /* synthetic */ int avH;
    final /* synthetic */ List avI;
    final /* synthetic */ NPC avJ;
    final /* synthetic */ MinecraftBlockExaminer$LadderClimber avK;
    private static final /* synthetic */ String avL;

    MinecraftBlockExaminer$LadderClimber$1() {
        this.avH = n2;
        this.avI = var3_3;
        this.avJ = var4_4;
        this.avK = var1_1;
    }

    private boolean h(Material material) {
        return material.name().contains(avL);
    }

    @Override
    public void run() {
        if (this.avH + 1 >= this.avI.size()) {
            return;
        }
        Location location = this.avJ.jw().getLocation(this.avF);
        Material material = location.getBlock().getType();
        Block block = (Block)this.avI.get(this.avH + 1);
        Block block2 = (Block)this.avI.get(this.avH);
        if (this.avK.avD.c(material) || this.avK.avD.c(location.getBlock().getRelative(BlockFace.DOWN).getType()) || this.h(block.getType())) {
            if (block.getY() > block2.getY()) {
                this.avJ.jw().setVelocity(this.avJ.jw().getVelocity().setY(0.3));
                if (this.avG) {
                    this.avG = false;
                    this.avJ.setSneaking(false);
                }
            } else if (this.h(material) || this.h(block.getType())) {
                if (location.distance(block.getLocation().add(0.5, 1.0, 0.5)) < 0.4) {
                    this.avG = true;
                    this.avJ.setSneaking(true);
                }
            } else if (block.getY() < block2.getY()) {
                this.avJ.jw().setVelocity(this.avJ.jw().getVelocity().setY(-0.2));
            }
        } else if (this.avG) {
            this.avG = false;
            this.avJ.setSneaking(false);
        }
    }

    static {
        avL = nL.h("jBfzA1Pzv+ccIRE=", -1824701401);
    }
}

