/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.entity.Sittable
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Sittable;

@TraitName(value="sittrait")
public class SitTrait
extends Trait {
    private Location lastSyncedAt;
    private Entity sittingPassenger;
    @Persist
    private Location sittingAt;
    private final Set<UUID> syncedViewers = new HashSet<UUID>();
    private static boolean SUPPORT_SITTABLE;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;

    public SitTrait() {
        super($e$0);
    }

    public boolean isSitting() {
        return this.sittingAt != null && this.sittingAt.getWorld() != null;
    }

    @Override
    public void onDespawn() {
        Entity entity;
        Entity entity2 = entity = this.npc.jw() != null ? this.npc.jw() : this.sittingPassenger;
        if (entity instanceof Sittable && SUPPORT_SITTABLE) {
            ((Sittable)entity).setSitting(false);
        } else if (entity != null) {
            this.removeSittingVehicle(entity);
        }
        this.lastSyncedAt = null;
        this.sittingPassenger = null;
        this.syncedViewers.clear();
    }

    @Override
    public void onRemove() {
        this.onDespawn();
    }

    @Override
    public void run() {
        UUID uUID;
        if (!this.npc.nv() || !this.isSitting()) {
            return;
        }
        this.sittingPassenger = this.npc.jw();
        if (SUPPORT_SITTABLE && this.npc.jw() instanceof Sittable) {
            ((Sittable)this.npc.jw()).setSitting(true);
            return;
        }
        boolean bl2 = this.lastSyncedAt == null || this.lastSyncedAt.getWorld() != this.sittingAt.getWorld() || this.lastSyncedAt.distanceSquared(this.sittingAt) > 1.0E-8;
        HashSet<UUID> hashSet = new HashSet<UUID>();
        for (Player object : lc.r(this.npc.jw())) {
            uUID = object.getUniqueId();
            hashSet.add(uUID);
            if (bl2 && this.syncedViewers.remove(uUID)) {
                lc.sendSittingPacket(this.npc.jw(), this.sittingAt, object, false);
            }
            if (!this.syncedViewers.add(uUID)) continue;
            lc.sendSittingPacket(this.npc.jw(), this.sittingAt, object, true);
        }
        for (UUID uUID2 : new HashSet<UUID>(this.syncedViewers)) {
            if (hashSet.contains(uUID2)) continue;
            uUID = Bukkit.getPlayer((UUID)uUID2);
            if (uUID != null) {
                lc.sendSittingPacket(this.npc.jw(), this.sittingAt, (Player)uUID, false);
            }
            this.syncedViewers.remove(uUID2);
        }
        this.lastSyncedAt = this.sittingAt.clone();
    }

    public void setSitting(Location location) {
        if (location == null) {
            if (this.npc.nv()) {
                if (SUPPORT_SITTABLE && this.npc.jw() instanceof Sittable) {
                    ((Sittable)this.npc.jw()).setSitting(false);
                } else {
                    this.removeSittingVehicle(this.npc.jw());
                }
            }
            this.sittingAt = null;
            this.lastSyncedAt = null;
            this.syncedViewers.clear();
            return;
        }
        this.sittingAt = location.clone();
    }

    private void removeSittingVehicle(Entity entity) {
        for (UUID uUID : new HashSet<UUID>(this.syncedViewers)) {
            Player player = Bukkit.getPlayer((UUID)uUID);
            if (player == null) continue;
            lc.sendSittingPacket(entity, this.sittingAt, player, false);
        }
        lc.destroySittingVehicle(entity);
    }

    static {
        $e$0 = nL.h("sUGCRh2c7/w=", -578597427);
        $e$1 = nL.h("4QkqMARhRdb0oqhS9IaYFPHZ92LJ+bswhlU=", -673274780);
        SUPPORT_SITTABLE = true;
        try {
            Class.forName($e$1);
        }
        catch (ClassNotFoundException classNotFoundException) {
            SUPPORT_SITTABLE = false;
        }
    }
}

