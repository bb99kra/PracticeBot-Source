/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.level.ChunkMap
 *  net.minecraft.server.level.ChunkMap$TrackedEntity
 *  net.minecraft.server.level.ServerEntity
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.server.network.ServerPlayerConnection
 *  net.minecraft.world.entity.Entity
 *  org.bukkit.Bukkit
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Event
 */
package com.sheldera.nexusnpc.nms.v26_2_R1.util;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.NPCSeenByPlayerEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.nms.v26_2_R1.entity.EntityHumanNPC;
import com.sheldera.nexusnpc.nms.v26_2_R1.util.NMSImpl;
import com.sheldera.nexusnpc.nms.v26_2_R1.util.NexusEntityTracker$1;
import com.sheldera.practicebot.x.hz;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import java.lang.invoke.MethodHandle;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import net.minecraft.server.level.ChunkMap;
import net.minecraft.server.level.ServerEntity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerPlayerConnection;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;

public class NexusEntityTracker
extends ChunkMap.TrackedEntity {
    private final Set<UUID> caa;
    final Set<ServerPlayerConnection> cab;
    final net.minecraft.world.entity.Entity cac;
    private static volatile Boolean bRH;
    private static final MethodHandle cad;
    private static final MethodHandle cae;
    private static final MethodHandle caf;
    private static final MethodHandle cag;
    private static final MethodHandle cah;
    private static final MethodHandle cai;
    private static final MethodHandle caj;
    private static final /* synthetic */ String cak;

    public NexusEntityTracker(ChunkMap chunkMap, net.minecraft.world.entity.Entity entity, int n2, int n3, boolean bl2) {
        ChunkMap chunkMap2 = chunkMap;
        Objects.requireNonNull(chunkMap2);
        super(chunkMap2, entity, n2, n3, bl2);
        this.caa = ConcurrentHashMap.newKeySet();
        this.cab = this.seenBy;
        this.cac = entity;
        try {
            cai.invoke(this, new NexusEntityTracker$1(this));
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public NexusEntityTracker(ChunkMap chunkMap, ChunkMap.TrackedEntity trackedEntity) {
        this(chunkMap, NexusEntityTracker.b(trackedEntity), NexusEntityTracker.c(trackedEntity), NexusEntityTracker.d(trackedEntity), NexusEntityTracker.a(trackedEntity));
    }

    private void a(NPC nPC, ServerPlayer serverPlayer, Consumer<Boolean> consumer) {
        NexusCoreAPI.in().a((Entity)serverPlayer.getBukkitEntity(), () -> consumer.accept(this.a(nPC, serverPlayer)));
    }

    private boolean a(NPC nPC, ServerPlayer serverPlayer) {
        Object object;
        if (NPCSeenByPlayerEvent.getHandlerList().getRegisteredListeners().length > 0) {
            object = new NPCSeenByPlayerEvent(nPC, (Player)serverPlayer.getBukkitEntity());
            try {
                Bukkit.getPluginManager().callEvent((Event)object);
            }
            catch (IllegalStateException illegalStateException) {
                bRH = true;
                throw illegalStateException;
            }
            if (((NPCSeenByPlayerEvent)((Object)object)).isCancelled()) {
                return true;
            }
        }
        object = (Integer)nPC.mU().a(NPC$Metadata.TRACKING_RANGE);
        if (cah != null && object != null && nPC.mU().b(cak, -1).intValue() != ((Integer)object).intValue()) {
            try {
                cah.invoke(this, (Integer)object);
                nPC.mU().a(cak, object);
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
        return false;
    }

    private void c(ServerPlayer serverPlayer) {
        UUID uUID = serverPlayer.getUUID();
        if (!this.caa.add(uUID)) {
            return;
        }
        NexusCoreAPI.in().a((Entity)serverPlayer.getBukkitEntity(), () -> {
            try {
                if (this.cac.isRemoved()) {
                    return;
                }
                if (!this.seenBy.contains(serverPlayer.connection) && this.cac instanceof hz && this.a(((hz)this.cac).getNPC(), serverPlayer)) {
                    return;
                }
                super.updatePlayer(serverPlayer);
            }
            finally {
                this.caa.remove(uUID);
            }
        });
    }

    public void removePlayer(ServerPlayer serverPlayer) {
        if (serverPlayer instanceof EntityHumanNPC) {
            return;
        }
        if (!SpigotUtil.oF()) {
            super.removePlayer(serverPlayer);
            return;
        }
        NexusCoreAPI.in().a((Entity)serverPlayer.getBukkitEntity(), () -> NexusEntityTracker.super.removePlayer(serverPlayer));
    }

    public void updatePlayer(ServerPlayer serverPlayer) {
        if (serverPlayer instanceof EntityHumanNPC) {
            return;
        }
        if (SpigotUtil.oF()) {
            this.c(serverPlayer);
            return;
        }
        if (!this.cac.isRemoved() && !this.seenBy.contains(serverPlayer.connection) && this.cac instanceof hz) {
            NPC nPC = ((hz)this.cac).getNPC();
            if (bRH == null) {
                bRH = !Bukkit.isPrimaryThread();
            }
            this.a(nPC, serverPlayer, (Boolean bl2) -> {
                if (bl2.booleanValue()) {
                    return;
                }
                super.updatePlayer(serverPlayer);
            });
            return;
        }
        super.updatePlayer(serverPlayer);
    }

    public static Collection<Entity> getSeenBy(ChunkMap.TrackedEntity trackedEntity) {
        return trackedEntity.seenBy.stream().map(serverPlayerConnection -> serverPlayerConnection.getPlayer().getBukkitEntity()).collect(Collectors.toSet());
    }

    static void a(ChunkMap.TrackedEntity trackedEntity, NexusEntityTracker nexusEntityTracker) {
        nexusEntityTracker.cab.addAll(trackedEntity.seenBy);
    }

    private static boolean a(ChunkMap.TrackedEntity trackedEntity) {
        try {
            return cad.invoke(caf.invoke(trackedEntity));
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return false;
        }
    }

    private static net.minecraft.world.entity.Entity b(ChunkMap.TrackedEntity trackedEntity) {
        try {
            return cae.invoke(trackedEntity);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return null;
        }
    }

    private static int c(ChunkMap.TrackedEntity trackedEntity) {
        try {
            return cag.invoke(trackedEntity);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return 0;
        }
    }

    private static int d(ChunkMap.TrackedEntity trackedEntity) {
        try {
            return caj.invoke(caf.invoke(trackedEntity));
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return 0;
        }
    }

    static {
        cak = nL.h("0/L0Lh82vcBd9NDkh/tKkVAt+A==", -76672865);
        cad = NMSImpl.SERVER_ENTITY_TRACK_DELTA;
        cae = lc.d(ChunkMap.TrackedEntity.class, net.minecraft.world.entity.Entity.class);
        caf = lc.d(ChunkMap.TrackedEntity.class, ServerEntity.class);
        cag = lc.d(ChunkMap.TrackedEntity.class, Integer.TYPE);
        cah = lc.c(ChunkMap.TrackedEntity.class, Integer.TYPE);
        cai = lc.c(ChunkMap.TrackedEntity.class, Set.class);
        caj = NMSImpl.SERVER_ENTITY_UPDATE_INTERVAL;
    }
}

