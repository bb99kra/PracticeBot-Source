package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ArmorMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.inventory.meta.trim.ArmorTrim;
import org.bukkit.inventory.meta.trim.TrimMaterial;
import org.bukkit.inventory.meta.trim.TrimPattern;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class oc {
   private static final List<String> cta = List.of("leather", "copper", "gold", "chain", "iron", "diamond", "netherite");
   private final PracticeBotPlugin ctb;

   public oc(PracticeBotPlugin var1) {
      this.ctb = var1;
   }

   public void at(Player var1) {
      if (var1 != null) {
         if (!c(var1.getInventory().getHelmet(), "HELMET")) {
            var1.getInventory().setHelmet(null);
         }

         if (!c(var1.getInventory().getChestplate(), "CHESTPLATE")) {
            var1.getInventory().setChestplate(null);
         }

         if (!c(var1.getInventory().getLeggings(), "LEGGINGS")) {
            var1.getInventory().setLeggings(null);
         }

         if (!c(var1.getInventory().getBoots(), "BOOTS")) {
            var1.getInventory().setBoots(null);
         }
      }
   }

   public static boolean c(ItemStack var0, String var1) {
      if (var0 != null && !var0.getType().isAir()) {
         String var2 = var1 == null ? "" : var1.trim().toUpperCase(Locale.ROOT);
         String var3 = var0.getType().name();

         return switch (var2) {
            case "HELMET" -> var3.endsWith("_HELMET");
            case "CHESTPLATE" -> var3.endsWith("_CHESTPLATE") || var0.getType() == Material.ELYTRA;
            case "LEGGINGS" -> var3.endsWith("_LEGGINGS");
            case "BOOTS" -> var3.endsWith("_BOOTS");
            default -> false;
         };
      } else {
         return true;
      }
   }

   public void a(ud var1, nM var2) {
      if (this.ctb.Bf()) {
         if (var1.jw() instanceof Player var3) {
            if (var2 == null || !var2.tU()) {
               if (var2 != null) {
                  var2.ur();
               }

               if (var2 != null && var2.us()) {
                  this.c(var3, var2);
               } else if (var2 != null && var2.ut()) {
                  this.d(var3, var2);
               } else if (var2 != null && var2.uu()) {
                  this.e(var3, var2);
               } else {
                  TrimPattern var14 = this.a(var2, var2.wm(), "helmet");
                  TrimMaterial var5 = this.b(var2, var2.wn(), "helmet");
                  TrimPattern var6 = this.a(var2, var2.wo(), "chest");
                  TrimMaterial var7 = this.b(var2, var2.wp(), "chest");
                  TrimPattern var8 = this.a(var2, var2.wq(), "legs");
                  TrimMaterial var9 = this.b(var2, var2.wr(), "legs");
                  TrimPattern var10 = this.a(var2, var2.ws(), "boots");
                  TrimMaterial var11 = this.b(var2, var2.wt(), "boots");
                  var3.getInventory().setHelmet(this.a(this.a(var2.vZ(), var2.wb(), var14, var5), var2));
                  var3.getInventory().setChestplate(this.a(this.b(var2.wa(), var2.wc(), var6, var7), var2));
                  var3.getInventory().setLeggings(this.a(this.c(var2.wf(), var2.wd(), var8, var9), var2));
                  var3.getInventory().setBoots(this.a(this.d(var2.wg(), var2.we(), var10, var11), var2));
                  if (var2.wl() != null) {
                     var3.getInventory().setItemInMainHand(var2.wl().clone());
                  } else {
                     var3.getInventory().setItemInMainHand(this.BV());
                  }

                  boolean var12 = var2.cdN > 0L;
                  if (var2.ue()) {
                     if (!var12) {
                        var3.getInventory().setItemInMainHand(this.g(var2));
                     }

                     var3.getInventory().setItemInOffHand(this.i(var2));
                  } else if ((var2.tZ() || var2.ua()) && !var12) {
                     var3.getInventory().setItemInOffHand(this.g(var2));
                  } else {
                     String var13 = var2.wi();
                     if (var13.equalsIgnoreCase("shield") && !var12) {
                        var3.getInventory().setItemInOffHand(this.g(var2));
                     } else {
                        var3.getInventory().setItemInOffHand(this.i(var2));
                     }
                  }
               }
            }
         }
      }
   }

   public void a(Player var1, nM var2) {
      if (var1 != null) {
         try {
            var1.clearActiveItem();
         } catch (Exception var4) {
         }

         var1.getInventory().clear();
         var1.getInventory().setArmorContents(new ItemStack[4]);
         var1.getInventory().setItemInOffHand(new ItemStack(Material.AIR));
         var1.getInventory().setHeldItemSlot(0);
         if (var2 != null) {
            var2.tW();
            var2.tT();
            var2.tD();
            var2.wT();
            var2.vW();
            var2.cdG = false;
            var2.cdH = false;
         }

         var1.updateInventory();
      }
   }

   public void b(Player var1, nM var2) {
      if (var1 != null && var2 != null) {
         if (!var2.tU()) {
            ItemStack var10000;
            if (var2.wl() != null) {
               var10000 = var2.wl().clone();
            } else {
               switch (var2.tp()) {
                  case MACE:
                     var10000 = this.Cf();
                     break;
                  case CART:
                     var10000 = this.BW();
                     break;
                  case UHC:
                     var10000 = this.Ca();
                     break;
                  default:
                     var10000 = this.BV();
               }
            }

            ItemStack var3 = var10000;
            var3.setAmount(1);
            if (var2.tp() != nN.NORMAL && var2.tp() != nN.DUMMY) {
               var1.getInventory().setItem(0, var3);
            } else {
               var1.getInventory().setItemInMainHand(var3);
            }

            try {
               var1.updateInventory();
            } catch (RuntimeException var5) {
            }
         }
      }
   }

   public ItemStack a(String var1, String var2, TrimPattern var3, TrimMaterial var4) {
      Material var5 = this.a(var1, "HELMET", Material.NETHERITE_HELMET);
      ItemStack var6 = new ItemStack(var5);
      this.a(var6, var2, 4);
      ItemMeta var7 = var6.getItemMeta();
      if (var7 != null) {
         var7.setUnbreakable(true);
         var7.addItemFlags(ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ATTRIBUTES);
         if (var3 != null && var4 != null && var7 instanceof ArmorMeta var8) {
            var8.setTrim(new ArmorTrim(var4, var3));
         }

         var6.setItemMeta(var7);
      }

      return var6;
   }

   public ItemStack b(String var1, String var2, TrimPattern var3, TrimMaterial var4) {
      Material var5 = this.a(var1, "CHESTPLATE", Material.NETHERITE_CHESTPLATE);
      ItemStack var6 = new ItemStack(var5);
      this.a(var6, var2, 4);
      ItemMeta var7 = var6.getItemMeta();
      if (var7 != null) {
         var7.setUnbreakable(true);
         var7.addItemFlags(ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ATTRIBUTES);
         if (var3 != null && var4 != null && var7 instanceof ArmorMeta var8) {
            var8.setTrim(new ArmorTrim(var4, var3));
         }

         var6.setItemMeta(var7);
      }

      return var6;
   }

   public ItemStack c(String var1, String var2, TrimPattern var3, TrimMaterial var4) {
      Material var5 = this.a(var1, "LEGGINGS", Material.NETHERITE_LEGGINGS);
      ItemStack var6 = new ItemStack(var5);
      this.a(var6, var2, 4);
      ItemMeta var7 = var6.getItemMeta();
      if (var7 != null) {
         var7.setUnbreakable(true);
         var7.addItemFlags(ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ATTRIBUTES);
         if (var3 != null && var4 != null && var7 instanceof ArmorMeta var8) {
            var8.setTrim(new ArmorTrim(var4, var3));
         }

         var6.setItemMeta(var7);
      }

      return var6;
   }

   public ItemStack d(String var1, String var2, TrimPattern var3, TrimMaterial var4) {
      Material var5 = this.a(var1, "BOOTS", Material.NETHERITE_BOOTS);
      ItemStack var6 = new ItemStack(var5);
      this.a(var6, var2, 4);
      ItemMeta var7 = var6.getItemMeta();
      if (var7 != null) {
         var7.setUnbreakable(true);
         var7.addItemFlags(ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ATTRIBUTES);
         if (var3 != null && var4 != null && var7 instanceof ArmorMeta var8) {
            var8.setTrim(new ArmorTrim(var4, var3));
         }

         var6.setItemMeta(var7);
      }

      return var6;
   }

   public ItemStack a(ItemStack var1, nM var2) {
      if (var1 != null && !var1.getType().isAir()) {
         boolean var3 = var2 == null || var2.uk();
         ItemMeta var4 = var1.getItemMeta();
         if (var4 != null) {
            var4.setUnbreakable(!var3);
            if (var3) {
               var4.removeItemFlags(ItemFlag.HIDE_UNBREAKABLE);
            } else {
               var4.addItemFlags(ItemFlag.HIDE_UNBREAKABLE);
            }

            var4.removeEnchant(Enchantment.UNBREAKING);
            if (var3 && var2 != null && var2.ul()) {
               var4.addEnchant(Enchantment.UNBREAKING, 3, true);
            }

            var1.setItemMeta(var4);
         }

         return var1;
      } else {
         return var1;
      }
   }

   private void a(ItemStack var1, String var2, int var3) {
      if (var1 != null) {
         String var4 = var2 == null ? "" : var2.trim();
         if (var4.isEmpty()) {
            this.b(var1, "protection", var3);
         } else if (!"none".equalsIgnoreCase(var4)) {
            boolean var5 = false;

            for (String var9 : var4.split(",")) {
               String var10 = var9.trim();
               if (!var10.isEmpty()) {
                  String[] var11 = var10.split(":", 2);
                  String var12 = this.cQ(var11[0]);
                  if ("none".equals(var12)) {
                     var5 = true;
                  } else {
                     int var13 = var3;
                     if (var11.length == 2) {
                        try {
                           var13 = Math.max(1, Integer.parseInt(var11[1].trim()));
                        } catch (NumberFormatException var15) {
                           var13 = var3;
                        }
                     }

                     this.b(var1, var12, var13);
                     var5 = true;
                  }
               }
            }

            if (!var5) {
               this.b(var1, "protection", var3);
            }
         }
      }
   }

   private String cQ(String var1) {
      if (var1 != null && !var1.isBlank()) {
         String var2 = var1.trim().toLowerCase(Locale.ROOT);

         return switch (var2) {
            case "none", "off", "disabled", "no_enchant" -> "none";
            case "prot", "protection" -> "protection";
            case "blast", "blast_protection" -> "blast_protection";
            case "fire", "fire_protection" -> "fire_protection";
            case "projectile", "projectile_protection" -> "projectile_protection";
            case "sharp", "sharpness" -> "sharpness";
            case "kb", "knockback" -> "knockback";
            case "fireaspect", "fire_aspect" -> "fire_aspect";
            case "eff", "efficiency" -> "efficiency";
            case "unbreaking", "durability" -> "unbreaking";
            case "power" -> "power";
            case "flame" -> "flame";
            case "piercing" -> "piercing";
            default -> var1.trim().toLowerCase(Locale.ROOT);
         };
      } else {
         return "protection";
      }
   }

   public ItemStack BV() {
      ItemStack var1 = new ItemStack(Material.NETHERITE_SWORD);
      this.b(var1, "sharpness", 5);
      ItemMeta var2 = var1.getItemMeta();
      if (var2 != null) {
         var2.setUnbreakable(true);
         var2.addItemFlags(ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ATTRIBUTES);
         var1.setItemMeta(var2);
      }

      return var1;
   }

   public void c(Player var1, nM var2) {
      if (var1 != null) {
         if (var2 == null || !var2.tU()) {
            if (var2 != null) {
               var2.ur();
            }

            TrimPattern var3 = this.a(nN.MACE, var2, var2 == null ? "" : var2.wm(), "helmet");
            TrimMaterial var4 = this.b(nN.MACE, var2, var2 == null ? "" : var2.wn(), "helmet");
            TrimPattern var5 = this.a(nN.MACE, var2, var2 == null ? "" : var2.wo(), "chest");
            TrimMaterial var6 = this.b(nN.MACE, var2, var2 == null ? "" : var2.wp(), "chest");
            TrimPattern var7 = this.a(nN.MACE, var2, var2 == null ? "" : var2.wq(), "legs");
            TrimMaterial var8 = this.b(nN.MACE, var2, var2 == null ? "" : var2.wr(), "legs");
            TrimPattern var9 = this.a(nN.MACE, var2, var2 == null ? "" : var2.ws(), "boots");
            TrimMaterial var10 = this.b(nN.MACE, var2, var2 == null ? "" : var2.wt(), "boots");
            var1.getInventory().clear();
            var1.getInventory()
               .setHelmet(this.a(this.a(var2 == null ? "netherite" : var2.vZ(), var2 == null ? "protection" : ob.e(nN.MACE, var2.wb()), var3, var4), var2));
            var1.getInventory().setChestplate(this.a(var2, var5, var6));
            var1.getInventory()
               .setLeggings(this.a(this.c(var2 == null ? "netherite" : var2.wf(), var2 == null ? "protection" : ob.e(nN.MACE, var2.wd()), var7, var8), var2));
            var1.getInventory()
               .setBoots(this.a(this.e(var2 == null ? "netherite" : var2.wg(), var2 == null ? "protection" : ob.e(nN.MACE, var2.we()), var9, var10), var2));
            var1.getInventory().setItem(0, var2 != null && var2.wl() != null ? var2.wl().clone() : this.Cf());
            var1.getInventory().setItem(1, this.Ch());
            var1.getInventory().setItem(2, this.Ci());
            var1.getInventory().setItem(3, this.Cg());
            var1.getInventory().setItem(4, new ItemStack(Material.ENDER_PEARL, 16));
            var1.getInventory().setItem(5, new ItemStack(Material.WIND_CHARGE, 64));
            var1.getInventory().setItem(6, new ItemStack(Material.GOLDEN_APPLE, 16));
            var1.getInventory().setItem(7, this.B(var2 != null && var2.uw()));
            if (var2 == null || var2.cdN <= 0L) {
               var1.getInventory().setItem(8, this.e(var2));
            }

            for (int var11 = 0; var11 < 11; var11++) {
               var1.getInventory().setItem(9 + var11, this.a(PotionEffectType.STRENGTH));
            }

            for (int var12 = 0; var12 < 10; var12++) {
               var1.getInventory().setItem(20 + var12, this.a(PotionEffectType.SPEED));
            }

            boolean var13 = var2 != null && var2.cfL > System.currentTimeMillis();
            var1.getInventory().setItemInOffHand(this.h(var2));
            if (var13 && var2.cdN <= 0L) {
               var1.getInventory().setHeldItemSlot(8);
            } else {
               var1.getInventory().setHeldItemSlot(0);
            }
         }
      }
   }

   public void d(Player var1, nM var2) {
      if (var1 != null) {
         if (var2 == null || !var2.tU()) {
            if (var2 != null) {
               var2.ur();
            }

            TrimPattern var3 = this.a(nN.CART, var2, var2 == null ? "" : var2.wm(), "helmet");
            TrimMaterial var4 = this.b(nN.CART, var2, var2 == null ? "" : var2.wn(), "helmet");
            TrimPattern var5 = this.a(nN.CART, var2, var2 == null ? "" : var2.wo(), "chest");
            TrimMaterial var6 = this.b(nN.CART, var2, var2 == null ? "" : var2.wp(), "chest");
            TrimPattern var7 = this.a(nN.CART, var2, var2 == null ? "" : var2.wq(), "legs");
            TrimMaterial var8 = this.b(nN.CART, var2, var2 == null ? "" : var2.wr(), "legs");
            TrimPattern var9 = this.a(nN.CART, var2, var2 == null ? "" : var2.ws(), "boots");
            TrimMaterial var10 = this.b(nN.CART, var2, var2 == null ? "" : var2.wt(), "boots");
            var1.getInventory().clear();
            ItemStack var11 = this.a(var2 == null ? "netherite" : var2.vZ(), var2 == null ? "protection" : ob.e(nN.CART, var2.wb()), var3, var4);
            ItemStack var12 = this.b(var2 == null ? "netherite" : var2.wa(), var2 == null ? "protection" : ob.e(nN.CART, var2.wc()), var5, var6);
            ItemStack var13 = this.c(var2 == null ? "netherite" : var2.wf(), var2 == null ? "blast_protection" : ob.e(nN.CART, var2.wd()), var7, var8);
            ItemStack var14 = this.d(var2 == null ? "netherite" : var2.wg(), var2 == null ? "protection" : ob.e(nN.CART, var2.we()), var9, var10);
            this.a(var11, var2);
            this.a(var12, var2);
            this.a(var13, var2);
            this.a(var14, var2);
            var1.getInventory().setHelmet(var11);
            var1.getInventory().setChestplate(var12);
            var1.getInventory().setLeggings(var13);
            var1.getInventory().setBoots(var14);
            var1.getInventory().setItem(0, var2 != null && var2.wl() != null ? var2.wl().clone() : this.BW());
            var1.getInventory().setItem(1, this.BY());
            var1.getInventory().setItem(2, this.BZ());
            var1.getInventory().setItem(3, new ItemStack(Material.TNT_MINECART));
            var1.getInventory().setItem(4, new ItemStack(Material.RAIL, 64));
            var1.getInventory().setItem(5, new ItemStack(Material.OBSIDIAN, 64));
            var1.getInventory().setItem(6, this.BX());
            var1.getInventory().setItem(7, new ItemStack(Material.ENDER_PEARL, 16));
            var1.getInventory().setItem(8, new ItemStack(Material.TNT_MINECART));

            for (int var15 = 9; var15 <= 17; var15++) {
               var1.getInventory().setItem(var15, new ItemStack(Material.TNT_MINECART));
            }

            var1.getInventory().setItem(18, new ItemStack(Material.ARROW, 64));
            var1.getInventory().setItem(19, new ItemStack(Material.GOLDEN_APPLE, 32));
            var1.getInventory().setItem(20, new ItemStack(Material.RAIL, 64));
            var1.getInventory().setItem(21, new ItemStack(Material.OBSIDIAN, 64));
            var1.getInventory().setItem(22, new ItemStack(Material.COBWEB, 64));
            var1.getInventory().setItem(23, this.b(PotionEffectType.STRENGTH));
            var1.getInventory().setItem(24, this.b(PotionEffectType.SPEED));
            var1.getInventory().setItem(25, this.b(PotionEffectType.FIRE_RESISTANCE));
            var1.getInventory().setItem(27, new ItemStack(Material.ARROW, 64));

            for (int var16 = 28; var16 <= 33; var16++) {
               var1.getInventory().setItem(var16, new ItemStack(Material.TNT_MINECART));
            }

            var1.getInventory().setItem(34, new ItemStack(Material.GOLDEN_APPLE, 16));
            var1.getInventory().setItem(35, new ItemStack(Material.ENDER_PEARL, 16));
            var1.getInventory().setItemInOffHand(this.h(var2));
            var1.getInventory().setHeldItemSlot(0);
            var1.setLevel(0);
            var1.setExp(0.0F);
            var1.setTotalExperience(0);
         }
      }
   }

   public ItemStack BW() {
      ItemStack var1 = new ItemStack(Material.NETHERITE_SWORD);
      this.b(var1, "sharpness", 5);
      this.s(var1);
      return var1;
   }

   public ItemStack BX() {
      ItemStack var1 = new ItemStack(Material.FLINT_AND_STEEL);
      this.s(var1);
      return var1;
   }

   public ItemStack BY() {
      ItemStack var1 = new ItemStack(Material.BOW);
      this.b(var1, "power", 5);
      this.b(var1, "flame", 1);
      this.s(var1);
      return var1;
   }

   public ItemStack BZ() {
      ItemStack var1 = new ItemStack(Material.CROSSBOW);
      this.b(var1, "quick_charge", 3);
      this.s(var1);
      return var1;
   }

   private void s(ItemStack var1) {
      if (var1 != null && !var1.getType().isAir()) {
         ItemMeta var2 = var1.getItemMeta();
         if (var2 != null) {
            var2.setUnbreakable(false);
            var2.removeItemFlags(ItemFlag.HIDE_UNBREAKABLE);
            var1.setItemMeta(var2);
         }

         this.b(var1, "unbreaking", 3);
         this.b(var1, "mending", 1);
      }
   }

   public void e(Player var1, nM var2) {
      if (var1 != null) {
         if (var2 == null || !var2.tU()) {
            if (var2 != null) {
               var2.bl(false);
               var2.vW();
            }

            var1.getInventory().clear();
            this.f(var1, var2);
            var1.getInventory().setItem(1, this.Cb());
            var1.getInventory().setItem(2, this.Cc());
            var1.getInventory().setItem(3, this.Cd());
            var1.getInventory().setItem(4, new ItemStack(Material.GOLDEN_APPLE, 12));
            var1.getInventory().setItem(5, new ItemStack(Material.COBWEB, 16));
            var1.getInventory().setItem(6, new ItemStack(Material.LAVA_BUCKET));
            var1.getInventory().setItem(7, new ItemStack(Material.WATER_BUCKET));
            var1.getInventory().setItem(8, new ItemStack(Material.OAK_PLANKS, 64));
            var1.getInventory().setItem(9, new ItemStack(Material.ARROW, 16));
            var1.getInventory().setItem(10, new ItemStack(Material.LAVA_BUCKET));
            var1.getInventory().setItem(11, new ItemStack(Material.WATER_BUCKET));
            var1.getInventory().setItem(12, new ItemStack(Material.WATER_BUCKET));
            var1.getInventory().setItem(13, new ItemStack(Material.WATER_BUCKET));
            var1.getInventory().setItem(14, new ItemStack(Material.GOLDEN_APPLE, 12));
            var1.getInventory().setItem(15, this.Ce());
            var1.getInventory().setItem(16, new ItemStack(Material.COBWEB, 16));
            var1.getInventory().setItem(17, new ItemStack(Material.OAK_PLANKS, 64));
            if (var2 == null || var2.cdN <= 0L) {
               var1.getInventory().setItemInOffHand(this.g(var2));
            }

            var1.getInventory().setHeldItemSlot(0);
         }
      }
   }

   public void f(Player var1, nM var2) {
      if (var1 != null) {
         if (var2 == null || !var2.tU()) {
            if (var2 != null) {
               var2.ur();
            }

            TrimPattern var3 = this.a(nN.UHC, var2, var2 == null ? "" : var2.wm(), "helmet");
            TrimMaterial var4 = this.b(nN.UHC, var2, var2 == null ? "" : var2.wn(), "helmet");
            TrimPattern var5 = this.a(nN.UHC, var2, var2 == null ? "" : var2.wo(), "chest");
            TrimMaterial var6 = this.b(nN.UHC, var2, var2 == null ? "" : var2.wp(), "chest");
            TrimPattern var7 = this.a(nN.UHC, var2, var2 == null ? "" : var2.wq(), "legs");
            TrimMaterial var8 = this.b(nN.UHC, var2, var2 == null ? "" : var2.wr(), "legs");
            TrimPattern var9 = this.a(nN.UHC, var2, var2 == null ? "" : var2.ws(), "boots");
            TrimMaterial var10 = this.b(nN.UHC, var2, var2 == null ? "" : var2.wt(), "boots");
            String var11 = this.cR(var2 == null ? null : var2.vZ());
            String var12 = this.cR(var2 == null ? null : var2.wa());
            String var13 = this.cR(var2 == null ? null : var2.wf());
            String var14 = this.cR(var2 == null ? null : var2.wg());
            String var15 = this.cS(var2 == null ? null : var2.wb());
            String var16 = this.cS(var2 == null ? null : var2.wc());
            String var17 = this.cS(var2 == null ? null : var2.wd());
            String var18 = this.cS(var2 == null ? null : var2.we());
            var1.getInventory().setHelmet(this.a(this.a(var11, var15, var3, var4), var2));
            var1.getInventory().setChestplate(this.a(this.b(var12, var16, var5, var6), var2));
            var1.getInventory().setLeggings(this.a(this.c(var13, var17, var7, var8), var2));
            var1.getInventory().setBoots(this.a(this.d(var14, var18, var9, var10), var2));
            ItemStack var19 = var2 == null ? null : var2.wl();
            if (var19 != null && this.k(var19.getType())) {
               var19 = var19.clone();
               var19.setAmount(1);
            } else {
               var19 = this.Ca();
            }

            var1.getInventory().setItem(0, var19);
         }
      }
   }

   private String cR(String var1) {
      return var1 == null ? "diamond" : vm.fv(var1);
   }

   private String cS(String var1) {
      return var1 == null ? "protection:3" : vm.ft(var1);
   }

   public ItemStack Ca() {
      ItemStack var1 = new ItemStack(Material.DIAMOND_SWORD);
      this.b(var1, "sharpness", 4);
      this.t(var1);
      return var1;
   }

   public ItemStack Cb() {
      ItemStack var1 = new ItemStack(Material.DIAMOND_AXE);
      this.b(var1, "sharpness", 1);
      this.t(var1);
      return var1;
   }

   public ItemStack Cc() {
      ItemStack var1 = new ItemStack(Material.BOW);
      this.b(var1, "power", 1);
      this.t(var1);
      return var1;
   }

   public ItemStack Cd() {
      ItemStack var1 = new ItemStack(Material.CROSSBOW);
      this.b(var1, "piercing", 1);
      this.t(var1);
      return var1;
   }

   public ItemStack Ce() {
      ItemStack var1 = new ItemStack(Material.DIAMOND_PICKAXE);
      this.b(var1, "efficiency", 3);
      this.b(var1, "unbreaking", 3);
      this.t(var1);
      return var1;
   }

   public ItemStack Cf() {
      ItemStack var1 = new ItemStack(Material.NETHERITE_SWORD);
      this.b(var1, "sharpness", 5);
      this.t(var1);
      return var1;
   }

   public ItemStack Cg() {
      ItemStack var1 = new ItemStack(Material.NETHERITE_AXE);
      this.b(var1, "sharpness", 5);
      this.t(var1);
      return var1;
   }

   public ItemStack Ch() {
      ItemStack var1 = new ItemStack(Material.MACE);
      this.b(var1, "density", 5);
      this.b(var1, "wind_burst", 1);
      this.t(var1);
      return var1;
   }

   public ItemStack Ci() {
      ItemStack var1 = new ItemStack(Material.MACE);
      this.b(var1, "breach", 4);
      this.t(var1);
      return var1;
   }

   public ItemStack Cj() {
      return this.e(null);
   }

   public ItemStack e(nM var1) {
      ItemStack var2 = new ItemStack(Material.SHIELD);
      if (var1 == null || var1.ui()) {
         this.b(var2, "unbreaking", 3);
      }

      ItemMeta var3 = var2.getItemMeta();
      if (var3 != null && var1 != null && var1.uj()) {
         var3.setUnbreakable(true);
         var3.addItemFlags(ItemFlag.HIDE_UNBREAKABLE);
         var2.setItemMeta(var3);
      }

      return var2;
   }

   public ItemStack Ck() {
      return this.a(null, null, null);
   }

   public ItemStack f(nM var1) {
      if (var1 == null) {
         return this.a(null, null, null);
      } else {
         TrimPattern var2 = this.a(nN.MACE, var1, var1.wo(), "chest");
         TrimMaterial var3 = this.b(nN.MACE, var1, var1.wp(), "chest");
         return this.a(var1, var2, var3);
      }
   }

   private ItemStack a(nM var1, TrimPattern var2, TrimMaterial var3) {
      if (var1 != null) {
         return this.a(this.b(var1.wa(), ob.e(nN.MACE, var1.wc()), var2, var3), var1);
      } else {
         ItemStack var4 = new ItemStack(Material.NETHERITE_CHESTPLATE);
         this.b(var4, "protection", 4);
         this.t(var4);
         return var4;
      }
   }

   private ItemStack e(String var1, String var2, TrimPattern var3, TrimMaterial var4) {
      ItemStack var5 = this.d(var1, var2, var3, var4);
      if (!"none".equalsIgnoreCase(var2)) {
         this.b(var5, "feather_falling", 4);
      }

      return var5;
   }

   public ItemStack B(boolean var1) {
      ItemStack var2 = new ItemStack(Material.ELYTRA);
      if (var1) {
         this.b(var2, "unbreaking", 3);
      }

      return var2;
   }

   private ItemStack a(PotionEffectType var1) {
      ItemStack var2 = new ItemStack(Material.SPLASH_POTION);
      PotionMeta var3 = (PotionMeta)var2.getItemMeta();
      if (var3 != null) {
         var3.addCustomEffect(new PotionEffect(var1, 3600, 1), true);
         var3.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES});
         var2.setItemMeta(var3);
      }

      return var2;
   }

   private ItemStack b(PotionEffectType var1) {
      ItemStack var2 = new ItemStack(Material.SPLASH_POTION);
      PotionMeta var3 = (PotionMeta)var2.getItemMeta();
      if (var3 != null) {
         int var4 = var1.equals(PotionEffectType.FIRE_RESISTANCE) ? 0 : 1;
         int var5 = var1.equals(PotionEffectType.FIRE_RESISTANCE) ? 9600 : 1800;
         var3.addCustomEffect(new PotionEffect(var1, var5, var4), true);
         var3.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES});
         var2.setItemMeta(var3);
      }

      return var2;
   }

   private void t(ItemStack var1) {
      ItemMeta var2 = var1 == null ? null : var1.getItemMeta();
      if (var2 != null) {
         var2.setUnbreakable(true);
         var2.addItemFlags(ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ATTRIBUTES);
         var1.setItemMeta(var2);
      }
   }

   public ItemStack Cl() {
      return this.g(null);
   }

   public ItemStack g(nM var1) {
      ItemStack var2 = new ItemStack(Material.SHIELD);
      if (var1 != null && var1.ui()) {
         this.b(var2, "unbreaking", 3);
      }

      ItemMeta var3 = var2.getItemMeta();
      if (var3 != null) {
         if (var1 != null && var1.uj()) {
            var3.setUnbreakable(true);
            var3.addItemFlags(ItemFlag.HIDE_UNBREAKABLE);
         }

         var2.setItemMeta(var3);
      }

      return var2;
   }

   public ItemStack h(nM var1) {
      if (var1 == null) {
         return new ItemStack(Material.AIR);
      } else {
         String var2 = var1.wi();
         if ("shield".equalsIgnoreCase(var2) && var1.cdN <= 0L) {
            return this.g(var1);
         } else {
            return "totem".equalsIgnoreCase(var2) && var1.wj() > 0 ? new ItemStack(Material.TOTEM_OF_UNDYING) : new ItemStack(Material.AIR);
         }
      }
   }

   public List<String> Cm() {
      ArrayList var1 = new ArrayList();

      for (String var3 : cta) {
         if (this.cU(var3)) {
            var1.add(var3);
         }
      }

      if (var1.isEmpty()) {
         var1.add("diamond");
         var1.add("netherite");
      }

      return var1;
   }

   public String cT(String var1) {
      if (var1 != null && !var1.isBlank()) {
         String var2 = var1.trim().toLowerCase(Locale.ROOT);

         var2 = switch (var2) {
            case "golden" -> "gold";
            case "chainmail" -> "chain";
            default -> var2;
         };
         if ("copper".equals(var2) && !this.cU("copper")) {
            return "iron";
         } else {
            return this.Cm().contains(var2) ? var2 : "netherite";
         }
      } else {
         return "netherite";
      }
   }

   public String e(String var1, boolean var2) {
      List var3 = this.Cm();
      String var4 = this.cT(var1);
      int var5 = var3.indexOf(var4);
      if (var5 == -1) {
         return (String)var3.get(0);
      } else {
         int var6 = var2 ? (var5 - 1 + var3.size()) % var3.size() : (var5 + 1) % var3.size();
         return (String)var3.get(var6);
      }
   }

   public Material aa(String var1, String var2) {
      return this.a(var1, var2, this.cV(var2));
   }

   private boolean cU(String var1) {
      return Material.matchMaterial(this.cW(var1) + "_HELMET") != null
         && Material.matchMaterial(this.cW(var1) + "_CHESTPLATE") != null
         && Material.matchMaterial(this.cW(var1) + "_LEGGINGS") != null
         && Material.matchMaterial(this.cW(var1) + "_BOOTS") != null;
   }

   private Material a(String var1, String var2, Material var3) {
      String var4 = this.cW(this.cT(var1));
      Material var5 = Material.matchMaterial(var4 + "_" + var2);
      return var5 != null ? var5 : var3;
   }

   private Material cV(String var1) {
      String var2 = var1 == null ? "" : var1.toUpperCase(Locale.ROOT);

      return switch (var2) {
         case "HELMET" -> Material.NETHERITE_HELMET;
         case "LEGGINGS" -> Material.NETHERITE_LEGGINGS;
         case "BOOTS" -> Material.NETHERITE_BOOTS;
         default -> Material.NETHERITE_CHESTPLATE;
      };
   }

   private String cW(String var1) {
      String var2 = var1 == null ? "" : var1.trim().toLowerCase(Locale.ROOT);

      return switch (var2) {
         case "gold" -> "GOLDEN";
         case "chain" -> "CHAINMAIL";
         default -> var1 == null ? "NETHERITE" : var1.trim().toUpperCase(Locale.ROOT);
      };
   }

   private ItemStack i(nM var1) {
      return var1 != null && var1.wj() > 0 && !"none".equalsIgnoreCase(var1.wi()) && !"shield".equalsIgnoreCase(var1.wi())
         ? new ItemStack(Material.TOTEM_OF_UNDYING)
         : new ItemStack(Material.AIR);
   }

   public void b(ItemStack var1, String var2, int var3) {
      if (var1 != null) {
         try {
            Enchantment var4 = Registry.ENCHANTMENT.get(NamespacedKey.minecraft(var2));
            if (var4 != null) {
               var1.addUnsafeEnchantment(var4, var3);
               return;
            }
         } catch (Exception var8) {
            this.ctb.getLogger().warning("Registry method failed for " + var2 + ": " + var8.getMessage());
         }

         try {
            String var10 = switch (var2) {
               case "protection" -> "PROTECTION_ENVIRONMENTAL";
               case "blast_protection" -> "PROTECTION_EXPLOSIONS";
               case "fire_protection" -> "PROTECTION_FIRE";
               case "projectile_protection" -> "PROTECTION_PROJECTILE";
               case "sharpness" -> "DAMAGE_ALL";
               case "knockback" -> "KNOCKBACK";
               case "fire_aspect" -> "FIRE_ASPECT";
               case "unbreaking" -> "DURABILITY";
               case "efficiency" -> "DIG_SPEED";
               case "power" -> "ARROW_DAMAGE";
               case "flame" -> "ARROW_FIRE";
               case "piercing" -> "PIERCING";
               default -> var2.toUpperCase();
            };
            Enchantment var5 = Enchantment.getByName(var10);
            if (var5 != null) {
               var1.addUnsafeEnchantment(var5, var3);
               return;
            }
         } catch (Exception var7) {
            this.ctb.getLogger().warning("Legacy method failed for " + var2 + ": " + var7.getMessage());
         }

         try {
            for (Enchantment var12 : Registry.ENCHANTMENT) {
               NamespacedKey var13 = Registry.ENCHANTMENT.getKey(var12);
               if (var13 != null && var13.getKey().equalsIgnoreCase(var2)) {
                  var1.addUnsafeEnchantment(var12, var3);
                  return;
               }
            }
         } catch (Exception var9) {
            this.ctb.getLogger().warning("Iteration method failed for " + var2 + ": " + var9.getMessage());
         }

         this.ctb.getLogger().severe("FAILED to apply enchantment: " + var2 + " - All methods exhausted!");
      }
   }

   public TrimPattern a(FileConfiguration var1, String var2) {
      String var3 = var1.getString(var2, null);
      return var3 != null && !var3.isEmpty() ? Registry.TRIM_PATTERN.get(NamespacedKey.minecraft(var3)) : null;
   }

   public TrimMaterial b(FileConfiguration var1, String var2) {
      String var3 = var1.getString(var2, null);
      return var3 != null && !var3.isEmpty() ? Registry.TRIM_MATERIAL.get(NamespacedKey.minecraft(var3)) : null;
   }

   public String a(TrimPattern var1) {
      if (var1 == null) {
         return null;
      } else {
         NamespacedKey var2 = Registry.TRIM_PATTERN.getKey(var1);
         return var2 != null ? var2.getKey() : null;
      }
   }

   public String a(TrimMaterial var1) {
      if (var1 == null) {
         return null;
      } else {
         NamespacedKey var2 = Registry.TRIM_MATERIAL.getKey(var1);
         return var2 != null ? var2.getKey() : null;
      }
   }

   public TrimPattern cX(String var1) {
      return var1 != null && !var1.isBlank() ? Registry.TRIM_PATTERN.get(NamespacedKey.minecraft(var1.trim().toLowerCase())) : null;
   }

   public TrimMaterial cY(String var1) {
      return var1 != null && !var1.isBlank() ? Registry.TRIM_MATERIAL.get(NamespacedKey.minecraft(var1.trim().toLowerCase())) : null;
   }

   private TrimPattern a(nM var1, String var2, String var3) {
      return this.a(var1 == null ? nN.NORMAL : var1.tp(), var1, var2, var3);
   }

   private TrimPattern a(nN var1, nM var2, String var3, String var4) {
      TrimPattern var5 = this.cX(var3);
      return var5 != null ? var5 : this.cX(this.ctb.b(var1, var4));
   }

   private TrimMaterial b(nM var1, String var2, String var3) {
      return this.b(var1 == null ? nN.NORMAL : var1.tp(), var1, var2, var3);
   }

   private TrimMaterial b(nN var1, nM var2, String var3, String var4) {
      TrimMaterial var5 = this.cY(var3);
      return var5 != null ? var5 : this.cY(this.ctb.c(var1, var4));
   }

   public boolean k(Material var1) {
      return var1 == null ? false : var1.name().endsWith("_SWORD");
   }

   public String l(Material var1) {
      if (var1 == null) {
         return "Unknown";
      } else {
         String var2 = var1.name().replace("_", " ");
         StringBuilder var3 = new StringBuilder();

         for (String var7 : var2.split(" ")) {
            if (var3.length() > 0) {
               var3.append(" ");
            }

            var3.append(var7.charAt(0)).append(var7.substring(1).toLowerCase());
         }

         return var3.toString();
      }
   }
}
