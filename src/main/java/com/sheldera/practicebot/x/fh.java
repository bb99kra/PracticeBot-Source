package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.trait.trait.Equipment;
import com.sheldera.nexusnpc.api.trait.trait.Equipment$EquipmentSlot;
import com.sheldera.nexusnpc.api.trait.trait.MobType;
import com.sheldera.nexusnpc.api.trait.trait.Owner;
import com.sheldera.nexusnpc.core.trait.BoundingBoxTrait;
import com.sheldera.nexusnpc.core.trait.EntityPoseTrait;
import com.sheldera.nexusnpc.core.trait.FollowTrait;
import com.sheldera.nexusnpc.core.trait.ForcefieldTrait;
import com.sheldera.nexusnpc.core.trait.Gravity;
import com.sheldera.nexusnpc.core.trait.HologramTrait;
import com.sheldera.nexusnpc.core.trait.HomeTrait;
import com.sheldera.nexusnpc.core.trait.LookClose;
import com.sheldera.nexusnpc.core.trait.PacketNPC;
import com.sheldera.nexusnpc.core.trait.SkinLayers;
import com.sheldera.nexusnpc.core.trait.TargetableTrait;
import com.sheldera.nexusnpc.core.trait.waypoint.Waypoints;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;

final class fh {
   final String abO;
   final String abP;
   final int abQ;
   final boolean abR;
   final long abS;
   final boolean abT;
   final long abU;
   final List<String> abV;
   final String abW;
   final EnumMap<Equipment$EquipmentSlot, ItemStack> abX;
   final boolean abY;
   final String abZ;
   final boolean aca;
   final boolean acb;
   final String acc;
   final boolean acd;
   final String ace;
   final String acf;
   final String acg;
   final String ach;
   final boolean aci;
   final boolean gravity;
   final String acj;
   final double ack;
   final List<String> acl;
   final int acm;
   final boolean acn;
   final String aco;
   final String acp;
   final String acq;
   final String acr;
   final boolean acs;
   final String act;
   final String acu;
   final String acv;
   final String acw;
   final boolean acx;
   final boolean acy;
   final boolean acz;
   final boolean acA;
   final int acB;
   final double acC;
   final boolean acD;
   final boolean acE;
   final boolean acF;
   final String acG;
   final boolean acH;
   final boolean acI;
   final String acJ;
   final int acK;
   final int acL;
   final boolean spawned;
   final String acM;
   final boolean acN;
   final boolean acO;
   final boolean acP;
   final boolean acQ;
   final boolean acR;
   final boolean acS;
   final String acT;
   final boolean acU;
   final boolean acV;
   final boolean acW;
   final EntityType acX;
   final String acY;
   final String acZ;
   final int ada;
   final String adb;
   final boolean adc;
   final boolean add;
   final boolean ade;
   final int adf;
   final int adg;
   final int adh;
   final boolean adi;
   final String adj;
   final EnumMap<Equipment$EquipmentSlot, String> adk;
   final String adl;

   private fh(NPC var1, eD var2, eY var3, fH var4) {
      this.acM = fI.s(var1);
      String var5 = ChatColor.stripColor(var1.jx());
      this.abW = var5 != null && !var5.trim().isEmpty() ? var5 : this.acM;
      MobType var6 = var1.n(MobType.class);
      this.acX = var6 == null ? EntityType.PLAYER : var6.getType();
      this.spawned = var1.nv();
      Entity var7 = this.spawned ? var1.jw() : null;
      this.aci = var7 != null && var7.isGlowing();
      this.abR = var1.mU().a(NPC$Metadata.COLLIDABLE, !var1.nt());
      this.acV = this.acX == EntityType.PLAYER && !var1.nw() && !var1.nx();
      this.acY = var1.mU().b(adm, adn);
      Integer var8 = var1.mU().a(NPC$Metadata.TRACKING_RANGE);
      this.acZ = var8 == null ? ado : String.valueOf(var8);
      Integer var9 = var1.mU().a(NPC$Metadata.ACTIVATION_RANGE);
      this.abO = var9 == null ? ado : String.valueOf(var9);
      LookClose var10 = var1.n(LookClose.class);
      this.acD = var10 != null && var10.isEnabled();
      this.acC = var10 == null ? 5.0 : var10.getRange();
      FollowTrait var11 = var1.n(FollowTrait.class);
      this.aca = var11 != null && var11.isEnabled();
      this.acc = var11 != null && var11.getFollowingUUID() != null ? var11.getFollowingUUID().toString() : adp;
      this.abZ = var11 != null && !(var11.getFollowingMargin() <= 0.0) ? var11.getFollowingMargin() + adq : ado;
      this.acb = var11 != null && var11.isProtecting();
      ForcefieldTrait var12 = var1.n(ForcefieldTrait.class);
      this.acd = var12 != null;
      this.ach = var12 == null ? adr : b(var12.getConfiguredWidth(), adr);
      this.ace = var12 == null ? ads : b(var12.getConfiguredHeight(), ads);
      this.acf = var12 == null ? adt : b(var12.getConfiguredStrength(), adt);
      this.acg = var12 == null ? adu : b(var12.getConfiguredVerticalStrength(), adu);
      BoundingBoxTrait var13 = var1.n(BoundingBoxTrait.class);
      this.acs = var13 != null && var13.isEnabled();
      this.acv = var13 == null ? ado : b(var13.getConfiguredScale(), ado);
      this.acw = var13 == null ? ado : b(var13.getConfiguredWidth(), ado);
      this.act = var13 == null ? ado : b(var13.getConfiguredHeight(), ado);
      Vector var14 = var13 == null ? new Vector() : var13.getConfiguredOffset();
      this.acu = g(var14.getX()) + adv + g(var14.getY()) + adv + g(var14.getZ());
      EntityPoseTrait var15 = var1.n(EntityPoseTrait.class);
      this.acJ = var15 != null && var15.getPoseName() != null ? var15.getPoseName() : ado;
      this.abS = var2.b(var1);
      this.abQ = var2.b(var1, eG.ANY_CLICK).size();
      this.acB = var2.b(var1, eG.LEFT_CLICK).size();
      this.acL = var2.b(var1, eG.RIGHT_CLICK).size();
      this.abV = new ArrayList<>(var3.f(var1));
      this.abU = var3.b(var1);
      HologramTrait var16 = var1.n(HologramTrait.class);
      this.acl = var16 == null ? new ArrayList<>() : new ArrayList<>(var16.getLines());
      this.ack = var16 == null ? 0.3 : var16.getLineHeight();
      this.acm = var16 == null ? -1 : var16.getViewRange();
      HomeTrait var17 = var1.n(HomeTrait.class);
      Location var18 = var17 == null ? null : var17.getHomeLocation();
      this.acn = var18 != null && var18.getWorld() != null;
      this.acq = this.acn ? var18.getWorld().getName() + adv + var18.getBlockX() + adv + var18.getBlockY() + adv + var18.getBlockZ() : adw;
      this.acr = var17 == null ? adx : var17.getReturnStrategy().name().toLowerCase(Locale.ROOT);
      this.acp = var17 != null && !(var17.getDistanceBlocks() < 0.0) ? var17.getDistanceBlocks() + adq : ady;
      this.aco = var17 != null && var17.getDelayTicks() >= 0 ? var17.getDelayTicks() + adA : adz;
      this.acK = var1.mU().a(NPC$Metadata.RESPAWN_DELAY, -1);
      this.acF = var1.jn().isNavigating();
      this.acE = var1.ny();
      Gravity var19 = var1.n(Gravity.class);
      this.gravity = var19 == null || var19.hasGravity();
      this.abY = var1.ns();
      this.acx = var1.nt();
      TargetableTrait var20 = var1.n(TargetableTrait.class);
      this.acW = var20 == null || var20.isTargetable();
      this.abT = var1.mU().a(NPC$Metadata.DAMAGE_OTHERS, true);
      this.acI = var1.mU().a(NPC$Metadata.PICKUP_ITEMS, !var1.nt());
      this.acU = var1.mU().a(NPC$Metadata.SWIM, true);
      this.acz = var1.mU().a(NPC$Metadata.KNOCKBACK, true);
      this.acA = !var1.mU().a(NPC$Metadata.LEASH_PROTECTED, var1.nt());
      this.acy = var1.mU().a(NPC$Metadata.KEEP_CHUNK_LOADED, false);
      this.acH = var1.o(PacketNPC.class);
      this.acN = var1.mU().a(NPC$Metadata.SILENT, false);
      this.abP = ap(var1.mU().a(NPC$Metadata.AMBIENT_SOUND));
      this.acT = ap(var1.mU().a(NPC$Metadata.HURT_SOUND));
      this.acj = ap(var1.mU().a(NPC$Metadata.DEATH_SOUND));
      Owner var21 = var1.n(Owner.class);
      this.acG = var21 != null && var21.getOwnerId() != null ? var21.getOwnerId().toString() : adB;
      SkinLayers var22 = var1.n(SkinLayers.class);
      this.acO = var22 == null || var22.isVisible(jo.CAPE);
      this.acP = var22 == null || var22.isVisible(jo.HAT);
      this.acQ = var22 == null || var22.isVisible(jo.JACKET);
      this.acS = var22 == null || var22.isVisible(jo.LEFT_SLEEVE) && var22.isVisible(jo.RIGHT_SLEEVE);
      this.acR = var22 == null || var22.isVisible(jo.LEFT_PANTS) && var22.isVisible(jo.RIGHT_PANTS);
      Waypoints var23 = var1.n(Waypoints.class);
      this.adj = var23 == null ? adC : var23.getCurrentProviderName();
      int var24 = 0;
      boolean var25 = false;
      ks var26 = null;
      if (var23 != null && var23.getCurrentProvider() instanceof kl) {
         kl var27 = (kl)var23.getCurrentProvider();

         for (kv var29 : var27.rO()) {
            var24++;
         }

         var25 = var27.iH();
      } else if (var23 != null && var23.getCurrentProvider() instanceof ks) {
         var26 = (ks)var23.getCurrentProvider();
         var25 = var26.iH();
      }

      this.adh = var24;
      this.adi = var25;
      this.adc = var26 != null;
      this.ade = var26 != null && var26.iH();
      this.add = var26 == null || var26.sp();
      this.adf = var26 == null ? 25 : var26.sn();
      this.adg = var26 == null ? 3 : var26.so();
      this.adb = var26 != null && var26.sk() >= 0 ? var26.sk() + adA : ado;
      this.ada = var26 == null ? 0 : var26.sl().size();
      this.abX = new EnumMap<>(Equipment$EquipmentSlot.class);
      this.adk = new EnumMap<>(Equipment$EquipmentSlot.class);
      Equipment var33 = var1.n(Equipment.class);
      if (var33 != null) {
         for (Equipment$EquipmentSlot var31 : Equipment$EquipmentSlot.values()) {
            ItemStack var32 = var33.get(var31);
            this.abX.put(var31, var32 == null ? null : var32.clone());
            this.adk.put(var31, var4.b(var1, var31));
         }
      } else {
         for (Equipment$EquipmentSlot var39 : Equipment$EquipmentSlot.values()) {
            this.adk.put(var39, var4.b(var1, var39));
         }
      }

      this.adl = var4.o(var1);
   }

   static fh a(NPC var0, eD var1, eY var2, fH var3) {
      return new fh(var0, var1, var2, var3);
   }

   private static String ap(String var0) {
      return var0 == null ? ado : (var0.isEmpty() ? adp : var0);
   }

   private static String b(Double var0, String var1) {
      return var0 == null ? var1 : g(var0);
   }

   private static String b(float var0, String var1) {
      return var0 < 0.0F ? var1 : g(var0);
   }

   private static String g(double var0) {
      if (var0 == Math.rint(var0)) {
         return String.valueOf((long)var0);
      } else {
         String var2 = String.format(Locale.ROOT, adD, var0);

         while (var2.endsWith(adu)) {
            var2 = var2.substring(0, var2.length() - 1);
         }

         return var2;
      }
   }
}
