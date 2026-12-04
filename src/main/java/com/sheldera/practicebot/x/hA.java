/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterables
 *  org.bukkit.Bukkit
 *  org.bukkit.Chunk
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.event.Event
 *  org.bukkit.event.player.PlayerTeleportEvent$TeleportCause
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.Iterables;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.ai.EntityTarget;
import com.sheldera.nexusnpc.api.ai.Navigator;
import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.nexusnpc.api.ai.PathStrategy;
import com.sheldera.nexusnpc.api.ai.PathfinderType;
import com.sheldera.nexusnpc.api.ai.StuckAction;
import com.sheldera.nexusnpc.api.ai.TargetType;
import com.sheldera.nexusnpc.api.ai.TeleportStuckAction;
import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import com.sheldera.nexusnpc.api.ai.event.NavigationBeginEvent;
import com.sheldera.nexusnpc.api.ai.event.NavigationCancelEvent;
import com.sheldera.nexusnpc.api.ai.event.NavigationCompleteEvent;
import com.sheldera.nexusnpc.api.ai.event.NavigationReplaceEvent;
import com.sheldera.nexusnpc.api.ai.event.NavigationStuckEvent;
import com.sheldera.nexusnpc.api.ai.event.NavigatorCallback;
import com.sheldera.nexusnpc.api.astar.pathfinder.DoorExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.FallingExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.FlyingBlockExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.JumpingExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.SwimmingExaminer;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.core.trait.ChunkTicketTrait;
import com.sheldera.nexusnpc.core.trait.RotationTrait;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.hC;
import com.sheldera.practicebot.x.hl;
import com.sheldera.practicebot.x.hm;
import com.sheldera.practicebot.x.hq;
import com.sheldera.practicebot.x.hr;
import com.sheldera.practicebot.x.hs;
import com.sheldera.practicebot.x.hu;
import com.sheldera.practicebot.x.iV;
import com.sheldera.practicebot.x.kS;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.function.Function;
import org.bukkit.Bukkit;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.Event;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.util.Vector;

public class hA
implements Navigator,
Runnable {
    private kS biK;
    private final NavigatorParameters biL;
    private PathStrategy biM;
    private int biN;
    private int biO;
    private int biP;
    private NavigatorParameters biQ;
    private final NPC biR;
    private boolean apl;
    private iV biS;
    private int ape;
    private static boolean SUPPORT_CHUNK_TICKETS;
    private static final float biT = 0.3f;
    private static final /* synthetic */ String biU;
    private static final /* synthetic */ String biV;
    private static final /* synthetic */ String biW;
    private static final /* synthetic */ String biX;
    private static final /* synthetic */ String biY;
    private static final /* synthetic */ String biZ;
    private static final /* synthetic */ String bja;
    private static final /* synthetic */ String bjb;
    private static final /* synthetic */ String bjc;
    private static final /* synthetic */ String bjd;
    private static final /* synthetic */ String bje;
    private static final /* synthetic */ String bjf;
    private static final /* synthetic */ String bjg;
    private static final /* synthetic */ String bjh;
    private static final /* synthetic */ String bji;
    private static final /* synthetic */ String bjj;
    private static final /* synthetic */ String bjk;

    private static PathfinderType pO() {
        String string = gw.PATHFINDER_TYPE.asString().trim().toUpperCase(Locale.ROOT);
        if (string.equals(biU)) {
            string = biV;
        } else if (string.equals(biW)) {
            string = biW;
        }
        return hA.aG(string);
    }

    private static PathfinderType aG(String string) {
        try {
            return PathfinderType.valueOf(string);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return PathfinderType.NEXUS;
        }
    }

    public hA(NPC nPC) {
        this.biQ = this.biL = new NavigatorParameters().c(0.3f).e(gw.DEFAULT_PATHFINDING_RANGE.asFloat()).s(gw.DEBUG_PATHFINDING.asBoolean()).b((livingEntity, livingEntity2) -> {
            lc.attack(livingEntity, livingEntity2);
            return true;
        }).h(gw.NPC_ATTACK_DISTANCE.asDouble()).y1(gw.DEFAULT_PATHFINDER_UPDATE_PATH_RATE.asTicks()).j(gw.DEFAULT_DISTANCE_MARGIN.asDouble()).k(gw.DEFAULT_PATH_DISTANCE_MARGIN.asDouble()).y0(gw.DEFAULT_STATIONARY_DURATION.asTicks()).a(TeleportStuckAction.apo).a(hA.pO()).h(gw.DEFAULT_STRAIGHT_LINE_TARGETING_DISTANCE.asFloat()).i(gw.DEFAULT_DESTINATION_TELEPORT_MARGIN.asDouble()).x1(gw.PATHFINDER_FALL_DISTANCE.asInt());
        this.biR = nPC;
        if (nPC.mU().a(NPC$Metadata.DISABLE_DEFAULT_STUCK_ACTION, !gw.DEFAULT_STUCK_ACTION.asString().contains(biX)).booleanValue()) {
            this.biL.a((StuckAction)null);
        }
        this.biL.a(new MinecraftBlockExaminer(nPC));
        this.biL.a(new SwimmingExaminer());
        if (gw.NEXUS_PATHFINDER_JUMPS.asBoolean()) {
            this.biL.a(new JumpingExaminer(() -> (int)Math.ceil(nPC.jw().getHeight()), () -> Float.valueOf(this.iK().jg())));
        }
    }

    @Override
    public void cancelNavigation() {
        this.d(CancelReason.PLUGIN);
    }

    @Override
    public void a(CancelReason cancelReason) {
        this.d(cancelReason);
    }

    @Override
    public boolean c(Location location) {
        return this.a(location, this.biL.iT());
    }

    @Override
    public boolean a(Location location, NavigatorParameters navigatorParameters) {
        if (this.biL.je().isNexus() || !(this.biR.jw() instanceof LivingEntity)) {
            if (this.biR.ns()) {
                navigatorParameters.a(new FlyingBlockExaminer());
            }
            hm hm2 = new hm(navigatorParameters, this.biR.nr(), location);
            hm2.pK();
            return hm2.bhU != null;
        }
        return lc.canNavigateTo(this.biR.jw(), location, navigatorParameters);
    }

    @Override
    public NavigatorParameters iI() {
        return this.biL;
    }

    @Override
    public EntityTarget iJ() {
        return this.biM instanceof EntityTarget ? (EntityTarget)((Object)this.biM) : null;
    }

    @Override
    public NavigatorParameters iK() {
        return this.isNavigating() ? this.biQ : this.biL;
    }

    @Override
    public NPC getNPC() {
        return this.biR;
    }

    @Override
    public PathStrategy iL() {
        return this.biM;
    }

    @Override
    public Location getTargetAsLocation() {
        return this.isNavigating() ? this.biM.getTargetAsLocation() : null;
    }

    @Override
    public TargetType getTargetType() {
        return this.isNavigating() ? this.biM.getTargetType() : null;
    }

    @Override
    public boolean isNavigating() {
        return this.biM != null && !this.iH();
    }

    @Override
    public boolean iH() {
        return this.apl;
    }

    public void load(DataKey dataKey) {
        if (dataKey.A(biY)) {
            this.biL.e((float)dataKey.getDouble(biY));
        }
        if (dataKey.A(biZ)) {
            String string = dataKey.getString(biZ);
            this.biL.a(hA.aG(string));
        }
        if (dataKey.A(bja)) {
            this.biL.y0(dataKey.getInt(bja));
        }
        if (dataKey.A(bjb)) {
            this.biL.j(dataKey.getDouble(bjb));
        }
        if (dataKey.A(bjc)) {
            this.biL.i(dataKey.getDouble(bjc));
        }
        if (dataKey.A(bjd)) {
            this.biL.y1(dataKey.getInt(bjd));
        }
        if (dataKey.A(bje)) {
            this.biL.x1(dataKey.getInt(bje));
        }
        this.biL.g((float)dataKey.getDouble(bjf, 1.0));
        this.biL.r(dataKey.getBoolean(bjg));
        if (!dataKey.getBoolean(bjh) && this.biL.jk() == TeleportStuckAction.apo) {
            this.biL.a((StuckAction)null);
        }
    }

    public void onDespawn() {
        this.d(CancelReason.NPC_DESPAWNED);
    }

    public void onSpawn() {
        this.biL.c(lc.getMovementSpeed(this.biR.jw()));
        this.pR();
    }

    @Override
    public void run() {
        Object object;
        Object object2;
        this.pQ();
        if (!this.isNavigating() || !this.biR.nv() || this.iH()) {
            return;
        }
        Location location = this.biR.nr();
        Location location2 = this.getTargetAsLocation();
        if (!location.getWorld().equals((Object)location2.getWorld()) || location.distance(location2) > (double)this.biQ.jf()) {
            this.d(CancelReason.STUCK);
            return;
        }
        if (this.pS()) {
            return;
        }
        this.pR();
        if (this.biQ.iW() > 0.0 && this.biQ.a(location, location2, this.biQ.iW())) {
            object2 = location.clone();
            object = location2.clone();
            object.setYaw(object2.getYaw());
            object.setPitch(object2.getPitch());
            this.biR.a((Location)object, PlayerTeleportEvent.TeleportCause.PLUGIN);
        } else {
            boolean bl2 = this.biM.update();
            if (!bl2) {
                this.biQ.run();
            }
            if (this.biQ.jc() != null) {
                if (this.biS == null) {
                    object = this.biR.l(RotationTrait.class);
                    this.biS = ((RotationTrait)object).createPacketSession(((RotationTrait)object).getGlobalParameters().qE().k(player -> true).ap(true));
                }
                this.biS.qB().n(this.biQ.jc().apply(this));
            }
            if (!bl2) {
                return;
            }
        }
        if (this.biM.getCancelReason() != null) {
            this.d(this.biM.getCancelReason());
        } else {
            object2 = new NavigationCompleteEvent(this);
            object = this.biM;
            Bukkit.getPluginManager().callEvent((Event)object2);
            if (object == this.biM) {
                this.d((CancelReason)null);
            }
        }
    }

    public void save(DataKey dataKey) {
        if (this.biL.jf() != gw.DEFAULT_PATHFINDING_RANGE.asFloat()) {
            dataKey.setDouble(biY, this.biL.jf());
        } else {
            dataKey.B(biY);
        }
        if (this.biL.ji() != gw.DEFAULT_STATIONARY_DURATION.asTicks()) {
            dataKey.setInt(bja, this.biL.ji());
        } else {
            dataKey.B(bja);
        }
        if (this.biL.iW() != gw.DEFAULT_DESTINATION_TELEPORT_MARGIN.asDouble()) {
            dataKey.setDouble(bjc, this.biL.iW());
        } else {
            dataKey.B(bjc);
        }
        if (this.biL.iX() != gw.DEFAULT_DISTANCE_MARGIN.asDouble()) {
            dataKey.setDouble(bjb, this.biL.iX());
        } else {
            dataKey.B(bjb);
        }
        if (this.biL.jl() != gw.DEFAULT_PATHFINDER_UPDATE_PATH_RATE.asTicks()) {
            dataKey.setInt(bjd, this.biL.jl());
        } else {
            dataKey.B(bjd);
        }
        if (this.biL.ja() != gw.PATHFINDER_FALL_DISTANCE.asTicks()) {
            dataKey.setInt(bje, this.biL.ja());
        } else {
            dataKey.B(bje);
        }
        if (this.biL.je() != hA.pO()) {
            dataKey.setString(biZ, this.biL.je().name());
        } else {
            dataKey.B(biZ);
        }
        dataKey.setDouble(bjf, this.biL.jh());
        dataKey.setBoolean(bjg, this.biL.iP());
        dataKey.setBoolean(bjh, this.biL.jk() == TeleportStuckAction.apo);
    }

    @Override
    public void q(boolean bl2) {
        if (bl2 && this.isNavigating()) {
            lc.cancelMoveDestination(this.biR.jw());
        }
        this.apl = bl2;
    }

    @Override
    public void a(Entity entity, boolean bl2) {
        if (!this.biR.nv()) {
            throw new IllegalStateException(bji);
        }
        if (entity == null) {
            this.cancelNavigation();
            return;
        }
        this.a((NavigatorParameters navigatorParameters) -> {
            navigatorParameters.h(100000.0f);
            return new hu(this.biR, entity, bl2, (NavigatorParameters)navigatorParameters);
        });
    }

    @Override
    public void d(Location location) {
        if (!this.biR.nv()) {
            throw new IllegalStateException(bji);
        }
        if (location == null) {
            this.cancelNavigation();
            return;
        }
        this.a((NavigatorParameters navigatorParameters) -> new hC(this.biR, location.clone(), (NavigatorParameters)navigatorParameters));
    }

    @Override
    public void b(Entity entity, boolean bl2) {
        if (!this.biR.nv()) {
            throw new IllegalStateException(bji);
        }
        if (entity == null) {
            this.cancelNavigation();
            return;
        }
        this.a((NavigatorParameters navigatorParameters) -> new hu(this.biR, entity, bl2, (NavigatorParameters)navigatorParameters));
    }

    @Override
    public void a(Function<NavigatorParameters, PathStrategy> function) {
        if (!this.biR.nv()) {
            throw new IllegalStateException(bji);
        }
        if (this.biM != null) {
            this.d(CancelReason.REPLACE);
        }
        this.biQ = this.biL.iT();
        if (this.biQ.je().isNexus()) {
            if (this.biQ.ja() != -1) {
                this.biQ.a(new FallingExaminer(this.biQ.ja()));
            }
            if (this.biR.mU().a(NPC$Metadata.PATHFINDER_OPEN_DOORS, gw.NEXUS_PATHFINDER_OPENS_DOORS.asBoolean()).booleanValue()) {
                this.biQ.a(new DoorExaminer());
            }
            if (gw.NEXUS_PATHFINDER_CHECK_BOUNDING_BOXES.asBoolean()) {
                this.biQ.a(new hq(this.biR.jw()));
            }
        }
        this.pR();
        this.biM = function.apply(this.biQ);
        this.ape = 0;
        if (this.biR.nv()) {
            lc.updateNavigationWorld(this.biR.jw(), this.biR.jw().getWorld());
            this.biR.l(ChunkTicketTrait.class);
            this.m(this.biM.getTargetAsLocation());
        }
        Bukkit.getPluginManager().callEvent((Event)new NavigationBeginEvent(this));
    }

    @Override
    public void a(Iterable<Vector> iterable) {
        if (!this.biR.nv()) {
            throw new IllegalStateException(bji);
        }
        if (iterable == null || Iterables.size(iterable) == 0) {
            this.cancelNavigation();
            return;
        }
        this.a((NavigatorParameters navigatorParameters) -> {
            if (this.biR.ns()) {
                return new hr(this.biR, iterable, (NavigatorParameters)navigatorParameters);
            }
            if (navigatorParameters.je().isNexus() || !(this.biR.jw() instanceof LivingEntity)) {
                return new hl(this.biR, iterable, (NavigatorParameters)navigatorParameters);
            }
            return new hs(this.biR, iterable, (NavigatorParameters)navigatorParameters);
        });
    }

    @Override
    public void setTarget(Location location) {
        if (!this.biR.nv()) {
            throw new IllegalStateException(bji);
        }
        if (location == null) {
            this.cancelNavigation();
            return;
        }
        Location location2 = location.clone();
        this.a((NavigatorParameters navigatorParameters) -> {
            if (navigatorParameters.jb() != null) {
                return navigatorParameters.jb().a(this.biR, (NavigatorParameters)navigatorParameters, location2);
            }
            if (this.biR.ns()) {
                return new hr(this.biR, location2, (NavigatorParameters)navigatorParameters);
            }
            if (navigatorParameters.je().isNexus() || !(this.biR.jw() instanceof LivingEntity)) {
                return new hl(this.biR, location2, (NavigatorParameters)navigatorParameters);
            }
            return new hs(this.biR, location2, (NavigatorParameters)navigatorParameters);
        });
    }

    private void pP() {
        if (this.biM != null) {
            this.biM.stop();
        }
        this.biM = null;
        this.biQ = this.biL;
        this.ape = 0;
        if (this.biR.nv()) {
            Vector vector = this.biR.jw().getVelocity();
            vector.setX(0).setY(0).setZ(0);
            this.biR.jw().setVelocity(vector);
            lc.cancelMoveDestination(this.biR.jw());
        }
        if (!(SUPPORT_CHUNK_TICKETS && NexusCoreAPI.ir() && NexusCoreAPI.im().isEnabled())) {
            return;
        }
        this.m(null);
    }

    private void d(CancelReason cancelReason) {
        Object object;
        if (!this.isNavigating()) {
            return;
        }
        if (cancelReason == CancelReason.STUCK && Messaging.ow()) {
            Messaging.d(this.biR, bjj, this.biM);
        }
        if (this.biS != null) {
            this.biS.px();
            this.biS = null;
        }
        Iterator<NavigatorCallback> iterator = this.biQ.iR().iterator();
        ArrayList<NavigatorCallback> arrayList = new ArrayList<NavigatorCallback>();
        while (iterator.hasNext()) {
            arrayList.add(iterator.next());
            iterator.remove();
        }
        for (NavigatorCallback object22 : arrayList) {
            object22.onCompletion(cancelReason);
        }
        if (cancelReason == null) {
            this.pP();
            return;
        }
        if (cancelReason == CancelReason.STUCK) {
            boolean bl2;
            object = this.biQ.jk();
            NavigationStuckEvent navigationStuckEvent = new NavigationStuckEvent(this, (StuckAction)object);
            Bukkit.getPluginManager().callEvent((Event)navigationStuckEvent);
            object = navigationStuckEvent.jo();
            boolean bl3 = bl2 = object != null ? object.a(this.biR, this) : false;
            if (bl2) {
                this.ape = 0;
                this.biM.clearCancelReason();
                return;
            }
        }
        object = cancelReason == CancelReason.REPLACE ? new NavigationReplaceEvent(this) : new NavigationCancelEvent(this, cancelReason);
        PathStrategy pathStrategy = this.biM;
        Bukkit.getPluginManager().callEvent((Event)object);
        if (pathStrategy == this.biM) {
            this.pP();
        }
    }

    private void pQ() {
        if (this.isNavigating()) {
            // empty if block
        }
    }

    private void pR() {
        lc.updatePathfindingRange(this.biR, this.biQ.jf());
    }

    private boolean pS() {
        if (this.biQ.ji() < 0) {
            return false;
        }
        Location location = this.biR.jw().getLocation();
        if (!SpigotUtil.a(location.getY(), location.getWorld())) {
            this.d(CancelReason.STUCK);
            return true;
        }
        if (this.biN == location.getBlockX() && this.biO == location.getBlockY() && this.biP == location.getBlockZ()) {
            if (++this.ape >= this.biQ.ji()) {
                this.d(CancelReason.STUCK);
                return true;
            }
        } else {
            this.ape = 0;
        }
        this.biN = location.getBlockX();
        this.biO = location.getBlockY();
        this.biP = location.getBlockZ();
        return false;
    }

    private void m(Location location) {
        World world;
        kS kS2;
        if (!(SUPPORT_CHUNK_TICKETS && NexusCoreAPI.ir() && NexusCoreAPI.im().isEnabled())) {
            return;
        }
        kS kS3 = null;
        if (location != null && (kS3 = new kS(location)).equals(this.biK)) {
            return;
        }
        if (this.biK != null) {
            kS2 = this.biK;
            world = kS2.getWorld();
            NexusCoreAPI.in().a(world, kS2.bzh, kS2.bzi, () -> kS2.sC().removePluginChunkTicket(NexusCoreAPI.im()));
        }
        if (location == null) {
            this.biK = null;
            return;
        }
        kS2 = this.biK = kS3;
        world = kS2.getWorld();
        NexusCoreAPI.in().a(world, kS2.bzh, kS2.bzi, () -> kS2.sC().addPluginChunkTicket(NexusCoreAPI.im()));
    }

    static {
        biU = nL.h("upueV6wJgL7/Yg==", -529353880);
        biV = nL.h("EkkTW88=", 614822151);
        biW = nL.h("4m9jQC1fB2TNVeI=", -1235607264);
        biX = nL.h("5Na4osZsD3U=", -1244623569);
        biY = nL.h("hFn+z9Yiz54j5U7RJp/Qpw==", -2122534382);
        biZ = nL.h("oRelPAQK2VJffxo3JBY=", -500860422);
        bja = nL.h("7XeWMnsNUDZYr7IadJs3", 1871995526);
        bjb = nL.h("7KSKNs/3u9sjQoq5TQc=", -1529906576);
        bjc = nL.h("D2MXgZgx5E+ao8lDTX/RFKiZMdMDTtYg5g==", 961398906);
        bjd = nL.h("uCJwsgUFa5TSGU1BLBg=", 467461492);
        bje = nL.h("IPaR7pHmvmJZLA/b", 1372904066);
        bjf = nL.h("jfXXkz7e8Yx0lI7HCQ==", -740092236);
        bjg = nL.h("lt94NpG/IuYwaQ==", 692285305);
        bjh = nL.h("gydnq+L5X9QeswaSTUTrfPKmn+vm", 258619077);
        bji = nL.h("jLPI4V3tUS4QshUS2vxiumc9", -1786968071);
        bjj = nL.h("xhJHHl0vPil6yPvpCuLqGyewtH7i04o=", 380062438);
        bjk = nL.h("dY6efhQLvxb0bc9Ia+bam6xB2aiA67w=", -1369675129);
        SUPPORT_CHUNK_TICKETS = true;
        try {
            Chunk.class.getMethod(bjk, Plugin.class);
        }
        catch (NoSuchMethodException | SecurityException exception) {
            SUPPORT_CHUNK_TICKETS = false;
        }
    }
}

