/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.block.Block
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.astar.pathfinder.DoorExaminer$DoorOpener;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerRunnable;
import org.bukkit.Location;
import org.bukkit.block.Block;

class DoorExaminer$DoorOpener$1
extends SchedulerRunnable {
    final /* synthetic */ NPC auL;
    final /* synthetic */ Location auM;
    final /* synthetic */ Block auN;
    final /* synthetic */ DoorExaminer$DoorOpener auO;

    DoorExaminer$DoorOpener$1(DoorExaminer$DoorOpener doorOpener, NPC nPC, Location location, Block block) {
        this.auL = nPC;
        this.auM = location;
        this.auN = block;
        this.auO = doorOpener;
    }

    @Override
    public void run() {
        if (!this.auL.jn().isNavigating()) {
            if (this.auO.auI && this.auL.nr().distance(this.auM) <= 1.8) {
                this.auO.a(this.auL, this.auN);
            }
            this.cancel();
            return;
        }
        if (this.auL.nr().distance(this.auM) > 1.8) {
            this.auO.a(this.auL, this.auN);
            this.cancel();
        }
    }
}

