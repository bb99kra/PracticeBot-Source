/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.level.EntityPlayer
 *  net.minecraft.server.level.EntityTrackerEntry
 *  net.minecraft.server.level.PlayerChunkMap
 *  net.minecraft.server.level.PlayerChunkMap$EntityTracker
 *  net.minecraft.server.network.ServerPlayerConnection
 *  net.minecraft.world.entity.Entity
 *  org.bukkit.Bukkit
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Event
 */
package com.sheldera.nexusnpc.nms.v1_21_R7.util;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.NPCSeenByPlayerEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.nms.v1_21_R7.entity.EntityHumanNPC;
import com.sheldera.nexusnpc.nms.v1_21_R7.util.NMSImpl;
import com.sheldera.nexusnpc.nms.v1_21_R7.util.NexusEntityTracker$1;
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
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.server.level.EntityTrackerEntry;
import net.minecraft.server.level.PlayerChunkMap;
import net.minecraft.server.network.ServerPlayerConnection;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;

public class NexusEntityTracker
extends PlayerChunkMap.EntityTracker {
    private final Set<UUID> bRE;
    final Set<ServerPlayerConnection> bRF;
    final net.minecraft.world.entity.Entity bRG;
    private static volatile Boolean bRH;
    private static final MethodHandle bRI;
    private static final MethodHandle bRJ;
    private static final MethodHandle bRK;
    private static final MethodHandle bRL;
    private static final MethodHandle bRM;
    private static final MethodHandle bRN;
    private static final MethodHandle bRO;
    private static final /* synthetic */ String bRP;

    public NexusEntityTracker(PlayerChunkMap playerChunkMap, net.minecraft.world.entity.Entity entity, int n2, int n3, boolean bl2) {
        PlayerChunkMap playerChunkMap2 = playerChunkMap;
        Objects.requireNonNull(playerChunkMap2);
        super(playerChunkMap2, entity, n2, n3, bl2);
        this.bRE = ConcurrentHashMap.newKeySet();
        this.bRF = this.f;
        this.bRG = entity;
        try {
            bRN.invoke(this, new NexusEntityTracker$1(this));
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public NexusEntityTracker(PlayerChunkMap playerChunkMap, PlayerChunkMap.EntityTracker entityTracker) {
        this(playerChunkMap, NexusEntityTracker.b(entityTracker), NexusEntityTracker.c(entityTracker), NexusEntityTracker.d(entityTracker), NexusEntityTracker.a(entityTracker));
    }

    private void a(NPC nPC, EntityPlayer entityPlayer, Consumer<Boolean> consumer) {
        NexusCoreAPI.in().a((Entity)entityPlayer.getBukkitEntity(), () -> consumer.accept(this.a(nPC, entityPlayer)));
    }

    private boolean a(NPC nPC, EntityPlayer entityPlayer) {
        Object object;
        if (NPCSeenByPlayerEvent.getHandlerList().getRegisteredListeners().length > 0) {
            object = new NPCSeenByPlayerEvent(nPC, (Player)entityPlayer.getBukkitEntity());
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
        if (bRM != null && object != null && nPC.mU().b(bRP, -1).intValue() != ((Integer)object).intValue()) {
            try {
                bRM.invoke(this, (Integer)object);
                nPC.mU().a(bRP, object);
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
        return false;
    }

    private void d(EntityPlayer entityPlayer) {
        UUID uUID = entityPlayer.cY();
        if (!this.bRE.add(uUID)) {
            return;
        }
        NexusCoreAPI.in().a((Entity)entityPlayer.getBukkitEntity(), () -> {
            try {
                if (this.bRG.eh()) {
                    return;
                }
                if (!this.f.contains(entityPlayer.g) && this.bRG instanceof hz && this.a(((hz)this.bRG).getNPC(), entityPlayer)) {
                    return;
                }
                super.b(entityPlayer);
            }
            finally {
                this.bRE.remove(uUID);
            }
        });
    }

    public void a(EntityPlayer entityPlayer) {
        if (entityPlayer instanceof EntityHumanNPC) {
            return;
        }
        if (!SpigotUtil.oF()) {
            super.a(entityPlayer);
            return;
        }
        NexusCoreAPI.in().a((Entity)entityPlayer.getBukkitEntity(), () -> NexusEntityTracker.super.a(entityPlayer));
    }

    public void b(EntityPlayer entityPlayer) {
        if (entityPlayer instanceof EntityHumanNPC) {
            return;
        }
        if (SpigotUtil.oF()) {
            this.d(entityPlayer);
            return;
        }
        if (!this.bRG.eh() && !this.f.contains(entityPlayer.g) && this.bRG instanceof hz) {
            NPC nPC = ((hz)this.bRG).getNPC();
            if (bRH == null) {
                bRH = !Bukkit.isPrimaryThread();
            }
            this.a(nPC, entityPlayer, (Boolean bl2) -> {
                if (bl2.booleanValue()) {
                    return;
                }
                super.b(entityPlayer);
            });
            return;
        }
        super.b(entityPlayer);
    }

    public static Collection<Entity> getSeenBy(PlayerChunkMap.EntityTracker entityTracker) {
        return entityTracker.f.stream().map(serverPlayerConnection -> serverPlayerConnection.p().getBukkitEntity()).collect(Collectors.toSet());
    }

    static void a(PlayerChunkMap.EntityTracker entityTracker, NexusEntityTracker nexusEntityTracker) {
        nexusEntityTracker.bRF.addAll(entityTracker.f);
    }

    private static boolean a(PlayerChunkMap.EntityTracker entityTracker) {
        try {
            return bRI.invoke(bRK.invoke(entityTracker));
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return false;
        }
    }

    private static net.minecraft.world.entity.Entity b(PlayerChunkMap.EntityTracker entityTracker) {
        try {
            return bRJ.invoke(entityTracker);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return null;
        }
    }

    private static int c(PlayerChunkMap.EntityTracker entityTracker) {
        try {
            return bRL.invoke(entityTracker);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return 0;
        }
    }

    private static int d(PlayerChunkMap.EntityTracker entityTracker) {
        try {
            return bRO.invoke(bRK.invoke(entityTracker));
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return 0;
        }
    }

    static {
        bRP = nL.h("KzbfB3h9Cc7lr3+oXhBadzCK7Q==", 951274434);
        bRI = NMSImpl.SERVER_ENTITY_TRACK_DELTA;
        bRJ = lc.d(PlayerChunkMap.EntityTracker.class, net.minecraft.world.entity.Entity.class);
        bRK = lc.d(PlayerChunkMap.EntityTracker.class, EntityTrackerEntry.class);
        bRL = lc.d(PlayerChunkMap.EntityTracker.class, Integer.TYPE);
        bRM = lc.c(PlayerChunkMap.EntityTracker.class, Integer.TYPE);
        bRN = lc.c(PlayerChunkMap.EntityTracker.class, Set.class);
        bRO = NMSImpl.SERVER_ENTITY_UPDATE_INTERVAL;
    }
}

