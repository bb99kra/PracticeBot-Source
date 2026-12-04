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
 *  net.minecraft.world.entity.monster.cubemob.Slime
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
import com.sheldera.nexusnpc.nms.v26_2_R1.util.NMSImpl;
import com.sheldera.practicebot.x.he;
import com.sheldera.practicebot.x.hz;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nb;
import com.sheldera.practicebot.x.nj;
import com.sheldera.practicebot.x.nv;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.monster.cubemob.Slime;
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

public class na
extends Slime
implements hz {
    private final he bWw;
    private MoveControl bSn;

    public na(EntityType<? extends Slime> entityType, Level level) {
        this(entityType, level, null);
    }

    public na(EntityType<? extends Slime> entityType, Level level, NPC nPC) {
        super(entityType, level);
        this.bWw = (he)nPC;
        if (nPC != null) {
            this.setSize(3, true);
            this.bSn = this.moveControl;
            this.moveControl = new nj((LivingEntity)this);
        }
    }

    public boolean broadcastToPlayer(ServerPlayer serverPlayer) {
        return lc.a((NPC)this.bWw, () -> super.broadcastToPlayer(serverPlayer));
    }

    protected boolean canRide(net.minecraft.world.entity.Entity entity) {
        if (this.bWw != null && (entity instanceof AbstractBoat || entity instanceof AbstractMinecart)) {
            return !this.bWw.nt();
        }
        return super.canRide(entity);
    }

    public boolean causeFallDamage(double d2, float f2, DamageSource damageSource) {
        if (this.bWw == null || !this.bWw.ns()) {
            return super.causeFallDamage(d2, f2, damageSource);
        }
        return false;
    }

    public void checkDespawn() {
        if (this.bWw == null) {
            super.checkDespawn();
        }
    }

    protected void checkFallDamage(double d2, boolean bl2, BlockState blockState, BlockPos blockPos) {
        if (this.bWw == null || !this.bWw.ns()) {
            super.checkFallDamage(d2, bl2, blockState, blockPos);
        }
    }

    protected SoundEvent getAmbientSound() {
        return NMSImpl.getSoundEffect(this.bWw, super.getAmbientSound(), NPC$Metadata.AMBIENT_SOUND);
    }

    public CraftEntity getBukkitEntity() {
        if (this.bWw != null && !(super.getBukkitEntity() instanceof hz)) {
            NMSImpl.setBukkitEntity((net.minecraft.world.entity.Entity)this, (CraftEntity)new nb(this));
        }
        return super.getBukkitEntity();
    }

    protected SoundEvent getDeathSound() {
        return NMSImpl.getSoundEffect(this.bWw, super.getDeathSound(), NPC$Metadata.DEATH_SOUND);
    }

    protected SoundEvent getHurtSound(DamageSource damageSource) {
        return NMSImpl.getSoundEffect(this.bWw, super.getHurtSound(damageSource), NPC$Metadata.HURT_SOUND);
    }

    public float getJumpPower() {
        return lc.a((NPC)this.bWw, super.getJumpPower());
    }

    public int getMaxFallDistance() {
        return lc.c(this.bWw, super.getMaxFallDistance());
    }

    @Override
    public NPC getNPC() {
        return this.bWw;
    }

    public PushReaction getPistonPushReaction() {
        return lp.c0(this.bWw) ? PushReaction.IGNORE : super.getPistonPushReaction();
    }

    public boolean isLeashed() {
        return NMSImpl.isLeashed(this.bWw, () -> super.isLeashed(), (Mob)this);
    }

    public boolean isPushable() {
        return this.bWw == null ? super.isPushable() : this.bWw.mU().a(NPC$Metadata.COLLIDABLE, !this.bWw.nt()).booleanValue();
    }

    public void knockback(double d2, double d3, double d4, DamageSource damageSource, float f2, boolean bl2) {
        lc.a(this.bWw, (float)d2, d3, d4, nPCKnockbackEvent -> super.knockback((double)((float)nPCKnockbackEvent.getStrength()), nPCKnockbackEvent.lp().getX(), nPCKnockbackEvent.lp().getZ(), damageSource, f2, bl2));
    }

    protected AABB makeBoundingBox(Vec3 vec3) {
        return nv.makeBB(this.bWw, super.makeBoundingBox(vec3));
    }

    public boolean onClimbable() {
        if (this.bWw == null || !this.bWw.ns()) {
            return super.onClimbable();
        }
        return false;
    }

    public void playerTouch(Player player) {
        if (this.bWw == null) {
            super.playerTouch(player);
        }
    }

    public void push(net.minecraft.world.entity.Entity entity) {
        super.push(entity);
        if (this.bWw != null) {
            lp.d(this.bWw, (Entity)entity.getBukkitEntity());
        }
    }

    public void refreshDimensions() {
        if (this.bWw == null) {
            super.refreshDimensions();
        } else {
            NMSImpl.setSize((net.minecraft.world.entity.Entity)this, this.firstTick);
        }
    }

    public boolean save(ValueOutput valueOutput) {
        return this.bWw == null ? super.save(valueOutput) : false;
    }

    public net.minecraft.world.entity.Entity teleport(TeleportTransition teleportTransition) {
        if (this.bWw == null || teleportTransition.newLevel().dimension().equals(this.level().dimension())) {
            return super.teleport(teleportTransition);
        }
        return NMSImpl.teleportAcrossWorld((net.minecraft.world.entity.Entity)this, teleportTransition);
    }

    public void tick() {
        super.tick();
        if (this.bWw != null) {
            NMSImpl.updateMinecraftAIState(this.bWw, (Mob)this);
            if (this.bWw.ny() && this.moveControl != this.bSn) {
                this.moveControl = this.bSn;
            }
            if (!this.bWw.ny() && this.moveControl == this.bSn) {
                this.moveControl = new nj((LivingEntity)this);
            }
            this.bWw.update();
        }
    }

    public void travel(Vec3 vec3) {
        if (this.bWw == null || !this.bWw.ns()) {
            super.travel(vec3);
        } else {
            NMSImpl.moveLogic((LivingEntity)this, vec3);
        }
    }
}

