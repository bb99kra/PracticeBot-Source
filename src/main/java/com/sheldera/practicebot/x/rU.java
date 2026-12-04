package com.sheldera.practicebot.x;

import java.lang.reflect.Method;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public final class rU {
   private static final int cTN = 2;
   private static final long cTO = 1600L;
   private static final double cTP = 4.0;
   private final rl cTQ;
   private final sQ cTR;

   public rU(rl var1, sQ var2) {
      this.cTQ = var1;
      this.cTR = var2;
   }

   public double m(qQ var1) {
      return var1.HE();
   }

   public boolean b(Player var1, Player var2, sR var3, long var4, double var6) {
      if (var1 == null || var2 == null || var3 == null) {
         return true;
      } else {
         return var2.isValid() && !var2.isDead() ? var6 <= 4.0 || var3.daB || var3.daJ || var3.dbC || var3.daC || var3.dbs : false;
      }
   }

   public boolean g(Player var1, sR var2, long var3) {
      if (var3 < var2.dar) {
         return false;
      } else if (qi.g1(var1) && var1.getHealth() >= 10.0) {
         return false;
      } else {
         PlayerInventory var5 = var1.getInventory();
         int var6 = -1;

         for (int var7 = 0; var7 < 9; var7++) {
            ItemStack var8 = var5.getItem(var7);
            if (var8 != null && var8.getType() == Material.GOLDEN_APPLE) {
               var6 = var7;
               break;
            }
         }

         if (var6 == -1) {
            for (int var10 = 9; var10 < Math.min(36, var5.getStorageContents().length); var10++) {
               ItemStack var11 = var5.getItem(var10);
               if (var11 != null && var11.getType() == Material.GOLDEN_APPLE) {
                  ItemStack var9 = var5.getItem(5);
                  var5.setItem(5, var11);
                  var5.setItem(var10, var9);
                  var6 = 5;
                  break;
               }
            }
         }

         if (var6 == -1) {
            var2.dav = 2;
            var2.daw = 2;
            return false;
         } else {
            if (var2.daw <= 0 || var2.dav <= 0) {
               var2.daw = 1 + this.cTQ.Ib().nextInt(2);
            }

            if (var2.dav >= var2.daw) {
               this.cTQ.v0(var1);
               return false;
            } else {
               this.cTQ.p(var2);
               var1.setSprinting(false);
               var5.setHeldItemSlot(var6);
               var2.dao = true;
               var2.dax++;
               var2.dap = var3;
               var2.daq = 0L;
               var2.cAY = var3;
               var2.dat = this.j(var1, Material.GOLDEN_APPLE);
               var2.dau = var1.getAbsorptionAmount();
               var2.cAU = this.bl(var1);
               var2.das = this.f(var1, Material.GOLDEN_APPLE);
               this.a(var1, var2, 0.72F);
               return true;
            }
         }
      }
   }

   public boolean h(Player var1, sR var2, long var3) {
      long var5 = var3 - var2.dap;
      if (var5 >= 1600L) {
         this.l(var1, var2);
         return false;
      } else {
         this.a(var1, var2, 0.42F);
         boolean var7 = this.f(var1, Material.GOLDEN_APPLE);
         var2.das |= var7;
         if (!var7 && var5 >= 120L && var3 - var2.cAY >= 160L) {
            var2.cAY = var3;
            if (this.cTQ.Ip().a(var1, Material.GOLDEN_APPLE)) {
               var2.cAU = var2.cAU | this.bl(var1);
               var7 = this.f(var1, Material.GOLDEN_APPLE);
               var2.das |= var7;
            }
         }

         if (!var7 && var3 - var2.daq >= 240L) {
            var1.getWorld().playSound(var1.getLocation(), Sound.ENTITY_GENERIC_EAT, 0.48F, 1.0F + this.cTQ.Ib().nextFloat() * 0.2F);
            var2.daq = var3;
            Location var8 = var1.getEyeLocation().add(var1.getLocation().getDirection().multiply(0.3));
            var1.getWorld().spawnParticle(Particle.ITEM, var8, 5, 0.1, 0.1, 0.1, 0.05, new ItemStack(Material.GOLDEN_APPLE));
         }

         return true;
      }
   }

   public void l(Player var1, sR var2) {
      boolean var3 = this.j(var1, Material.GOLDEN_APPLE) < var2.dat || var1.getAbsorptionAmount() > var2.dau + 0.25;
      boolean var4 = false;
      if (!var3 && var2.cAU && this.f(var1, Material.GOLDEN_APPLE)) {
         var4 = true;

         try {
            var1.completeUsingActiveItem();
            var3 = this.j(var1, Material.GOLDEN_APPLE) < var2.dat || var1.getAbsorptionAmount() > var2.dau + 0.25;
         } catch (RuntimeException var12) {
            var2.cAU = false;
            var2.das = false;
            var4 = false;
         }
      } else if (var2.cAU) {
         var2.cAU = false;
      }

      if (!var3 && !var2.cAU && !var2.das && !var4) {
         var3 = this.L(var1);
      }

      this.bn(var1);
      var2.dao = false;
      var2.cAU = false;
      var2.das = false;
      var2.cAY = 0L;
      var2.dat = 0;
      var2.dau = 0.0;
      if (!var3) {
         var2.dar = System.currentTimeMillis() + 2500L;
         var2.dav = Math.max(var2.dav, Math.max(1, var2.daw));
         this.cTQ.v0(var1);
      } else {
         this.cTQ.Ip().o(var1, Material.GOLDEN_APPLE);
         var2.dar = 0L;
         var2.dav++;
         double var5 = var1.getAttribute(Attribute.MAX_HEALTH).getValue();
         double var7 = var1.getHealth() / var5;
         int var9 = var2.daw <= 0 ? 1 : Math.min(2, var2.daw);
         if (var7 < 0.5 && var2.dav < var9) {
            long var10 = var2.dax;
            this.cTQ
               .Ia()
               .BD()
               .b(
                  var1,
                  () -> {
                     if (var1 != null && var1.isValid() && !var1.isDead()) {
                        if (var2.dax == var10) {
                           if (!var2.dao) {
                              if ((var2.dak == null ? null : Bukkit.getEntity(var2.dak)) instanceof Player var6
                                 && Bukkit.isOwnedByCurrentRegion(var6)
                                 && var6.isValid()
                                 && !var6.isDead()
                                 && var6.getWorld().equals(var1.getWorld())) {
                                 double var7x = var1.getLocation().distance(var6.getLocation());
                                 if (this.b(var1, var6, var2, System.currentTimeMillis(), var7x)) {
                                    this.cTQ.v0(var1);
                                    return;
                                 }
                              }

                              this.g(var1, var2, System.currentTimeMillis());
                           }
                        }
                     }
                  },
                  2L
               );
         } else {
            this.cTQ.v0(var1);
         }
      }
   }

   private void a(Player var1, sR var2, float var3) {
      if (var1 != null) {
         if (!this.cTQ.f(var1, var2)) {
            if (var2 != null) {
               var2.dbf = null;
               var2.dbg = 0L;
               var2.dbh = null;
               var2.dbi = 0L;
               var2.dbj = -1L;
               var2.daB = false;
               var2.daJ = false;
            }

            Player var4 = this.aa(var2);
            if (var4 != null && var4.isValid() && !var4.isDead() && var4.getWorld().equals(var1.getWorld())) {
               Location var22 = var4.getEyeLocation();
               Location var23 = var1.getEyeLocation();
               double var24 = var22.getX() - var23.getX();
               double var9 = var22.getY() - var23.getY();
               double var11 = var22.getZ() - var23.getZ();
               double var13 = Math.sqrt(var24 * var24 + var11 * var11);
               if (var13 < 0.001) {
                  var13 = 0.001;
               }

               float var15 = (float)Math.toDegrees(Math.atan2(-var24, var11));
               float var16 = (float)(-Math.toDegrees(Math.atan2(var9, var13)));
               var16 = Math.max(-65.0F, Math.min(65.0F, var16));
               float[] var17 = this.cTR.a(var1.getUniqueId(), var1x -> new float[]{var1.getLocation().getYaw(), var1.getLocation().getPitch()});
               float var18 = var15 - var17[0];

               while (var18 > 180.0F) {
                  var18 -= 360.0F;
               }

               while (var18 < -180.0F) {
                  var18 += 360.0F;
               }

               float var19 = Math.max(0.05F, Math.min(1.0F, var3));
               float var20 = var17[0] + var18 * var19;
               float var21 = var17[1] + (var16 - var17[1]) * var19;
               var21 = Math.max(-65.0F, Math.min(65.0F, var21));
               var17[0] = var20;
               var17[1] = var21;
               uk.applyPlayerRotation(var1, var20, var21);
            } else {
               float var5 = var1.getLocation().getYaw();
               float var6 = 0.0F;
               uk.applyPlayerRotation(var1, var5, var6);
               float[] var7 = this.cTR.a(var1.getUniqueId(), var2x -> new float[]{var5, var6});
               var7[0] = var5;
               var7[1] = var6;
            }
         }
      }
   }

   private Player aa(sR var1) {
      if (var1 != null && var1.dak != null) {
         return Bukkit.getEntity(var1.dak) instanceof Player var3 && Bukkit.isOwnedByCurrentRegion(var3) ? var3 : null;
      } else {
         return null;
      }
   }

   public void m(Player var1, sR var2) {
      this.bn(var1);
      var2.dao = false;
      var2.cAU = false;
      var2.das = false;
      var2.dax++;
      var2.daq = 0L;
      var2.cAY = 0L;
      var2.dat = 0;
      var2.dau = 0.0;
      this.cTQ.v0(var1);
   }

   private boolean L(Player var1) {
      ItemStack var2 = var1.getInventory().getItemInMainHand();
      if (var2 != null && var2.getType() == Material.GOLDEN_APPLE) {
         PlayerItemConsumeEvent var3 = new PlayerItemConsumeEvent(var1, new ItemStack(Material.GOLDEN_APPLE), EquipmentSlot.HAND);
         Bukkit.getPluginManager().callEvent(var3);
         if (var3.isCancelled()) {
            return false;
         } else {
            if (var2.getAmount() > 1) {
               var2.setAmount(var2.getAmount() - 1);
            } else {
               var1.getInventory().setItemInMainHand(null);
            }

            var1.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 100, 1, false, true, true));
            var1.addPotionEffect(new PotionEffect(PotionEffectType.ABSORPTION, 2400, 0, false, true, true));
            pZ.bv(var1);
            var1.getWorld().playSound(var1.getLocation(), Sound.ENTITY_PLAYER_BURP, 0.55F, 1.0F);
            return true;
         }
      } else {
         return false;
      }
   }

   private boolean bl(Player var1) {
      Method var2 = this.cTQ.Ia().BT();
      if (var2 == null) {
         return false;
      } else {
         try {
            var2.invoke(var1, EquipmentSlot.HAND);
            ItemStack var3 = var1.getInventory().getItemInMainHand();
            return var3 != null && var3.getType() == Material.GOLDEN_APPLE;
         } catch (RuntimeException | ReflectiveOperationException var4) {
            return false;
         }
      }
   }

   private boolean f(Player var1, Material var2) {
      try {
         ItemStack var3 = var1.getActiveItem();
         return var1.isHandRaised() && var3 != null && var3.getType() == var2;
      } catch (RuntimeException var4) {
         return false;
      }
   }

   private void bn(Player var1) {
      try {
         var1.clearActiveItem();
      } catch (RuntimeException var3) {
      }
   }

   private int j(Player var1, Material var2) {
      int var3 = 0;

      for (ItemStack var7 : var1.getInventory().getContents()) {
         if (var7 != null && var7.getType() == var2) {
            var3 += var7.getAmount();
         }
      }

      return var3;
   }
}
