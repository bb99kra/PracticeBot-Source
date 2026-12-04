/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.LeashHitch
 *  org.bukkit.entity.LivingEntity
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.nL;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LeashHitch;
import org.bukkit.entity.LivingEntity;

@TraitName(value="leashedtrait")
public class LeashedTrait
extends Trait {
    @Persist
    private Location leashedLocation;
    @Persist
    private UUID leashedTo;
    private static final /* synthetic */ String $e$0;

    public LeashedTrait() {
        super($e$0);
    }

    @Override
    public void onSpawn() {
        LeashHitch leashHitch;
        Entity entity;
        if (!this.npc.jw().getType().isAlive()) {
            return;
        }
        LivingEntity livingEntity = (LivingEntity)this.npc.jw();
        if (this.leashedTo != null && (entity = Bukkit.getEntity((UUID)this.leashedTo)) != null) {
            livingEntity.setLeashHolder(entity);
        }
        if (this.leashedLocation != null && (leashHitch = (LeashHitch)this.npc.jw().getWorld().spawn(this.leashedLocation, LeashHitch.class)) != null) {
            livingEntity.setLeashHolder((Entity)leashHitch);
        }
    }

    @Override
    public void run() {
        if (!this.npc.nv() || !this.npc.jw().getType().isAlive() || this.npc.mU().a(NPC$Metadata.LEASH_PROTECTED, this.npc.nt()).booleanValue()) {
            return;
        }
        LivingEntity livingEntity = (LivingEntity)this.npc.jw();
        if (!livingEntity.isLeashed()) {
            return;
        }
        Entity entity = livingEntity.getLeashHolder();
        if (entity instanceof LeashHitch) {
            if (this.leashedLocation == null) {
                this.leashedLocation = entity.getLocation();
            } else if (this.leashedLocation != null && (this.leashedLocation.getWorld() != entity.getLocation().getWorld() || entity.getLocation().distanceSquared(this.leashedLocation) > 1.0)) {
                this.leashedLocation = entity.getLocation();
            }
            this.leashedTo = null;
        } else {
            this.leashedLocation = null;
            this.leashedTo = entity.getUniqueId();
        }
    }

    static {
        $e$0 = nL.h("/g83+/o+mErFeoK7", -2082359685);
    }
}

