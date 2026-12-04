/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.EventHandler
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.NPCRightClickEvent;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitEventHandler;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerTask;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import org.bukkit.event.EventHandler;

@TraitName(value="pausepathfinding")
public class PausePathfindingTrait
extends Trait {
    @Persist(value="lockoutduration")
    private int lockoutDuration = -1;
    @Persist(value="pauseticks")
    private int pauseTicks;
    @Persist(value="playerrange")
    private double playerRange = -1.0;
    @Persist(value="rightclick")
    private boolean rightclick;
    private int t;
    private SchedulerTask unpauseTaskId = null;
    private static final /* synthetic */ String $e$0;

    public PausePathfindingTrait() {
        super($e$0);
    }

    public int getLockoutDuration() {
        return this.lockoutDuration;
    }

    public int getPauseDuration() {
        return this.pauseTicks;
    }

    public double getPlayerRangeInBlocks() {
        return this.playerRange;
    }

    @TraitEventHandler(nO=@EventHandler(ignoreCancelled=true))
    public void onInteract(NPCRightClickEvent nPCRightClickEvent) {
        if (this.lockoutDuration > this.t || !this.rightclick) {
            return;
        }
        this.pause();
        nPCRightClickEvent.y(true);
    }

    private void pause() {
        if (this.unpauseTaskId != null) {
            this.unpauseTaskId.cancel();
        }
        this.npc.jn().cancelNavigation();
        this.npc.jn().q(true);
        this.unpauseTaskId = NexusCoreAPI.in().a(this.npc.jw(), () -> {
            lc.setPitch(this.npc.jw(), 0.0f);
            this.npc.jn().q(false);
        }, this.pauseTicks <= 0 ? 20L : (long)this.pauseTicks);
        this.t = 0;
    }

    public boolean pauseOnRightClick() {
        return this.rightclick;
    }

    @Override
    public void run() {
        if (this.lockoutDuration > this.t++ || this.playerRange == -1.0 || !this.npc.nv() || this.unpauseTaskId == null && !this.npc.jn().isNavigating()) {
            return;
        }
        if (NexusCoreAPI.ii().a(this.npc.jw(), this.npc.nr(), this.playerRange).iterator().hasNext()) {
            this.pause();
        }
    }

    public void setLockoutDuration(int n2) {
        this.lockoutDuration = n2;
    }

    public void setPauseDuration(int n2) {
        this.pauseTicks = n2;
    }

    public void setPauseOnRightClick(boolean bl2) {
        this.rightclick = bl2;
    }

    public void setPlayerRange(double d2) {
        this.playerRange = d2;
    }

    static {
        $e$0 = nL.h("UIP2ijLjeAOKHKTJBDqpeg==", -59459112);
    }
}

