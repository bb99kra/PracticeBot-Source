package com.sheldera.nexusnpc.nms.v26_2_R1.entity;

import com.mojang.authlib.GameProfile;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.npc.NPC$NPCUpdate;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.core.trait.EntityPoseTrait;
import com.sheldera.nexusnpc.core.trait.Gravity;
import com.sheldera.nexusnpc.nms.v26_2_R1.network.EmptyConnection;
import com.sheldera.nexusnpc.nms.v26_2_R1.util.NMSImpl;
import com.sheldera.practicebot.x.hS;
import com.sheldera.practicebot.x.hZ;
import com.sheldera.practicebot.x.he;
import com.sheldera.practicebot.x.hz;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.ln;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.mX;
import com.sheldera.practicebot.x.nd;
import com.sheldera.practicebot.x.ne;
import com.sheldera.practicebot.x.nh;
import com.sheldera.practicebot.x.nr;
import com.sheldera.practicebot.x.nt;
import com.sheldera.practicebot.x.nu;
import com.sheldera.practicebot.x.nv;
import java.io.IOException;
import java.lang.invoke.MethodHandle;
import java.util.Arrays;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.contents.PlainTextContents.LiteralContents;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.PlayerAdvancements;
import net.minecraft.server.level.ClientInformation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerPlayerGameMode;
import net.minecraft.server.network.CommonListenerCookie;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.stats.ServerStatsCounter;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.entity.CraftPlayer;

public class EntityHumanNPC extends ServerPlayer implements hZ, hz, nu {
   private PlayerAdvancements bRV;
   private final nr bWg;
   private int boj = 0;
   public final he bWh;
   private boolean bOe;
   private final hS bWi;
   private nh bWj;
   private boolean bOh;
   private final ItemStack[] bWk = new ItemStack[EquipmentSlot.values().length];
   private boolean bOj;
   private long bOk = Long.MIN_VALUE;
   private boolean bOl;
   private static final float bWl = 0.003F;
   private static final MethodHandle bWm = lc.a(ServerPlayerGameMode.class, true, GameType.class, GameType.class);

   public EntityHumanNPC(MinecraftServer var1, ServerLevel var2, GameProfile var3, ClientInformation var4, NPC var5) {
      super(var1, var2, var3, var4);
      this.bWh = (he)var5;
      if (var5 != null) {
         this.bWg = new nt(this);
         this.bWi = new hS(this);

         try {
            bWm.invoke((ServerPlayerGameMode)this.gameMode, (GameType)GameType.SURVIVAL, (Void)null);
         } catch (Throwable var7) {
            var7.printStackTrace();
         }

         this.a(var1, var4);
      } else {
         this.bWg = null;
         this.bWi = null;
      }
   }

   @Override
   public void applyTexture(ln var1) {
      NMSImpl.setProfile(this, var1.ap(this.gameProfile()));
   }

   public boolean broadcastToPlayer(ServerPlayer var1) {
      return lc.a(this.bWh, () -> super.broadcastToPlayer(var1));
   }

   public boolean causeFallDamage(double var1, float var3, DamageSource var4) {
      return this.bWh != null && this.bWh.ns() ? false : super.causeFallDamage(var1, var3, var4);
   }

   protected void checkFallDamage(double var1, boolean var3, BlockState var4, BlockPos var5) {
      if (this.bWh == null || !this.bWh.ns()) {
         super.checkFallDamage(var1, var3, var4, var5);
      }
   }

   public void die(DamageSource var1) {
      if (!this.dead) {
         super.die(var1);
         NexusCoreAPI.in().a(this.getBukkitEntity(), () -> {
            this.level().getChunkSource().removeEntity(this);
            this.level().removePlayerImmediately(this, RemovalReason.KILLED);
         }, 20L);
      }
   }

   public void doTick() {
      if (this.level().hasChunkAt(this.blockPosition())) {
         if (this.bWh == null) {
            super.doTick();
         } else {
            NMSImpl.callNPCMoveEvent(this.bWh, this);
            super.baseTick();
            this.updateIsUnderwater();
            this.updateSwimming();
            boolean var1 = this.bWh.jn().isNavigating() || this.bWg.getMoveControl().hasWanted();
            if (!var1) {
               CraftPlayer var2 = this.getBukkitEntity();
               Gravity var3 = this.bWh.n(Gravity.class);
               if (var2 != null
                  && (var3 == null || var3.hasGravity())
                  && lp.w(var2.getLocation())
                  && (!this.bWh.nt() || SpigotUtil.a(this.getY(), var2.getWorld()))) {
                  this.a(Vec3.ZERO);
               }
            }

            Vec3 var6 = this.getDeltaMovement();
            if (Math.abs(var6.x) < 0.003F && Math.abs(var6.y) < 0.003F && Math.abs(var6.z) < 0.003F) {
               this.setDeltaMovement(Vec3.ZERO);
            }

            if (var1) {
               if (!this.bWg.getNavigation().isDone()) {
                  this.bWg.getNavigation().tick();
               }

               this.sY();
            }

            this.tickAI();
            this.applyEffectsFromBlocks();
            this.noPhysics = this.isSpectator();
            if (this.isSpectator()) {
               this.onGround = false;
            }

            this.tm();
            if (this.bWh.ny() || this.bWh.mU().a(NPC$Metadata.PLAYER_FOOD_TICK, false)) {
               this.foodData.tick(this);
            }

            if (this.bWh.mU().a(NPC$Metadata.PICKUP_ITEMS, false)) {
               if (this.takeXpDelay > 0) {
                  this.takeXpDelay--;
               }

               AABB var7;
               if (this.isPassenger() && !this.getVehicle().isRemoved()) {
                  var7 = this.getBoundingBox().minmax(this.getVehicle().getBoundingBox()).inflate(1.0, 0.0, 1.0);
               } else {
                  var7 = this.getBoundingBox().inflate(1.0, 0.5, 1.0);
               }

               for (Entity var5 : this.level().getEntities(this, var7)) {
                  var5.playerTouch(this);
               }
            }

            this.attackStrengthTicker++;
            this.getCooldowns().tick();
            EntityPoseTrait var8 = this.bWh.n(EntityPoseTrait.class);
            if (var8 == null || var8.getPose() == null) {
               this.updatePlayerPose();
            }
         }
      }
   }

   @Override
   public GameProfile gameProfile() {
      return this.getGameProfile();
   }

   private boolean a(NullPointerException var1) {
      if (!bWn.equals(Bukkit.getName())) {
         return false;
      } else {
         String var2 = var1.getMessage();
         if (var2 != null && var2.contains(bWo) && var2.contains(bWp)) {
            return true;
         } else {
            for (StackTraceElement var6 : var1.getStackTrace()) {
               if (bWq.equals(var6.getClassName()) && bWr.equals(var6.getMethodName())) {
                  return true;
               }
            }

            return var1.getStackTrace().length == 0;
         }
      }
   }

   private void tm() {
      try {
         this.pushEntities();
      } catch (NullPointerException var4) {
         if (!this.a(var4)) {
            throw var4;
         }

         NMSImpl.removeCanvasNpcConnection(this);

         try {
            this.pushEntities();
         } catch (NullPointerException var3) {
            if (!this.a(var3)) {
               throw var3;
            }
         }
      }
   }

   protected AABB makeBoundingBox(Vec3 var1) {
      return nv.makeBB(this.bWh, super.makeBoundingBox(var1));
   }

   public PlayerAdvancements getAdvancements() {
      if (this.bRV == null) {
         this.bRV = new ne(this.level().getServer().getFixerUpper(), this.level().getServer().getPlayerList(), this);
      }

      return this.bRV;
   }

   @Override
   public nr getAI() {
      return this.bWg;
   }

   public CraftPlayer getBukkitEntity() {
      if (this.bWh != null && !this.bOe) {
         NMSImpl.setBukkitEntity(this, new mX(this));
         this.bOe = true;
      }

      return super.getBukkitEntity();
   }

   protected SoundEvent getDeathSound() {
      return NMSImpl.getSoundEffect(this.bWh, super.getDeathSound(), NPC$Metadata.DEATH_SOUND);
   }

   protected SoundEvent getHurtSound(DamageSource var1) {
      return NMSImpl.getSoundEffect(this.bWh, super.getHurtSound(var1), NPC$Metadata.HURT_SOUND);
   }

   public float getJumpPower() {
      return lc.a(this.bWh, super.getJumpPower());
   }

   public int getMaxFallDistance() {
      return lc.c(this.bWh, super.getMaxFallDistance());
   }

   @Override
   public NPC getNPC() {
      return this.bWh;
   }

   public PushReaction getPistonPushReaction() {
      return lp.c0(this.bWh) ? PushReaction.IGNORE : super.getPistonPushReaction();
   }

   @Override
   public hS getSkinTracker() {
      return this.bWi;
   }

   public ServerStatsCounter getStats() {
      return this.bWj == null ? (this.bWj = new nh()) : this.bWj;
   }

   public Component getTabListDisplayName() {
      if (this.bWh != null && this.bWh.nx()) {
         return MutableComponent.create(new LiteralContents(""));
      } else {
         return this.bWh != null ? (Component)Messaging.G(this.bWh.nc()) : super.getTabListDisplayName();
      }
   }

   public boolean hurtServer(ServerLevel var1, DamageSource var2, float var3) {
      boolean var4 = super.hurtServer(var1, var2, var3);
      if (var4 && this.hurtMarked) {
         this.hurtMarked = false;
         NexusCoreAPI.in().b(this.getBukkitEntity(), () -> this.hurtMarked = true);
      }

      return var4;
   }

   private void a(MinecraftServer var1, ClientInformation var2) {
      try {
         EmptyConnection var3 = new EmptyConnection(PacketFlow.CLIENTBOUND);
         this.connection = new nd(var1, var3, this, CommonListenerCookie.createInitial(this.gameProfile(), false));
         this.bRV = new ne(var1.getFixerUpper(), var1.getPlayerList(), this);
      } catch (IOException var4) {
         var4.printStackTrace();
      }

      NMSImpl.markClientLoaded(this.connection);
      this.setSkinFlags((byte)-1);
   }

   public boolean isInWall() {
      return this.bWh != null && !this.noPhysics && !this.isSleeping() ? lp.z(this.getBukkitEntity()) : super.isInWall();
   }

   public boolean isPushable() {
      return this.bWh == null ? super.isPushable() : this.bWh.mU().a(NPC$Metadata.COLLIDABLE, !this.bWh.nt());
   }

   public void knockback(double var1, double var3, double var5, DamageSource var7, float var8, boolean var9) {
      lc.a(this.bWh, (float)var1, var3, var5, var4 -> super.knockback((float)var4.getStrength(), var4.lp().getX(), var4.lp().getZ(), var7, var8, var9));
   }

   private void sY() {
      if (this.jumping) {
         if (this.onGround && this.boj == 0) {
            this.jumpFromGround();
            this.boj = 10;
         }
      } else {
         this.boj = 0;
      }

      this.xxa *= 0.98F;
      this.zza *= 0.98F;
      this.a(new Vec3(this.xxa, this.yya, this.zza));
      lc.setHeadAndBodyYaw(this.getBukkitEntity(), this.getYRot());
      if (this.boj > 0) {
         this.boj--;
      }
   }

   private void a(Vec3 var1) {
      double var2 = this.getX();
      double var4 = this.getY();
      double var6 = this.getZ();
      this.travel(var1);
      if (!this.bWh.nt()) {
         this.doCheckFallDamage(this.getX() - var2, this.getY() - var4, this.getZ() - var6, this.onGround);
      }
   }

   public boolean onClimbable() {
      return this.bWh != null && this.bWh.ns() ? false : super.onClimbable();
   }

   public void push(Entity var1) {
      super.push(var1);
      if (this.bWh != null) {
         lp.d(this.bWh, var1.getBukkitEntity());
      }
   }

   protected void doPush(Entity var1) {
      boolean var2 = this.sZ();
      super.doPush(var1);
      if (var2) {
         double var3 = this.getX() - var1.getX();
         double var5 = this.getZ() - var1.getZ();
         double var7 = Math.max(Math.abs(var3), Math.abs(var5));
         if (!(var7 < 0.01)) {
            var7 = Math.sqrt(var7);
            var3 /= var7;
            var5 /= var7;
            double var9 = Math.min(1.0, 1.0 / var7) * 0.05;
            this.push(var3 * var9, 0.0, var5 * var9);
         }
      }
   }

   private boolean sZ() {
      for (Entity var2 : this.getPassengers()) {
         if (var2.getBukkitEntity().getScoreboardTags().contains(bWs)) {
            return true;
         }
      }

      return false;
   }

   public void remove(RemovalReason var1) {
      super.remove(var1);
      this.getAdvancements().save();
   }

   @Override
   public void setSkinFlags(byte var1) {
      this.getEntityData().set(Avatar.DATA_PLAYER_MODE_CUSTOMISATION, var1);
   }

   public void tick() {
      super.tick();
      if (this.bWh != null) {
         if (this.ta()) {
            if (NMSImpl.PAPER_LIVING_ENTITY_DETECT_EQUIPMENT_UPDATES != null) {
               try {
                  NMSImpl.PAPER_LIVING_ENTITY_DETECT_EQUIPMENT_UPDATES.invoke((EntityHumanNPC)this);
               } catch (Throwable var4) {
                  var4.printStackTrace();
               }
            } else {
               this.detectEquipmentUpdatesPublic();
            }

            this.onEffectsRemoved(List.of());
         }

         if (!this.bOh) {
            Bukkit.getServer().getPluginManager().unsubscribeFromPermission(bWt, this.getBukkitEntity());
            this.bOh = true;
         }

         this.aw(this.bWh.jn().isNavigating());
         this.bWh.update();
         if (NMSImpl.PAPER_PLAYER_MOB_COUNTS != null && this.bWh.nw()) {
            try {
               int[] var1 = (int[])NMSImpl.PAPER_PLAYER_MOB_COUNTS.invoke((EntityHumanNPC)this);
               Arrays.fill(var1, 0);
            } catch (Throwable var3) {
               var3.printStackTrace();
            }
         }

         if (this.isUsingItem()) {
            if (ItemStack.isSameItem(this.getItemInHand(this.getUsedItemHand()), this.useItem)) {
               this.useItem = this.getItemInHand(this.getUsedItemHand());
               this.updateUsingItem(this.useItem);
            } else {
               this.stopUsingItem();
            }
         }
      }
   }

   @Override
   public void tickAI() {
      this.bWg.getMoveControl().tick();
      this.bWg.getJumpControl().tick();
   }

   private boolean ta() {
      boolean var1 = !this.bOj;
      EquipmentSlot[] var2 = EquipmentSlot.values();

      for (EquipmentSlot var6 : var2) {
         ItemStack var7 = this.getItemBySlot(var6);
         ItemStack var8 = this.bWk[var6.ordinal()];
         if (!ItemStack.matches(var7, var8 == null ? ItemStack.EMPTY : var8)) {
            var1 = true;
         }
      }

      if (!var1) {
         return false;
      } else {
         for (EquipmentSlot var12 : var2) {
            this.bWk[var12.ordinal()] = this.getItemBySlot(var12).copy();
         }

         this.bOj = true;
         return true;
      }
   }

   protected boolean updateIsUnderwater() {
      boolean var1 = this.isEyeInFluid(FluidTags.WATER);
      if (!var1 && this.bWh != null) {
         BlockPos var2 = BlockPos.containing(this.getX(), this.getEyeY(), this.getZ());
         FluidState var3 = this.level().getFluidState(var2);
         var1 = var3.is(FluidTags.WATER) && this.getEyeY() >= var2.getY() && this.getEyeY() <= var2.getY() + var3.getHeight(this.level(), var2);
      }

      this.wasEyeInWater = var1;
      this.wasUnderwater = var1;
      return var1;
   }

   public boolean isInWater() {
      long var1 = this.tb();
      if (var1 == this.bOk) {
         return this.bOl;
      } else {
         boolean var3 = super.isInWater();
         if (!var3 && this.bWh != null) {
            AABB var4 = this.getFluidInteractionBox();
            MutableBlockPos var5 = new MutableBlockPos();

            for (int var6 = (int)Math.floor(var4.minX); var6 < (int)Math.ceil(var4.maxX); var6++) {
               for (int var7 = (int)Math.floor(var4.minY); var7 < (int)Math.ceil(var4.maxY); var7++) {
                  for (int var8 = (int)Math.floor(var4.minZ); var8 < (int)Math.ceil(var4.maxZ); var8++) {
                     var5.set(var6, var7, var8);
                     FluidState var9 = this.level().getFluidState(var5);
                     if (var9.is(FluidTags.WATER) && var7 + var9.getHeight(this.level(), var5) >= var4.minY) {
                        this.bOk = var1;
                        this.bOl = true;
                        return true;
                     }
                  }
               }
            }

            this.bOk = var1;
            this.bOl = false;
            return false;
         } else {
            this.bOk = var1;
            this.bOl = var3;
            return var3;
         }
      }
   }

   private long tb() {
      long var1 = this.tickCount;
      var1 = 31L * var1 + Double.doubleToLongBits(this.getX());
      var1 = 31L * var1 + Double.doubleToLongBits(this.getY());
      var1 = 31L * var1 + Double.doubleToLongBits(this.getZ());
      return 31L * var1 + this.getPose().ordinal();
   }

   public void travel(Vec3 var1) {
      if (this.bWh != null && this.bWh.ns()) {
         NMSImpl.moveLogic(this, var1);
      } else {
         super.travel(var1);
      }
   }

   private void aw(boolean var1) {
      if (this.bWh.a(NPC$NPCUpdate.PACKET)) {
         this.effectsDirty = true;
      }
   }
}
