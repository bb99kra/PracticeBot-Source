package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.trim.TrimMaterial;
import org.bukkit.inventory.meta.trim.TrimPattern;

public class te {
   private final PracticeBotPlugin diy;
   private final nO diz;
   private final sW diA;
   private final Map<UUID, th> diB = new ConcurrentHashMap<>();
   private final Set<UUID> diC = ConcurrentHashMap.newKeySet();
   private static final int diD = 2;
   private static final int diE = 4;
   private static final int diF = 6;
   private static final int diG = 10;
   private static final int diH = 12;
   private static final int diI = 14;
   private static final int diJ = 16;
   private static final int diK = 20;
   private static final int diL = 24;
   private static final int diM = 22;
   private static final int diN = 4;
   private static final int diO = 10;
   private static final int diP = 11;
   private static final int diQ = 12;
   private static final int diR = 13;
   private static final int diS = 14;
   private static final int diT = 15;
   private static final int diU = 16;
   private static final int diV = 19;
   private static final int diW = 20;
   private static final int diX = 21;
   private static final int diY = 22;
   private static final int diZ = 23;
   private static final int dja = 24;
   private static final int djb = 25;
   private static final int djc = 31;
   private static final int djd = 4;
   private static final int dje = 13;
   private static final int djf = 20;
   private static final int djg = 22;
   private static final int djh = 24;
   private static final int dji = 29;
   private static final int djj = 43;
   private static final int djk = 44;
   private static final int djl = 31;
   private static final int djm = 33;
   private static final int djn = 40;
   private static final int djo = 48;
   private static final int djp = 50;
   private static final int djq = 4;
   private static final int djr = 13;
   private static final int djs = 11;
   private static final int djt = 15;
   private static final int dju = 22;
   private static final int djv = 20;
   private static final int djw = 24;
   private static final int djx = 31;
   private static final int djy = 29;
   private static final int djz = 33;
   private static final int djA = 40;
   private static final int djB = 38;
   private static final int djC = 42;
   private static final int djD = 48;
   private static final int djE = 50;

   public te(PracticeBotPlugin var1) {
      this.diy = var1;
      this.diz = var1.Bs();
      this.diA = var1.Bt();
   }

   public void p(Player var1, String var2) {
      try {
         var1.playSound(var1.getLocation(), Sound.valueOf(var2), 0.8F, 1.1F);
      } catch (Exception var4) {
      }
   }

   private void a(Player var1, String var2, float var3, float var4) {
      if (var1 != null && var2 != null && !var2.isBlank()) {
         try {
            var1.playSound(var1.getLocation(), Sound.valueOf(var2), var3, var4);
         } catch (IllegalArgumentException var6) {
         }
      }
   }

   public void b(Player var1, Inventory var2, boolean var3) {
      if (var1 != null && var2 != null) {
         boolean var4 = this.b(var1.getOpenInventory().getTopInventory().getHolder());
         this.b(var1.getUniqueId(), null);
         if (!var3) {
            var1.openInventory(var2);
         } else {
            boolean var5 = var4 ? this.diz.zf() : this.diz.yV();
            if (!var5) {
               var1.openInventory(var2);
               if (var4) {
                  this.aJ(var1);
               } else {
                  this.aG(var1);
               }
            } else {
               ItemStack[] var6 = this.a(var2.getContents());
               ItemStack var7 = var4 ? ti.ae(this.b(this.diz.zk(), Material.BLACK_STAINED_GLASS_PANE)) : null;
               ItemStack[] var8 = new ItemStack[var6.length];
               TreeMap var9 = new TreeMap();

               for (int var10 = 0; var10 < var6.length; var10++) {
                  ItemStack var11 = var6[var10];
                  if (var11 != null && !var11.getType().isAir()) {
                     var8[var10] = var7;
                     int var12 = var4 ? this.d(var10, var6.length, this.diz.zi()) : this.a(var10, var6.length, this.diz.yX());
                     var9.computeIfAbsent(var12, var0 -> new ArrayList<>()).add(var10);
                  } else {
                     var8[var10] = null;
                  }
               }

               var2.setContents(var8);
               var1.openInventory(var2);
               if (var9.isEmpty()) {
                  if (var4) {
                     this.aJ(var1);
                  } else {
                     this.aG(var1);
                  }
               } else {
                  if (var4) {
                     this.aJ(var1);
                  } else {
                     this.a(var1, this.diz.yZ(), this.diz.za(), this.diz.zb());
                  }

                  Object var18 = var4 ? this.b(var9.values(), this.diz.zh()) : new ArrayList(var9.values());
                  ItemStack var19 = ti.ae(this.b(var4 ? this.diz.zj() : this.diz.yY(), Material.LIGHT_GRAY_STAINED_GLASS_PANE));
                  th var20 = new th(var2);
                  this.diB.put(var1.getUniqueId(), var20);
                  long var13 = var4 ? this.diz.zg() : this.diz.yW();
                  int[] var15 = new int[]{0};
                  int[] var16 = new int[]{-1};
                  boolean[] var17 = new boolean[]{false};
                  var20.aOf = this.diy.BD().b(var1, () -> {
                     if (var1.isOnline() && var1.getOpenInventory().getTopInventory() == var2 && this.diB.get(var1.getUniqueId()) == var20) {
                        boolean var12x = false;
                        if (var16[0] >= 0) {
                           for (int var14 : (List)var18.get(var16[0])) {
                              var8[var14] = var6[var14];
                           }

                           var16[0] = -1;
                           var12x = true;
                        }

                        if (var15[0] >= var18.size()) {
                           if (var12x) {
                              this.a(var1, var2, var8);
                           }

                           this.diB.remove(var1.getUniqueId(), var20);
                           if (!var4) {
                              this.a(var1, this.diz.zc(), this.diz.zd(), this.diz.ze());
                           }

                           if (var20.aOf != null) {
                              var20.aOf.cancel();
                           }
                        } else {
                           if (var15[0] == 0 && !var4) {
                              this.aG(var1);
                           }

                           for (int var17x : (List)var18.get(var15[0])) {
                              var8[var17x] = var19;
                           }

                           var16[0] = (int)(var15[0]++);
                           var12x = true;
                           if (var4 && !var17[0] && (double)var15[0] / var18.size() >= this.diz.zr()) {
                              var17[0] = true;
                              this.a(var1, this.diz.zo(), this.diz.zp(), this.diz.zq());
                           }

                           this.a(var1, var2, var8);
                        }
                     } else {
                        this.b(var1.getUniqueId(), var2);
                     }
                  }, () -> this.diB.remove(var1.getUniqueId(), var20), 1L, var13);
               }
            }
         }
      }
   }

   private void a(Player var1, Inventory var2, ItemStack[] var3) {
      var2.setContents(var3);
      var1.updateInventory();
   }

   private void aG(Player var1) {
      this.a(var1, this.diz.yO(), this.diz.yR(), this.diz.yS());
   }

   public void aH(Player var1) {
      this.a(var1, this.diz.yP(), this.diz.yT(), this.diz.yU());
   }

   public void a(Player var1, tg var2) {
      if (var2 != null) {
         this.a(
            var1, this.diz.u(var2.configKey, var2.defaultSound), this.diz.e(var2.configKey, var2.defaultVolume), this.diz.f(var2.configKey, var2.defaultPitch)
         );
      }
   }

   public void aI(Player var1) {
      if (var1 != null) {
         UUID var2 = var1.getUniqueId();
         this.diC.add(var2);
         var1.closeInventory();
         this.diy.BD().c(var1, () -> this.diC.remove(var2));
      }
   }

   public boolean at(UUID var1) {
      return var1 != null && this.diC.remove(var1);
   }

   private void aJ(Player var1) {
      this.a(var1, this.diz.zl(), this.diz.zm(), this.diz.zn());
   }

   public boolean b(Player var1, Inventory var2) {
      if (var1 != null && var2 != null) {
         th var3 = this.diB.get(var1.getUniqueId());
         return var3 != null && var3.djH == var2;
      } else {
         return false;
      }
   }

   public void b(UUID var1, Inventory var2) {
      if (var1 != null) {
         th var3 = this.diB.get(var1);
         if (var3 != null && (var2 == null || var3.djH == var2)) {
            this.diB.remove(var1, var3);
            if (var3.aOf != null) {
               var3.aOf.cancel();
            }
         }
      }
   }

   private ItemStack[] a(ItemStack[] var1) {
      ItemStack[] var2 = new ItemStack[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = var1[var3] == null ? null : var1[var3].clone();
      }

      return var2;
   }

   private List<List<Integer>> b(Collection<List<Integer>> var1, int var2) {
      ArrayList var3 = new ArrayList(var1);
      if (var3.size() <= 1) {
         return var3;
      } else {
         int var4 = Math.max(1, Math.min(var2, var3.size()));
         ArrayList var5 = new ArrayList(var4);

         for (int var6 = 0; var6 < var4; var6++) {
            var5.add(new ArrayList());
         }

         for (int var8 = 0; var8 < var3.size(); var8++) {
            int var7 = Math.min(var4 - 1, var8 * var4 / var3.size());
            ((List)var5.get(var7)).addAll((Collection)var3.get(var8));
         }

         return var5;
      }
   }

   private int al(int var1, int var2) {
      int var3 = Math.max(1, var2 / 9);
      int var4 = var1 / 9;
      int var5 = var1 % 9;
      int var6 = Math.abs(var4 * 2 - (var3 - 1));
      int var7 = Math.abs(var5 * 2 - 8);
      return var6 + var7;
   }

   private int a(int var1, int var2, String var3) {
      String var4 = var3 == null ? "RADIAL" : var3.trim().toUpperCase(Locale.ROOT);
      return "RADIAL".equals(var4) ? this.al(var1, var2) : this.d(var1, var2, var4);
   }

   private int d(int var1, int var2, String var3) {
      int var4 = Math.max(1, var2 / 9);
      int var5 = var1 / 9;
      int var6 = var1 % 9;
      String var7 = var3 == null ? "CENTER_OUT" : var3.trim().toUpperCase(Locale.ROOT);

      return switch (var7) {
         case "CENTER_OUT" -> Math.abs(var6 - 4);
         case "OUTSIDE_IN" -> 4 - Math.abs(var6 - 4);
         case "RIGHT_TO_LEFT" -> 8 - var6;
         case "LEFT_TO_RIGHT" -> var6;
         case "TOP_TO_BOTTOM" -> var5;
         case "BOTTOM_TO_TOP" -> var4 - 1 - var5;
         default -> Math.abs(var6 - 4);
      };
   }

   private Material b(String var1, Material var2) {
      if (var1 != null && !var1.isBlank()) {
         try {
            Material var3 = Material.valueOf(var1.trim().toUpperCase(Locale.ROOT));
            return var3.isItem() && !var3.isAir() ? var3 : var2;
         } catch (IllegalArgumentException var4) {
            return var2;
         }
      } else {
         return var2;
      }
   }

   private boolean b(InventoryHolder var1) {
      return var1 != null && var1.getClass().getName().startsWith("com.sheldera.practicebot.");
   }

   public boolean b(Player var1, tc var2) {
      if (var1 != null && var2 != null && var2.Mv() != null && !var2.Mv().isBlank() && !var1.hasPermission(var2.Mv())) {
         var1.sendMessage(nY.cK("no-permission"));
         return false;
      } else {
         return true;
      }
   }

   public void a(Player var1, tc var2, String var3) {
      String var4 = var2 == null ? null : var2.Mw();
      String var5 = var4 != null && !var4.isBlank() ? var4 : var3;
      if (var5 != null && !var5.isBlank()) {
         float var6 = var4 != null && !var4.isBlank() ? var2.Mx() : 0.8F;
         float var7 = var4 != null && !var4.isBlank() ? var2.My() : 1.1F;
         this.a(var1, var5, var6, var7);
      }
   }

   public void aK(Player var1) {
      this.e(var1, false);
   }

   public void aL(Player var1) {
      this.e(var1, true);
   }

   private void e(Player var1, boolean var2) {
      if (!this.diy.Bf()) {
         var1.sendMessage(this.diy.Bo());
      } else {
         boolean var3 = var2 || var1.hasPermission("practicebot.spawn.normal") || var1.hasPermission(this.diz.yK());
         boolean var4 = var2 || var1.hasPermission("practicebot.spawn.cpvp") || var1.hasPermission(this.diz.yK());
         boolean var5 = var2 || var1.hasPermission("practicebot.spawn.mace") || var1.hasPermission(this.diz.yK());
         boolean var6 = var2 || var1.hasPermission("practicebot.spawn.cart") || var1.hasPermission(this.diz.yK());
         boolean var7 = var2 || var1.hasPermission("practicebot.spawn.uhc") || var1.hasPermission(this.diz.yK());
         sV var8 = this.diA.LO();
         int var9 = var8 != null ? var8.getSize() : 27;
         String var10;
         if (var2) {
            sV var11 = this.diA.LS();
            String var12 = var11 != null && var11.LK() != null
               ? var11.LK().getString("selection-title", "&8&lSelect Bot Trim Profile")
               : "&8&lSelect Bot Trim Profile";
            var10 = wc.cO(var12);
         } else {
            var10 = var8 != null ? var8.getTitle() : "§8§lSelect Bot Type";
         }

         Inventory var19 = Bukkit.createInventory(new to(var2 ? tp.TRIM : tp.SPAWN), var9, var10);
         ItemStack var20 = null;
         if (var8 != null) {
            if (var8.LI()) {
               var20 = var8.LD();
            }
         } else {
            var20 = new ItemStack(Material.GRAY_STAINED_GLASS_PANE);
            ItemMeta var13 = var20.getItemMeta();
            if (var13 != null) {
               var13.setDisplayName(" ");
               var20.setItemMeta(var13);
            }
         }

         if (var20 != null) {
            for (int var21 = 0; var21 < var9; var21++) {
               var19.setItem(var21, var20);
            }
         }

         if (var8 != null) {
            Map var22 = this.a(var3, var4, var5, var6, var7);
            if (var2) {
               String var14 = this.z("click-to-configure-trims", "&eClick to configure trims!");
               var22.put("{normal_click}", var14);
               var22.put("{cpvp_click}", var14);
               var22.put("{mace_click}", var14);
               var22.put("{cart_click}", var14);
               var22.put("{uhc_click}", var14);
            }

            for (tc var15 : var8.LJ().values()) {
               int var16 = var15.Mp();
               if (var16 >= 0 && var16 < var9) {
                  String var17 = this.a(var15.getKey(), var3, var4, var5, var6, var7);
                  ItemStack var18 = var8.a(var15, var17, var22);
                  var19.setItem(var16, var18);
               }
            }
         } else {
            this.a(var19, var3, var4, var5, var6, var7);
         }

         ti.f(var19);
         this.b(var1, var19, true);
      }
   }

   private Map<String, String> a(boolean var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      HashMap var6 = new HashMap();
      var6.put("{normal_name}", var1 ? "§a§lNormal PvP Bot" : "§c§lNormal PvP Bot");
      var6.put("{normal_status}", var1 ? this.z("available", "&aAvailable") : this.z("locked", "&cLocked"));
      var6.put("{normal_permission}", var1 ? this.z("allowed", "&aAllowed") : this.z("no-permission", "&cNo permission"));
      var6.put("{normal_click}", var1 ? this.z("click-to-spawn", "&eClick to spawn!") : this.z("no-permission-action", "&cYou do not have permission."));
      var6.put("{cpvp_name}", var2 ? "§d§lCrystal PvP Bot" : "§c§lCrystal PvP Bot");
      var6.put("{cpvp_status}", var2 ? this.z("available", "&aAvailable") : this.z("locked", "&cLocked"));
      var6.put("{cpvp_permission}", var2 ? this.z("allowed", "&aAllowed") : this.z("no-permission", "&cNo permission"));
      var6.put("{cpvp_click}", var2 ? this.z("click-to-spawn", "&eClick to spawn!") : this.z("no-permission-action", "&cYou do not have permission."));
      var6.put("{mace_name}", var3 ? "§6§lMace PvP Bot" : "§c§lMace PvP Bot");
      var6.put("{mace_status}", var3 ? this.z("available", "&aAvailable") : this.z("locked", "&cLocked"));
      var6.put("{mace_permission}", var3 ? this.z("allowed", "&aAllowed") : this.z("no-permission", "&cNo permission"));
      var6.put("{mace_click}", var3 ? this.z("click-to-spawn", "&eClick to spawn!") : this.z("no-permission-action", "&cYou do not have permission."));
      var6.put("{cart_name}", var4 ? "§c§lCart PvP Bot" : "§c§lCart PvP Bot");
      var6.put("{cart_status}", var4 ? this.z("available", "&aAvailable") : this.z("locked", "&cLocked"));
      var6.put("{cart_permission}", var4 ? this.z("allowed", "&aAllowed") : this.z("no-permission", "&cNo permission"));
      var6.put("{cart_click}", var4 ? this.z("click-to-spawn", "&eClick to spawn!") : this.z("no-permission-action", "&cYou do not have permission."));
      var6.put("{uhc_name}", var5 ? "§b§lUHC Bot" : "§c§lUHC Bot");
      var6.put("{uhc_status}", var5 ? this.z("available", "&aAvailable") : this.z("locked", "&cLocked"));
      var6.put("{uhc_permission}", var5 ? this.z("allowed", "&aAllowed") : this.z("no-permission", "&cNo permission"));
      var6.put("{uhc_click}", var5 ? this.z("click-to-spawn", "&eClick to spawn!") : this.z("no-permission-action", "&cYou do not have permission."));
      return var6;
   }

   private String a(String var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6) {
      return switch (var1) {
         case "normal_bot", "normal" -> var2 ? "available" : "locked";
         case "cpvp_bot", "cpvp" -> var3 ? "available" : "locked";
         case "mace_bot", "mace" -> var4 ? "available" : "locked";
         case "cart_bot", "cart" -> var5 ? "available" : "locked";
         case "uhc_bot", "uhc" -> var6 ? "available" : "locked";
         default -> null;
      };
   }

   private void a(Inventory var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6) {
      if (var2) {
         ItemStack var7 = new ItemStack(Material.IRON_SWORD);
         ItemMeta var8 = var7.getItemMeta();
         if (var8 != null) {
            var8.setDisplayName("§a§lNormal PvP Bot");
            var8.setLore(
               Arrays.asList(
                  "§7A practice bot for standard PvP combat.",
                  " ",
                  "§7Features:",
                  "§8• §fStrafe, W-Tap, S-Tap mechanics",
                  "§8• §fCritical hits & Shield breaking",
                  "§8• §fCustomizable aggression levels",
                  " ",
                  "§eClick to spawn!"
               )
            );
            var8.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
            var7.setItemMeta(var8);
         }

         this.a(var1, 11, var7);
      } else {
         this.a(var1, 11, this.ez("§c§lNormal PvP Bot"));
      }

      if (var4) {
         ItemStack var9 = new ItemStack(Material.MACE);
         ItemMeta var14 = var9.getItemMeta();
         if (var14 != null) {
            var14.setDisplayName("§6§lMace PvP Bot");
            var14.setLore(
               Arrays.asList(
                  "§7A practice bot for Mace PvP combat.",
                  " ",
                  "§7Features:",
                  "§8• §fWind charge pop and pearl angles",
                  "§8• §fDensity/Wind Burst and Breach swaps",
                  "§8• §fElytra dive and recovery logic",
                  " ",
                  "§eClick to spawn!"
               )
            );
            var9.setItemMeta(var14);
         }

         this.a(var1, 13, var9);
      } else {
         this.a(var1, 13, this.ez("§c§lMace PvP Bot"));
      }

      if (var3) {
         ItemStack var10 = new ItemStack(Material.END_CRYSTAL);
         ItemMeta var15 = var10.getItemMeta();
         if (var15 != null) {
            var15.setDisplayName("§d§lCrystal PvP Bot");
            var15.setLore(
               Arrays.asList(
                  "§7A practice bot for Crystal PvP combat.",
                  " ",
                  "§7Features:",
                  "§8• §fCrystal placement & breaking",
                  "§8• §fObsidian placement strategies",
                  "§8• §fPearl & Mace combat",
                  "§8• §fMultiple skill levels",
                  " ",
                  "§eClick to spawn!"
               )
            );
            var10.setItemMeta(var15);
         }

         this.a(var1, 15, var10);
      } else {
         this.a(var1, 15, this.ez("§c§lCrystal PvP Bot"));
      }

      if (var5) {
         ItemStack var11 = new ItemStack(Material.TNT_MINECART);
         ItemMeta var16 = var11.getItemMeta();
         if (var16 != null) {
            var16.setDisplayName("§c§lCart PvP Bot");
            var16.setLore(
               Arrays.asList(
                  "§7A practice bot for Cart PvP combat.",
                  " ",
                  "§7Features:",
                  "§8• §fTNT minecart traps & rail setups",
                  "§8• §fTimed flint-and-steel ignitions",
                  "§8• §fTotem management & blast dodging",
                  " ",
                  "§eClick to spawn!"
               )
            );
            var11.setItemMeta(var16);
         }

         this.a(var1, 10, var11);
      } else {
         this.a(var1, 10, this.ez("§c§lCart PvP Bot"));
      }

      if (var6) {
         ItemStack var12 = new ItemStack(Material.GOLDEN_APPLE);
         ItemMeta var17 = var12.getItemMeta();
         if (var17 != null) {
            var17.setDisplayName("§b§lUHC Bot");
            var17.setLore(
               Arrays.asList(
                  "§7A practice bot for UHC combat.",
                  " ",
                  "§7Features:",
                  "§8• §fPredictive bow & crossbow shots",
                  "§8• §fCobweb, lava & water bucket plays",
                  "§8• §fShield play & axe disables",
                  " ",
                  "§eClick to spawn!"
               )
            );
            var12.setItemMeta(var17);
         }

         this.a(var1, 16, var12);
      } else {
         this.a(var1, 16, this.ez("§c§lUHC Bot"));
      }

      ItemStack var13 = new ItemStack(Material.BARRIER);
      ItemMeta var18 = var13.getItemMeta();
      if (var18 != null) {
         var18.setDisplayName("§c§lClose");
         var13.setItemMeta(var18);
      }

      this.a(var1, 22, var13);
   }

   private void a(Inventory var1, int var2, ItemStack var3) {
      if (var2 >= 0 && var2 < var1.getSize()) {
         var1.setItem(var2, var3);
      }
   }

   private ItemStack ez(String var1) {
      ItemStack var2 = new ItemStack(Material.BARRIER);
      ItemMeta var3 = var2.getItemMeta();
      if (var3 != null) {
         var3.setDisplayName(var1);
         var3.setLore(Arrays.asList("§7You don't have permission", "§7to spawn this bot type."));
         var2.setItemMeta(var3);
      }

      return var2;
   }

   public void b(Player var1, ud var2, nM var3) {
      this.a(var1, var2, var3, true);
   }

   public void a(Player var1, ud var2, nM var3, boolean var4) {
      if (!this.diy.Bf()) {
         var1.sendMessage(this.diy.Bo());
      } else {
         sV var5 = this.diA.LP();
         int var6 = var5 != null ? var5.getSize() : 27;
         String var7 = var5 != null ? var5.getTitle() : this.diz.yL();
         Inventory var8 = Bukkit.createInventory(new tm(var2.mY()), var6, var7);
         ItemStack var9 = null;
         if (var5 != null) {
            if (var5.LI()) {
               var9 = var5.LD();
            }
         } else {
            var9 = new ItemStack(Material.GRAY_STAINED_GLASS_PANE);
            ItemMeta var10 = var9.getItemMeta();
            if (var10 != null) {
               var10.setDisplayName(" ");
               var9.setItemMeta(var10);
            }
         }

         if (var9 != null) {
            for (int var18 = 0; var18 < var6; var18++) {
               var8.setItem(var18, var9);
            }
         }

         HashMap var19 = new HashMap();
         var19.put("{player_name}", var1.getName());
         var19.put("{look_status}", this.Z(var3.tN()));
         var19.put("{pvp_status}", this.Z(var3.tO()));
         var19.put("{follow_status}", this.Z(var3.tX()));
         var19.put("{random_status}", this.Z(var3.tY()));
         var19.put("{shield_status}", this.Z(var3.tZ()));
         var19.put("{use_shield_status}", this.Z(var3.ua()));
         var19.put("{shield_unbreakable_status}", this.Z(var3.uj()));
         var19.put("{resistance_status}", this.Z(var3.ub()));
         var19.put("{shield_hand}", var3.ue() ? "§6Main Hand" : "§7Off Hand");
         if (var5 != null) {
            for (tc var12 : var5.LJ().values()) {
               int var13 = var12.Mp();
               if (var13 >= 0 && var13 < var6) {
                  String var14 = var12.getKey();
                  HashMap var15 = new HashMap(var19);
                  String var16 = this.b(var14, var3);
                  var15.put("{status}", var16);
                  ItemStack var17 = var5.a(var12, this.c(var14, var3), var15);
                  var8.setItem(var13, var17);
               }
            }
         } else {
            this.a(var8, var1, var3);
         }

         ti.f(var8);
         this.b(var1, var8, var4);
      }
   }

   private String b(String var1, nM var2) {
      return switch (var1) {
         case "look" -> this.Z(var2.tN());
         case "resistance" -> this.Z(var2.ub());
         case "pvp_settings" -> var2.tO() ? this.z("on-parenthesized", "&a(ON)") : this.z("off-parenthesized", "&c(OFF)");
         case "follow" -> this.Z(var2.tX());
         case "random" -> this.Z(var2.tY());
         case "hold_shield" -> !var2.tZ() ? this.z("off", "&cOFF") : (var2.ue() ? this.z("main-hand-upper", "&6MAIN HAND") : this.z("on", "&aON"));
         case "use_shield" -> this.Z(var2.ua());
         default -> "";
      };
   }

   private String c(String var1, nM var2) {
      return switch (var1) {
         case "look" -> C(var2.tN());
         case "resistance" -> C(var2.ub());
         case "pvp_settings" -> C(var2.tO());
         case "follow" -> C(var2.tX());
         case "random" -> C(var2.tY());
         case "use_shield" -> C(var2.ua());
         case "hold_shield" -> !var2.tZ() ? "disabled" : (var2.ue() ? "main_hand" : "off_hand");
         default -> null;
      };
   }

   public void c(Player var1, ud var2, nM var3) {
      this.b(var1, var2, var3, true);
   }

   public void b(Player var1, ud var2, nM var3, boolean var4) {
      if (!this.diy.Bf()) {
         var1.sendMessage(this.diy.Bo());
      } else {
         sV var5 = this.diA.LQ();
         int var6 = var5 != null ? var5.getSize() : 36;
         String var7 = var5 != null ? var5.getTitle() : "§c§lPvP Combat Settings";
         Inventory var8 = Bukkit.createInventory(new tn(var2.mY()), var6, var7);
         ItemStack var9 = null;
         if (var5 != null) {
            if (var5.LI()) {
               var9 = var5.LD();
            }
         } else {
            var9 = new ItemStack(Material.BLACK_STAINED_GLASS_PANE);
            ItemMeta var10 = var9.getItemMeta();
            if (var10 != null) {
               var10.setDisplayName(" ");
               var9.setItemMeta(var10);
            }
         }

         if (var9 != null) {
            for (int var21 = 0; var21 < var6; var21++) {
               var8.setItem(var21, var9);
            }
         }

         HashMap var22 = new HashMap();
         var22.put("{pvp_status}", this.Z(var3.tO()));
         var22.put("{strafe_status}", this.Z(var3.wu()));
         var22.put("{wtap_status}", this.Z(var3.wv()));
         var22.put("{stap_status}", this.Z(var3.ww()));
         var22.put("{crit_status}", this.Z(var3.wx()));
         var22.put("{shield_breaker_status}", this.Z(var3.wy()));
         var22.put("{retreat_status}", this.Z(var3.wz()));
         var22.put("{gapple_status}", this.Z(var3.wA()));
         var22.put("{gapple_hearts}", String.format(Locale.US, "%.1f", var3.wC()));
         var22.put("{potion_mode}", this.y(var3));
         var22.put("{strength_potion_status}", this.Z(var3.wE()));
         var22.put("{speed_potion_status}", this.Z(var3.wF()));
         var22.put("{fire_potion_status}", this.Z(var3.wG()));
         if (var5 != null) {
            for (tc var12 : var5.LJ().values()) {
               int var13 = var12.Mp();
               if (var13 >= 0 && var13 < var6) {
                  String var14 = var12.getKey();
                  HashMap var15 = new HashMap(var22);
                  String var16 = "§7";
                  String var17 = "";
                  String var18 = "";
                  switch (var14) {
                     case "pvp_enabled":
                        var16 = var3.tO() ? "§a" : "§c";
                        var17 = this.Z(var3.tO());
                        break;
                     case "strafe":
                        var16 = var3.wu() ? "§a" : "§c";
                        var17 = this.Z(var3.wu());
                        break;
                     case "wtap":
                        var16 = var3.wv() ? "§a" : "§c";
                        var17 = this.Z(var3.wv());
                        break;
                     case "stap":
                        var16 = var3.ww() ? "§a" : "§c";
                        var17 = this.Z(var3.ww());
                        break;
                     case "crits":
                        var16 = var3.wx() ? "§a" : "§c";
                        var17 = this.Z(var3.wx());
                        break;
                     case "shield_breaker":
                        var16 = var3.wy() ? "§a" : "§c";
                        var17 = this.Z(var3.wy());
                        break;
                     case "retreat":
                        var16 = var3.wz() ? "§a" : "§c";
                        var17 = this.Z(var3.wz());
                        break;
                     case "gapple_enabled":
                        var16 = var3.wA() ? "§a" : "§c";
                        var17 = this.Z(var3.wA());
                        break;
                     case "gapple_health":
                        var18 = String.format(Locale.US, "%.1f", var3.wC());
                        break;
                     case "potion_effects":
                        var16 = var3.wD() == 0 ? "§c" : "§a";
                        var18 = this.y(var3);
                        break;
                     case "potion_strength":
                        var16 = var3.wE() ? "§a" : "§c";
                        var17 = this.Z(var3.wE());
                        break;
                     case "potion_speed":
                        var16 = var3.wF() ? "§a" : "§c";
                        var17 = this.Z(var3.wF());
                        break;
                     case "potion_fire_resistance":
                        var16 = var3.wG() ? "§a" : "§c";
                        var17 = this.Z(var3.wG());
                        break;
                     case "reach":
                        var18 = switch (var3.wL()) {
                           case 0 -> "§72.0";
                           case 1 -> "§f3.0";
                           case 2 -> "§e3.5";
                           default -> "§c4.0";
                        };
                        break;
                     case "crit_chance":
                        var18 = switch (var3.wN()) {
                           case 0 -> "§a25%";
                           case 1 -> "§e50%";
                           case 2 -> "§675%";
                           default -> "§c100%";
                        };
                        break;
                     case "crit_speed":
                        var18 = switch (var3.wO()) {
                           case 0 -> "§a" + this.z("pvp.slow", "Slow");
                           case 1 -> "§e" + this.z("pvp.normal", "Normal");
                           default -> "§c" + this.z("pvp.fast", "Fast");
                        };
                        break;
                     case "aggro":
                        var18 = switch (var3.wM()) {
                           case 0 -> "§a" + this.z("pvp.low", "Low");
                           case 1 -> "§e" + this.z("pvp.medium", "Medium");
                           default -> "§c" + this.z("pvp.high", "High");
                        };
                  }

                  var15.put("{color}", var16);
                  var15.put("{status}", var17);
                  var15.put("{value}", var18);
                  ItemStack var19 = var5.a(var12, this.d(var14, var3), var15);
                  var8.setItem(var13, var19);
               }
            }
         } else {
            this.a(var8, var3);
         }

         ti.f(var8);
         this.b(var1, var8, var4);
      }
   }

   private String d(String var1, nM var2) {
      return switch (var1) {
         case "pvp_enabled" -> C(var2.tO());
         case "strafe" -> C(var2.wu());
         case "wtap" -> C(var2.wv());
         case "stap" -> C(var2.ww());
         case "crits" -> C(var2.wx());
         case "shield_breaker" -> C(var2.wy());
         case "retreat" -> C(var2.wz());
         case "gapple_enabled" -> C(var2.wA());
         case "potion_effects" -> {
            switch (var2.wD()) {
               case 0:
                  yield "disabled";
               case 1:
                  yield "strength";
               case 2:
                  yield "strength_speed";
               default:
                  yield "all";
            }
         }
         case "potion_strength" -> C(var2.wE());
         case "potion_speed" -> C(var2.wF());
         case "potion_fire_resistance" -> C(var2.wG());
         case "reach" -> "level_" + Math.max(0, Math.min(3, var2.wL()));
         case "crit_chance" -> "level_" + Math.max(0, Math.min(3, var2.wN()));
         case "crit_speed" -> {
            switch (var2.wO()) {
               case 0:
                  yield "slow";
               case 1:
                  yield "normal";
               default:
                  yield "fast";
            }
         }
         case "aggro" -> {
            switch (var2.wM()) {
               case 0:
                  yield "low";
               case 1:
                  yield "medium";
               default:
                  yield "high";
            }
         }
         default -> null;
      };
   }

   private static String C(boolean var0) {
      return var0 ? "enabled" : "disabled";
   }

   public void d(Player var1, ud var2, nM var3) {
      this.c(var1, var2, var3, true);
   }

   public void c(Player var1, ud var2, nM var3, boolean var4) {
      if (!this.diy.Bf()) {
         var1.sendMessage(this.diy.Bo());
      } else {
         sV var5 = this.diA.LR();
         boolean var6 = var3.uu();
         boolean var7 = this.x(var3);
         boolean var8 = !var7 && "totem".equalsIgnoreCase(var3.wi()) && var3.wj() > 0;
         int var9 = var5 != null ? var5.getSize() : 54;
         String var10 = var5 != null ? var5.getTitle() : this.diz.yM();
         tl var11 = new tl(var2.mY());
         Inventory var12 = Bukkit.createInventory(var11, var9, var10);
         ItemStack var13 = null;
         if (var5 != null) {
            if (var5.LI()) {
               var13 = var5.LD();
            }
         } else {
            var13 = new ItemStack(Material.BLACK_STAINED_GLASS_PANE);
            ItemMeta var14 = var13.getItemMeta();
            if (var14 != null) {
               var14.setDisplayName(" ");
               var13.setItemMeta(var14);
            }
         }

         if (var13 != null) {
            for (int var48 = 0; var48 < var9; var48++) {
               var12.setItem(var48, var13);
            }
         }

         boolean var49 = !var6 && var3.vY().equals("netherite");
         boolean var15 = !var6 && var3.wf().equals("netherite");
         String var16 = var6 ? this.eB(var3.wb()) : this.eA(var3.wb());
         String var17 = var6 ? this.eB(var3.wc()) : this.eA(var3.wc());
         String var18 = var6 ? this.eB(var3.wd()) : this.eA(var3.wd());
         String var19 = var6 ? this.eB(var3.we()) : this.eA(var3.we());
         String var20 = var6 ? this.eC(var3.vZ()) : (var49 ? this.z("netherite", "&5Netherite") : this.z("diamond", "&bDiamond"));
         String var21 = var6 ? this.eC(var3.wa()) : (var49 ? this.z("netherite", "&5Netherite") : this.z("diamond", "&bDiamond"));
         String var22 = var6 ? this.eC(var3.wf()) : (var15 ? this.z("netherite", "&5Netherite") : this.z("diamond", "&bDiamond"));
         String var23 = var6 ? this.eC(var3.wg()) : (var49 ? this.z("netherite", "&5Netherite") : this.z("diamond", "&bDiamond"));
         HashMap var24 = new HashMap();
         var24.put("{armor_type}", var6 ? this.t(var3) : (var49 ? this.z("netherite", "&5Netherite") : this.z("diamond", "&bDiamond")));
         var24.put("{helmet_enchant}", var16);
         var24.put("{helmet_material}", var20);
         var24.put("{chestplate_enchant}", var17);
         var24.put("{chestplate_material}", var21);
         var24.put("{leggings_material}", var22);
         var24.put("{leggings_enchant}", var18);
         var24.put(
            "{leggings_info}",
            var6 ? var22 + " §7(" + var18 + "§7)" : (var15 ? this.z("netherite", "&5Netherite") : this.z("diamond", "&bDiamond")) + " §7(" + var18 + "§7)"
         );
         var24.put("{boots_enchant}", var19);
         var24.put("{boots_material}", var23);
         String var25 = var6
            ? this.diy.BE().Cn().l(this.u(var3).getType())
            : (var3.wl() != null ? this.diy.BE().Cn().l(var3.wl().getType()) : this.z("netherite-sword", "Netherite Sword"));
         var24.put("{mainhand_type}", var25);
         var24.put("{mainhand_item}", var25);
         var24.put("{mainhand_name}", "§f" + var25);
         var24.put("{totem_count}", String.valueOf(var3.wj()));
         var24.put("{offhand_count}", String.valueOf(var7 ? 1 : var3.wj()));
         var24.put("{offhand_type}", var7 ? this.z("shield", "Shield") : (var8 ? this.z("totem-of-undying", "Totem of Undying") : this.z("none-plain", "None")));
         var24.put("{offhand_amount}", String.valueOf(var7 ? 1 : var3.wj()));
         var24.put("{mace_elytra_unbreaking}", var3.uw() ? this.z("unbreaking-iii", "&aUnbreaking III") : this.z("none", "&cNone"));
         Player var26 = var2.nv() && var2.jw() instanceof Player var27 ? var27 : null;
         var24.put("{uhc_arrows}", String.valueOf(this.q(var26, Material.ARROW)));
         var24.put("{uhc_gapples}", String.valueOf(this.q(var26, Material.GOLDEN_APPLE)));
         var24.put("{uhc_webs}", String.valueOf(this.q(var26, Material.COBWEB)));
         var24.put("{uhc_lava}", String.valueOf(this.q(var26, Material.LAVA_BUCKET)));
         var24.put("{uhc_water}", String.valueOf(this.q(var26, Material.WATER_BUCKET)));
         var24.put("{uhc_blocks}", String.valueOf(this.q(var26, Material.OAK_PLANKS)));
         String var50 = var6 ? "uhc" : (var3.us() ? "mace" : (var3.ut() ? "cart" : "normal"));

         String var51 = switch (var50) {
            case "uhc" -> "&7UHC: Left = enchant, Right = material";
            case "mace" -> "&7Mace armor supports Protection or no enchant.";
            case "cart" -> "&7Cart armor supports three enchant profiles.";
            default -> "&7Armor pieces toggle protection type.";
         };

         String var29 = switch (var50) {
            case "uhc" -> "&eLeft-click &7to cycle enchant";
            case "mace", "cart" -> "&eClick &7to cycle enchant";
            default -> "&eClick &7to toggle enchant";
         };

         String var52 = switch (var50) {
            case "uhc" -> "&7None → Protection I → II → III → IV";
            case "mace" -> "&7Protection IV → None";
            case "cart" -> "&7Protection IV → Blast Protection IV → None";
            default -> "&7Protection IV ↔ Blast Protection IV";
         };
         String var53 = var6 ? "&7Iron ↔ Diamond" : "&7Netherite ↔ Diamond";
         boolean var54 = "normal".equals(var50) && var7;
         String var33 = var54 ? "shield-offhand-" : "offhand-";
         var24.put("{equipment_mode_hint}", this.a(var5, var50, "equipment-mode-hint", var51, var24));
         var24.put("{armor_primary_action}", this.a(var5, var50, "armor-primary-action", var29, var24));
         var24.put("{armor_primary_cycle}", this.a(var5, var50, "armor-primary-cycle", var52, var24));
         var24.put("{armor_secondary_action}", this.a(var5, var50, "armor-secondary-action", var6 ? "&eRight-click &7to toggle material" : "", var24));
         var24.put("{armor_secondary_cycle}", this.a(var5, var50, "armor-secondary-cycle", var6 ? "&7Iron ↔ Diamond" : "", var24));
         var24.put("{armor_material_cycle}", this.a(var5, var50, "armor-material-cycle", var53, var24));
         var24.put("{leggings_material_cycle}", this.a(var5, var50, "leggings-material-cycle", var53, var24));
         var24.put("{offhand_summary}", this.a(var5, var50, var33 + "summary", var7 ? "&fShield" : "&e{totem_count} &7Totem(s)", var24));
         var24.put("{offhand_title}", this.a(var5, var50, var33 + "title", var7 ? "&6&lOff Hand - Shield" : "&6&lOff Hand - Totems", var24));
         var24.put("{offhand_current}", this.a(var5, var50, var33 + "current", var7 ? "&7Current: &fShield" : "&7Totem Count: &e{totem_count}", var24));
         var24.put(
            "{offhand_action}",
            this.a(
               var5,
               var50,
               var33 + "action",
               var6
                  ? "&8Locked by the UHC equipment profile."
                  : (var54 ? "&eShift + Left-click &7to equip a totem" : "&eClick &7to cycle, &eShift + Left-click &7for shield"),
               var24
            )
         );
         var24.put("{offhand_cycle}", this.a(var5, var50, var33 + "cycle", var7 ? "" : "&72 → 4 → 8 → 16 → 32 → 64 → 99", var24));
         var24.put(
            "{resource_summary}", this.a(var5, var50, "resource-summary", var6 ? "&7Resources: &f{uhc_arrows} arrows, &e{uhc_gapples} gapples" : "", var24)
         );
         var24.put(
            "{utility_summary}",
            this.a(var5, var50, "utility-summary", var6 ? "&7Utility: &f{uhc_webs} webs, &6{uhc_lava} lava, &9{uhc_water} water" : "", var24)
         );
         var24.put("{restore_kit_name}", var6 ? "UHC Kit" : "Cart Inventory");
         if (var5 != null) {
            HashSet var34 = new HashSet();

            for (tc var36 : var5.LJ().values()) {
               String var37 = var36.getKey();
               if (!var37.equals("crystal_pvp")
                  && (!var37.equals("mace_elytra") || var3.us())
                  && (!var37.equals("restore_kit") || var6 || var3.ut())
                  && !var37.equals("uhc_restore_kit")
                  && !var37.equals("cart_restore_kit")) {
                  int var38 = var36.Mp();
                  if (var38 >= 0 && var38 < var9 && var34.add(var38)) {
                     HashMap var39 = new HashMap(var24);
                     String var60;
                     if ("offhand".equals(var37)) {
                        var60 = var7 ? "shield" : (var8 ? "totem" : "empty");
                     } else {
                        switch (var37) {
                           case "helmet":
                           case "chestplate":
                           case "boots":
                           case "leggings":
                           case "armor_toggle":
                           case "leggings_material":
                           case "mainhand":
                              var60 = "runtime";
                              break;
                           default:
                              var60 = null;
                        }
                     }

                     String var40 = var60;
                     ItemStack var41 = var5.a(var36, var40, var39);
                     td var56 = var36.eu(var40);
                     boolean var43 = var56 != null && var56.Mq() != null;
                     boolean var44 = var56 != null && var56.MF() != null;
                     switch (var37) {
                        case "helmet":
                           a(var41, var43, var6 ? this.aj(var3.vZ(), "HELMET") : (var49 ? Material.NETHERITE_HELMET : Material.DIAMOND_HELMET));
                           break;
                        case "chestplate":
                           a(var41, var43, var6 ? this.aj(var3.wa(), "CHESTPLATE") : (var49 ? Material.NETHERITE_CHESTPLATE : Material.DIAMOND_CHESTPLATE));
                           break;
                        case "boots":
                           a(var41, var43, var6 ? this.aj(var3.wg(), "BOOTS") : (var49 ? Material.NETHERITE_BOOTS : Material.DIAMOND_BOOTS));
                           break;
                        case "leggings":
                           a(var41, var43, var6 ? this.aj(var3.wf(), "LEGGINGS") : (var15 ? Material.NETHERITE_LEGGINGS : Material.DIAMOND_LEGGINGS));
                           break;
                        case "armor_toggle":
                           a(var41, var43, var6 ? this.eD(var3.wa()) : (var49 ? Material.NETHERITE_INGOT : Material.DIAMOND));
                           break;
                        case "leggings_material":
                           a(var41, var43, var6 ? this.eD(var3.wf()) : (var15 ? Material.NETHERITE_INGOT : Material.DIAMOND));
                           break;
                        case "mainhand":
                           Material var47 = var6 ? this.u(var3).getType() : (var3.wl() != null ? var3.wl().getType() : Material.NETHERITE_SWORD);
                           a(var41, var43, var47);
                           break;
                        case "offhand":
                           if (var7) {
                              a(var41, var43, Material.SHIELD);
                              if (!var44) {
                                 var41.setAmount(1);
                              }
                           } else if (!var8) {
                              a(var41, var43, Material.BARRIER);
                              if (!var44) {
                                 var41.setAmount(1);
                              }
                           } else {
                              a(var41, var43, Material.TOTEM_OF_UNDYING);
                              if (!var44) {
                                 var41.setAmount(Math.min(64, var3.wj()));
                              }
                           }
                     }

                     var12.setItem(var38, var41);
                  }
               }
            }
         } else {
            this.a(var12, var3, var26);
         }

         ti.f(var12);
         this.b(var1, var12, var4);
         qU var55 = this.diy.Bw();
         if (var55 != null) {
            var55.b(var1.getUniqueId(), var2.mY());
         }

         if (var3.us() && this.diy.By() != null) {
            this.diy.By().b(var1.getUniqueId(), var2.mY());
         }

         if (var3.ut() && this.diy.BA() != null) {
            this.diy.BA().b(var1.getUniqueId(), var2.mY());
         }

         if (var3.uu() && this.diy.BC() != null) {
            this.diy.BC().b(var1.getUniqueId(), var2.mY());
         }
      }
   }

   private static void a(ItemStack var0, boolean var1, Material var2) {
      if (!var1 && var2 != null && var2.isItem()) {
         var0.setType(var2);
      }
   }

   private String eA(String var1) {
      if (var1 == null) {
         return this.z("protection-iv", "&aProtection IV");
      } else {
         return switch (var1) {
            case "blast_protection" -> this.z("blast-protection-iv", "&6Blast Protection IV");
            case "fire_protection" -> this.z("fire-protection-iv", "&cFire Protection IV");
            case "projectile_protection" -> this.z("projectile-protection-iv", "&bProjectile Protection IV");
            case "none" -> this.z("none", "&cNone");
            default -> this.z("protection-iv", "&aProtection IV");
         };
      }
   }

   private void a(ItemStack var1, String var2, Map<String, String> var3) {
      if (var1 != null && var2 != null) {
         ItemMeta var4 = var1.getItemMeta();
         if (var4 != null) {
            List var5;
            switch (var2) {
               case "info":
                  var5 = Arrays.asList(
                     "§7Modern UHC equipment profile",
                     " ",
                     "§7Helmet: " + var3.getOrDefault("{helmet_material}", "§bDiamond") + " §7/ " + var3.getOrDefault("{helmet_enchant}", "§aProtection III"),
                     "§7Chestplate: "
                        + var3.getOrDefault("{chestplate_material}", "§bDiamond")
                        + " §7/ "
                        + var3.getOrDefault("{chestplate_enchant}", "§aProtection III"),
                     "§7Leggings: "
                        + var3.getOrDefault("{leggings_material}", "§bDiamond")
                        + " §7/ "
                        + var3.getOrDefault("{leggings_enchant}", "§aProtection III"),
                     "§7Boots: " + var3.getOrDefault("{boots_material}", "§bDiamond") + " §7/ " + var3.getOrDefault("{boots_enchant}", "§aProtection III"),
                     "§7Main Hand: §f" + var3.getOrDefault("{mainhand_type}", "Diamond Sword"),
                     "§7Off Hand: §fShield",
                     " ",
                     "§7Resources: §f" + var3.getOrDefault("{uhc_arrows}", "0") + " arrows, §e" + var3.getOrDefault("{uhc_gapples}", "0") + " gapples",
                     "§7Utility: §f"
                        + var3.getOrDefault("{uhc_webs}", "0")
                        + " webs, §6"
                        + var3.getOrDefault("{uhc_lava}", "0")
                        + " lava, §9"
                        + var3.getOrDefault("{uhc_water}", "0")
                        + " water",
                     "§7Blocks: §f" + var3.getOrDefault("{uhc_blocks}", "0") + " oak planks",
                     " ",
                     "§8Shield and utility slots remain mode-controlled."
                  );
                  break;
               case "helmet":
                  var5 = this.ai((String)var3.get("{helmet_material}"), (String)var3.get("{helmet_enchant}"));
                  break;
               case "chestplate":
                  var5 = this.ai((String)var3.get("{chestplate_material}"), (String)var3.get("{chestplate_enchant}"));
                  break;
               case "leggings":
                  var5 = this.ai((String)var3.get("{leggings_material}"), (String)var3.get("{leggings_enchant}"));
                  break;
               case "boots":
                  var5 = this.ai((String)var3.get("{boots_material}"), (String)var3.get("{boots_enchant}"));
                  break;
               case "armor_toggle":
                  var5 = Arrays.asList(
                     "§7Helmet/Chest/Boots: " + var3.getOrDefault("{armor_type}", "§bDiamond"),
                     " ",
                     "§eClick §7to toggle these three pieces",
                     "§7Iron ↔ Diamond"
                  );
                  break;
               case "leggings_material":
                  var5 = Arrays.asList(
                     "§7Current: " + var3.getOrDefault("{leggings_material}", "§bDiamond"), " ", "§eClick §7to toggle material", "§7Iron ↔ Diamond"
                  );
                  break;
               case "mainhand":
                  var5 = Arrays.asList(
                     "§7Current: §f" + var3.getOrDefault("{mainhand_type}", "Diamond Sword"),
                     " ",
                     "§eClick with a sword to replace",
                     "§7Uses your cursor, selected hotbar slot",
                     "§7or currently held sword."
                  );
                  break;
               case "offhand":
                  var4.setDisplayName("§6§lOff Hand - Shield");
                  var5 = Arrays.asList("§7Current: §fShield", " ", "§8Locked by the UHC equipment profile.");
                  break;
               default:
                  return;
            }

            var4.setLore(var5);
            var1.setItemMeta(var4);
         }
      }
   }

   private List<String> ai(String var1, String var2) {
      return Arrays.asList(
         "§7Material: " + (var1 == null ? "§bDiamond" : var1),
         "§7Enchant: " + (var2 == null ? "§aProtection III" : var2),
         " ",
         "§eLeft-click §7to cycle enchant",
         "§7None → Protection I → II → III → IV",
         "§eRight-click §7to toggle material",
         "§7Iron ↔ Diamond"
      );
   }

   private String eB(String var1) {
      int var2 = vm.fs(var1);

      return switch (var2) {
         case 1 -> "§aProtection I";
         case 2 -> "§aProtection II";
         case 3 -> "§aProtection III";
         case 4 -> "§aProtection IV";
         default -> "§cNo Enchant";
      };
   }

   private String eC(String var1) {
      return "iron".equals(vm.fv(var1)) ? "§fIron" : "§bDiamond";
   }

   private String t(nM var1) {
      String var2 = vm.fv(var1.vZ());
      String var3 = vm.fv(var1.wa());
      String var4 = vm.fv(var1.wg());
      return var2.equals(var3) && var3.equals(var4) ? this.eC(var3) : "§eMixed";
   }

   private Material aj(String var1, String var2) {
      return this.diy.BE().Cn().aa(vm.fv(var1), var2);
   }

   private Material eD(String var1) {
      return "iron".equals(vm.fv(var1)) ? Material.IRON_INGOT : Material.DIAMOND;
   }

   private ItemStack u(nM var1) {
      ItemStack var2 = var1 == null ? null : var1.wl();
      return var2 != null && this.diy.BE().Cn().k(var2.getType()) ? var2 : this.diy.BE().Cn().Ca();
   }

   public void aM(Player var1) {
      this.aL(var1);
   }

   public void e(Player var1, nN var2) {
      if (!this.diy.Bf()) {
         var1.sendMessage(this.diy.Bo());
      } else {
         nN var3 = var2 != null && var2 != nN.DUMMY ? var2 : nN.NORMAL;
         sV var4 = this.diA.LS();
         int var5 = var4 != null ? var4.getSize() : 54;
         String var6 = var4 != null ? var4.getTitle() : this.diz.yN();
         var6 = var6.replace("{bot_type}", this.j(var3));
         Inventory var7 = Bukkit.createInventory(new tk(var3), var5, var6);
         ItemStack var8 = null;
         if (var4 != null) {
            if (var4.LI()) {
               var8 = var4.LD();
            }
         } else {
            var8 = new ItemStack(Material.GRAY_STAINED_GLASS_PANE);
            ItemMeta var9 = var8.getItemMeta();
            if (var9 != null) {
               var9.setDisplayName(" ");
               var8.setItemMeta(var9);
            }
         }

         if (var8 != null) {
            for (int var11 = 0; var11 < var5; var11++) {
               var7.setItem(var11, var8);
            }
         }

         this.a(var7, var3);
         ti.f(var7);
         this.b(var1, var7, true);
      }
   }

   @Deprecated(
      forRemoval = false
   )
   public void aN(Player var1) {
      this.aM(var1);
   }

   public String Z(boolean var1) {
      return var1 ? this.z("on", "&aON") : this.z("off", "&cOFF");
   }

   private String z(String var1, String var2) {
      return nY.z(var1, var2);
   }

   private String a(sV var1, String var2, String var3, String var4, Map<String, String> var5) {
      String var6 = var4;
      if (var1 != null && var1.LK() != null) {
         var6 = var1.LK().getString("placeholders." + var2 + "." + var3, var4);
      }

      if (var6 != null && !var6.isEmpty()) {
         String var7 = var6;
         if (var5 != null) {
            for (Entry var9 : var5.entrySet()) {
               var7 = var7.replace((CharSequence)var9.getKey(), Objects.toString(var9.getValue(), ""));
            }
         }

         return wc.cO(var7);
      } else {
         return "";
      }
   }

   public ItemStack v(nM var1) {
      ItemStack var2;
      if (var1.uu()) {
         var2 = this.u(var1).clone();
      } else if (var1.wl() != null) {
         var2 = var1.wl().clone();
      } else {
         var2 = this.diy.BE().Cn().BV();
      }

      ItemMeta var3 = var2.getItemMeta();
      if (var3 != null) {
         var3.setDisplayName("§c§lMain Hand");
         ArrayList var4 = new ArrayList();
         var4.add("§7Current: §f" + this.diy.BE().Cn().l(var2.getType()));
         if (var1.uu()) {
            var4.add(" ");
            var4.add("§eClick with a sword to replace");
            var4.add("§7Uses your cursor, selected hotbar slot");
            var4.add("§7or currently held sword.");
         } else {
            var4.add(" ");
            var4.add("§eClick with a sword to replace");
            var4.add("§7Pick up a sword from your inventory,");
            var4.add("§7then click here to set it.");
         }

         var3.setLore(var4);
         var3.addItemFlags(ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ENCHANTS);
         var2.setItemMeta(var3);
      }

      return var2;
   }

   public ItemStack w(nM var1) {
      boolean var2 = this.x(var1);
      boolean var3 = !var2 && "totem".equalsIgnoreCase(var1.wi()) && var1.wj() > 0;
      ItemStack var4 = new ItemStack(var2 ? Material.SHIELD : (var3 ? Material.TOTEM_OF_UNDYING : Material.BARRIER));
      ItemMeta var5 = var4.getItemMeta();
      if (var5 != null) {
         var5.setDisplayName(var2 ? "§6§lOff Hand - Shield" : "§6§lOff Hand - Totems");
         ArrayList var6 = new ArrayList();
         if (var1.uu()) {
            var6.add("§7Current: §fShield");
            var6.add(" ");
            var6.add("§8Locked by the UHC equipment profile.");
         } else if (var2) {
            var6.add("§7Current: §fShield");
            var6.add(" ");
            var6.add("§eShift + Left-click §7to equip a totem");
         } else {
            var6.add("§7Totem Count: §e" + var1.wj());
            var6.add(" ");
            var6.add("§eClick §7to cycle count");
            if (var1.tp() == nN.NORMAL) {
               var6.add("§eShift + Left-click §7to equip a shield");
            }

            var6.add("§72 → 4 → 8 → 16 → 32 → 64 → 99");
         }

         var5.setLore(var6);
         var5.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
         var4.setItemMeta(var5);
      }

      return var4;
   }

   private boolean x(nM var1) {
      return var1 != null && !var1.ue() ? var1.uu() || "shield".equalsIgnoreCase(var1.wi()) || var1.tZ() || var1.ua() : false;
   }

   public int dh(int var1) {
      return switch (var1) {
         case 0 -> 1;
         case 1 -> 2;
         case 2 -> 4;
         case 4 -> 8;
         case 8 -> 16;
         case 16 -> 32;
         case 32 -> 64;
         case 64 -> 99;
         default -> 0;
      };
   }

   private void a(Inventory var1, Player var2, nM var3) {
      ItemStack var4 = new ItemStack(Material.NETHERITE_HELMET);
      ItemMeta var5 = var4.getItemMeta();
      if (var5 != null) {
         var5.setDisplayName("§b" + var2.getName() + "'s Practice Bot");
         var5.setLore(
            Arrays.asList(
               "§7A personal PvP practice bot.",
               " ",
               "§7Look At You: " + this.Z(var3.tN()),
               "§7Bot PvP: " + this.Z(var3.tO()),
               "§7Follow: " + this.Z(var3.tX()),
               "§7Random Walk: " + this.Z(var3.tY()),
               "§7Hold Shield: " + this.Z(var3.tZ()),
               "§7Use Shield: " + this.Z(var3.ua()),
               "§7Resistance: " + this.Z(var3.ub())
            )
         );
         var5.addItemFlags(ItemFlag.HIDE_ENCHANTS, ItemFlag.HIDE_ATTRIBUTES);
         var4.setItemMeta(var5);
      }

      var1.setItem(13, var4);
      var1.setItem(2, this.a("Look At You", "Bot looks at you.", var3.tN()));
      var1.setItem(4, this.aA(var3.ub()));
      var1.setItem(
         6,
         this.c(
            Material.IRON_SWORD,
            "§cBot PvP Settings " + (var3.tO() ? "§a(ON)" : "§c(OFF)"),
            Arrays.asList("§7Configure PvP settings.", " ", "§eClick to open.")
         )
      );
      var1.setItem(10, this.a("Follow You", "Bot follows you.", var3.tX()));
      var1.setItem(12, this.a("Random Walk", "Bot wanders randomly.", var3.tY()));
      var1.setItem(14, this.g(var3.tZ(), var3.ue()));
      var1.setItem(16, this.h(var3.ua(), var3.uj()));
      var1.setItem(20, this.c(Material.CHEST, "§6Bot Inventory", Arrays.asList("§7Open bot inventory.")));
      var1.setItem(24, this.c(Material.REDSTONE_BLOCK, "§cDespawn Bot", Collections.singletonList("§7Remove this bot.")));
      var1.setItem(22, this.c(Material.BARRIER, "§cClose", Collections.singletonList("§7Close this menu.")));
   }

   private void a(Inventory var1, nM var2) {
      ItemStack var3 = new ItemStack(Material.DIAMOND_SWORD);
      ItemMeta var4 = var3.getItemMeta();
      if (var4 != null) {
         var4.setDisplayName("§c§lPvP Combat Settings");
         var4.setLore(
            Arrays.asList(
               "§7Configure bot combat behavior.",
               " ",
               "§7PvP: " + this.Z(var2.tO()),
               "§7Strafe: " + this.Z(var2.wu()),
               "§7W-Tap: " + this.Z(var2.wv()),
               "§7S-Tap: " + this.Z(var2.ww()),
               "§7Crits: " + this.Z(var2.wx()),
               "§7Shield Breaker: " + this.Z(var2.wy()),
               "§7Retreat: " + this.Z(var2.wz()),
               "§7Golden Apple: " + this.Z(var2.wA()),
               "§7Gapple Health: §e" + String.format(Locale.US, "%.1f", var2.wC()) + " hearts",
               "§7Potions: " + this.y(var2)
            )
         );
         var4.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
         var3.setItemMeta(var4);
      }

      var1.setItem(4, var3);
      var1.setItem(10, this.b("PvP Enabled", "Enable combat AI.", var2.tO()));
      var1.setItem(11, this.b("Strafe", "Circle-strafe around target.", var2.wu()));
      var1.setItem(12, this.b("W-Tap", "Sprint reset for extra KB.", var2.wv()));
      var1.setItem(13, this.b("S-Tap", "Reduce KB when hit.", var2.ww()));
      var1.setItem(14, this.b("Critical Hits", "Jump for crit damage.", var2.wx()));
      var1.setItem(15, this.b("Shield Breaker", "Auto axe switch.", var2.wy()));
      var1.setItem(16, this.b("Retreat", "Move back after taking hits.", var2.wz()));

      String var5 = switch (var2.wL()) {
         case 0 -> "§72.0";
         case 1 -> "§f3.0";
         case 2 -> "§e3.5";
         default -> "§c4.0";
      };
      var1.setItem(19, this.a(Material.ENDER_PEARL, "§bReach", var5, Arrays.asList("§72.0", "§f3.0", "§e3.5", "§c4.0")));

      String var6 = switch (var2.wN()) {
         case 0 -> "§a25%";
         case 1 -> "§e50%";
         case 2 -> "§675%";
         default -> "§c100%";
      };
      var1.setItem(20, this.a(Material.NETHER_STAR, "§eCrit Chance", var6, Arrays.asList("§a25%", "§e50%", "§675%", "§c100%")));

      String var7 = switch (var2.wO()) {
         case 0 -> "§aSlow";
         case 1 -> "§eNormal";
         default -> "§cFast";
      };
      var1.setItem(21, this.a(Material.SUGAR, "§dCrit Speed", var7, Arrays.asList("§aSlow", "§eNormal", "§cFast")));

      String var8 = switch (var2.wM()) {
         case 0 -> "§aLow";
         case 1 -> "§eMedium";
         default -> "§cHigh";
      };
      var1.setItem(22, this.a(Material.BLAZE_POWDER, "§cAggression", var8, Arrays.asList("§aLow", "§eMedium", "§cHigh")));
      var1.setItem(23, this.b("Golden Apple", "Eat while slowly backpedaling.", var2.wA()));
      String var9 = String.format(Locale.US, "§f%.1f hearts", var2.wC());
      var1.setItem(24, this.a(Material.APPLE, "§cGapple Health", var9, Arrays.asList("§7Left: +0.5", "§7Right: -0.5", "§7Shift: reset")));
      var1.setItem(25, this.a(Material.SPLASH_POTION, "§dPotion Effects", this.y(var2), Arrays.asList("§7Off > STR > STR+SPD > All")));
      ItemStack var10 = new ItemStack(Material.ARROW);
      ItemMeta var11 = var10.getItemMeta();
      if (var11 != null) {
         var11.setDisplayName("§c« Back");
         var10.setItemMeta(var11);
      }

      var1.setItem(31, var10);
   }

   private String y(nM var1) {
      return switch (var1.wD()) {
         case 1 -> "§cSTR II";
         case 2 -> "§cSTR II §7+ §bSPD II";
         case 3 -> "§cSTR II §7+ §bSPD II §7+ §6FIRE";
         default -> "§cDisabled";
      };
   }

   private void a(Inventory var1, nM var2, Player var3) {
      boolean var4 = var2.uu();
      boolean var5 = !var4 && var2.vY().equals("netherite");
      boolean var6 = !var4 && var2.wf().equals("netherite");
      boolean var7 = var2.wd().equals("protection");
      ItemStack var8 = new ItemStack(Material.BOOK);
      ItemMeta var9 = var8.getItemMeta();
      if (var9 != null) {
         var9.setDisplayName("§b§lBot Equipment");
         var9.setLore(
            var4
               ? Arrays.asList(
                  "§7Modern UHC equipment profile",
                  " ",
                  "§7Helmet: " + this.eC(var2.vZ()) + " §7/ " + this.eB(var2.wb()),
                  "§7Chestplate: " + this.eC(var2.wa()) + " §7/ " + this.eB(var2.wc()),
                  "§7Leggings: " + this.eC(var2.wf()) + " §7/ " + this.eB(var2.wd()),
                  "§7Boots: " + this.eC(var2.wg()) + " §7/ " + this.eB(var2.we()),
                  "§7Main Hand: §f" + this.diy.BE().Cn().l(this.u(var2).getType()),
                  "§7Off Hand: §fShield",
                  " ",
                  "§7Resources: §f" + this.q(var3, Material.ARROW) + " arrows, §e" + this.q(var3, Material.GOLDEN_APPLE) + " gapples",
                  "§7Utility: §f"
                     + this.q(var3, Material.COBWEB)
                     + " webs, §6"
                     + this.q(var3, Material.LAVA_BUCKET)
                     + " lava, §9"
                     + this.q(var3, Material.WATER_BUCKET)
                     + " water"
               )
               : Arrays.asList(
                  "§7Configure your bot's equipment",
                  " ",
                  "§7Armor: " + (var5 ? "§5Netherite" : "§bDiamond"),
                  "§7Leggings: " + (var6 ? "§5Netherite" : "§bDiamond") + " §7(" + (var7 ? "Protection" : "Blast Protection") + " IV)",
                  "§7Main Hand: §f" + (var2.wl() != null ? this.diy.BE().Cn().l(var2.wl().getType()) : "Netherite Sword"),
                  "§7Off Hand: "
                     + (this.x(var2) ? "§fShield" : (var2.wj() > 0 && "totem".equalsIgnoreCase(var2.wi()) ? "§e" + var2.wj() + " Totem(s)" : "§7None"))
               )
         );
         var8.setItemMeta(var9);
      }

      var1.setItem(4, var8);
      var1.setItem(20, this.v(var2));
      var1.setItem(29, this.w(var2));
      if (var4) {
         var1.setItem(13, this.d(var2, "helmet"));
         var1.setItem(22, this.d(var2, "chestplate"));
         var1.setItem(31, this.d(var2, "leggings"));
         var1.setItem(40, this.d(var2, "boots"));
         var1.setItem(
            24,
            this.c(
               this.eD(var2.wa()),
               "§e§lArmor Material",
               Arrays.asList("§7Helmet/Chest/Boots: " + this.t(var2), " ", "§eClick §7to toggle these three pieces", "§7Iron ↔ Diamond")
            )
         );
         var1.setItem(
            33,
            this.c(
               this.eD(var2.wf()),
               "§6§lLeggings Material",
               Arrays.asList("§7Current: " + this.eC(var2.wf()), " ", "§eClick §7to toggle material", "§7Iron ↔ Diamond")
            )
         );
      }

      if (var2.us()) {
         ItemStack var10 = new ItemStack(Material.ELYTRA);
         ItemMeta var11 = var10.getItemMeta();
         if (var11 != null) {
            var11.setDisplayName("§6§lMace Elytra");
            var11.setLore(Arrays.asList("§7Unbreaking: " + (var2.uw() ? "§aIII" : "§cOFF"), " ", "§eClick to toggle Unbreaking III"));
            var10.setItemMeta(var11);
         }

         var1.setItem(35, var10);
      }

      if (var4) {
         var1.setItem(
            44,
            this.c(
               Material.CHEST,
               "§a§lRestore UHC Kit",
               Arrays.asList("§7Restore the complete default UHC loadout", "§7and reset all finite utility resources.", " ", "§eClick to restore")
            )
         );
      } else if (var2.ut()) {
         var1.setItem(
            43,
            this.c(
               Material.CHEST,
               "§a§lRestore Cart Inventory",
               Arrays.asList("§7Restore the complete default Cart loadout", "§7and all finite combat resources.", " ", "§eClick to restore")
            )
         );
      }

      ItemStack var14 = new ItemStack(Material.ARROW);
      ItemMeta var15 = var14.getItemMeta();
      if (var15 != null) {
         var15.setDisplayName("§c§l« Back");
         var15.setLore(Collections.singletonList("§7Return to settings menu"));
         var14.setItemMeta(var15);
      }

      var1.setItem(48, var14);
      ItemStack var12 = new ItemStack(Material.BARRIER);
      ItemMeta var13 = var12.getItemMeta();
      if (var13 != null) {
         var13.setDisplayName("§c§lClose");
         var13.setLore(Collections.singletonList("§7Close this menu"));
         var12.setItemMeta(var13);
      }

      var1.setItem(50, var12);
   }

   private ItemStack d(nM var1, String var2) {
      String var3;
      String var4;
      String var5;
      String var6;
      switch (var2) {
         case "helmet":
            var3 = var1.vZ();
            var4 = var1.wb();
            var5 = "HELMET";
            var6 = "Helmet";
            break;
         case "chestplate":
            var3 = var1.wa();
            var4 = var1.wc();
            var5 = "CHESTPLATE";
            var6 = "Chestplate";
            break;
         case "leggings":
            var3 = var1.wf();
            var4 = var1.wd();
            var5 = "LEGGINGS";
            var6 = "Leggings";
            break;
         default:
            var3 = var1.wg();
            var4 = var1.we();
            var5 = "BOOTS";
            var6 = "Boots";
      }

      ItemStack var7 = new ItemStack(this.aj(var3, var5));
      ItemMeta var9 = var7.getItemMeta();
      if (var9 != null) {
         var9.setDisplayName("§b§l" + var6);
         var9.setLore(this.ai(this.eC(var3), this.eB(var4)));
         var9.addItemFlags(ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ENCHANTS, ItemFlag.HIDE_ARMOR_TRIM);
         var7.setItemMeta(var9);
      }

      return var7;
   }

   private int q(Player var1, Material var2) {
      if (var1 != null && var2 != null) {
         int var3 = 0;

         for (ItemStack var7 : var1.getInventory().getContents()) {
            if (var7 != null && var7.getType() == var2) {
               var3 += var7.getAmount();
            }
         }

         return var3;
      } else {
         return 0;
      }
   }

   public void a(Inventory var1, nN var2) {
      sV var3 = this.diA.LS();
      TrimPattern var4 = this.diy.BE().Cn().cX(this.diy.b(var2, "helmet"));
      TrimMaterial var5 = this.diy.BE().Cn().cY(this.diy.c(var2, "helmet"));
      TrimPattern var6 = this.diy.BE().Cn().cX(this.diy.b(var2, "chest"));
      TrimMaterial var7 = this.diy.BE().Cn().cY(this.diy.c(var2, "chest"));
      TrimPattern var8 = this.diy.BE().Cn().cX(this.diy.b(var2, "legs"));
      TrimMaterial var9 = this.diy.BE().Cn().cY(this.diy.c(var2, "legs"));
      TrimPattern var10 = this.diy.BE().Cn().cX(this.diy.b(var2, "boots"));
      TrimMaterial var11 = this.diy.BE().Cn().cY(this.diy.c(var2, "boots"));
      if (var3 != null) {
         this.a(var1, var3, var2, var4, var5, var6, var7, var8, var9, var10, var11);
      } else {
         ItemStack var12 = new ItemStack(Material.BOOK);
         ItemMeta var13 = var12.getItemMeta();
         if (var13 != null) {
            var13.setDisplayName("§6§l" + this.j(var2) + " Armor Trims");
            var13.setLore(
               Arrays.asList(
                  "§7Configure trims for new " + this.j(var2) + " bots",
                  " ",
                  "§e§lHow to add trims:",
                  "§7• Pick up a §fSmithing Template §7from your inventory",
                  "§7• Click on a §eTrim Pattern Slot §7(left of armor)",
                  "§7• Pick up a §fMaterial (ingot/ore) §7from your inventory",
                  "§7• Click on a §6Trim Material Slot §7(right of armor)",
                  " ",
                  "§c§lTo remove:",
                  "§7• §cRight-Click §7on any trim slot to remove it"
               )
            );
            var12.setItemMeta(var13);
         }

         var1.setItem(4, var12);
         var1.setItem(11, this.i("pattern", var4));
         var1.setItem(
            13,
            this.a(
               this.diy.BE().Cn().a(this.d(var2, "armor.helmet.material", "netherite"), this.d(var2, "armor.helmet.enchant", "protection"), var4, var5),
               "§b§lHelmet",
               var4,
               var5
            )
         );
         var1.setItem(15, this.i("material", var5));
         var1.setItem(20, this.i("pattern", var6));
         var1.setItem(
            22,
            this.a(
               this.diy.BE().Cn().b(this.d(var2, "armor.chestplate.material", "netherite"), this.d(var2, "armor.chestplate.enchant", "protection"), var6, var7),
               "§b§lChestplate",
               var6,
               var7
            )
         );
         var1.setItem(24, this.i("material", var7));
         var1.setItem(29, this.i("pattern", var8));
         var1.setItem(
            31,
            this.a(
               this.diy.BE().Cn().c(this.d(var2, "armor.leggings.material", "netherite"), this.d(var2, "armor.leggings.enchant", "protection"), var8, var9),
               "§b§lLeggings",
               var8,
               var9
            )
         );
         var1.setItem(33, this.i("material", var9));
         var1.setItem(38, this.i("pattern", var10));
         var1.setItem(
            40,
            this.a(
               this.diy.BE().Cn().d(this.d(var2, "armor.boots.material", "netherite"), this.d(var2, "armor.boots.enchant", "protection"), var10, var11),
               "§b§lBoots",
               var10,
               var11
            )
         );
         var1.setItem(42, this.i("material", var11));
         ItemStack var14 = new ItemStack(Material.ARROW);
         ItemMeta var15 = var14.getItemMeta();
         if (var15 != null) {
            var15.setDisplayName("§e§lBack & Save");
            var15.setLore(Arrays.asList("§7Save this trim profile and", "§7return to bot selection"));
            var14.setItemMeta(var15);
         }

         var1.setItem(48, var14);
         ItemStack var16 = new ItemStack(Material.BARRIER);
         ItemMeta var17 = var16.getItemMeta();
         if (var17 != null) {
            var17.setDisplayName("§c§lClose & Save");
            var17.setLore(Collections.singletonList("§7Save and close this menu"));
            var16.setItemMeta(var17);
         }

         var1.setItem(50, var16);
      }
   }

   private void a(
      Inventory var1,
      sV var2,
      nN var3,
      TrimPattern var4,
      TrimMaterial var5,
      TrimPattern var6,
      TrimMaterial var7,
      TrimPattern var8,
      TrimMaterial var9,
      TrimPattern var10,
      TrimMaterial var11
   ) {
      for (int var12 = 0; var12 < var1.getSize(); var12++) {
         var1.setItem(var12, null);
      }

      if (var2.LI()) {
         ItemStack var31 = var2.LD();

         for (int var13 = 0; var13 < var1.getSize(); var13++) {
            var1.setItem(var13, var31);
         }
      }

      HashMap var32 = new HashMap();
      var32.put("{bot_type}", this.j(var3));
      var32.put("{helmet_trim_pattern}", this.az(var4));
      var32.put("{helmet_trim_material}", this.az(var5));
      var32.put("{helmet_trim}", this.a(var4, var5));
      var32.put("{chest_trim_pattern}", this.az(var6));
      var32.put("{chest_trim_material}", this.az(var7));
      var32.put("{chest_trim}", this.a(var6, var7));
      var32.put("{legs_trim_pattern}", this.az(var8));
      var32.put("{legs_trim_material}", this.az(var9));
      var32.put("{legs_trim}", this.a(var8, var9));
      var32.put("{boots_trim_pattern}", this.az(var10));
      var32.put("{boots_trim_material}", this.az(var11));
      var32.put("{boots_trim}", this.a(var10, var11));
      String var33 = this.d(var3, "armor.helmet.material", "netherite");
      String var14 = this.d(var3, "armor.chestplate.material", var33);
      String var15 = this.d(var3, "armor.leggings.material", var33);
      String var16 = this.d(var3, "armor.boots.material", var33);
      String var17 = this.d(var3, "armor.helmet.enchant", "protection");
      String var18 = this.d(var3, "armor.chestplate.enchant", "protection");
      String var19 = this.d(var3, "armor.leggings.enchant", "protection");
      String var20 = this.d(var3, "armor.boots.enchant", "protection");

      for (Entry var22 : var2.LJ().entrySet()) {
         String var23 = (String)var22.getKey();
         tc var24 = (tc)var22.getValue();
         int var25 = var24.Mp();
         if (var25 >= 0 && var25 < var1.getSize()) {
            ItemStack var26 = var2.a(var24, "runtime", var32);
            td var27 = var24.eu("runtime");
            boolean var28 = var27 != null && var27.Mq() != null;
            switch (var23) {
               case "helmet_trim_pattern":
                  var26 = this.a(var26, "pattern", var4, var28);
                  break;
               case "helmet_trim_material":
                  var26 = this.a(var26, "material", var5, var28);
                  break;
               case "chest_trim_pattern":
                  var26 = this.a(var26, "pattern", var6, var28);
                  break;
               case "chest_trim_material":
                  var26 = this.a(var26, "material", var7, var28);
                  break;
               case "legs_trim_pattern":
                  var26 = this.a(var26, "pattern", var8, var28);
                  break;
               case "legs_trim_material":
                  var26 = this.a(var26, "material", var9, var28);
                  break;
               case "boots_trim_pattern":
                  var26 = this.a(var26, "pattern", var10, var28);
                  break;
               case "boots_trim_material":
                  var26 = this.a(var26, "material", var11, var28);
                  break;
               case "helmet":
                  var26 = this.a(this.diy.BE().Cn().a(var33, var17, var4, var5), var26, var28);
                  break;
               case "chestplate":
                  var26 = this.a(this.diy.BE().Cn().b(var14, var18, var6, var7), var26, var28);
                  break;
               case "leggings":
                  var26 = this.a(this.diy.BE().Cn().c(var15, var19, var8, var9), var26, var28);
                  break;
               case "boots":
                  var26 = this.a(this.diy.BE().Cn().d(var16, var20, var10, var11), var26, var28);
            }

            var1.setItem(var25, var26);
         }
      }
   }

   private ItemStack a(ItemStack var1, String var2, Object var3, boolean var4) {
      if (var1 != null && var3 != null && !var4) {
         ItemStack var5 = this.i(var2, var3);
         if (var5 != null && var5.getType() != Material.AIR) {
            var1.setType(var5.getType());
         }

         return var1;
      } else {
         return var1;
      }
   }

   private String d(nN var1, String var2, String var3) {
      return this.diy.a(var1, var2, var3);
   }

   private ItemStack a(ItemStack var1, ItemStack var2, boolean var3) {
      if (var1 == null || var2 == null) {
         return var2;
      } else if (var3) {
         return var2;
      } else {
         ItemMeta var4 = var1.getItemMeta();
         ItemMeta var5 = var2.getItemMeta();
         if (var4 != null && var5 != null) {
            var4.setDisplayName(var5.getDisplayName());
            var4.setLore(var5.getLore());
            var4.addItemFlags(var5.getItemFlags().toArray(ItemFlag[]::new));
            var5.getEnchants().forEach((var1x, var2x) -> var4.addEnchant(var1x, var2x, true));
            if (var5.hasCustomModelData()) {
               var4.setCustomModelData(var5.getCustomModelData());
            }

            var1.setItemMeta(var4);
            return var1;
         } else {
            return var1;
         }
      }
   }

   private String j(nN var1) {
      return switch (var1 == null ? nN.NORMAL : var1) {
         case CPVP -> "Crystal PvP";
         case MACE -> "Mace PvP";
         case CART -> "Cart PvP";
         case UHC -> "UHC";
         default -> "Normal PvP";
      };
   }

   private String az(Object var1) {
      if (var1 instanceof TrimPattern var4) {
         String var5 = this.diy.BE().Cn().a(var4);
         return var5 == null ? "§8None" : "§f" + this.eE(var5);
      } else if (var1 instanceof TrimMaterial var2) {
         String var3 = this.diy.BE().Cn().a(var2);
         return var3 == null ? "§8None" : "§f" + this.eE(var3);
      } else {
         return "§8None";
      }
   }

   private String a(TrimPattern var1, TrimMaterial var2) {
      if (var1 == null && var2 == null) {
         return "§8None";
      } else {
         String var3 = this.az(var1) + " §7+ " + this.az(var2);
         return var1 != null && var2 != null ? var3 : "§eIncomplete: " + var3;
      }
   }

   private ItemStack a(String var1, String var2, boolean var3) {
      ItemStack var4 = new ItemStack(var3 ? Material.LIME_DYE : Material.RED_DYE);
      ItemMeta var5 = var4.getItemMeta();
      if (var5 != null) {
         var5.setDisplayName("§e" + var1 + ": " + this.Z(var3));
         var5.setLore(Arrays.asList("§7" + var2, " ", "§8Click to toggle."));
         var4.setItemMeta(var5);
      }

      return var4;
   }

   private ItemStack aA(boolean var1) {
      ItemStack var2 = new ItemStack(Material.TOTEM_OF_UNDYING);
      ItemMeta var3 = var2.getItemMeta();
      if (var3 != null) {
         var3.setDisplayName("§6Resistance: " + this.Z(var1));
         var3.setLore(Arrays.asList("§7Bot cannot die.", " ", "§8Click to toggle."));
         var3.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
         var2.setItemMeta(var3);
      }

      return var2;
   }

   private ItemStack g(boolean var1, boolean var2) {
      ItemStack var3 = new ItemStack(var1 ? Material.SHIELD : Material.RED_DYE);
      ItemMeta var4 = var3.getItemMeta();
      if (var4 != null) {
         String var5 = var1 ? (var2 ? "§6MAIN HAND" : "§aON") : "§cOFF";
         var4.setDisplayName("§eHold Shield: " + var5);
         var4.setLore(
            Arrays.asList(
               "§7Bot holds a shield.",
               " ",
               "§8Left-Click: Toggle on/off",
               "§8Right-Click: Switch hand",
               " ",
               "§7Current: " + (var2 ? "§6Main Hand" : "§7Off Hand")
            )
         );
         var4.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
         var3.setItemMeta(var4);
      }

      return var3;
   }

   private ItemStack h(boolean var1, boolean var2) {
      ItemStack var3 = new ItemStack(var1 ? Material.SHIELD : Material.RED_DYE);
      ItemMeta var4 = var3.getItemMeta();
      if (var4 != null) {
         var4.setDisplayName("§eUse Shield: " + this.Z(var1));
         var4.setLore(
            Arrays.asList("§7Bot blocks hits.", " ", "§8Left-Click: Toggle on/off", "§8Right-Click: Toggle unbreakable", " ", "§7Unbreakable: " + this.Z(var2))
         );
         var4.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
         var3.setItemMeta(var4);
      }

      return var3;
   }

   private ItemStack c(Material var1, String var2, List<String> var3) {
      ItemStack var4 = new ItemStack(var1);
      ItemMeta var5 = var4.getItemMeta();
      if (var5 != null) {
         var5.setDisplayName(var2);
         if (var3 != null) {
            var5.setLore(var3);
         }

         var5.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
         var4.setItemMeta(var5);
      }

      return var4;
   }

   private ItemStack b(String var1, String var2, boolean var3) {
      ItemStack var4 = new ItemStack(var3 ? Material.LIME_DYE : Material.RED_DYE);
      ItemMeta var5 = var4.getItemMeta();
      if (var5 != null) {
         var5.setDisplayName("§e" + var1 + ": " + this.Z(var3));
         var5.setLore(Arrays.asList("§7" + var2, " ", "§eClick to toggle"));
         var5.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
         var4.setItemMeta(var5);
      }

      return var4;
   }

   private ItemStack a(Material var1, String var2, String var3, List<String> var4) {
      ItemStack var5 = new ItemStack(var1);
      ItemMeta var6 = var5.getItemMeta();
      if (var6 != null) {
         var6.setDisplayName(var2 + ": " + var3);
         ArrayList var7 = new ArrayList();
         var7.add(" ");
         var7.addAll(var4);
         var7.add(" ");
         var7.add("§eClick to cycle");
         var6.setLore(var7);
         var6.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
         var5.setItemMeta(var6);
      }

      return var5;
   }

   private ItemStack a(ItemStack var1, String var2, TrimPattern var3, TrimMaterial var4) {
      ItemStack var5 = var1.clone();
      ItemMeta var6 = var5.getItemMeta();
      if (var6 != null) {
         var6.setDisplayName(var2);
         ArrayList var7 = new ArrayList();
         var7.add("§7Applied to newly spawned bots");
         if (var3 != null && var4 != null) {
            String var8 = this.diy.BE().Cn().a(var3);
            String var9 = this.diy.BE().Cn().a(var4);
            var7.add("§7Trim: §f" + this.eE(var8 != null ? var8 : "unknown") + " §7+ §f" + this.eE(var9 != null ? var9 : "unknown"));
         } else {
            var7.add("§7Trim: §8None");
         }

         var7.add(" ");
         var7.add("§e§lShift+Right-Click §7to reset trim");
         var6.setLore(var7);
         var6.addItemFlags(ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ENCHANTS, ItemFlag.HIDE_ARMOR_TRIM);
         var5.setItemMeta(var6);
      }

      return var5;
   }

   public ItemStack i(String var1, Object var2) {
      if (var1.equals("pattern")) {
         if (var2 != null) {
            TrimPattern var10 = (TrimPattern)var2;
            Material var13 = this.b(var10);
            ItemStack var14 = new ItemStack(var13);
            ItemMeta var15 = var14.getItemMeta();
            if (var15 != null) {
               String var16 = this.diy.BE().Cn().a(var10);
               var15.setDisplayName("§e§lTrim Pattern");
               var15.setLore(Arrays.asList("§7Current: §f" + this.eE(var16 != null ? var16 : "unknown"), " ", "§eClick to change", "§cRight-click to remove"));
               var14.setItemMeta(var15);
            }

            return var14;
         } else {
            ItemStack var9 = new ItemStack(Material.LIGHT_GRAY_STAINED_GLASS_PANE);
            ItemMeta var12 = var9.getItemMeta();
            if (var12 != null) {
               var12.setDisplayName("§e§lTrim Pattern Slot");
               var12.setLore(Arrays.asList("§7Place a §fSmithing Template §7here", "§7to add armor trim pattern"));
               var9.setItemMeta(var12);
            }

            return var9;
         }
      } else if (var2 != null) {
         TrimMaterial var8 = (TrimMaterial)var2;
         Material var11 = this.b(var8);
         ItemStack var5 = new ItemStack(var11);
         ItemMeta var6 = var5.getItemMeta();
         if (var6 != null) {
            String var7 = this.diy.BE().Cn().a(var8);
            var6.setDisplayName("§6§lTrim Material");
            var6.setLore(Arrays.asList("§7Current: §f" + this.eE(var7 != null ? var7 : "unknown"), " ", "§eClick to change", "§cRight-click to remove"));
            var5.setItemMeta(var6);
         }

         return var5;
      } else {
         ItemStack var3 = new ItemStack(Material.LIGHT_GRAY_STAINED_GLASS_PANE);
         ItemMeta var4 = var3.getItemMeta();
         if (var4 != null) {
            var4.setDisplayName("§6§lTrim Material Slot");
            var4.setLore(Arrays.asList("§7Place an §fIngot/Material §7here", "§7to set trim color"));
            var3.setItemMeta(var4);
         }

         return var3;
      }
   }

   public String eE(String var1) {
      return var1 != null && !var1.isEmpty() ? var1.substring(0, 1).toUpperCase() + var1.substring(1).replace("_", " ") : "Unknown";
   }

   public Material b(TrimPattern var1) {
      String var2 = this.diy.BE().Cn().a(var1);
      if (var2 == null) {
         return Material.SENTRY_ARMOR_TRIM_SMITHING_TEMPLATE;
      } else {
         return switch (var2) {
            case "coast" -> Material.COAST_ARMOR_TRIM_SMITHING_TEMPLATE;
            case "dune" -> Material.DUNE_ARMOR_TRIM_SMITHING_TEMPLATE;
            case "eye" -> Material.EYE_ARMOR_TRIM_SMITHING_TEMPLATE;
            case "host" -> Material.HOST_ARMOR_TRIM_SMITHING_TEMPLATE;
            case "raiser" -> Material.RAISER_ARMOR_TRIM_SMITHING_TEMPLATE;
            case "rib" -> Material.RIB_ARMOR_TRIM_SMITHING_TEMPLATE;
            case "sentry" -> Material.SENTRY_ARMOR_TRIM_SMITHING_TEMPLATE;
            case "shaper" -> Material.SHAPER_ARMOR_TRIM_SMITHING_TEMPLATE;
            case "silence" -> Material.SILENCE_ARMOR_TRIM_SMITHING_TEMPLATE;
            case "snout" -> Material.SNOUT_ARMOR_TRIM_SMITHING_TEMPLATE;
            case "spire" -> Material.SPIRE_ARMOR_TRIM_SMITHING_TEMPLATE;
            case "tide" -> Material.TIDE_ARMOR_TRIM_SMITHING_TEMPLATE;
            case "vex" -> Material.VEX_ARMOR_TRIM_SMITHING_TEMPLATE;
            case "ward" -> Material.WARD_ARMOR_TRIM_SMITHING_TEMPLATE;
            case "wayfinder" -> Material.WAYFINDER_ARMOR_TRIM_SMITHING_TEMPLATE;
            case "wild" -> Material.WILD_ARMOR_TRIM_SMITHING_TEMPLATE;
            case "bolt" -> Material.BOLT_ARMOR_TRIM_SMITHING_TEMPLATE;
            case "flow" -> Material.FLOW_ARMOR_TRIM_SMITHING_TEMPLATE;
            default -> Material.SENTRY_ARMOR_TRIM_SMITHING_TEMPLATE;
         };
      }
   }

   public Material b(TrimMaterial var1) {
      String var2 = this.diy.BE().Cn().a(var1);
      if (var2 == null) {
         return Material.IRON_INGOT;
      } else {
         return switch (var2) {
            case "amethyst" -> {
               Material var19 = Material.AMETHYST_SHARD;
               yield var19;
            }
            case "copper" -> {
               Material var18 = Material.COPPER_INGOT;
               yield var18;
            }
            case "diamond" -> {
               Material var17 = Material.DIAMOND;
               yield var17;
            }
            case "emerald" -> {
               Material var16 = Material.EMERALD;
               yield var16;
            }
            case "gold" -> {
               Material var15 = Material.GOLD_INGOT;
               yield var15;
            }
            case "iron" -> {
               Material var14 = Material.IRON_INGOT;
               yield var14;
            }
            case "lapis" -> {
               Material var13 = Material.LAPIS_LAZULI;
               yield var13;
            }
            case "netherite" -> {
               Material var12 = Material.NETHERITE_INGOT;
               yield var12;
            }
            case "quartz" -> {
               Material var11 = Material.QUARTZ;
               yield var11;
            }
            case "redstone" -> {
               Material var10 = Material.REDSTONE;
               yield var10;
            }
            case "resin" -> {
               Material var9;
               try {
                  var9 = Material.valueOf("RESIN_BRICK");
               } catch (IllegalArgumentException var7) {
                  var9 = Material.IRON_INGOT;
                  yield var9;
               }

               yield var9;
            }
            default -> {
               Material var5 = Material.IRON_INGOT;
               yield var5;
            }
         };
      }
   }

   public TrimPattern ab(ItemStack var1) {
      if (var1 == null) {
         return null;
      } else {
         Material var2 = var1.getType();

         String var3 = switch (var2) {
            case COAST_ARMOR_TRIM_SMITHING_TEMPLATE -> "coast";
            case DUNE_ARMOR_TRIM_SMITHING_TEMPLATE -> "dune";
            case EYE_ARMOR_TRIM_SMITHING_TEMPLATE -> "eye";
            case HOST_ARMOR_TRIM_SMITHING_TEMPLATE -> "host";
            case RAISER_ARMOR_TRIM_SMITHING_TEMPLATE -> "raiser";
            case RIB_ARMOR_TRIM_SMITHING_TEMPLATE -> "rib";
            case SENTRY_ARMOR_TRIM_SMITHING_TEMPLATE -> "sentry";
            case SHAPER_ARMOR_TRIM_SMITHING_TEMPLATE -> "shaper";
            case SILENCE_ARMOR_TRIM_SMITHING_TEMPLATE -> "silence";
            case SNOUT_ARMOR_TRIM_SMITHING_TEMPLATE -> "snout";
            case SPIRE_ARMOR_TRIM_SMITHING_TEMPLATE -> "spire";
            case TIDE_ARMOR_TRIM_SMITHING_TEMPLATE -> "tide";
            case VEX_ARMOR_TRIM_SMITHING_TEMPLATE -> "vex";
            case WARD_ARMOR_TRIM_SMITHING_TEMPLATE -> "ward";
            case WAYFINDER_ARMOR_TRIM_SMITHING_TEMPLATE -> "wayfinder";
            case WILD_ARMOR_TRIM_SMITHING_TEMPLATE -> "wild";
            case BOLT_ARMOR_TRIM_SMITHING_TEMPLATE -> "bolt";
            case FLOW_ARMOR_TRIM_SMITHING_TEMPLATE -> "flow";
            default -> null;
         };
         return var3 == null ? null : Registry.TRIM_PATTERN.get(NamespacedKey.minecraft(var3));
      }
   }

   public TrimMaterial ac(ItemStack var1) {
      if (var1 == null) {
         return null;
      } else {
         Material var2 = var1.getType();

         String var3 = switch (var2) {
            case AMETHYST_SHARD -> "amethyst";
            case COPPER_INGOT -> "copper";
            case DIAMOND -> "diamond";
            case EMERALD -> "emerald";
            case GOLD_INGOT -> "gold";
            case IRON_INGOT -> "iron";
            case LAPIS_LAZULI -> "lapis";
            case NETHERITE_INGOT -> "netherite";
            case QUARTZ -> "quartz";
            case REDSTONE -> "redstone";
            default -> var2.name().equals("RESIN_BRICK") ? "resin" : null;
         };
         return var3 == null ? null : Registry.TRIM_MATERIAL.get(NamespacedKey.minecraft(var3));
      }
   }

   private int k(String var1, int var2) {
      sV var3 = this.diA.LS();
      tc var4 = var3 == null ? null : var3.ee(var1);
      return var4 != null && var4.Mp() >= 0 && var4.Mp() < var3.getSize() ? var4.Mp() : var2;
   }

   public int MI() {
      return this.k("helmet_trim_pattern", 11);
   }

   public int MJ() {
      return this.k("chest_trim_pattern", 20);
   }

   public int MK() {
      return this.k("legs_trim_pattern", 29);
   }

   public int ML() {
      return this.k("boots_trim_pattern", 38);
   }

   public int MM() {
      return this.k("helmet_trim_material", 15);
   }

   public int MN() {
      return this.k("chest_trim_material", 24);
   }

   public int MO() {
      return this.k("legs_trim_material", 33);
   }

   public int MP() {
      return this.k("boots_trim_material", 42);
   }

   public int MQ() {
      return this.k("helmet", 13);
   }

   public int MR() {
      return this.k("chestplate", 22);
   }

   public int MS() {
      return this.k("leggings", 31);
   }

   public int MT() {
      return this.k("boots", 40);
   }

   public int MU() {
      return this.k("back", 48);
   }

   public int MV() {
      return this.k("close", 50);
   }

   public int MW() {
      return 50;
   }

   public int MX() {
      return 48;
   }

   public int MY() {
      return 24;
   }

   public int MZ() {
      return 31;
   }

   public int Na() {
      return 33;
   }

   public int Nb() {
      return 20;
   }

   public int Nc() {
      return 29;
   }
}
