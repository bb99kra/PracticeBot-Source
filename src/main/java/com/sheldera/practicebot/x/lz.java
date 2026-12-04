package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.nms.v1_21_R7.util.NMSImpl;
import net.minecraft.core.BlockPosition;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.sounds.SoundEffect;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.ai.control.ControllerMove;
import net.minecraft.world.entity.monster.EntitySlime;
import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.entity.vehicle.minecart.EntityMinecartAbstract;
import net.minecraft.world.level.World;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.level.material.EnumPistonReaction;
import net.minecraft.world.level.material.FluidType;
import net.minecraft.world.level.portal.TeleportTransition;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AxisAlignedBB;
import net.minecraft.world.phys.Vec3D;
import org.bukkit.craftbukkit.v1_21_R7.entity.CraftEntity;

public class lz extends EntitySlime implements hz {
   private final he bOs;
   private ControllerMove bOt;

   public lz(EntityTypes<? extends EntitySlime> var1, World var2) {
      this(var1, var2, null);
   }

   public lz(EntityTypes<? extends EntitySlime> var1, World var2, NPC var3) {
      super(var1, var2);
      this.bOs = (he)var3;
      if (var3 != null) {
         this.a(3, true);
         this.bOt = this.cp;
         this.cp = new lI(this);
      }
   }

   public boolean a(EntityPlayer var1) {
      return lc.a(this.bOs, () -> super.a(var1));
   }

   protected boolean p(Entity var1) {
      return this.bOs != null && (var1 instanceof AbstractBoat || var1 instanceof EntityMinecartAbstract) ? !this.bOs.nt() : super.p(var1);
   }

   public boolean a(double var1, float var3, DamageSource var4) {
      return this.bOs != null && this.bOs.ns() ? false : super.a(var1, var3, var4);
   }

   public void dW() {
      if (this.bOs == null) {
         super.dW();
      }
   }

   protected void a(double var1, boolean var3, IBlockData var4, BlockPosition var5) {
      if (this.bOs == null || !this.bOs.ns()) {
         super.a(var1, var3, var4, var5);
      }
   }

   protected SoundEffect W() {
      return NMSImpl.getSoundEffect(this.bOs, super.W(), NPC$Metadata.AMBIENT_SOUND);
   }

   public CraftEntity getBukkitEntity() {
      if (this.bOs != null && !(super.getBukkitEntity() instanceof hz)) {
         NMSImpl.setBukkitEntity(this, new lA(this));
      }

      return super.getBukkitEntity();
   }

   protected SoundEffect fd() {
      return NMSImpl.getSoundEffect(this.bOs, super.fd(), NPC$Metadata.DEATH_SOUND);
   }

   protected SoundEffect h(DamageSource var1) {
      return NMSImpl.getSoundEffect(this.bOs, super.h(var1), NPC$Metadata.HURT_SOUND);
   }

   public float fF() {
      return lc.a(this.bOs, super.fF());
   }

   public int cW() {
      return lc.c(this.bOs, super.cW());
   }

   @Override
   public NPC getNPC() {
      return this.bOs;
   }

   public EnumPistonReaction n_() {
      return lp.c0(this.bOs) ? EnumPistonReaction.d : super.n_();
   }

   public boolean S_() {
      return NMSImpl.isLeashed(this.bOs, () -> super.S_(), this);
   }

   public boolean bY() {
      return this.bOs == null ? super.bY() : this.bOs.mU().a(NPC$Metadata.COLLIDABLE, !this.bOs.nt());
   }

   public void o(double var1, double var3, double var5) {
      lc.a(this.bOs, (float)var1, var3, var5, var1x -> super.o((float)var1x.getStrength(), var1x.lp().getX(), var1x.lp().getZ()));
   }

   protected AxisAlignedBB c(Vec3D var1) {
      return lU.makeBB(this.bOs, super.c(var1));
   }

   public boolean fl() {
      return this.bOs != null && this.bOs.ns() ? false : super.fl();
   }

   public void a_(EntityHuman var1) {
      if (this.bOs == null) {
         super.a_(var1);
      }
   }

   public void h(Entity var1) {
      super.h(var1);
      if (this.bOs != null) {
         lp.d(this.bOs, var1.getBukkitEntity());
      }
   }

   public void j_() {
      if (this.bOs == null) {
         super.j_();
      } else {
         NMSImpl.setSize(this, this.ay);
      }
   }

   public boolean c(ValueOutput var1) {
      return this.bOs == null ? super.c(var1) : false;
   }

   public Entity b(TeleportTransition var1) {
      return this.bOs != null && !var1.b().aq().equals(this.ao().aq()) ? NMSImpl.teleportAcrossWorld(this, var1) : super.b(var1);
   }

   public void g() {
      super.g();
      if (this.bOs != null) {
         NMSImpl.updateMinecraftAIState(this.bOs, this);
         if (this.bOs.ny() && this.cp != this.bOt) {
            this.cp = this.bOt;
         }

         if (!this.bOs.ny() && this.cp == this.bOt) {
            this.cp = new lI(this);
         }

         this.bOs.update();
      }
   }

   public void m(Vec3D var1) {
      if (this.bOs != null && this.bOs.ns()) {
         NMSImpl.moveLogic(this, var1);
      } else {
         super.m(var1);
      }
   }

   public boolean a(TagKey<FluidType> var1, double var2) {
      if (this.bOs == null) {
         return super.a(var1, var2);
      } else {
         Vec3D var4 = this.dN().b(0.0, 0.0, 0.0);
         boolean var5 = super.a(var1, var2);
         if (!this.bOs.nu()) {
            this.k(var4);
         }

         return var5;
      }
   }
}
