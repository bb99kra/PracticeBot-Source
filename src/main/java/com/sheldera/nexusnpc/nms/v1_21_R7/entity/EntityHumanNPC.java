package com.sheldera.nexusnpc.nms.v1_21_R7.entity;

import com.mojang.authlib.GameProfile;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.npc.NPC$NPCUpdate;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.core.trait.EntityPoseTrait;
import com.sheldera.nexusnpc.core.trait.Gravity;
import com.sheldera.nexusnpc.nms.v1_21_R7.network.EmptyConnection;
import com.sheldera.nexusnpc.nms.v1_21_R7.util.NMSImpl;
import com.sheldera.practicebot.x.hS;
import com.sheldera.practicebot.x.hZ;
import com.sheldera.practicebot.x.he;
import com.sheldera.practicebot.x.hz;
import com.sheldera.practicebot.x.lC;
import com.sheldera.practicebot.x.lD;
import com.sheldera.practicebot.x.lG;
import com.sheldera.practicebot.x.lQ;
import com.sheldera.practicebot.x.lS;
import com.sheldera.practicebot.x.lT;
import com.sheldera.practicebot.x.lU;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.ln;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.lw;
import java.io.IOException;
import java.lang.invoke.MethodHandle;
import java.util.Arrays;
import java.util.List;
import net.minecraft.core.BlockPosition;
import net.minecraft.core.BlockPosition.MutableBlockPosition;
import net.minecraft.network.chat.IChatBaseComponent;
import net.minecraft.network.chat.IChatMutableComponent;
import net.minecraft.network.chat.contents.LiteralContents.a;
import net.minecraft.network.protocol.EnumProtocolDirection;
import net.minecraft.server.AdvancementDataPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ClientInformation;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.server.level.PlayerInteractManager;
import net.minecraft.server.level.WorldServer;
import net.minecraft.server.network.CommonListenerCookie;
import net.minecraft.sounds.SoundEffect;
import net.minecraft.stats.ServerStatisticManager;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.TagsFluid;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EnumItemSlot;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.EnumGamemode;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.level.material.EnumPistonReaction;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidType;
import net.minecraft.world.phys.AxisAlignedBB;
import net.minecraft.world.phys.Vec3D;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_21_R7.entity.CraftPlayer;

public class EntityHumanNPC extends EntityPlayer implements hZ, hz, lT {
   private AdvancementDataPlayer bOb;
   private final lQ bOc;
   private int boj = 0;
   public final he bOd;
   private boolean bOe;
   private final hS bOf;
   private lG bOg;
   private boolean bOh;
   private final ItemStack[] bOi = new ItemStack[EnumItemSlot.values().length];
   private boolean bOj;
   private long bOk = Long.MIN_VALUE;
   private boolean bOl;
   private static final float bOm = 0.003F;
   private static final MethodHandle bOn = lc.a(PlayerInteractManager.class, true, EnumGamemode.class, EnumGamemode.class);

   public EntityHumanNPC(MinecraftServer var1, WorldServer var2, GameProfile var3, ClientInformation var4, NPC var5) {
      super(var1, var2, var3, var4);
      this.bOd = (he)var5;
      if (var5 != null) {
         this.bOc = new lS(this);
         this.bOf = new hS(this);

         try {
            bOn.invoke((PlayerInteractManager)this.h, (EnumGamemode)EnumGamemode.a, (Void)null);
         } catch (Throwable var7) {
            var7.printStackTrace();
         }

         this.a(var1, var4);
      } else {
         this.bOc = null;
         this.bOf = null;
      }
   }

   @Override
   public void applyTexture(ln var1) {
      NMSImpl.setProfile(this, var1.ap(this.gameProfile()));
   }

   public boolean a(EntityPlayer var1) {
      return lc.a(this.bOd, () -> super.a(var1));
   }

   public boolean a(double var1, float var3, DamageSource var4) {
      return this.bOd != null && this.bOd.ns() ? false : super.a(var1, var3, var4);
   }

   protected void a(double var1, boolean var3, IBlockData var4, BlockPosition var5) {
      if (this.bOd == null || !this.bOd.ns()) {
         super.a(var1, var3, var4, var5);
      }
   }

   public void a(DamageSource var1) {
      if (!this.bJ) {
         super.a(var1);
         NexusCoreAPI.in().a(this.getBukkitEntity(), () -> {
            this.A().p().a(this);
            this.A().a(this, RemovalReason.a);
         }, 20L);
      }
   }

   public void h() {
      if (this.A().H(this.dK())) {
         if (this.bOd == null) {
            super.h();
         } else {
            NMSImpl.callNPCMoveEvent(this.bOd, this);
            super.aJ();
            this.gD();
            this.bF();
            boolean var1 = this.bOd.jn().isNavigating() || this.bOc.getMoveControl().b();
            if (!var1) {
               CraftPlayer var2 = this.getBukkitEntity();
               Gravity var3 = this.bOd.n(Gravity.class);
               if (var2 != null
                  && (var3 == null || var3.hasGravity())
                  && lp.w(var2.getLocation())
                  && (!this.bOd.nt() || SpigotUtil.a(this.dR(), var2.getWorld()))) {
                  this.a_(Vec3D.c);
               }
            }

            Vec3D var6 = this.dN();
            if (Math.abs(var6.g) < 0.003F && Math.abs(var6.h) < 0.003F && Math.abs(var6.i) < 0.003F) {
               this.k(Vec3D.c);
            }

            if (var1) {
               if (!this.bOc.getNavigation().l()) {
                  this.bOc.getNavigation().d();
               }

               this.sY();
            }

            this.tickAI();
            this.aW();
            this.ar = this.au();
            if (this.au()) {
               this.bc = false;
            }

            this.q();
            if (this.bOd.ny() || this.bOd.mU().a(NPC$Metadata.PLAYER_FOOD_TICK, false)) {
               this.co.a(this);
            }

            if (this.bOd.mU().a(NPC$Metadata.PICKUP_ITEMS, false)) {
               if (this.cq > 0) {
                  this.cq--;
               }

               AxisAlignedBB var7;
               if (this.cq() && !this.dz().eh()) {
                  var7 = this.dj().b(this.dz().dj()).c(1.0, 0.0, 1.0);
               } else {
                  var7 = this.dj().c(1.0, 0.5, 1.0);
               }

               for (Entity var5 : this.A().a_(this, var7)) {
                  var5.a_(this);
               }
            }

            this.bz++;
            this.hh().a();
            EntityPoseTrait var8 = this.bOd.n(EntityPoseTrait.class);
            if (var8 == null || var8.getPose() == null) {
               this.gE();
            }
         }
      }
   }

   @Override
   public GameProfile gameProfile() {
      return this.gI();
   }

   protected AxisAlignedBB c(Vec3D var1) {
      return lU.makeBB(this.bOd, super.c(var1));
   }

   public AdvancementDataPlayer U() {
      if (this.bOb == null) {
         this.bOb = new lD(this.A().s().aA(), this.A().s().aj(), this);
      }

      return this.bOb;
   }

   @Override
   public lQ getAI() {
      return this.bOc;
   }

   public CraftPlayer getBukkitEntity() {
      if (this.bOd != null && !this.bOe) {
         NMSImpl.setBukkitEntity(this, new lw(this));
         this.bOe = true;
      }

      return super.getBukkitEntity();
   }

   protected SoundEffect fd() {
      return NMSImpl.getSoundEffect(this.bOd, super.fd(), NPC$Metadata.DEATH_SOUND);
   }

   protected SoundEffect h(DamageSource var1) {
      return NMSImpl.getSoundEffect(this.bOd, super.h(var1), NPC$Metadata.HURT_SOUND);
   }

   public float fF() {
      return lc.a(this.bOd, super.fF());
   }

   public int cW() {
      return lc.c(this.bOd, super.cW());
   }

   @Override
   public NPC getNPC() {
      return this.bOd;
   }

   public EnumPistonReaction n_() {
      return lp.c0(this.bOd) ? EnumPistonReaction.d : super.n_();
   }

   @Override
   public hS getSkinTracker() {
      return this.bOf;
   }

   public ServerStatisticManager K() {
      return this.bOg == null ? (this.bOg = new lG()) : this.bOg;
   }

   public IChatBaseComponent Q() {
      if (this.bOd != null && this.bOd.nx()) {
         return IChatMutableComponent.a(new a(""));
      } else {
         return this.bOd != null ? (IChatBaseComponent)Messaging.G(this.bOd.nc()) : super.Q();
      }
   }

   public boolean a(WorldServer var1, DamageSource var2, float var3) {
      boolean var4 = super.a(var1, var2, var3);
      if (var4 && this.ah) {
         this.ah = false;
         NexusCoreAPI.in().b(this.getBukkitEntity(), () -> this.ah = true);
      }

      return var4;
   }

   private void a(MinecraftServer var1, ClientInformation var2) {
      try {
         EmptyConnection var3 = new EmptyConnection(EnumProtocolDirection.b);
         this.g = new lC(var1, var3, this, CommonListenerCookie.a(this.gameProfile(), false));
         this.bOb = new lD(var1.aA(), var1.aj(), this);
      } catch (IOException var4) {
         var4.printStackTrace();
      }

      NMSImpl.markClientLoaded(this.g);
      this.setSkinFlags((byte)-1);
   }

   public boolean cc() {
      return this.bOd != null && !this.ar && !this.gr() ? lp.z(this.getBukkitEntity()) : super.cc();
   }

   public boolean bY() {
      return this.bOd == null ? super.bY() : this.bOd.mU().a(NPC$Metadata.COLLIDABLE, !this.bOd.nt());
   }

   public void o(double var1, double var3, double var5) {
      lc.a(this.bOd, (float)var1, var3, var5, var1x -> super.o((float)var1x.getStrength(), var1x.lp().getX(), var1x.lp().getZ()));
   }

   private void sY() {
      if (this.bM) {
         if (this.bc && this.boj == 0) {
            this.u();
            this.boj = 10;
         }
      } else {
         this.boj = 0;
      }

      this.bN *= 0.98F;
      this.bP *= 0.98F;
      this.a_(new Vec3D(this.bN, this.bO, this.bP));
      lc.setHeadAndBodyYaw(this.getBukkitEntity(), this.ec());
      if (this.boj > 0) {
         this.boj--;
      }
   }

   private void a_(Vec3D var1) {
      double var2 = this.dP();
      double var4 = this.dR();
      double var6 = this.dV();
      this.m(var1);
      if (!this.bOd.nt()) {
         this.a(this.dP() - var2, this.dR() - var4, this.dV() - var6, this.bc);
      }
   }

   public boolean fl() {
      return this.bOd != null && this.bOd.ns() ? false : super.fl();
   }

   public void h(Entity var1) {
      super.h(var1);
      if (this.bOd != null) {
         lp.d(this.bOd, var1.getBukkitEntity());
      }
   }

   protected void F(Entity var1) {
      boolean var2 = this.sZ();
      super.F(var1);
      if (var2) {
         double var3 = this.dP() - var1.dP();
         double var5 = this.dV() - var1.dV();
         double var7 = Math.max(Math.abs(var3), Math.abs(var5));
         if (!(var7 < 0.01)) {
            var7 = Math.sqrt(var7);
            var3 /= var7;
            var5 /= var7;
            double var9 = Math.min(1.0, 1.0 / var7) * 0.05;
            this.i(var3 * var9, 0.0, var5 * var9);
         }
      }
   }

   private boolean sZ() {
      for (Entity var2 : this.dn()) {
         if (var2.getBukkitEntity().getScoreboardTags().contains(bOo)) {
            return true;
         }
      }

      return false;
   }

   public void a(RemovalReason var1) {
      super.a(var1);
      this.U().b();
   }

   @Override
   public void setSkinFlags(byte var1) {
      this.aD().a(Avatar.t, var1);
   }

   public void g() {
      super.g();
      if (this.bOd != null) {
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

            this.c(List.of());
         }

         if (!this.bOh) {
            Bukkit.getServer().getPluginManager().unsubscribeFromPermission(bOp, this.getBukkitEntity());
            this.bOh = true;
         }

         this.aw(this.bOd.jn().isNavigating());
         this.bOd.update();
         if (NMSImpl.PAPER_PLAYER_MOB_COUNTS != null && this.bOd.nw()) {
            try {
               int[] var1 = (int[])NMSImpl.PAPER_PLAYER_MOB_COUNTS.invoke((EntityHumanNPC)this);
               Arrays.fill(var1, 0);
            } catch (Throwable var3) {
               var3.printStackTrace();
            }
         }

         if (this.fZ()) {
            if (ItemStack.b(this.b(this.ga()), this.bT)) {
               this.bT = this.b(this.ga());
               this.a_(this.bT);
            } else {
               this.gf();
            }
         }
      }
   }

   @Override
   public void tickAI() {
      this.bOc.getMoveControl().a();
      this.bOc.getJumpControl().b();
   }

   private boolean ta() {
      boolean var1 = !this.bOj;
      EnumItemSlot[] var2 = EnumItemSlot.values();

      for (EnumItemSlot var6 : var2) {
         ItemStack var7 = this.a(var6);
         ItemStack var8 = this.bOi[var6.ordinal()];
         if (!ItemStack.a(var7, var8 == null ? ItemStack.l : var8)) {
            var1 = true;
         }
      }

      if (!var1) {
         return false;
      } else {
         for (EnumItemSlot var12 : var2) {
            this.bOi[var12.ordinal()] = this.a(var12).v();
         }

         this.bOj = true;
         return true;
      }
   }

   protected boolean gD() {
      boolean var1 = this.a(TagsFluid.a);
      if (!var1 && this.bOd != null) {
         BlockPosition var2 = BlockPosition.a(this.dP(), this.dT(), this.dV());
         Fluid var3 = this.A().b_(var2);
         var1 = var3.a(TagsFluid.a) && this.dT() >= var2.v() && this.dT() <= var2.v() + var3.a(this.A(), var2);
      }

      this.aw = var1;
      this.cr = var1;
      return var1;
   }

   public boolean by() {
      long var1 = this.tb();
      if (var1 == this.bOk) {
         return this.bOl;
      } else {
         boolean var3 = super.by();
         if (!var3 && this.bOd != null) {
            AxisAlignedBB var4 = this.dj().h(0.001);
            MutableBlockPosition var5 = new MutableBlockPosition();

            for (int var6 = (int)Math.floor(var4.a); var6 < (int)Math.ceil(var4.d); var6++) {
               for (int var7 = (int)Math.floor(var4.b); var7 < (int)Math.ceil(var4.e); var7++) {
                  for (int var8 = (int)Math.floor(var4.c); var8 < (int)Math.ceil(var4.f); var8++) {
                     var5.d(var6, var7, var8);
                     Fluid var9 = this.A().b_(var5);
                     if (var9.a(TagsFluid.a) && var7 + var9.a(this.A(), var5) >= var4.b) {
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
      long var1 = this.at;
      var1 = 31L * var1 + Double.doubleToLongBits(this.dP());
      var1 = 31L * var1 + Double.doubleToLongBits(this.dR());
      var1 = 31L * var1 + Double.doubleToLongBits(this.dV());
      return 31L * var1 + this.aF().ordinal();
   }

   public void m(Vec3D var1) {
      if (this.bOd != null && this.bOd.ns()) {
         NMSImpl.moveLogic(this, var1);
      } else {
         super.m(var1);
      }
   }

   public boolean a(TagKey<FluidType> var1, double var2) {
      Vec3D var4 = this.dN().b(0.0, 0.0, 0.0);
      boolean var5 = super.a(var1, var2);
      if (!this.bOd.nu()) {
         this.k(var4);
      }

      return var5;
   }

   private void aw(boolean var1) {
      if (this.bOd.a(NPC$NPCUpdate.PACKET)) {
         this.cr = true;
      }
   }
}
