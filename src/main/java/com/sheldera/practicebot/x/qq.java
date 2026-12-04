package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.lang.reflect.Method;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;

public class qq {
   private static final double cIt = 16.0;
   private static final double cIu = 18.0625;
   private static final long cIv = 300L;
   private static final long cIw = 220L;
   private static final long cIx = 700L;
   private static final long cIy = 900L;
   private static final long cIz = 1100L;
   private static final double cIA = 0.04317;
   private final PracticeBotPlugin cIB;
   private final nO cIC;

   public qq(PracticeBotPlugin var1) {
      this.cIB = var1;
      this.cIC = var1.Bs();
   }

   public void a(ud var1, Player var2, nM var3, Player var4, long var5) {
      this.l(var2, var3, var5);
      if (var3.wH()) {
         this.p(var2, var3);
      } else {
         ItemStack var7 = var2.getInventory().getItemInOffHand();
         ItemStack var8 = var2.getInventory().getItemInMainHand();
         boolean var9 = var7 != null && var7.getType() == Material.SHIELD;
         boolean var10 = var8 != null && var8.getType() == Material.SHIELD;
         boolean var11 = var9 || var10;
         if (!var11 || !var3.ua() || this.k(var2, var3, var5)) {
            this.p(var2, var3);
         } else if (var3.at(var5)) {
            this.j(var2, var3, var5);
         } else if (this.o(var2, var3)) {
            this.p(var2, var3);
         } else if (var5 >= var3.cau && var5 >= var3.cdL) {
            if (var3.tO() && var4 != null && var2.getWorld().equals(var4.getWorld())) {
               this.f(var2, var4, var3, var5);
            } else {
               this.j(var2, var3, var5);
            }
         } else {
            this.p(var2, var3);
         }
      }
   }

   private void f(Player var1, Player var2, nM var3, long var4) {
      double var6 = var1.getLocation().distanceSquared(var2.getLocation());
      boolean var8 = var6 <= 16.0;
      boolean var9 = var6 <= 18.0625;
      if (!var9 || !var8 && !var3.cdG) {
         var3.cdK = false;
         if (var3.cdG || var3.cdH) {
            this.p(var1, var3);
            var3.cdF = var4;
         }
      } else {
         boolean var10 = this.q(var1, var2);
         boolean var11 = var2.isSprinting();
         boolean var12 = var4 - var3.cdE < 800L;
         if (var3.cdG && var4 - var3.cdI >= this.o(var3)) {
            this.i(var1, var3, var4);
         } else if (var3.cdK && var4 < var3.cdJ) {
            this.j(var1, var3, var4);
         } else {
            var3.cdK = false;

            double var13 = switch (var3.wM()) {
               case 0 -> 0.55;
               case 2 -> 0.2;
               default -> 0.35;
            };
            if (var10 && var8 && var11) {
               var13 += 0.25;
            }

            if (var12) {
               var13 += 0.15;
            }

            if (var3.cdG && var4 - var3.cdI < 300L) {
               if (!var3.cdH) {
                  this.q(var1, var3);
                  var3.cdH = true;
               }
            } else if (var3.cdG && !var10) {
               this.p(var1, var3);
               var3.cdF = var4;
            } else if (var3.cdG && !var3.cdH) {
               this.q(var1, var3);
               var3.cdH = true;
            } else if (var8 && var10 && var4 - var3.cdF >= 220L) {
               var3.cdF = var4;
               if (Math.random() < var13) {
                  this.j(var1, var3, var4);
               }
            }
         }
      }
   }

   private void i(Player var1, nM var2, long var3) {
      this.p(var1, var2);
      var2.cdK = false;
      var2.cdJ = 0L;
      var2.cdF = var3;
      var2.cdL = var3 + this.p(var2);
   }

   private long o(nM var1) {
      return switch (var1.wM()) {
         case 0 -> 3500L;
         case 2 -> 2200L;
         default -> 2800L;
      };
   }

   private long p(nM var1) {
      return switch (var1.wM()) {
         case 0 -> 700L;
         case 2 -> 1100L;
         default -> 900L;
      };
   }

   private boolean o(Player var1, nM var2) {
      if (!var2.tO() || !var2.wx() || var2.cdB) {
         return false;
      } else {
         return !var2.ceu && !var2.ceg ? !var2.wv() && !var2.ceY && !var1.isOnGround() && var1.getVelocity().getY() < -0.08 : true;
      }
   }

   private void j(Player var1, nM var2, long var3) {
      boolean var5 = this.j1(var1);
      if (!var2.cdG || !var5) {
         var2.cdG = true;
         var2.cdI = var3;
      }

      if (!var2.cdH || !var5) {
         this.q(var1, var2);
         var2.cdH = true;
      }
   }

   private void p(Player var1, nM var2) {
      if (var2.cdG || var2.cdH) {
         this.i1(var1);
      }

      var2.cdG = false;
      var2.cdH = false;
   }

   public void i1(Player var1) {
      try {
         var1.clearActiveItem();
      } catch (Exception var3) {
      }
   }

   public void q(Player var1, nM var2) {
      long var3 = System.currentTimeMillis();
      if (var1 != null && var2 != null && !this.k(var1, var2, var3)) {
         if (this.cIB.BU()) {
            Method var5 = this.cIB.BT();
            if (var5 != null) {
               try {
                  if (var1.isHandRaised()) {
                     ItemStack var6 = var1.getActiveItem();
                     if (var6 != null && var6.getType() == Material.SHIELD) {
                        return;
                     }
                  }
               } catch (Exception var11) {
               }

               ItemStack var12 = var1.getInventory().getItemInOffHand();
               ItemStack var7 = var1.getInventory().getItemInMainHand();
               EquipmentSlot var8 = null;
               if (var12 != null && var12.getType() == Material.SHIELD) {
                  var8 = EquipmentSlot.OFF_HAND;
               } else if (var7 != null && var7.getType() == Material.SHIELD) {
                  var8 = EquipmentSlot.HAND;
               }

               if (var8 != null) {
                  try {
                     var5.invoke(var1, var8);
                  } catch (Exception var10) {
                  }
               }
            }
         }
      } else {
         if (var1 != null) {
            this.i1(var1);
         }

         if (var2 != null) {
            var2.cdG = false;
            var2.cdH = false;
         }
      }
   }

   public boolean j0(Player var1) {
      if (var1 == null) {
         return false;
      } else {
         try {
            if (var1.getCooldown(Material.SHIELD) <= 0 && var1.isBlocking()) {
               ItemStack var2 = var1.getActiveItem();
               return var2 != null && var2.getType() == Material.SHIELD;
            } else {
               return false;
            }
         } catch (RuntimeException var3) {
            return false;
         }
      }
   }

   public void a(Player var1, nM var2, Location var3, long var4) {
      if (var1 != null && var3 != null && var3.getWorld() != null && var3.getWorld().equals(var1.getWorld())) {
         Vector var6 = var1.getVelocity();
         Vector var7 = var6.clone().setY(0.0);
         Vector var8 = var3.toVector().subtract(var1.getLocation().toVector()).setY(0.0);
         if (var8.lengthSquared() > 1.0E-6) {
            var8.normalize();
            double var9 = var7.dot(var8);
            if (var9 > 0.0) {
               var7.subtract(var8.multiply(var9));
            }
         }

         boolean var12 = var2 != null && var2.cee && var4 - var2.cef >= 0L && var4 - var2.cef < 75L;
         if (!var12 && qh.am(var1)) {
            double var10 = 0.04317 * (var1.isSneaking() ? 0.3 : 1.0);
            if (var7.lengthSquared() > var10 * var10) {
               var7.normalize().multiply(var10);
            }
         }

         var6.setX(var7.getX());
         var6.setZ(var7.getZ());
         var1.setVelocity(var6);
      }
   }

   private boolean j1(Player var1) {
      if (var1 == null) {
         return false;
      } else {
         try {
            if (!var1.isHandRaised()) {
               return false;
            } else {
               ItemStack var2 = var1.getActiveItem();
               return var2 != null && var2.getType() == Material.SHIELD;
            }
         } catch (RuntimeException var3) {
            return false;
         }
      }
   }

   public void a(Player var1, nM var2, long var3, long var5) {
      if (var1 != null && var2 != null) {
         int var7 = qp.bl(var5);
         int var8 = this.k0(var1);
         var2.cdz = qp.c(var2.cdz, var3, var5);
         var2.cdG = false;
         var2.cdH = false;
         var2.cdK = false;
         var2.cdJ = 0L;
         this.i1(var1);

         try {
            if (var7 > var8) {
               var1.setCooldown(Material.SHIELD, var7);
            }

            var1.clearActiveItem();
         } catch (RuntimeException var10) {
         }
      }
   }

   public boolean k(Player var1, nM var2, long var3) {
      return var2 == null || qp.e(var3, var2.cdz, this.k0(var1));
   }

   private int k0(Player var1) {
      if (var1 == null) {
         return 0;
      } else {
         try {
            return Math.max(0, var1.getCooldown(Material.SHIELD));
         } catch (RuntimeException var3) {
            return 0;
         }
      }
   }

   private void l(Player var1, nM var2, long var3) {
      if (var2.al(var3)) {
         if (var2.tU()) {
            var2.vW();
         } else {
            ItemStack var5 = this.cIB.BE().Cn().g(var2);
            if (var2.cdO) {
               var1.getInventory().setItemInMainHand(var5);
               var2.bk(true);
            } else {
               var1.getInventory().setItemInOffHand(var5);
            }

            var2.bf(true);
            var2.bg(true);
            var2.cdG = false;
            var2.cdH = false;
            var2.cdK = false;
            var2.cdJ = 0L;
            var2.cdz = 0L;
            var2.vW();
         }
      }
   }

   public boolean q(Player var1, Player var2) {
      Vector var3 = var2.getLocation().getDirection();
      Vector var4 = var1.getLocation().toVector().subtract(var2.getLocation().toVector());
      var3.setY(0).normalize();
      var4.setY(0);
      if (var4.lengthSquared() < 0.01) {
         return true;
      } else {
         var4.normalize();
         return var3.dot(var4) > 0.6;
      }
   }

   public boolean a(Player var1, LivingEntity var2) {
      return var2 != null && this.b(var1, var2.getEyeLocation());
   }

   public boolean b(Player var1, Location var2) {
      if (var1 != null && var2 != null && var2.getWorld() != null && var2.getWorld().equals(var1.getWorld())) {
         Vector var3 = var1.getEyeLocation().getDirection().setY(0.0);
         Vector var4 = var2.toVector().subtract(var1.getEyeLocation().toVector()).setY(0.0);
         if (!(var3.lengthSquared() < 1.0E-6) && !(var4.lengthSquared() < 1.0E-6)) {
            double var5 = Math.max(0.0, Math.min(180.0, this.cIC.yF()));
            double var7 = Math.cos(Math.toRadians(var5 * 0.5));
            return var3.normalize().dot(var4.normalize()) + 1.0E-9 >= var7;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }
}
