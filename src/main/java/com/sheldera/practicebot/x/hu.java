/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.AttackStrategy;
import com.sheldera.nexusnpc.api.ai.EntityTarget;
import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.nexusnpc.api.ai.PathStrategy;
import com.sheldera.nexusnpc.api.ai.PathfinderType;
import com.sheldera.nexusnpc.api.ai.TargetType;
import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.BoundingBox;
import com.sheldera.practicebot.x.hv;
import com.sheldera.practicebot.x.hw;
import com.sheldera.practicebot.x.hx;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.util.Vector;

public class hu
implements EntityTarget,
PathStrategy {
    private final boolean bit;
    private int biu;
    CancelReason cancelReason;
    private final Entity biv;
    final NPC biw;
    final NavigatorParameters bix;
    final Entity biy;
    private hx biz;
    private int bgg = -1;
    private static final /* synthetic */ String biA;
    private static final /* synthetic */ String biB;

    public hu(NPC nPC, Entity entity, boolean bl2, NavigatorParameters navigatorParameters) {
        this.biw = nPC;
        this.bix = navigatorParameters;
        this.biv = nPC.jw();
        this.biy = entity;
        hx hx2 = lc.getTargetNavigator(nPC.jw(), entity, navigatorParameters);
        this.biz = hx2 != null && navigatorParameters.je() == PathfinderType.MINECRAFT ? hx2 : new hv(this);
        this.bit = bl2;
    }

    private boolean pM() {
        BoundingBox boundingBox = lc.getBoundingBox(this.biv);
        BoundingBox boundingBox2 = lc.getBoundingBox(this.biy);
        return this.biu <= 0 && boundingBox.aIp > boundingBox2.aIs && boundingBox.aIs < boundingBox2.aIp && this.biv.getLocation().distance(this.biy.getLocation()) <= this.bix.iN() && ((LivingEntity)this.biv).hasLineOfSight(this.biy);
    }

    @Override
    public void clearCancelReason() {
        this.cancelReason = null;
    }

    @Override
    public CancelReason getCancelReason() {
        return this.cancelReason;
    }

    @Override
    public Location getCurrentDestination() {
        return this.biz.getCurrentDestination();
    }

    @Override
    public Iterable<Vector> getPath() {
        return this.biz.getPath();
    }

    @Override
    public Entity getTarget() {
        return this.biy;
    }

    @Override
    public Location getTargetAsLocation() {
        return this.getTarget().getLocation();
    }

    @Override
    public TargetType getTargetType() {
        return TargetType.ENTITY;
    }

    @Override
    public boolean isAggressive() {
        return this.bit;
    }

    @Override
    public void stop() {
        this.biz.stop();
    }

    public String toString() {
        return biA + this.biy + biB;
    }

    @Override
    public boolean update() {
        if (this.biy == null || !this.biy.isValid()) {
            this.cancelReason = CancelReason.TARGET_DIED;
            return true;
        }
        if (this.biy.getWorld() != this.biv.getWorld()) {
            this.cancelReason = CancelReason.TARGET_MOVED_WORLD;
            return true;
        }
        if (this.cancelReason != null) {
            return true;
        }
        if (this.bix.jj() > 0.0f && !(this.biz instanceof hw)) {
            this.biz = new hw(this, this.biz);
        }
        if (!this.bit && this.bix.a(this.biv.getLocation(), this.biy.getLocation())) {
            this.stop();
            return false;
        }
        if (this.bgg == -1 || this.bgg++ > this.bix.jl()) {
            this.biz.setPath();
            this.bgg = 0;
        }
        this.biz.update();
        lc.look(this.biv, this.biy);
        if (this.bit && this.pM()) {
            AttackStrategy attackStrategy = this.bix.iO();
            if (attackStrategy != null && !attackStrategy.handle((LivingEntity)this.biv, (LivingEntity)this.getTarget()) && attackStrategy != this.bix.iV()) {
                this.bix.iV().handle((LivingEntity)this.biv, (LivingEntity)this.getTarget());
            }
            this.biu = this.bix.iM();
        }
        --this.biu;
        return false;
    }

    static {
        biA = nL.h("d1rG+0Sq/fw+nbTxM8auGuZ6nIXia46FGg==", -1312982536);
        biB = nL.h("Yg==", -388395346);
    }
}

