package com.sheldera.practicebot.x;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.attribute.Attribute;
import org.bukkit.block.Block;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public final class sG {
   private static final double[][] cYy = new double[][]{
      {0.0, 0.1, 0.0},
      {-0.3, 0.1, 0.0},
      {0.3, 0.1, 0.0},
      {0.0, 0.1, -0.3},
      {0.0, 0.1, 0.3},
      {-0.3, 0.1, -0.3},
      {0.3, 0.1, 0.3},
      {-0.3, 0.1, 0.3},
      {0.3, 0.1, -0.3},
      {0.0, 0.9, 0.0},
      {-0.3, 0.9, 0.0},
      {0.3, 0.9, 0.0},
      {0.0, 0.9, -0.3},
      {0.0, 0.9, 0.3},
      {-0.3, 0.9, -0.3},
      {0.3, 0.9, 0.3},
      {-0.3, 0.9, 0.3},
      {0.3, 0.9, -0.3},
      {0.0, 1.7, 0.0},
      {-0.3, 1.5, 0.0},
      {0.3, 1.5, 0.0},
      {0.0, 1.5, -0.3},
      {0.0, 1.5, 0.3},
      {-0.3, 1.5, -0.3},
      {0.3, 1.5, 0.3},
      {-0.3, 1.5, 0.3},
      {0.3, 1.5, -0.3}
   };
   private final sN cYz;
   private final rl cYA;
   private final ThreadLocal<sJ> cYB = ThreadLocal.withInitial(sJ::new);

   public sG(sN var1) {
      this(var1, null);
   }

   public sG(sN var1, rl var2) {
      this.cYz = var1;
      this.cYA = var2;
   }

   public sH a(Player var1, double var2, double var4) {
      return var1 == null ? new sH(false, "NO_BOT", 0.0, 0.0) : this.b(var2, var1.getHealth(), Math.max(0.0, var1.getAbsorptionAmount()), var4);
   }

   public boolean j(double var1, double var3, double var5) {
      return this.b(var1, var3, 0.0, var5).Jh();
   }

   private sH b(double var1, double var3, double var5, double var7) {
      double var9 = Math.max(0.0, var3) + Math.max(0.0, var5);
      double var11 = Math.max(0.0, var9 - 0.01);
      if (var1 >= var11) {
         return new sH(false, "LETHAL_SELF_DAMAGE", var9, var11);
      } else if (var7 < 1.5 && var1 > 3.0) {
         return new sH(false, "LOW_VALUE_TRADE", var9, Math.min(var11, 3.0));
      } else if (var7 < 4.0 && var1 > 5.0) {
         return new sH(false, "MEDIUM_VALUE_TRADE", var9, Math.min(var11, 5.0));
      } else if (var1 > 4.0 && var7 < var1 * 0.75) {
         return new sH(false, "BAD_DAMAGE_TRADE", var9, Math.min(var11, Math.max(3.0, var7 / 0.75)));
      } else {
         double var13 = Math.max(8.0, var7 / 1.8);
         return var1 > 8.0 && var7 < var1 * 1.8
            ? new sH(false, "HIGH_SELF_DAMAGE_RATIO", var9, Math.min(var11, var13))
            : new sH(true, "SELF_DAMAGE_SAFE", var9, Math.min(var11, var13));
      }
   }

   public double c(Location var1, Player var2) {
      Location var3 = var2.getLocation().add(0.0, 1.0, 0.0);
      double var4 = var1.distance(var3);
      if (var4 > 12.0) {
         return 0.0;
      } else {
         double var6 = this.f(var1, var2);
         if (var6 < 0.1) {
            return 0.0;
         } else {
            double var8 = (1.0 - var4 / 12.0) * var6;
            double var10 = (var8 * var8 + var8) * 42.0 + 1.0;
            sI var12 = this.Z(var2);
            if (var12.LB()) {
               double var13 = var12.Ly();
               double var15 = var12.Lz();
               double var17 = Math.min(20.0, Math.max(var13 / 5.0, var13 - 4.0 * var10 / (var15 + 8.0)));
               var10 *= 1.0 - var17 / 25.0;
            } else {
               var10 *= 0.5;
            }

            int var21 = var12.LA();
            if (var21 > 0) {
               double var14 = Math.min(20, var21) * 0.04;
               var10 *= 1.0 - Math.min(0.8, var14);
            }

            var10 *= 0.52;
            return Math.max(0.0, var10);
         }
      }
   }

   public double b(Location var1, Player var2) {
      return this.c(var1, var2) * 0.9;
   }

   public int X(Player var1) {
      int var2 = 0;

      for (ItemStack var6 : var1.getInventory().getArmorContents()) {
         if (var6 != null && var6.hasItemMeta()) {
            var2 += var6.getEnchantmentLevel(Enchantment.PROTECTION);
            var2 += var6.getEnchantmentLevel(Enchantment.BLAST_PROTECTION) * 2;
         }
      }

      return Math.min(20, var2);
   }

   public int Y(Player var1) {
      int var2 = 0;

      for (ItemStack var6 : var1.getInventory().getArmorContents()) {
         if (var6 != null && var6.hasItemMeta()) {
            var2 += var6.getEnchantmentLevel(Enchantment.BLAST_PROTECTION);
         }
      }

      return var2;
   }

   public boolean k(Player var1, Location var2) {
      if (var1 != null && var2 != null) {
         Location var3 = var1.getLocation();
         World var4 = var3.getWorld();
         if (var4 == null) {
            return false;
         } else {
            boolean var5 = false;
            boolean var6 = false;
            boolean var7 = false;
            boolean var8 = false;

            for (int var9 = 0; var9 <= 1; var9++) {
               int var10 = (int)Math.floor(var3.getY() + var9);
               Block var11 = this.c(var4, (int)Math.floor(var3.getX()), var10, (int)Math.floor(var3.getZ() - 0.6));
               if (var11.getType().isSolid() && this.ab(var11.getType())) {
                  var5 = true;
               }

               Block var12 = this.c(var4, (int)Math.floor(var3.getX()), var10, (int)Math.floor(var3.getZ() + 0.6));
               if (var12.getType().isSolid() && this.ab(var12.getType())) {
                  var6 = true;
               }

               Block var13 = this.c(var4, (int)Math.floor(var3.getX() + 0.6), var10, (int)Math.floor(var3.getZ()));
               if (var13.getType().isSolid() && this.ab(var13.getType())) {
                  var7 = true;
               }

               Block var14 = this.c(var4, (int)Math.floor(var3.getX() - 0.6), var10, (int)Math.floor(var3.getZ()));
               if (var14.getType().isSolid() && this.ab(var14.getType())) {
                  var8 = true;
               }
            }

            int var15 = 0;
            if (var5) {
               var15++;
            }

            if (var6) {
               var15++;
            }

            if (var7) {
               var15++;
            }

            if (var8) {
               var15++;
            }

            if (var15 >= 2) {
               double var16 = var2.getX() - var3.getX();
               double var17 = var2.getZ() - var3.getZ();
               if (var16 > 0.3 && var7) {
                  return true;
               }

               if (var16 < -0.3 && var8) {
                  return true;
               }

               if (var17 > 0.3 && var6) {
                  return true;
               }

               if (var17 < -0.3 && var5) {
                  return true;
               }

               if (var16 > 0.1 && var17 > 0.1 && var7 && var6) {
                  return true;
               }

               if (var16 > 0.1 && var17 < -0.1 && var7 && var5) {
                  return true;
               }

               if (var16 < -0.1 && var17 > 0.1 && var8 && var6) {
                  return true;
               }

               if (var16 < -0.1 && var17 < -0.1 && var8 && var5) {
                  return true;
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   private Block c(World var1, int var2, int var3, int var4) {
      return this.cYA == null ? var1.getBlockAt(var2, var3, var4) : this.cYA.c(var1, var2, var3, var4);
   }

   public boolean ab(Material var1) {
      return var1 == Material.OBSIDIAN
         || var1 == Material.BEDROCK
         || var1 == Material.CRYING_OBSIDIAN
         || var1 == Material.ANCIENT_DEBRIS
         || var1 == Material.RESPAWN_ANCHOR
         || var1 == Material.NETHERITE_BLOCK
         || var1 == Material.REINFORCED_DEEPSLATE
         || var1 == Material.END_STONE
         || var1 == Material.ENDER_CHEST;
   }

   public double f(Location var1, Player var2) {
      Location var3 = var2.getLocation();
      if (var3 != null && var1 != null) {
         if (this.k(var2, var1)) {
            return 0.0;
         } else {
            int var4 = 0;
            int var5 = 0;

            for (double[] var9 : cYy) {
               var4++;
               if (this.cYz.b(var1, var3.getX() + var9[0], var3.getY() + var9[1], var3.getZ() + var9[2])) {
                  var5++;
               }
            }

            return var4 > 0 ? (double)var5 / var4 : 0.0;
         }
      } else {
         return 0.0;
      }
   }

   private sI Z(Player var1) {
      int var2 = Bukkit.getCurrentTick();
      sJ var3 = this.cYB.get();
      if (var3.tick != var2) {
         var3.tick = var2;
         var3.cYK.clear();
      }

      return var3.cYK.computeIfAbsent(var1.getUniqueId(), var2x -> {
         try {
            double var3x = var1.getAttribute(Attribute.ARMOR).getValue();
            double var5 = var1.getAttribute(Attribute.ARMOR_TOUGHNESS).getValue();
            return new sI(var3x, var5, this.X(var1), true);
         } catch (RuntimeException var7) {
            return new sI(0.0, 0.0, this.X(var1), false);
         }
      });
   }
}
