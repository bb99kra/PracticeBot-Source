/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.ai.control.MoveControl
 *  net.minecraft.world.entity.monster.Slime
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.entity.vehicle.boat.AbstractBoat
 *  net.minecraft.world.entity.vehicle.minecart.AbstractMinecart
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.material.PushReaction
 *  net.minecraft.world.level.portal.TeleportTransition
 *  net.minecraft.world.level.storage.ValueOutput
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  org.bukkit.craftbukkit.entity.CraftEntity
 *  org.bukkit.entity.Entity
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.nms.v26_1_R1.util.NMSImpl;
import com.sheldera.practicebot.x.he;
import com.sheldera.practicebot.x.hz;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.mH;
import com.sheldera.practicebot.x.mn;
import com.sheldera.practicebot.x.mv;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.monster.Slime;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecart;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.portal.TeleportTransition;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.bukkit.craftbukkit.entity.CraftEntity;
import org.bukkit.entity.Entity;

public class mm
extends Slime
implements hz {
    private final he bSm;
    private MoveControl bSn;

    public mm(EntityType<? extends Slime> entityType, Level level) {
        this(entityType, level, null);
    }

    public mm(EntityType<? extends Slime> entityType, Level level, NPC nPC) {
        super(entityType, level);
        this.bSm = (he)nPC;
        if (nPC != null) {
            this.setSize(3, true);
            this.bSn = this.moveControl;
            this.moveControl = new mv((LivingEntity)this);
        }
    }

    public boolean broadcastToPlayer(ServerPlayer serverPlayer) {
        return lc.a((NPC)this.bSm, () -> super.broadcastToPlayer(serverPlayer));
    }

    protected boolean canRide(net.minecraft.world.entity.Entity entity) {
        if (this.bSm != null && (entity instanceof AbstractBoat || entity instanceof AbstractMinecart)) {
            return !this.bSm.nt();
        }
        return super.canRide(entity);
    }

    public boolean causeFallDamage(double d2, float f2, DamageSource damageSource) {
        if (this.bSm == null || !this.bSm.ns()) {
            return super.causeFallDamage(d2, f2, damageSource);
        }
        return false;
    }

    public void checkDespawn() {
        if (this.bSm == null) {
            super.checkDespawn();
        }
    }

    protected void checkFallDamage(double d2, boolean bl2, BlockState blockState, BlockPos blockPos) {
        if (this.bSm == null || !this.bSm.ns()) {
            super.checkFallDamage(d2, bl2, blockState, blockPos);
        }
    }

    protected SoundEvent getAmbientSound() {
        return NMSImpl.getSoundEffect(this.bSm, super.getAmbientSound(), NPC$Metadata.AMBIENT_SOUND);
    }

    public CraftEntity getBukkitEntity() {
        if (this.bSm != null && !(super.getBukkitEntity() instanceof hz)) {
            NMSImpl.setBukkitEntity((net.minecraft.world.entity.Entity)this, (CraftEntity)new mn(this));
        }
        return super.getBukkitEntity();
    }

    protected SoundEvent getDeathSound() {
        return NMSImpl.getSoundEffect(this.bSm, super.getDeathSound(), NPC$Metadata.DEATH_SOUND);
    }

    protected SoundEvent getHurtSound(DamageSource damageSource) {
        return NMSImpl.getSoundEffect(this.bSm, super.getHurtSound(damageSource), NPC$Metadata.HURT_SOUND);
    }

    public float getJumpPower() {
        return lc.a((NPC)this.bSm, super.getJumpPower());
    }

    public int getMaxFallDistance() {
        return lc.c(this.bSm, super.getMaxFallDistance());
    }

    @Override
    public NPC getNPC() {
        return this.bSm;
    }

    public PushReaction getPistonPushReaction() {
        return lp.c0(this.bSm) ? PushReaction.IGNORE : super.getPistonPushReaction();
    }

    public boolean isLeashed() {
        return NMSImpl.isLeashed(this.bSm, () -> super.isLeashed(), (Mob)this);
    }

    public boolean isPushable() {
        return this.bSm == null ? super.isPushable() : this.bSm.mU().a(NPC$Metadata.COLLIDABLE, !this.bSm.nt()).booleanValue();
    }

    public void knockback(double d2, double d3, double d4) {
        lc.a(this.bSm, (float)d2, d3, d4, nPCKnockbackEvent -> super.knockback((double)((float)nPCKnockbackEvent.getStrength()), nPCKnockbackEvent.lp().getX(), nPCKnockbackEvent.lp().getZ()));
    }

    protected AABB makeBoundingBox(Vec3 vec3) {
        return mH.makeBB(this.bSm, super.makeBoundingBox(vec3));
    }

    public boolean onClimbable() {
        if (this.bSm == null || !this.bSm.ns()) {
            return super.onClimbable();
        }
        return false;
    }

    public void playerTouch(Player player) {
        if (this.bSm == null) {
            super.playerTouch(player);
        }
    }

    public void push(net.minecraft.world.entity.Entity entity) {
        super.push(entity);
        if (this.bSm != null) {
            lp.d(this.bSm, (Entity)entity.getBukkitEntity());
        }
    }

    public void refreshDimensions() {
        if (this.bSm == null) {
            super.refreshDimensions();
        } else {
            NMSImpl.setSize((net.minecraft.world.entity.Entity)this, this.firstTick);
        }
    }

    public boolean save(ValueOutput valueOutput) {
        return this.bSm == null ? super.save(valueOutput) : false;
    }

    public net.minecraft.world.entity.Entity teleport(TeleportTransition teleportTransition) {
        if (this.bSm == null || teleportTransition.newLevel().dimension().equals(this.level().dimension())) {
            return super.teleport(teleportTransition);
        }
        return NMSImpl.teleportAcrossWorld((net.minecraft.world.entity.Entity)this, teleportTransition);
    }

    public void tick() {
        super.tick();
        if (this.bSm != null) {
            NMSImpl.updateMinecraftAIState(this.bSm, (Mob)this);
            if (this.bSm.ny() && this.moveControl != this.bSn) {
                this.moveControl = this.bSn;
            }
            if (!this.bSm.ny() && this.moveControl == this.bSn) {
                this.moveControl = new mv((LivingEntity)this);
            }
            this.bSm.update();
        }
    }

    public void travel(Vec3 vec3) {
        if (this.bSm == null || !this.bSm.ns()) {
            super.travel(vec3);
        } else {
            NMSImpl.moveLogic((LivingEntity)this, vec3);
        }
    }
}

