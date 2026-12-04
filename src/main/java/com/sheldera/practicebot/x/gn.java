/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.retrooper.packetevents.PacketEvents
 *  com.github.retrooper.packetevents.event.PacketListener
 *  com.github.retrooper.packetevents.event.PacketListenerPriority
 *  com.github.retrooper.packetevents.protocol.packettype.PacketType$Play$Server
 *  com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfo$PlayerData
 *  com.google.common.collect.Maps
 *  org.bukkit.Bukkit
 *  org.bukkit.entity.EntityType
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.Listener
 *  org.bukkit.event.entity.EntityDeathEvent
 *  org.bukkit.plugin.Plugin
 */
package com.sheldera.practicebot.x;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.event.PacketListener;
import com.github.retrooper.packetevents.event.PacketListenerPriority;
import com.github.retrooper.packetevents.protocol.packettype.PacketType;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfo;
import com.google.common.collect.Maps;
import com.sheldera.nexusnpc.api.event.NPCAddTraitEvent;
import com.sheldera.nexusnpc.api.event.NPCDespawnEvent;
import com.sheldera.nexusnpc.api.event.NPCEvent;
import com.sheldera.nexusnpc.api.event.NPCSpawnEvent;
import com.sheldera.nexusnpc.api.trait.trait.MobType;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.core.trait.DisguiseTrait;
import com.sheldera.nexusnpc.core.trait.MirrorTrait;
import com.sheldera.nexusnpc.core.trait.RotationTrait;
import com.sheldera.practicebot.x.gh;
import com.sheldera.practicebot.x.go;
import com.sheldera.practicebot.x.gp;
import com.sheldera.practicebot.x.gq;
import com.sheldera.practicebot.x.gr;
import com.sheldera.practicebot.x.gs;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Constructor;
import java.util.EnumSet;
import java.util.Map;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.entity.EntityType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.plugin.Plugin;

public class gn
implements Listener {
    private MethodHandle aTy;
    final Map<Integer, DisguiseTrait> aTz = Maps.newConcurrentMap();
    final Map<UUID, DisguiseTrait> aTA = Maps.newConcurrentMap();
    private Object aTB;
    final Map<UUID, MirrorTrait> aTC = Maps.newConcurrentMap();
    Constructor<WrapperPlayServerPlayerInfo.PlayerData> aTD;
    final Map<Integer, RotationTrait> aTE = Maps.newConcurrentMap();
    private static final /* synthetic */ String aTF;
    private static final /* synthetic */ String aTG;
    private static final /* synthetic */ String aTH;
    private static final /* synthetic */ String aTI;
    private static final /* synthetic */ String aTJ;
    private static final /* synthetic */ String aTK;

    public gn(gh gh2) {
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)gh2);
        PacketEvents.getAPI().init();
        PacketEvents.getAPI().getEventManager().registerListener((PacketListener)new go(this, gh2), PacketListenerPriority.NORMAL);
        PacketEvents.getAPI().getEventManager().registerListener((PacketListener)new gp(this), PacketListenerPriority.NORMAL);
        PacketEvents.getAPI().getEventManager().registerListener((PacketListener)new gq(this, gh2), PacketListenerPriority.HIGHEST);
        PacketEvents.getAPI().getEventManager().registerListener((PacketListener)new gr(this), PacketListenerPriority.HIGHEST);
        EnumSet<PacketType.Play.Server> enumSet = EnumSet.of(PacketType.Play.Server.ENTITY_HEAD_LOOK, PacketType.Play.Server.ENTITY_TELEPORT, PacketType.Play.Server.ENTITY_RELATIVE_MOVE_AND_ROTATION, PacketType.Play.Server.ENTITY_ROTATION);
        PacketEvents.getAPI().getEventManager().registerListener((PacketListener)new gs(this, enumSet), PacketListenerPriority.HIGHEST);
    }

    Object aE(String string) {
        if (this.aTB == null) {
            try {
                this.aTB = lc.a(Class.forName(aTF.replace(aTG, aTH)), aTI, true, new Class[0]).invoke();
                this.aTy = lc.a(this.aTB.getClass(), aTJ, true, String.class);
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
        try {
            return this.aTy.invoke(this.aTB, Messaging.F(string).replace(aTK, ""));
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return null;
        }
    }

    @EventHandler(ignoreCancelled=true)
    public void onEntityDeath(EntityDeathEvent entityDeathEvent) {
        this.aTE.remove(entityDeathEvent.getEntity().getEntityId());
    }

    @EventHandler(ignoreCancelled=true)
    public void onNPCDespawn(NPCDespawnEvent nPCDespawnEvent) {
        if (nPCDespawnEvent.getNPC().jw() == null) {
            return;
        }
        this.aTE.remove(nPCDespawnEvent.getNPC().jw().getEntityId());
        this.aTC.remove(nPCDespawnEvent.getNPC().jw().getUniqueId());
        this.aTz.remove(nPCDespawnEvent.getNPC().jw().getEntityId());
        this.aTz.remove(nPCDespawnEvent.getNPC().jw().getUniqueId());
    }

    @EventHandler(ignoreCancelled=true)
    public void onNPCSpawn(NPCSpawnEvent nPCSpawnEvent) {
        this.a(nPCSpawnEvent);
    }

    private void a(NPCEvent nPCEvent) {
        if (nPCEvent.getNPC().o(RotationTrait.class)) {
            this.aTE.put(nPCEvent.getNPC().jw().getEntityId(), nPCEvent.getNPC().n(RotationTrait.class));
        }
        if (nPCEvent.getNPC().o(DisguiseTrait.class)) {
            this.aTz.put(nPCEvent.getNPC().jw().getEntityId(), nPCEvent.getNPC().n(DisguiseTrait.class));
            this.aTA.put(nPCEvent.getNPC().jw().getUniqueId(), nPCEvent.getNPC().n(DisguiseTrait.class));
        }
        if (nPCEvent.getNPC().o(MirrorTrait.class) && nPCEvent.getNPC().l(MobType.class).getType() == EntityType.PLAYER) {
            this.aTC.put(nPCEvent.getNPC().jw().getUniqueId(), nPCEvent.getNPC().n(MirrorTrait.class));
        }
    }

    @EventHandler(ignoreCancelled=true)
    public void onTraitAdd(NPCAddTraitEvent nPCAddTraitEvent) {
        if (nPCAddTraitEvent.getNPC().jw() == null) {
            return;
        }
        this.a(nPCAddTraitEvent);
    }

    static {
        aTF = nL.h("9dCtd3OI/PvgpgDuJzHZ9XwxPYu1Jj6nr8tPxm4EuV2niFVuHhLFeYEbt9oaxoP9vL0=", -1558062124);
        aTG = nL.h("WTg=", 1787766554);
        aTH = nL.h("yw==", -1380345446);
        aTI = nL.h("Vj9fXUeMkYIm0EU=", -1757370906);
        aTJ = nL.h("6639NTKdmsN2zp0=", 1545996643);
        aTK = nL.h("Eedz2O4=", -316664806);
    }
}

