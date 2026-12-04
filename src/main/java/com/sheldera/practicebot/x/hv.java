/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.block.Block
 *  org.bukkit.block.BlockFace
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.PathStrategy;
import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer;
import com.sheldera.practicebot.x.hl;
import com.sheldera.practicebot.x.hr;
import com.sheldera.practicebot.x.hu;
import com.sheldera.practicebot.x.hx;
import com.sheldera.practicebot.x.nL;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.util.Vector;

class hv
implements hx {
    private int biC = 0;
    private PathStrategy biD;
    final /* synthetic */ hu biE;
    private static final /* synthetic */ String biF;

    hv(hu hu2) {
        this.biE = hu2;
    }

    @Override
    public Location getCurrentDestination() {
        if (this.biD == null) {
            return null;
        }
        return this.biD.getCurrentDestination();
    }

    @Override
    public Iterable<Vector> getPath() {
        return this.biD.getPath();
    }

    @Override
    public void setPath() {
        this.pN();
        this.biD.update();
        CancelReason cancelReason = this.biD.getCancelReason();
        if (cancelReason == CancelReason.STUCK) {
            if (this.biC++ > 10) {
                this.biE.cancelReason = this.biD.getCancelReason();
            }
        } else {
            this.biC = 0;
            this.biE.cancelReason = this.biD.getCancelReason();
        }
    }

    private void pN() {
        Location location = this.biE.bix.iY().apply(this.biE.biy);
        if (location == null) {
            throw new IllegalStateException(biF);
        }
        if (!this.biE.biw.ns()) {
            Block block = location.getBlock();
            while (!MinecraftBlockExaminer.b(block.getRelative(BlockFace.DOWN))) {
                if ((block = block.getRelative(BlockFace.DOWN)).getY() > 0) continue;
                block = location.getBlock();
                break;
            }
            location = block.getLocation();
        }
        if (this.biD != null) {
            this.biD.stop();
        }
        this.biD = this.biE.biw.ns() ? new hr(this.biE.biw, location, this.biE.bix) : new hl(this.biE.biw, location, this.biE.bix);
    }

    @Override
    public void stop() {
        if (this.biD != null) {
            this.biD.stop();
        }
    }

    @Override
    public void update() {
        this.biD.update();
    }

    static {
        biF = nL.h("xJ1o5KBIrIiAguFT4L6R8quR3bGxJLqOJeVteGw=", 118662234);
    }
}

