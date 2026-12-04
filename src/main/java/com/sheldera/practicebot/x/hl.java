/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.bukkit.Effect
 *  org.bukkit.Location
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.ai.AbstractPathStrategy;
import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.nexusnpc.api.ai.PathfinderType;
import com.sheldera.nexusnpc.api.ai.TargetType;
import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import com.sheldera.nexusnpc.api.astar.AStarMachine;
import com.sheldera.nexusnpc.api.astar.pathfinder.AsyncChunkCache$PathRequest;
import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.Path;
import com.sheldera.nexusnpc.api.astar.pathfinder.SwimmingNeighbourExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.VectorNode;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.hm;
import com.sheldera.practicebot.x.ho;
import com.sheldera.practicebot.x.hp;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import org.bukkit.Effect;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.util.Vector;

public class hl
extends AbstractPathStrategy {
    private Location bhQ;
    private final Location bhR;
    private final NPC bhS;
    private final NavigatorParameters bhT;
    private Path bhU;
    private hp bhV;
    static final AStarMachine<VectorNode, Path> bhW;
    private static final /* synthetic */ String bhX;
    private static final /* synthetic */ String bhY;

    public hl(NPC nPC, Iterable<Vector> iterable, NavigatorParameters navigatorParameters) {
        super(TargetType.LOCATION);
        this.bhT = navigatorParameters;
        this.bhS = nPC;
        ArrayList arrayList = Lists.newArrayList(iterable);
        this.bhR = ((Vector)arrayList.get(arrayList.size() - 1)).toLocation(nPC.nr().getWorld());
        this.bhU = new Path(arrayList);
    }

    public hl(NPC nPC, Location location, NavigatorParameters navigatorParameters) {
        super(TargetType.LOCATION);
        this.bhT = navigatorParameters;
        this.bhS = nPC;
        if (MinecraftBlockExaminer.d(nPC.jw())) {
            navigatorParameters.a(new SwimmingNeighbourExaminer());
        }
        if (!MinecraftBlockExaminer.a(location.getBlock())) {
            location = MinecraftBlockExaminer.b(location, 2);
        }
        this.bhR = location;
        this.bhV = navigatorParameters.je() == PathfinderType.NEXUS_ASYNC ? new ho(NexusCoreAPI.ia().a(new AsyncChunkCache$PathRequest(nPC.jw().getLocation(), location, 1, navigatorParameters, gw.NEXUS_PATHFINDER_MAXIMUM_ASTAR_ITERATIONS.asInt()))) : new hm(navigatorParameters, nPC.jw().getLocation(), this.bhR);
    }

    @Override
    public Location getCurrentDestination() {
        return this.bhQ != null ? this.bhQ : this.bhR.clone();
    }

    @Override
    public Iterable<Vector> getPath() {
        return this.bhU == null ? null : this.bhU.getPath();
    }

    @Override
    public Location getTargetAsLocation() {
        return this.bhR;
    }

    @Override
    public void stop() {
        if (this.bhU != null && this.bhT.iU()) {
            lp.a(this.bhU.b(this.bhS.jw().getWorld()), null);
        }
        if (this.bhV != null) {
            this.bhV.cancel();
            this.bhV = null;
        }
        this.bhU = null;
    }

    @Override
    public boolean update() {
        CancelReason cancelReason;
        if (this.bhV != null) {
            cancelReason = this.bhV.pK();
            if (cancelReason != null) {
                this.setCancelReason(cancelReason);
                return true;
            }
            if (this.bhV.pJ() == null) {
                return false;
            }
            this.bhU = this.bhV.pJ();
            if (this.bhU != null && this.bhT.iU()) {
                lp.a(this.bhU.b(this.bhR.getWorld()), lp.c(bhX, bhY));
            }
            this.bhV = null;
        }
        if (this.getCancelReason() != null || this.bhU == null || this.bhU.jY()) {
            return true;
        }
        cancelReason = this.bhS.jw().getLocation();
        if (this.bhQ == null) {
            this.bhQ = this.bhU.ka().toLocation(cancelReason.getWorld());
        }
        if (this.bhT.a((Location)cancelReason, this.bhQ)) {
            this.bhU.a(this.bhS);
            if (this.bhU.jY()) {
                return true;
            }
            this.bhQ = null;
            return false;
        }
        if (this.bhT.iU()) {
            this.bhS.jw().getWorld().playEffect(this.bhQ, Effect.ENDER_SIGNAL, 0);
        }
        if (Messaging.ow()) {
            Vector vector = this.bhQ.clone().subtract((Location)cancelReason).toVector().normalize().multiply(0.2 * (double)this.bhT.jh());
            if (this.bhQ.distance((Location)cancelReason) < 0.12) {
                vector.multiply(Math.max(this.bhQ.distance((Location)cancelReason) / 0.12, 0.7));
            }
            this.bhS.jw().setVelocity(vector);
        } else if (this.bhS.jw() instanceof LivingEntity && this.bhS.jw().getType() != EntityType.ARMOR_STAND) {
            lc.setDestination(this.bhS.jw(), this.bhQ.getX(), this.bhQ.getY(), this.bhQ.getZ(), this.bhT.jh());
        } else {
            Vector vector = this.bhQ.toVector().subtract(cancelReason.toVector()).normalize().multiply(0.2 * (double)this.bhT.jh());
            boolean bl2 = MinecraftBlockExaminer.c(cancelReason.getBlock());
            double d2 = this.bhQ.getX() - cancelReason.getX();
            double d3 = this.bhQ.getY() - cancelReason.getY();
            double d4 = this.bhQ.getZ() - cancelReason.getZ();
            double d5 = Math.sqrt(d2 * d2 + d4 * d4);
            if (d3 >= 1.0 && d5 <= 0.4 || d3 >= 0.2 && bl2) {
                vector.add(new Vector(0.0, 0.75, 0.0));
            }
            this.bhS.jw().setVelocity(vector);
            lp.d(this.bhS.jw(), this.bhQ);
        }
        this.bhU.run(this.bhS);
        return false;
    }

    static {
        bhX = nL.h("6OOmMyb1I0xE", 2108669833);
        bhY = nL.h("jXnJDQ1PaDp0sQoFWQ==", 922321659);
        bhW = AStarMachine.jQ();
    }
}

