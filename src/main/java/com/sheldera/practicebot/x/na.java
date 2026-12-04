package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.nms.v26_2_R1.util.NMSImpl;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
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

public class na extends Slime implements hz {
   private final he bWw;
   private MoveControl bSn;

   public na(EntityType<? extends Slime> var1, Level var2) {
      this(var1, var2, null);
   }

   public na(EntityType<? extends Slime> var1, Level var2, NPC var3) {
      super(var1, var2);
      this.bWw = (he)var3;
      if (var3 != null) {
         this.setSize(3, true);
         this.bSn = this.moveControl;
         this.moveControl = new nj(this);
      }
   }

   public boolean broadcastToPlayer(ServerPlayer var1) {
      return lc.a(this.bWw, () -> super.broadcastToPlayer(var1));
   }

   protected boolean canRide(Entity var1) {
      return this.bWw != null && (var1 instanceof AbstractBoat || var1 instanceof AbstractMinecart) ? !this.bWw.nt() : super.canRide(var1);
   }

   public boolean causeFallDamage(double var1, float var3, DamageSource var4) {
      return this.bWw != null && this.bWw.ns() ? false : super.causeFallDamage(var1, var3, var4);
   }

   public void checkDespawn() {
      if (this.bWw == null) {
         super.checkDespawn();
      }
   }

   protected void checkFallDamage(double var1, boolean var3, BlockState var4, BlockPos var5) {
      if (this.bWw == null || !this.bWw.ns()) {
         super.checkFallDamage(var1, var3, var4, var5);
      }
   }

   protected SoundEvent getAmbientSound() {
      return NMSImpl.getSoundEffect(this.bWw, super.getAmbientSound(), NPC$Metadata.AMBIENT_SOUND);
   }

   public CraftEntity getBukkitEntity() {
      if (this.bWw != null && !(super.getBukkitEntity() instanceof hz)) {
         NMSImpl.setBukkitEntity(this, new nb(this));
      }

      return super.getBukkitEntity();
   }

   protected SoundEvent getDeathSound() {
      return NMSImpl.getSoundEffect(this.bWw, super.getDeathSound(), NPC$Metadata.DEATH_SOUND);
   }

   protected SoundEvent getHurtSound(DamageSource var1) {
      return NMSImpl.getSoundEffect(this.bWw, super.getHurtSound(var1), NPC$Metadata.HURT_SOUND);
   }

   public float getJumpPower() {
      return lc.a(this.bWw, super.getJumpPower());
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
      return NMSImpl.isLeashed(this.bWw, () -> super.isLeashed(), this);
   }

   public boolean isPushable() {
      return this.bWw == null ? super.isPushable() : this.bWw.mU().a(NPC$Metadata.COLLIDABLE, !this.bWw.nt());
   }

   public void knockback(double var1, double var3, double var5, DamageSource var7, float var8, boolean var9) {
      lc.a(this.bWw, (float)var1, var3, var5, var4 -> super.knockback((float)var4.getStrength(), var4.lp().getX(), var4.lp().getZ(), var7, var8, var9));
   }

   protected AABB makeBoundingBox(Vec3 var1) {
      return nv.makeBB(this.bWw, super.makeBoundingBox(var1));
   }

   public boolean onClimbable() {
      return this.bWw != null && this.bWw.ns() ? false : super.onClimbable();
   }

   public void playerTouch(Player var1) {
      if (this.bWw == null) {
         super.playerTouch(var1);
      }
   }

   public void push(Entity var1) {
      super.push(var1);
      if (this.bWw != null) {
         lp.d(this.bWw, var1.getBukkitEntity());
      }
   }

   public void refreshDimensions() {
      if (this.bWw == null) {
         super.refreshDimensions();
      } else {
         NMSImpl.setSize(this, this.firstTick);
      }
   }

   public boolean save(ValueOutput var1) {
      return this.bWw == null ? super.save(var1) : false;
   }

   public Entity teleport(TeleportTransition var1) {
      return this.bWw != null && !var1.newLevel().dimension().equals(this.level().dimension()) ? NMSImpl.teleportAcrossWorld(this, var1) : super.teleport(var1);
   }

   public void tick() {
      super.tick();
      if (this.bWw != null) {
         NMSImpl.updateMinecraftAIState(this.bWw, this);
         if (this.bWw.ny() && this.moveControl != this.bSn) {
            this.moveControl = this.bSn;
         }

         if (!this.bWw.ny() && this.moveControl == this.bSn) {
            this.moveControl = new nj(this);
         }

         this.bWw.update();
      }
   }

   public void travel(Vec3 var1) {
      if (this.bWw != null && this.bWw.ns()) {
         NMSImpl.moveLogic(this, var1);
      } else {
         super.travel(var1);
      }
   }
}
