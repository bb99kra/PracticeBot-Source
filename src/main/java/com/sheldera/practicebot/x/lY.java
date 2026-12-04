/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityInsentient
 *  net.minecraft.world.entity.EntitySize
 *  net.minecraft.world.entity.ai.navigation.NavigationAbstract
 *  net.minecraft.world.entity.animal.equine.EntityHorseAbstract
 *  net.minecraft.world.level.pathfinder.PathEntity
 *  net.minecraft.world.level.pathfinder.PathPoint
 *  net.minecraft.world.level.pathfinder.PathType
 *  org.bukkit.Material
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Entity
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import com.sheldera.nexusnpc.nms.v1_21_R7.util.NMSImpl;
import com.sheldera.practicebot.x.ht;
import com.sheldera.practicebot.x.lQ;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.mb;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.EntitySize;
import net.minecraft.world.entity.ai.navigation.NavigationAbstract;
import net.minecraft.world.entity.animal.equine.EntityHorseAbstract;
import net.minecraft.world.level.pathfinder.PathEntity;
import net.minecraft.world.level.pathfinder.PathPoint;
import net.minecraft.world.level.pathfinder.PathType;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

public class lY
implements ht {
    float bRh;
    CancelReason aps;
    final /* synthetic */ NavigationAbstract bRi;
    final /* synthetic */ NavigatorParameters bRj;
    final /* synthetic */ Entity bRk;
    final /* synthetic */ float bRl;
    final /* synthetic */ net.minecraft.world.entity.Entity bRm;
    final /* synthetic */ Function bRn;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public lY(NMSImpl nMSImpl, NavigationAbstract navigationAbstract, NavigatorParameters navigatorParameters, Entity entity, float f2, net.minecraft.world.entity.Entity entity2, Function function) {
        this.bRi = navigationAbstract;
        this.bRj = navigatorParameters;
        this.bRk = entity;
        this.bRl = f2;
        this.bRm = entity2;
        this.bRn = function;
    }

    private List<Block> a(Entity entity, PathEntity pathEntity) {
        ArrayList<Block> arrayList = new ArrayList<Block>();
        for (int i2 = 0; i2 < pathEntity.e(); ++i2) {
            PathPoint pathPoint = pathEntity.a(i2);
            arrayList.add(entity.getWorld().getBlockAt(pathPoint.a, pathPoint.b, pathPoint.c));
        }
        return arrayList;
    }

    @Override
    public CancelReason getCancelReason() {
        return this.aps;
    }

    @Override
    public Iterable<Vector> getPath() {
        return new mb(this.bRi);
    }

    @Override
    public void stop() {
        PathEntity pathEntity = NMSImpl.a(this.bRi);
        if (this.bRj.iU() && pathEntity != null) {
            List<Block> list = this.a(this.bRk, pathEntity);
            lp.a(list, null);
        }
        if (this.bRl >= 0.0f) {
            if (this.bRm instanceof lQ) {
                ((lQ)this.bRm).setPathfindingMalus(PathType.j, this.bRl);
            } else {
                ((EntityInsentient)this.bRm).a(PathType.j, this.bRl);
            }
        }
        this.bRi.n();
    }

    @Override
    public boolean update() {
        if (this.bRj.jh() != this.bRh) {
            net.minecraft.world.entity.Entity entity = NMSImpl.getHandle(this.bRk);
            EntitySize entitySize = null;
            try {
                entitySize = NMSImpl.bQe.invoke(entity);
                if (entity instanceof EntityHorseAbstract) {
                    NMSImpl.bQf.invoke(entity, EntitySize.c((float)Math.min(0.99f, entitySize.a()), (float)entitySize.b()));
                }
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
            if (!((Boolean)this.bRn.apply(this.bRi)).booleanValue()) {
                this.aps = CancelReason.STUCK;
            }
            try {
                NMSImpl.bQf.invoke(entity, entitySize);
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
            if (this.bRj.iU() && NMSImpl.a(this.bRi) != null) {
                lp.a(this.a(this.bRk, NMSImpl.a(this.bRi)), Material.DANDELION);
            }
            this.bRh = this.bRj.jh();
        }
        this.bRi.a((double)this.bRj.jh());
        return this.bRi.l();
    }
}

