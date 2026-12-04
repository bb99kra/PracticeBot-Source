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
import com.sheldera.nexusnpc.nms.v26_2_R1.util.NMSImpl;
import com.sheldera.practicebot.x.ht;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nD;
import com.sheldera.practicebot.x.nr;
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

public class nz
implements ht {
    float bRh;
    CancelReason aps;
    final /* synthetic */ PathNavigation bZF;
    final /* synthetic */ NavigatorParameters bZG;
    final /* synthetic */ Entity bZH;
    final /* synthetic */ float bZI;
    final /* synthetic */ net.minecraft.world.entity.Entity bZJ;
    final /* synthetic */ Function bZK;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public nz(NMSImpl nMSImpl, PathNavigation pathNavigation, NavigatorParameters navigatorParameters, Entity entity, float f2, net.minecraft.world.entity.Entity entity2, Function function) {
        this.bZF = pathNavigation;
        this.bZG = navigatorParameters;
        this.bZH = entity;
        this.bZI = f2;
        this.bZJ = entity2;
        this.bZK = function;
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
        return new nD(this.bZF);
    }

    @Override
    public void stop() {
        Path path = NMSImpl.a(this.bZF);
        if (this.bZG.iU() && path != null) {
            List<Block> list = this.a(this.bZH, path);
            lp.a(list, null);
        }
        if (this.bZI >= 0.0f) {
            if (this.bZJ instanceof nr) {
                ((nr)this.bZJ).setPathfindingMalus(PathType.WATER, this.bZI);
            } else {
                ((Mob)this.bZJ).setPathfindingMalus(PathType.WATER, this.bZI);
            }
        }
        this.bZF.stop();
    }

    @Override
    public boolean update() {
        if (this.bZG.jh() != this.bRh) {
            net.minecraft.world.entity.Entity entity = NMSImpl.getHandle(this.bZH);
            EntityDimensions entityDimensions = null;
            try {
                entityDimensions = NMSImpl.bYj.invoke(entity);
                if (entity instanceof AbstractHorse) {
                    NMSImpl.bYk.invoke(entity, EntityDimensions.fixed((float)Math.min(0.99f, entityDimensions.width()), (float)entityDimensions.height()));
                }
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
            if (!((Boolean)this.bZK.apply(this.bZF)).booleanValue()) {
                this.aps = CancelReason.STUCK;
            }
            try {
                NMSImpl.bYk.invoke(entity, entityDimensions);
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
            if (this.bZG.iU() && NMSImpl.a(this.bZF) != null) {
                lp.a(this.a(this.bZH, NMSImpl.a(this.bZF)), Material.DANDELION);
            }
            this.bRh = this.bZG.jh();
        }
        this.bZF.setSpeedModifier((double)this.bZG.jh());
        return this.bZF.isDone();
    }
}

