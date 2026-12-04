/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.Registry
 *  org.bukkit.attribute.Attribute
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.event.Event
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.event.NPCSpawnEvent;
import com.sheldera.nexusnpc.api.event.SpawnReason;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.trait.trait.Spawned;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.core.trait.AttributeTrait;
import com.sheldera.nexusnpc.core.trait.CurrentLocation;
import com.sheldera.nexusnpc.core.trait.HologramTrait;
import com.sheldera.nexusnpc.core.trait.PacketNPC;
import com.sheldera.practicebot.x.gg;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.he;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lk;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Registry;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.Event;

class hf
implements Consumer<Runnable> {
    private int timer;
    final /* synthetic */ Location bgZ;
    final /* synthetic */ SpawnReason bha;
    final /* synthetic */ Consumer bhb;
    final /* synthetic */ he bhc;
    private static final /* synthetic */ String bhd;
    private static final /* synthetic */ String bhe;
    private static final /* synthetic */ String bhf;
    private static final /* synthetic */ String bhg;
    private static final /* synthetic */ String bhh;
    private static final /* synthetic */ String bhi;
    private static final /* synthetic */ String bhj;
    private static final /* synthetic */ String bhk;
    private static final /* synthetic */ String bhl;
    private static final /* synthetic */ String bhm;
    private static final /* synthetic */ String bhn;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    hf(he he2, Location location, SpawnReason spawnReason, Consumer consumer) {
        this.bgZ = location;
        this.bha = spawnReason;
        this.bhb = consumer;
        this.bhc = he2;
    }

    public void l(Runnable runnable) {
        if (this.bhc.jw() == null || !this.bhc.o(PacketNPC.class) && !this.bhc.jw().isValid()) {
            if (this.timer++ > gw.ENTITY_SPAWN_WAIT_DURATION.asTicks()) {
                Messaging.d(bhd, this.bhc, bhe, this.timer, bhf);
                this.bhc.bgb.remove();
                runnable.run();
                Bukkit.getPluginManager().callEvent((Event)new gg((NPC)this.bhc, this.bgZ));
            }
            return;
        }
        Entity entity = this.bhc.jw();
        NPCSpawnEvent nPCSpawnEvent = new NPCSpawnEvent(this.bhc, this.bgZ, this.bha);
        Bukkit.getPluginManager().callEvent((Event)nPCSpawnEvent);
        if (nPCSpawnEvent.isCancelled()) {
            Messaging.d(bhg, this.bhc, bhh + (Object)((Object)this.bha), bhi);
            this.bhc.bgb.remove();
            runnable.run();
            return;
        }
        lc.s(entity);
        this.bhc.mU().c(NPC$Metadata.NPC_SPAWNING_IN_PROGRESS);
        this.bhc.l(Spawned.class).setSpawned(true);
        this.bhc.l(CurrentLocation.class).setLocation(this.bgZ);
        this.bhc.bgf.onSpawn();
        he.a(this.bhc).forEach(trait -> {
            try {
                trait.onSpawn();
            }
            catch (Throwable throwable) {
                Messaging.b(bhn, trait.getName(), this.bhc.mY());
                throwable.printStackTrace();
            }
        });
        EntityType entityType = entity.getType();
        if (entityType.isAlive()) {
            LivingEntity livingEntity = (LivingEntity)entity;
            livingEntity.setRemoveWhenFarAway(false);
            if ((entityType == EntityType.PLAYER || lp.h(entityType)) && (he.SUPPORT_ATTRIBUTES && !this.bhc.o(AttributeTrait.class) || !this.bhc.m(AttributeTrait.class).hasAttribute((Attribute)SpigotUtil.a(Registry.ATTRIBUTE, bhj, bhk)))) {
                lc.setStepHeight(entity, 1.0f);
            }
            if (entityType == EntityType.PLAYER) {
                lk.x(entity);
                if (he.SUPPORT_ATTRIBUTES && SpigotUtil.a(Registry.ATTRIBUTE, bhl) != null) {
                    ((LivingEntity)entity).getAttribute(Attribute.WAYPOINT_TRANSMIT_RANGE).setBaseValue(0.0);
                }
            }
            livingEntity.setNoDamageTicks(this.bhc.mU().a(NPC$Metadata.SPAWN_NODAMAGE_TICKS, gw.DEFAULT_SPAWN_NODAMAGE_DURATION.asTicks()).intValue());
        }
        if (this.bhc.ne() && !this.bhc.o(HologramTrait.class)) {
            this.bhc.k(HologramTrait.class);
        }
        this.bhc.pE();
        this.bhc.pC();
        this.bhc.pD();
        this.bhc.pF();
        Messaging.d(bhm, this.bhc, bhh + (Object)((Object)this.bha));
        runnable.run();
        if (this.bhb != null) {
            this.bhb.accept(entity);
        }
    }

    @Override
    public /* synthetic */ void accept(Object object) {
        this.l((Runnable)object);
    }

    static {
        bhd = nL.h("X0j3Zne/NUqRa6NI3LUL", 639641530);
        bhe = nL.h("I3Md3+eV", 1636906886);
        bhf = nL.h("6S1WWw9tkXVxM2g4gblnKh36Acdmt0ZiSlOxpHrcxxWWJKw=", -9748632);
        bhg = nL.h("fTjM/8FhhojoBZM1T0U=", 423938437);
        bhh = nL.h("RjkonHpgp/OA6dr2", 171223145);
        bhi = nL.h("amyz8Ol5Sg/2kfEdso/Fg/Zn1Yx0NAWukzg=", -894976994);
        bhj = nL.h("0l9UZFiFiwfUZ+TCuNb4sVkYlw==", 1998361843);
        bhk = nL.h("tIqwMpksSkmgdPI=", 1815869621);
        bhl = nL.h("QWe8WRS/jpChUDGSzHCndrrcBIi5PdU=", 1403299187);
        bhm = nL.h("ZliYl7OBPg==", 157074231);
        bhn = nL.h("3sr+KkvI3xf3LW7UO92thd35tXcsUnIaWv8fktJGbhokGvAIzgxRvhYcLg==", 1179989755);
    }
}

