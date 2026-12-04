package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.nms.v26_1_R1.util.NMSImpl;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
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

public class mm extends Slime implements hz {
   private final he bSm;
   private MoveControl bSn;

   public mm(EntityType<? extends Slime> var1, Level var2) {
      this(var1, var2, null);
   }

   public mm(EntityType<? extends Slime> var1, Level var2, NPC var3) {
      super(var1, var2);
      this.bSm = (he)var3;
      if (var3 != null) {
         this.setSize(3, true);
         this.bSn = this.moveControl;
         this.moveControl = new mv(this);
      }
   }

   public boolean broadcastToPlayer(ServerPlayer var1) {
      return lc.a(this.bSm, () -> super.broadcastToPlayer(var1));
   }

   protected boolean canRide(Entity var1) {
      return this.bSm != null && (var1 instanceof AbstractBoat || var1 instanceof AbstractMinecart) ? !this.bSm.nt() : super.canRide(var1);
   }

   public boolean causeFallDamage(double var1, float var3, DamageSource var4) {
      return this.bSm != null && this.bSm.ns() ? false : super.causeFallDamage(var1, var3, var4);
   }

   public void checkDespawn() {
      if (this.bSm == null) {
         super.checkDespawn();
      }
   }

   protected void checkFallDamage(double var1, boolean var3, BlockState var4, BlockPos var5) {
      if (this.bSm == null || !this.bSm.ns()) {
         super.checkFallDamage(var1, var3, var4, var5);
      }
   }

   protected SoundEvent getAmbientSound() {
      return NMSImpl.getSoundEffect(this.bSm, super.getAmbientSound(), NPC$Metadata.AMBIENT_SOUND);
   }

   public CraftEntity getBukkitEntity() {
      if (this.bSm != null && !(super.getBukkitEntity() instanceof hz)) {
         NMSImpl.setBukkitEntity(this, new mn(this));
      }

      return super.getBukkitEntity();
   }

   protected SoundEvent getDeathSound() {
      return NMSImpl.getSoundEffect(this.bSm, super.getDeathSound(), NPC$Metadata.DEATH_SOUND);
   }

   protected SoundEvent getHurtSound(DamageSource var1) {
      return NMSImpl.getSoundEffect(this.bSm, super.getHurtSound(var1), NPC$Metadata.HURT_SOUND);
   }

   public float getJumpPower() {
      return lc.a(this.bSm, super.getJumpPower());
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
      return NMSImpl.isLeashed(this.bSm, () -> super.isLeashed(), this);
   }

   public boolean isPushable() {
      return this.bSm == null ? super.isPushable() : this.bSm.mU().a(NPC$Metadata.COLLIDABLE, !this.bSm.nt());
   }

   public void knockback(double var1, double var3, double var5) {
      lc.a(this.bSm, (float)var1, var3, var5, var1x -> super.knockback((float)var1x.getStrength(), var1x.lp().getX(), var1x.lp().getZ()));
   }

   protected AABB makeBoundingBox(Vec3 var1) {
      return mH.makeBB(this.bSm, super.makeBoundingBox(var1));
   }

   public boolean onClimbable() {
      return this.bSm != null && this.bSm.ns() ? false : super.onClimbable();
   }

   public void playerTouch(Player var1) {
      if (this.bSm == null) {
         super.playerTouch(var1);
      }
   }

   public void push(Entity var1) {
      super.push(var1);
      if (this.bSm != null) {
         lp.d(this.bSm, var1.getBukkitEntity());
      }
   }

   public void refreshDimensions() {
      if (this.bSm == null) {
         super.refreshDimensions();
      } else {
         NMSImpl.setSize(this, this.firstTick);
      }
   }

   public boolean save(ValueOutput var1) {
      return this.bSm == null ? super.save(var1) : false;
   }

   public Entity teleport(TeleportTransition var1) {
      return this.bSm != null && !var1.newLevel().dimension().equals(this.level().dimension()) ? NMSImpl.teleportAcrossWorld(this, var1) : super.teleport(var1);
   }

   public void tick() {
      super.tick();
      if (this.bSm != null) {
         NMSImpl.updateMinecraftAIState(this.bSm, this);
         if (this.bSm.ny() && this.moveControl != this.bSn) {
            this.moveControl = this.bSn;
         }

         if (!this.bSm.ny() && this.moveControl == this.bSn) {
            this.moveControl = new mv(this);
         }

         this.bSm.update();
      }
   }

   public void travel(Vec3 var1) {
      if (this.bSm != null && this.bSm.ns()) {
         NMSImpl.moveLogic(this, var1);
      } else {
         super.travel(var1);
      }
   }
}
