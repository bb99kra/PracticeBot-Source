/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Player
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.sw;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

final class sE {
    private final World cYw;
    double aiK;
    double aiL;
    double aiN;
    private double cFv;
    private double cFw;
    private double cFx;
    private boolean cFy;
    boolean cmR;
    final /* synthetic */ sw cYx;

    sE(sw sw2, Player player) {
        this.cYx = sw2;
        Location location = player.getLocation();
        Vector vector = player.getVelocity();
        this.cYw = player.getWorld();
        this.aiK = location.getX();
        this.aiL = location.getY();
        this.aiN = location.getZ();
        this.cFv = vector.getX();
        this.cFw = vector.getY();
        this.cFx = vector.getZ();
        this.cFy = player.isOnGround();
        this.cmR = this.cYw != null;
    }

    void Lx() {
        if (!this.cmR) {
            return;
        }
        this.aiK += this.cFv;
        this.aiL += this.cFw;
        this.aiN += this.cFx;
        if (!this.cFy) {
            this.cFw = (this.cFw - 0.08) * 0.98;
        }
        this.cFv *= 0.91;
        this.cFx *= 0.91;
        Block block = this.cYx.cXt.c(this.cYw, (int)Math.floor(this.aiK), (int)Math.floor(this.aiL - 0.1), (int)Math.floor(this.aiN));
        boolean bl2 = block.getType().isSolid();
        if (bl2 && this.cFw < 0.0) {
            this.cFy = true;
            this.cFw = 0.0;
            this.aiL = (double)block.getY() + 1.0;
        } else if (!bl2) {
            this.cFy = false;
        }
        Block block2 = this.cYx.cXt.c(this.cYw, (int)Math.floor(this.aiK), (int)Math.floor(this.aiL + 1.8), (int)Math.floor(this.aiN));
        if (block2.getType().isSolid() && this.cFw > 0.0) {
            this.cFw = 0.0;
        }
        this.cmR = this.aiL >= (double)this.cYw.getMinHeight() && this.aiL <= (double)this.cYw.getMaxHeight();
    }
}

