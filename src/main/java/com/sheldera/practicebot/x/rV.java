package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.ArmorMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.trim.ArmorTrim;
import org.bukkit.inventory.meta.trim.TrimMaterial;
import org.bukkit.inventory.meta.trim.TrimPattern;

public final class rV {
   private static final int cTS = 36;
   private static final int cTT = 9;
   private static final int cTU = 1;
   private final PracticeBotPlugin cTV;
   private final ThreadLocal<rX> cTW = ThreadLocal.withInitial(rX::new);

   public rV(PracticeBotPlugin var1) {
      this.cTV = var1;
   }

   public boolean a(Player var1, Material... var2) {
      PlayerInventory var3 = var1.getInventory();

      for (Material var7 : var2) {
         this.n(var1, var7);

         for (int var8 = 0; var8 < 9; var8++) {
            ItemStack var9 = var3.getItem(var8);
            if (var9 != null && var9.getType() == var7) {
               var3.setHeldItemSlot(var8);
               return true;
            }
         }

         int var11 = this.a(var3, var7);
         if (var11 >= 9) {
            int var12 = v(var7);
            ItemStack var10 = var3.getItem(var12);
            var3.setItem(var12, var3.getItem(var11));
            var3.setItem(var11, var10);
            var3.setHeldItemSlot(var12);
            return true;
         }
      }

      return false;
   }

   private int a(PlayerInventory var1, Material var2) {
      for (int var3 = 9; var3 < this.a(var1); var3++) {
         ItemStack var4 = var1.getItem(var3);
         if (var4 != null && var4.getType() == var2 && var4.getAmount() > 0) {
            return var3;
         }
      }

      return -1;
   }

   static int v(Material var0) {
      return switch (var0) {
         case NETHERITE_SWORD, DIAMOND_SWORD, IRON_SWORD -> 0;
         case MACE -> 1;
         case TOTEM_OF_UNDYING -> 1;
         case OBSIDIAN -> 2;
         case END_CRYSTAL -> 3;
         case RESPAWN_ANCHOR -> 4;
         case GOLDEN_APPLE -> 5;
         case NETHERITE_AXE, DIAMOND_AXE, IRON_AXE, NETHERITE_PICKAXE, DIAMOND_PICKAXE, IRON_PICKAXE -> 6;
         case ENDER_PEARL -> 7;
         case GLOWSTONE -> 8;
         default -> 3;
      };
   }

   public boolean D(Player var1) {
      if (this.Q(var1)) {
         return this.a(
            var1, Material.NETHERITE_SWORD, Material.DIAMOND_SWORD, Material.IRON_SWORD, Material.STONE_SWORD, Material.GOLDEN_SWORD, Material.WOODEN_SWORD
         );
      } else {
         PlayerInventory var2 = var1.getInventory();

         for (int var3 = 0; var3 < 9; var3++) {
            ItemStack var4 = var2.getItem(var3);
            if (this.y(var4)) {
               var2.setHeldItemSlot(var3);
               return true;
            }
         }

         ItemStack var6 = var2.getItem(0);
         if (var6 != null
            && !var6.getType().isAir()
            && var6.getType() != Material.NETHERITE_SWORD
            && var6.getType() != Material.DIAMOND_SWORD
            && var6.getType() != Material.IRON_SWORD
            && var6.getType() != Material.END_CRYSTAL) {
            for (int var7 = 9; var7 < this.a(var2); var7++) {
               ItemStack var5 = var2.getItem(var7);
               if (var5 == null || var5.getType().isAir()) {
                  var2.setItem(var7, var6);
                  var2.setItem(0, this.Kg());
                  var2.setHeldItemSlot(0);
                  return true;
               }
            }

            var2.setItem(0, this.Kg());
            var2.setHeldItemSlot(0);
            return true;
         } else {
            var2.setItem(0, this.Kg());
            var2.setHeldItemSlot(0);
            return true;
         }
      }
   }

   public boolean b(Player var1, Material... var2) {
      return this.a(var1, var2) && this.c(var1, var2);
   }

   public boolean M(Player var1) {
      return this.D(var1) && this.O(var1);
   }

   public boolean N(Player var1) {
      if (var1 == null) {
         return false;
      } else if (this.a(var1, Material.NETHERITE_AXE, Material.DIAMOND_AXE, Material.IRON_AXE)) {
         return true;
      } else if (this.Q(var1)) {
         return false;
      } else {
         PlayerInventory var2 = var1.getInventory();
         int var3 = v(Material.NETHERITE_AXE);
         var2.setItem(var3, this.Ki());
         var2.setHeldItemSlot(var3);
         this.P(var1);
         return true;
      }
   }

   public boolean c(Player var1, Material... var2) {
      if (var1 == null) {
         return false;
      } else {
         ItemStack var3 = var1.getInventory().getItemInMainHand();
         if (var3 != null && !var3.getType().isAir()) {
            for (Material var7 : var2) {
               if (var3.getType() == var7) {
                  return true;
               }
            }

            return false;
         } else {
            return false;
         }
      }
   }

   public boolean O(Player var1) {
      return var1 == null ? false : this.y(var1.getInventory().getItemInMainHand());
   }

   public boolean k(Player var1, Material var2) {
      if (var1 == null || var2 == null) {
         return false;
      } else if (this.w(var2) && !this.Q(var1)) {
         this.n(var1, var2);
         return true;
      } else {
         return this.l(var1, var2) > 0;
      }
   }

   public int l(Player var1, Material var2) {
      if (var1 == null || var2 == null) {
         return 0;
      } else if (this.w(var2) && !this.Q(var1)) {
         this.n(var1, var2);
         return this.x(var2);
      } else {
         rX var3 = this.Kf();
         UUID var4 = var1.getUniqueId();
         EnumMap var5 = var3.cTY.get(var4);
         Integer var6 = var5 == null ? null : (Integer)var5.get(var2);
         if (var6 != null) {
            return var6;
         } else {
            int var7 = 0;

            for (ItemStack var11 : var1.getInventory().getStorageContents()) {
               if (var11 != null && var11.getType() == var2 && var11.getAmount() > 0) {
                  var7 += var11.getAmount();
               }
            }

            if (var5 != null || var3.cTY.size() < 2048) {
               if (var5 == null) {
                  var5 = new EnumMap<>(Material.class);
                  var3.cTY.put(var4, var5);
               }

               var5.put(var2, var7);
            }

            return var7;
         }
      }
   }

   public void E(Player var1) {
      this.a(var1, Material.RESPAWN_ANCHOR, 4, 64);
      this.a(var1, Material.GLOWSTONE, 8, 64);
   }

   public void m(Player var1, Material var2) {
      if (this.w(var2) && !this.Q(var1)) {
         this.n(var1, var2);
      } else {
         PlayerInventory var3 = var1.getInventory();

         for (int var4 = 0; var4 < this.a(var3); var4++) {
            ItemStack var5 = var3.getItem(var4);
            if (var5 != null && var5.getType() == var2) {
               if (var5.getAmount() > 1) {
                  var5.setAmount(var5.getAmount() - 1);
               } else {
                  var3.setItem(var4, null);
               }

               this.p(var1, var2);
               return;
            }
         }
      }
   }

   public void n(Player var1, Material var2) {
      if (var1 != null && !this.Q(var1) && this.w(var2)) {
         rX var3 = this.Kf();
         UUID var4 = var1.getUniqueId();
         EnumSet var5 = var3.cTZ.get(var4);
         if (var5 == null || !var5.contains(var2)) {
            this.a(var1, var2, v(var2), this.x(var2));
            if (var5 != null || var3.cTZ.size() < 2048) {
               if (var5 == null) {
                  var5 = EnumSet.noneOf(Material.class);
                  var3.cTZ.put(var4, var5);
               }

               var5.add(var2);
            }

            EnumMap var6 = var3.cTY.get(var4);
            if (var6 != null || var3.cTY.size() < 2048) {
               if (var6 == null) {
                  var6 = new EnumMap<>(Material.class);
                  var3.cTY.put(var4, var6);
               }

               var6.put(var2, this.x(var2));
            }
         }
      }
   }

   public void o(Player var1, Material var2) {
      if (var1 != null && this.w(var2)) {
         this.p(var1, var2);
         this.n(var1, var2);
      }
   }

   private boolean w(Material var1) {
      return var1 == Material.END_CRYSTAL
         || var1 == Material.OBSIDIAN
         || var1 == Material.RESPAWN_ANCHOR
         || var1 == Material.GLOWSTONE
         || var1 == Material.ENDER_PEARL
         || var1 == Material.GOLDEN_APPLE;
   }

   private int x(Material var1) {
      return var1 == Material.ENDER_PEARL ? 16 : 64;
   }

   public boolean F(Player var1) {
      return var1 != null && Bukkit.isOwnedByCurrentRegion(var1) && nM.al(var1);
   }

   public int G(Player var1) {
      ud var2 = uk.Oa().at(var1);
      return var2 != null ? var2.mY() : -1;
   }

   public void r(Player var1, nM var2) {
      if (var1 != null && var2 != null && !var2.tU()) {
         var2.ur();
         this.P(var1);
         PlayerInventory var3 = var1.getInventory();
         if (!var2.tS()) {
            var2.b(this.f(var3.getStorageContents()));
            var2.c(this.f(var3.getArmorContents()));
            ItemStack var4 = var3.getItemInOffHand();
            var2.q(var4 != null && var4.getType() != Material.AIR ? var4.clone() : null);
         }

         var3.clear();
         var3.setItem(0, this.q(var2));
         var3.setItem(2, new ItemStack(Material.OBSIDIAN, 64));
         var3.setItem(3, new ItemStack(Material.END_CRYSTAL, 64));
         var3.setItem(4, new ItemStack(Material.RESPAWN_ANCHOR, 64));
         var3.setItem(5, new ItemStack(Material.GOLDEN_APPLE, 64));
         var3.setItem(6, this.Ki());
         boolean var13 = "totem".equalsIgnoreCase(var2.wi());
         int var5 = var13 ? Math.max(0, var2.wj()) : 0;
         var3.setItem(7, new ItemStack(Material.ENDER_PEARL, 16));
         var3.setItem(8, new ItemStack(Material.GLOWSTONE, 64));
         boolean var6 = i(var2.wi(), var5);
         int var7 = 9;
         if (var6) {
            var3.setItem(1, new ItemStack(Material.TOTEM_OF_UNDYING));
            var3.setItem(var7++, this.Ci());
         } else {
            var3.setItem(1, this.Ci());
         }

         if (var2.wQ().HB()) {
            var3.setItem(var7++, this.Kh());
         }

         int var8 = var6 ? 2 : (var13 ? 1 : 0);
         this.a(var3, var7, Math.max(0, var5 - var8));
         Material var9 = this.cTV.BE().Cn().aa(var2.vZ(), "HELMET");
         var3.setHelmet(this.a(var9, var2.wb(), var2));
         Material var10 = this.cTV.BE().Cn().aa(var2.wa(), "CHESTPLATE");
         var3.setChestplate(this.a(var10, var2.wc(), var2));
         Material var11 = this.cTV.BE().Cn().aa(var2.wf(), "LEGGINGS");
         var3.setLeggings(this.a(var11, "blast_protection", var2));
         Material var12 = this.cTV.BE().Cn().aa(var2.wg(), "BOOTS");
         var3.setBoots(this.b(var12, var2.we(), var2));
         var3.setItemInOffHand(this.cTV.BE().Cn().h(var2));
         this.cTV.BE().Cn().at(var1);
         var3.setHeldItemSlot(var6 ? 1 : 3);
      }
   }

   public void s(Player var1, nM var2) {
      if (var2.tS()) {
         if (var2.tU()) {
            var2.tT();
         } else {
            this.P(var1);
            PlayerInventory var3 = var1.getInventory();
            var3.clear();
            ItemStack[] var4 = var2.tP();
            if (var4 != null) {
               var3.setStorageContents(this.e(var4));
            }

            ItemStack[] var5 = var2.tQ();
            if (var5 != null) {
               var3.setArmorContents(this.f(var5));
            }

            ItemStack var6 = var2.tR();
            if (var6 != null) {
               var3.setItemInOffHand(var6.clone());
            }

            var2.tT();
         }
      }
   }

   private rX Kf() {
      int var1 = Bukkit.getCurrentTick();
      rX var2 = this.cTW.get();
      if (var2.tick != var1) {
         var2.tick = var1;
         var2.cTY.clear();
         var2.cTZ.clear();
      }

      return var2;
   }

   private void p(Player var1, Material var2) {
      if (var1 != null && var2 != null) {
         rX var3 = this.Kf();
         UUID var4 = var1.getUniqueId();
         EnumMap var5 = var3.cTY.get(var4);
         if (var5 != null) {
            var5.remove(var2);
         }

         EnumSet var6 = var3.cTZ.get(var4);
         if (var6 != null) {
            var6.remove(var2);
         }
      }
   }

   private void P(Player var1) {
      if (var1 != null) {
         rX var2 = this.Kf();
         UUID var3 = var1.getUniqueId();
         var2.cTY.remove(var3);
         var2.cTZ.remove(var3);
      }
   }

   private boolean y(ItemStack var1) {
      if (var1 == null) {
         return false;
      } else {
         Material var2 = var1.getType();
         return var2.name().endsWith("_SWORD");
      }
   }

   private ItemStack q(nM var1) {
      ItemStack var2 = var1 == null ? null : var1.wl();
      if (var2 != null && var2.getType().name().endsWith("_SWORD")) {
         ItemStack var3 = var2.clone();
         var3.setAmount(1);
         return var3;
      } else {
         return this.Kg();
      }
   }

   private void a(Player var1, Material var2, int var3, int var4) {
      if (!this.Q(var1)) {
         PlayerInventory var5 = var1.getInventory();
         int var6 = this.a(var5);

         for (int var7 = 0; var7 < var6; var7++) {
            ItemStack var8 = var5.getItem(var7);
            if (var8 != null && var8.getType() == var2) {
               if (var8.getAmount() < var4) {
                  var8.setAmount(var4);
               }

               return;
            }
         }

         ItemStack var10 = var5.getItem(var3);
         if (var10 == null || var10.getType().isAir() || this.w(var10.getType())) {
            var5.setItem(var3, new ItemStack(var2, var4));
         } else if (this.w(var2)) {
            var5.setItem(var3, new ItemStack(var2, var4));
         } else {
            for (int var11 = 9; var11 < var6; var11++) {
               ItemStack var9 = var5.getItem(var11);
               if (var9 == null || var9.getType().isAir()) {
                  var5.setItem(var11, new ItemStack(var2, var4));
                  return;
               }
            }
         }
      }
   }

   private void a(PlayerInventory var1, int var2, int var3) {
      int var4 = Math.max(0, var3);

      for (int var5 = Math.max(9, var2); var5 < this.a(var1) && var4 > 0; var5++) {
         var1.setItem(var5, new ItemStack(Material.TOTEM_OF_UNDYING));
         var4--;
      }
   }

   static boolean i(String var0, int var1) {
      return "totem".equalsIgnoreCase(var0) && var1 >= 2;
   }

   private int a(PlayerInventory var1) {
      return Math.min(36, var1.getSize());
   }

   private ItemStack[] e(ItemStack[] var1) {
      ItemStack[] var2 = new ItemStack[36];
      if (var1 == null) {
         return var2;
      } else {
         int var3 = Math.min(var2.length, var1.length);

         for (int var4 = 0; var4 < var3; var4++) {
            if (var1[var4] != null) {
               var2[var4] = var1[var4].clone();
            }
         }

         return var2;
      }
   }

   private boolean Q(Player var1) {
      if (var1 != null && uk.ir()) {
         ud var2 = uk.Oa().at(var1);
         nM var3 = var2 == null ? null : var2.ah(nM.class);
         return var3 != null && var3.tU();
      } else {
         return false;
      }
   }

   private ItemStack a(Material var1, String var2, nM var3) {
      ItemStack var4 = new ItemStack(var1);
      ItemMeta var5 = var4.getItemMeta();
      if (var5 instanceof ArmorMeta var6) {
         var6.setUnbreakable(true);
         var6.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ENCHANTS, ItemFlag.HIDE_ARMOR_TRIM});
         Enchantment var7 = this.dY(var2);
         if (var7 != null) {
            var6.addEnchant(var7, 4, true);
         }

         String var8 = this.y(var1);
         this.a(var6, var3, var8);
         var4.setItemMeta(var6);
      } else if (var5 != null) {
         var5.setUnbreakable(true);
         var5.addItemFlags(ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ENCHANTS);
         Enchantment var9 = this.dY(var2);
         if (var9 != null) {
            var5.addEnchant(var9, 4, true);
         }

         var4.setItemMeta(var5);
      }

      return this.cTV.BE().Cn().a(var4, var3);
   }

   private ItemStack b(Material var1, String var2, nM var3) {
      ItemStack var4 = new ItemStack(var1);
      ItemMeta var5 = var4.getItemMeta();
      if (var5 instanceof ArmorMeta var6) {
         var6.setUnbreakable(true);
         var6.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ENCHANTS, ItemFlag.HIDE_ARMOR_TRIM});
         Enchantment var7 = this.dY(var2);
         if (var7 != null) {
            var6.addEnchant(var7, 4, true);
         }

         var6.addEnchant(Enchantment.FEATHER_FALLING, 4, true);
         this.a(var6, var3, "boots");
         var4.setItemMeta(var6);
      } else if (var5 != null) {
         var5.setUnbreakable(true);
         var5.addItemFlags(ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ENCHANTS);
         Enchantment var8 = this.dY(var2);
         if (var8 != null) {
            var5.addEnchant(var8, 4, true);
         }

         var5.addEnchant(Enchantment.FEATHER_FALLING, 4, true);
         var4.setItemMeta(var5);
      }

      return this.cTV.BE().Cn().a(var4, var3);
   }

   private Enchantment dY(String var1) {
      if (var1 == null) {
         return Enchantment.PROTECTION;
      } else {
         return switch (var1) {
            case "none" -> null;
            case "blast_protection" -> Enchantment.BLAST_PROTECTION;
            case "fire_protection" -> Enchantment.FIRE_PROTECTION;
            case "projectile_protection" -> Enchantment.PROJECTILE_PROTECTION;
            default -> Enchantment.PROTECTION;
         };
      }
   }

   private ItemStack Kg() {
      ItemStack var1 = new ItemStack(Material.NETHERITE_SWORD);
      ItemMeta var2 = var1.getItemMeta();
      if (var2 != null) {
         var2.setDisplayName("Ã‚Â§cÃ‚Â§lCPvP Sword");
         var2.setUnbreakable(true);
         var2.addItemFlags(ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ENCHANTS);
         var2.addEnchant(Enchantment.KNOCKBACK, 1, true);
         var2.addEnchant(Enchantment.SHARPNESS, 5, true);
         var2.addEnchant(Enchantment.UNBREAKING, 3, true);
         var1.setItemMeta(var2);
      }

      return var1;
   }

   private ItemStack Ci() {
      ItemStack var1 = new ItemStack(Material.MACE);
      ItemMeta var2 = var1.getItemMeta();
      if (var2 != null) {
         var2.setDisplayName("Ã‚Â§6Ã‚Â§lBreach Mace");
         var2.setUnbreakable(true);
         var2.addItemFlags(ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ENCHANTS);
         var2.addEnchant(Enchantment.BREACH, 4, true);
         var2.addEnchant(Enchantment.DENSITY, 5, true);
         var1.setItemMeta(var2);
      }

      return var1;
   }

   private ItemStack Kh() {
      ItemStack var1 = new ItemStack(Material.NETHERITE_PICKAXE);
      ItemMeta var2 = var1.getItemMeta();
      if (var2 != null) {
         var2.setDisplayName("Ãƒâ€šÃ‚Â§5Ãƒâ€šÃ‚Â§lBreach Pickaxe");
         var2.setUnbreakable(true);
         var2.addItemFlags(ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ENCHANTS);
         var2.addEnchant(Enchantment.EFFICIENCY, 5, true);
         var1.setItemMeta(var2);
      }

      return var1;
   }

   private ItemStack Ki() {
      ItemStack var1 = new ItemStack(Material.NETHERITE_AXE);
      ItemMeta var2 = var1.getItemMeta();
      if (var2 != null) {
         var2.setDisplayName("CPvP Shield Breaker");
         var2.setUnbreakable(true);
         var2.addItemFlags(ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ENCHANTS);
         var2.addEnchant(Enchantment.SHARPNESS, 5, true);
         var1.setItemMeta(var2);
      }

      return var1;
   }

   private String y(Material var1) {
      String var2 = var1.name().toLowerCase();
      if (var2.contains("helmet")) {
         return "helmet";
      } else if (var2.contains("chestplate")) {
         return "chest";
      } else if (var2.contains("leggings")) {
         return "legs";
      } else {
         return var2.contains("boots") ? "boots" : "";
      }
   }

   private void a(ArmorMeta var1, nM var2, String var3) {
      if (var1 != null && var3 != null && !var3.isEmpty()) {
         String var4 = this.b(var2, var3);
         String var5 = this.c(var2, var3);
         if (var4 != null && !var4.isEmpty() && var5 != null && !var5.isEmpty()) {
            try {
               TrimPattern var6 = Registry.TRIM_PATTERN.get(NamespacedKey.minecraft(var4.toLowerCase()));
               TrimMaterial var7 = Registry.TRIM_MATERIAL.get(NamespacedKey.minecraft(var5.toLowerCase()));
               if (var6 != null && var7 != null) {
                  ArmorTrim var8 = new ArmorTrim(var7, var6);
                  var1.setTrim(var8);
               }
            } catch (Exception var9) {
            }
         }
      }
   }

   private String b(nM var1, String var2) {
      String var3 = this.cTV.b(nN.CPVP, var2);
      if (var1 != null) {
         return switch (var2) {
            case "helmet" -> this.ah(var1.wm(), var3);
            case "chest" -> this.ah(var1.wo(), var3);
            case "legs" -> this.ah(var1.wq(), var3);
            case "boots" -> this.ah(var1.ws(), var3);
            default -> var3;
         };
      } else {
         return var3;
      }
   }

   private String c(nM var1, String var2) {
      String var3 = this.cTV.c(nN.CPVP, var2);
      if (var1 != null) {
         return switch (var2) {
            case "helmet" -> this.ah(var1.wn(), var3);
            case "chest" -> this.ah(var1.wp(), var3);
            case "legs" -> this.ah(var1.wr(), var3);
            case "boots" -> this.ah(var1.wt(), var3);
            default -> var3;
         };
      } else {
         return var3;
      }
   }

   private String ah(String var1, String var2) {
      return var1 != null && !var1.isBlank() ? var1 : var2;
   }

   private ItemStack[] f(ItemStack[] var1) {
      if (var1 == null) {
         return null;
      } else {
         ItemStack[] var2 = new ItemStack[var1.length];

         for (int var3 = 0; var3 < var1.length; var3++) {
            if (var1[var3] != null) {
               var2[var3] = var1[var3].clone();
            }
         }

         return var2;
      }
   }
}
