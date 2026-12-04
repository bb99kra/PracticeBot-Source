/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.bukkit.Effect
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.block.BlockFace
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.ai.AbstractPathStrategy;
import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.nexusnpc.api.ai.TargetType;
import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import com.sheldera.nexusnpc.api.astar.AStarMachine;
import com.sheldera.nexusnpc.api.astar.AStarMachine$AStarState;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.FlyingBlockExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.Path;
import com.sheldera.nexusnpc.api.astar.pathfinder.VectorGoal;
import com.sheldera.nexusnpc.api.astar.pathfinder.VectorNode;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.hy;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lh;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import org.bukkit.Effect;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;

public class hr
extends AbstractPathStrategy {
    private int bhZ;
    private final NPC bii;
    private final NavigatorParameters bij;
    private Path bhU;
    private boolean bik;
    private AStarMachine$AStarState<VectorNode> bib;
    private final Location bil;
    private Vector avQ;
    private static AStarMachine<VectorNode, Path> bhW;
    private static final /* synthetic */ String bim;
    private static final /* synthetic */ String bin;

    public hr(NPC nPC, Iterable<Vector> iterable, NavigatorParameters navigatorParameters) {
        super(TargetType.LOCATION);
        ArrayList arrayList = Lists.newArrayList(iterable);
        this.bil = ((Vector)arrayList.get(arrayList.size() - 1)).toLocation(nPC.nr().getWorld());
        this.bij = navigatorParameters;
        this.bii = nPC;
        this.a(new Path(arrayList));
    }

    public hr(NPC nPC, Location location, NavigatorParameters navigatorParameters) {
        super(TargetType.LOCATION);
        this.bil = location;
        this.bij = navigatorParameters;
        this.bii = nPC;
    }

    @Override
    public Location getCurrentDestination() {
        return this.avQ != null ? this.avQ.toLocation(this.bii.jw().getWorld()) : this.bil.clone();
    }

    @Override
    public Iterable<Vector> getPath() {
        return this.bhU == null ? null : this.bhU.getPath();
    }

    @Override
    public Location getTargetAsLocation() {
        return this.bil;
    }

    private void pL() {
        boolean bl2 = false;
        for (BlockExaminer blockExaminer : this.bij.iZ()) {
            if (!(blockExaminer instanceof FlyingBlockExaminer)) continue;
            bl2 = true;
            break;
        }
        if (!bl2) {
            this.bij.a(new FlyingBlockExaminer());
        }
        Location location = this.bii.jw().getLocation();
        VectorGoal vectorGoal = new VectorGoal(this.bil, (float)this.bij.jd());
        this.bib = bhW.b(vectorGoal, new VectorNode(vectorGoal, location, new hy(location, this.bij.jf()), this.bij));
    }

    public void a(Path path) {
        this.bhU = path;
        if (this.bhU == null || this.bhU.jY()) {
            this.setCancelReason(CancelReason.STUCK);
        } else {
            this.avQ = this.bhU.ka();
            if (this.bij.iU()) {
                lp.a(this.bhU.b(this.bii.jw().getWorld()), lp.c(bim, bin));
            }
        }
        this.bik = true;
    }

    @Override
    public void stop() {
        if (this.bhU != null && this.bij.iU()) {
            lp.a(this.bhU.b(this.bii.jw().getWorld()), null);
        }
        this.bhU = null;
    }

    @Override
    public boolean update() {
        ItemStack itemStack;
        if (!this.bik) {
            if (this.bib == null) {
                this.pL();
            }
            int n2 = gw.NEXUS_PATHFINDER_MAXIMUM_ASTAR_ITERATIONS.asInt();
            int n3 = gw.NEXUS_PATHFINDER_ASTAR_ITERATIONS_PER_TICK.asInt();
            Path path = bhW.a(this.bib, n3);
            if (path == null) {
                if (this.bib.isEmpty()) {
                    this.setCancelReason(CancelReason.STUCK);
                }
                if (n3 > 0 && n2 > 0) {
                    this.bhZ += n3;
                    if (this.bhZ > n2) {
                        this.setCancelReason(CancelReason.STUCK);
                    }
                }
            } else {
                this.a(path);
            }
        }
        if (this.getCancelReason() != null || this.bhU == null || this.bhU.jY()) {
            return true;
        }
        Location location = this.bii.jw().getLocation();
        if (this.bij.a(location.toVector(), this.avQ)) {
            this.bhU.a(this.bii);
            if (this.bhU.jY()) {
                return true;
            }
            this.avQ = this.bhU.ka();
        }
        if (this.bij.iU()) {
            this.bii.jw().getWorld().playEffect(this.avQ.toLocation(this.bii.jw().getWorld()), Effect.ENDER_SIGNAL, 0);
        }
        if (this.bii.jw().getType() == EntityType.PLAYER && SpigotUtil.oE()[1] > 8 && (itemStack = ((Player)this.bii.jw()).getInventory().getChestplate()) != null && itemStack.getType() == Material.ELYTRA && !MinecraftBlockExaminer.b(location.getBlock().getRelative(BlockFace.DOWN))) {
            lh.START_ELYTRA.play((Player)this.bii.jw());
        }
        Vector vector = this.avQ;
        double d2 = vector.getX() - location.getX();
        double d3 = vector.getY() - location.getY();
        double d4 = vector.getZ() - location.getZ();
        Vector vector2 = this.bii.jw().getVelocity();
        double d5 = vector2.getX();
        double d6 = vector2.getY();
        double d7 = vector2.getZ();
        d5 += (Math.signum(d2) * 0.5 - d5) * 0.1;
        d6 += (Math.signum(d3) - d6) * 0.1;
        d7 += (Math.signum(d4) * 0.5 - d7) * 0.1;
        vector2.setX(d5).setY(d6).setZ(d7).multiply(this.bij.jg());
        this.bii.jw().setVelocity(vector2);
        if (this.bii.jw().getType() != EntityType.ENDER_DRAGON) {
            lc.setVerticalMovement(this.bii.jw(), 0.5);
            lp.d(this.bii.jw(), vector.toLocation(this.bii.jw().getWorld()));
        }
        this.bhU.run(this.bii);
        return false;
    }

    static {
        bim = nL.h("6xvKrCVT9oYb", 1985309154);
        bin = nL.h("xyOaFtg4OGespAw/Dw==", -2131227747);
        bhW = AStarMachine.jQ();
    }
}

