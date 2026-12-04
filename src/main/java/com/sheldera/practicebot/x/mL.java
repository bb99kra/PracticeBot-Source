/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityDimensions
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.ai.navigation.PathNavigation
 *  net.minecraft.world.entity.animal.equine.AbstractHorse
 *  net.minecraft.world.level.pathfinder.Node
 *  net.minecraft.world.level.pathfinder.Path
 *  net.minecraft.world.level.pathfinder.PathType
 *  org.bukkit.Material
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Entity
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import com.sheldera.nexusnpc.nms.v26_1_R1.util.NMSImpl;
import com.sheldera.practicebot.x.ht;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.mD;
import com.sheldera.practicebot.x.mP;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.equine.AbstractHorse;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.level.pathfinder.PathType;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

public class mL
implements ht {
    float bRh;
    CancelReason aps;
    final /* synthetic */ PathNavigation bVt;
    final /* synthetic */ NavigatorParameters bVu;
    final /* synthetic */ Entity bVv;
    final /* synthetic */ float bVw;
    final /* synthetic */ net.minecraft.world.entity.Entity bVx;
    final /* synthetic */ Function bVy;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public mL(NMSImpl nMSImpl, PathNavigation pathNavigation, NavigatorParameters navigatorParameters, Entity entity, float f2, net.minecraft.world.entity.Entity entity2, Function function) {
        this.bVt = pathNavigation;
        this.bVu = navigatorParameters;
        this.bVv = entity;
        this.bVw = f2;
        this.bVx = entity2;
        this.bVy = function;
    }

    private List<Block> a(Entity entity, Path path) {
        ArrayList<Block> arrayList = new ArrayList<Block>();
        for (int i2 = 0; i2 < path.getNodeCount(); ++i2) {
            Node node = path.getNode(i2);
            arrayList.add(entity.getWorld().getBlockAt(node.x, node.y, node.z));
        }
        return arrayList;
    }

    @Override
    public CancelReason getCancelReason() {
        return this.aps;
    }

    @Override
    public Iterable<Vector> getPath() {
        return new mP(this.bVt);
    }

    @Override
    public void stop() {
        Path path = NMSImpl.a(this.bVt);
        if (this.bVu.iU() && path != null) {
            List<Block> list = this.a(this.bVv, path);
            lp.a(list, null);
        }
        if (this.bVw >= 0.0f) {
            if (this.bVx instanceof mD) {
                ((mD)this.bVx).setPathfindingMalus(PathType.WATER, this.bVw);
            } else {
                ((Mob)this.bVx).setPathfindingMalus(PathType.WATER, this.bVw);
            }
        }
        this.bVt.stop();
    }

    @Override
    public boolean update() {
        if (this.bVu.jh() != this.bRh) {
            net.minecraft.world.entity.Entity entity = NMSImpl.getHandle(this.bVv);
            EntityDimensions entityDimensions = null;
            try {
                entityDimensions = NMSImpl.bUa.invoke(entity);
                if (entity instanceof AbstractHorse) {
                    NMSImpl.bUb.invoke(entity, EntityDimensions.fixed((float)Math.min(0.99f, entityDimensions.width()), (float)entityDimensions.height()));
                }
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
            if (!((Boolean)this.bVy.apply(this.bVt)).booleanValue()) {
                this.aps = CancelReason.STUCK;
            }
            try {
                NMSImpl.bUb.invoke(entity, entityDimensions);
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
            if (this.bVu.iU() && NMSImpl.a(this.bVt) != null) {
                lp.a(this.a(this.bVv, NMSImpl.a(this.bVt)), Material.DANDELION);
            }
            this.bRh = this.bVu.jh();
        }
        this.bVt.setSpeedModifier((double)this.bVu.jh());
        return this.bVt.isDone();
    }
}

