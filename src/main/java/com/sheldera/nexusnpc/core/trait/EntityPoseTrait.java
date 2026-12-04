/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Camel
 *  org.bukkit.entity.Cat
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Fox
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Panda
 *  org.bukkit.entity.Player
 *  org.bukkit.entity.Sittable
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.util.Vector
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.event.NPCTeleportEvent;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.core.trait.Gravity;
import com.sheldera.nexusnpc.core.trait.SitTrait;
import com.sheldera.practicebot.x.iD;
import com.sheldera.practicebot.x.kb;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.entity.Camel;
import org.bukkit.entity.Cat;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Fox;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Panda;
import org.bukkit.entity.Player;
import org.bukkit.entity.Sittable;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.util.Vector;

@TraitName(value="entitypose")
public class EntityPoseTrait
extends Trait {
    private Entity delayedPoseEntity;
    private int delayedPoseTicks;
    private Entity lastAppliedEntity;
    private String lastAppliedPose;
    private Location movementAnchor;
    private Entity movementLockEntity;
    private Boolean movementLockHadAi;
    private Boolean movementLockHadGravity;
    private Boolean movementLockNavigatorPaused;
    private Cat poseSoundCat;
    private Boolean poseSoundCatWasSilent;
    @Persist
    private String namedPose;
    @Persist
    private iD pose;
    private final Set<UUID> syncedViewers = new HashSet<UUID>();
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;
    private static final /* synthetic */ String $e$6;
    private static final /* synthetic */ String $e$7;
    private static final /* synthetic */ String $e$8;
    private static final /* synthetic */ String $e$9;
    private static final /* synthetic */ String $e$a;
    private static final /* synthetic */ String $e$b;

    public EntityPoseTrait() {
        super($e$0);
    }

    public iD getPose() {
        return this.pose;
    }

    public String getPoseName() {
        if (this.namedPose != null && !this.namedPose.isEmpty()) {
            return this.namedPose;
        }
        return this.pose == null ? null : this.pose.name().toLowerCase(Locale.ROOT);
    }

    @Override
    public void onDespawn() {
        this.restorePoseSounds();
        this.releaseMovementLock();
        this.clearDelayedPose();
        this.lastAppliedEntity = null;
        this.lastAppliedPose = null;
        this.syncedViewers.clear();
    }

    @Override
    public void onRemove() {
        if (this.npc.nv()) {
            this.resetPose(this.npc.jw());
        }
        this.onDespawn();
    }

    @Override
    public void onSpawn() {
        this.clearDelayedPose();
        this.lastAppliedEntity = null;
        this.lastAppliedPose = null;
        this.syncedViewers.clear();
        this.apply();
    }

    @Override
    public void run() {
        if (this.delayedPoseTicks > 0) {
            if (!this.npc.nv() || this.npc.jw() != this.delayedPoseEntity) {
                this.clearDelayedPose();
            } else {
                if (--this.delayedPoseTicks > 0) {
                    return;
                }
                this.delayedPoseEntity = null;
            }
        }
        this.apply();
    }

    public void setPose(iD iD2) {
        this.setPoseName(iD2 == null ? null : iD2.name());
    }

    public void setPoseName(String string) {
        boolean bl2;
        String string2 = this.normalize(string);
        if (this.equals(string2, this.getPoseName())) {
            if (this.delayedPoseTicks <= 0) {
                this.apply();
            }
            return;
        }
        Entity entity = this.npc.nv() ? this.npc.jw() : null;
        boolean bl3 = bl2 = entity instanceof Player && ($e$1.equals(this.getPoseName()) || this.delayedPoseTicks > 0 && this.delayedPoseEntity == entity);
        if (this.npc.nv()) {
            this.resetPose(entity);
        }
        this.namedPose = string2;
        this.pose = this.toVanillaPose(string2);
        this.lastAppliedEntity = null;
        this.lastAppliedPose = null;
        this.syncedViewers.clear();
        if (bl2 && string2 != null && this.npc.nv() && this.npc.jw() == entity) {
            this.delayedPoseEntity = entity;
            this.delayedPoseTicks = 2;
            this.lockMovement(entity, $e$2);
            return;
        }
        this.clearDelayedPose();
        this.apply();
    }

    private void clearDelayedPose() {
        this.delayedPoseEntity = null;
        this.delayedPoseTicks = 0;
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onTeleport(NPCTeleportEvent nPCTeleportEvent) {
        SitTrait sitTrait;
        if (nPCTeleportEvent.getNPC() != this.npc || !this.isMovementLocked() || nPCTeleportEvent.lu() == null) {
            return;
        }
        this.movementAnchor = nPCTeleportEvent.lu().clone();
        if ($e$3.equals(this.getPoseName()) && (sitTrait = this.npc.n(SitTrait.class)) != null && sitTrait.isSitting()) {
            sitTrait.setSitting(nPCTeleportEvent.lu());
        }
    }

    public boolean isMovementLocked() {
        return this.getPoseName() != null;
    }

    private void apply() {
        if (!this.npc.nv()) {
            return;
        }
        Entity entity = this.npc.jw();
        String string = this.getPoseName();
        if (entity != this.lastAppliedEntity || !this.equals(string, this.lastAppliedPose)) {
            if (this.lastAppliedEntity != null && this.lastAppliedEntity.isValid()) {
                this.resetPose(this.lastAppliedEntity);
            }
            this.lastAppliedEntity = entity;
            this.lastAppliedPose = string;
            this.syncedViewers.clear();
        }
        if (string == null) {
            return;
        }
        this.applyPose(entity, string);
        this.lockMovement(entity, string);
        this.syncPlayerPose(entity, string);
    }

    private void applyPose(Entity entity, String string) {
        if (entity instanceof Player) {
            this.applyPlayerPose((Player)entity, string);
            return;
        }
        if (entity instanceof Cat) {
            Cat cat = (Cat)entity;
            boolean bl2 = $e$4.equals(string);
            if (bl2) {
                this.silencePoseSounds(cat);
            } else {
                this.restorePoseSounds();
            }
            cat.setSitting($e$3.equals(string));
            lc.setLyingDown((Entity)cat, bl2);
            return;
        }
        if (entity instanceof Fox) {
            Fox fox = (Fox)entity;
            fox.setSitting($e$3.equals(string));
            fox.setSleeping($e$4.equals(string));
            fox.setCrouching($e$5.equals(string));
            return;
        }
        if (entity instanceof Panda) {
            Panda panda = (Panda)entity;
            lc.setPandaSitting((Entity)panda, $e$3.equals(string));
            panda.setRolling($e$6.equals(string));
            panda.setOnBack($e$7.equals(string));
            panda.setSneezing($e$8.equals(string));
            return;
        }
        if (entity instanceof Camel && ($e$3.equals(string) || $e$2.equals(string))) {
            lc.setCamelPose(entity, $e$3.equals(string) ? kb.SITTING : kb.STANDING);
            return;
        }
        if (entity instanceof Sittable && $e$3.equals(string)) {
            ((Sittable)entity).setSitting(true);
            return;
        }
        iD iD2 = this.toVanillaPose(string);
        if (iD2 != null) {
            lc.setPose(entity, iD2);
        }
    }

    private void applyPlayerPose(Player player, String string) {
        iD iD2;
        SitTrait sitTrait = this.npc.n(SitTrait.class);
        if ($e$3.equals(string)) {
            sitTrait = this.npc.l(SitTrait.class);
            if (!sitTrait.isSitting()) {
                sitTrait.setSitting(player.getLocation());
            }
        } else if (sitTrait != null && sitTrait.isSitting()) {
            sitTrait.setSitting(null);
        }
        if ((iD2 = this.toVanillaPose(string)) != null) {
            lc.setPose((Entity)player, iD2);
        }
    }

    private boolean equals(String string, String string2) {
        return string == null ? string2 == null : string.equals(string2);
    }

    private String normalize(String string) {
        if (string == null) {
            return null;
        }
        String string2 = string.trim().toLowerCase(Locale.ROOT).replace('-', '_');
        if (string2.isEmpty() || $e$9.equals(string2)) {
            return null;
        }
        if ($e$a.equals(string2)) {
            return $e$b;
        }
        return string2;
    }

    private void lockMovement(Entity entity, String string) {
        double d2;
        double d3;
        LivingEntity livingEntity;
        if (this.movementLockEntity != entity) {
            this.releaseMovementLock();
            this.movementLockEntity = entity;
            this.movementAnchor = entity.getLocation().clone();
            this.movementLockHadGravity = entity.hasGravity();
            this.movementLockNavigatorPaused = this.npc.jn().iH();
            if (entity instanceof LivingEntity) {
                livingEntity = (LivingEntity)entity;
                this.movementLockHadAi = livingEntity.hasAI();
            }
        }
        this.npc.jn().q(true);
        lc.setNoGravity(entity, true);
        entity.setVelocity(new Vector());
        if (entity instanceof LivingEntity) {
            ((LivingEntity)entity).setAI(false);
        }
        if ($e$3.equals(string) || this.movementAnchor == null || this.movementAnchor.getWorld() != entity.getWorld()) {
            return;
        }
        livingEntity = entity.getLocation();
        double d4 = livingEntity.getX() - this.movementAnchor.getX();
        if (d4 * d4 + (d3 = livingEntity.getY() - this.movementAnchor.getY()) * d3 + (d2 = livingEntity.getZ() - this.movementAnchor.getZ()) * d2 <= 1.0E-8) {
            return;
        }
        Location location = this.movementAnchor.clone();
        location.setYaw(livingEntity.getYaw());
        location.setPitch(livingEntity.getPitch());
        lc.setLocationDirectly(entity, location);
    }

    private void releaseMovementLock() {
        Entity entity = this.movementLockEntity;
        if (this.movementLockNavigatorPaused != null) {
            this.npc.jn().q(this.movementLockNavigatorPaused);
        }
        if (entity != null && entity.isValid()) {
            boolean bl2 = this.movementLockHadGravity == null || this.movementLockHadGravity != false;
            Gravity gravity = this.npc.n(Gravity.class);
            if (gravity != null) {
                bl2 = gravity.hasGravity();
            }
            lc.setNoGravity(entity, !bl2);
            if (entity instanceof LivingEntity && this.movementLockHadAi != null) {
                ((LivingEntity)entity).setAI(this.movementLockHadAi.booleanValue());
            }
            entity.setVelocity(new Vector());
            if (this.movementAnchor != null && this.movementAnchor.getWorld() == entity.getWorld()) {
                Location location = entity.getLocation();
                Location location2 = this.movementAnchor.clone();
                location2.setYaw(location.getYaw());
                location2.setPitch(location.getPitch());
                lc.setLocationDirectly(entity, location2);
            }
        }
        this.movementAnchor = null;
        this.movementLockEntity = null;
        this.movementLockHadAi = null;
        this.movementLockHadGravity = null;
        this.movementLockNavigatorPaused = null;
    }

    private void resetPose(Entity entity) {
        Object object;
        boolean bl2;
        if (entity == null) {
            return;
        }
        boolean bl3 = bl2 = entity instanceof Player && $e$1.equals(this.getPoseName());
        if (entity instanceof Player && (object = this.npc.n(SitTrait.class)) != null && ((SitTrait)object).isSitting()) {
            ((SitTrait)object).setSitting(null);
        }
        if (entity instanceof Cat) {
            this.restorePoseSounds();
            ((Cat)entity).setSitting(false);
            lc.setLyingDown(entity, false);
        } else if (entity instanceof Fox) {
            object = (Fox)entity;
            object.setSitting(false);
            object.setSleeping(false);
            object.setCrouching(false);
        } else if (entity instanceof Panda) {
            object = (Panda)entity;
            lc.setPandaSitting((Entity)object, false);
            object.setRolling(false);
            object.setOnBack(false);
            object.setSneezing(false);
        } else if (entity instanceof Camel) {
            lc.setCamelPose(entity, kb.STANDING);
        } else if (entity instanceof Sittable) {
            ((Sittable)entity).setSitting(false);
        }
        this.releaseMovementLock();
        lc.setPose(entity, iD.STANDING);
        if (entity instanceof Player) {
            for (Player player : new HashSet<Player>(lc.r(entity))) {
                lc.sendEntityPose(entity, iD.STANDING, player);
                if (!bl2) continue;
                lc.refreshEntityForPlayer(entity, player);
            }
        }
        this.syncedViewers.clear();
    }

    private void restorePoseSounds() {
        Cat cat = this.poseSoundCat;
        Boolean bl2 = this.poseSoundCatWasSilent;
        this.poseSoundCat = null;
        this.poseSoundCatWasSilent = null;
        if (cat != null && cat.isValid() && bl2 != null) {
            cat.setSilent(bl2.booleanValue());
        }
    }

    private void silencePoseSounds(Cat cat) {
        if (this.poseSoundCat != cat) {
            this.restorePoseSounds();
            this.poseSoundCat = cat;
            this.poseSoundCatWasSilent = cat.isSilent();
        }
        if (!cat.isSilent()) {
            cat.setSilent(true);
        }
    }

    private void syncPlayerPose(Entity entity, String string) {
        if (!(entity instanceof Player)) {
            this.syncedViewers.clear();
            return;
        }
        iD iD2 = this.toVanillaPose(string);
        if (iD2 == null) {
            return;
        }
        HashSet<UUID> hashSet = new HashSet<UUID>();
        for (Player player : lc.r(entity)) {
            UUID uUID = player.getUniqueId();
            hashSet.add(uUID);
            if (!this.syncedViewers.add(uUID)) continue;
            lc.sendEntityPose(entity, iD2, player);
        }
        this.syncedViewers.retainAll(hashSet);
    }

    private iD toVanillaPose(String string) {
        if (string == null || $e$6.equals(string) || $e$7.equals(string) || $e$8.equals(string)) {
            return null;
        }
        try {
            return iD.valueOf(string.toUpperCase(Locale.ROOT));
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return null;
        }
    }

    static {
        $e$0 = nL.h("OgxepWMzzdU14A==", 786527276);
        $e$1 = nL.h("szgiAqI=", -1266121452);
        $e$2 = nL.h("RqvSxfgPGew=", 2122414616);
        $e$3 = nL.h("V/k4Hm0G5Q==", 969844332);
        $e$4 = nL.h("fDNO81Vf6mU=", 1744173801);
        $e$5 = nL.h("ZbwZa+v5knVz", 65618183);
        $e$6 = nL.h("FUhmE2kAew==", 2122168596);
        $e$7 = nL.h("Xj/nkCOwhw==", 1373852063);
        $e$8 = nL.h("Ij32b99H4Do=", 2114204046);
        $e$9 = nL.h("MNFJ+MFxDg==", 797634348);
        $e$a = nL.h("zm4RQ7oQ", -1578509625);
        $e$b = nL.h("MDtY6iXodnQCFOk=", 1145607249);
    }
}

