package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class qU implements Listener {
   private final PracticeBotPlugin cLV;
   private final Map<UUID, Integer> cLW = new ConcurrentHashMap<>();
   private final Map<UUID, Integer> cLX = new ConcurrentHashMap<>();
   private static final long cLY = 250L;
   private final Map<UUID, Long> cLZ = new ConcurrentHashMap<>();

   public qU(PracticeBotPlugin var1) {
      this.cLV = var1;
   }

   public boolean c(UUID var1, int var2) {
      Integer var3 = this.cLW.get(var1);
      if (var3 != null && var3 == var2) {
         return true;
      } else {
         Integer var4 = this.cLX.get(var1);
         return var4 != null && var4 == var2;
      }
   }

   public boolean aj(UUID var1) {
      return this.cLW.containsKey(var1) || this.cLX.containsKey(var1);
   }

   public boolean cy(int var1) {
      return this.cLW.containsValue(var1) || this.cLX.containsValue(var1);
   }

   public int ak(UUID var1) {
      return this.cLW.getOrDefault(var1, -1);
   }

   public void b(UUID var1, int var2) {
      this.cLX.put(var1, var2);
   }

   public void af(UUID var1) {
      this.cLX.remove(var1);
   }

   public void a(Player var1, ud var2, nM var3) {
      sV var4 = this.cLV.Bt().LU();
      int var5 = 45;
      String var6 = "§d§lCrystal PvP Settings";
      if (var4 != null) {
         var5 = var4.getSize();
         var6 = var4.getTitle();
      }

      Inventory var7 = Bukkit.createInventory(new qV(var2.mY()), var5, var6);
      if (var4 == null || var4.LI()) {
         ItemStack var8 = var4 != null ? var4.LD() : this.a(Material.GRAY_STAINED_GLASS_PANE, " ", Collections.emptyList());

         for (int var9 = 0; var9 < var5; var9++) {
            var7.setItem(var9, var8);
         }
      }

      this.a(var7, var3, var4);
      this.cLW.put(var1.getUniqueId(), var2.mY());
      ti.f(var7);
      this.cLV.BH().b(var1, var7, true);
   }

   private void a(Inventory var1, nM var2, sV var3) {
      qQ var4 = var2.wQ();
      if (var3 != null) {
         for (tc var6 : var3.LJ().values()) {
            Map var7 = this.a(var2, var4, var6.getKey());
            ItemStack var8 = var3.a(var6, this.a(var6.getKey(), var4, var2), var7);
            var1.setItem(var6.Mp(), var8);
         }
      } else {
         this.a(var1, var2, var4);
      }
   }

   private String a(String var1, qQ var2, nM var3) {
      return switch (var1) {
         case "enabled" -> C(var3.wP());
         case "pearls" -> C(var2.Hx());
         case "mace" -> C(var2.Hy());
         case "gapples" -> C(var2.Hz());
         case "shield_breaker" -> C(var3.wy());
         case "strafe" -> C(var2.HC());
         case "obsidian" -> C(var2.HA());
         case "anchoring" -> C(var2.HD());
         case "skill_level" -> "level_" + var2.Ht().toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]+", "_");
         default -> null;
      };
   }

   private static String C(boolean var0) {
      return var0 ? "enabled" : "disabled";
   }

   private Map<String, String> a(nM var1, qQ var2, String var3) {
      HashMap var4 = new HashMap();
      var4.put("{status}", this.N(var1.wP()));
      var4.put("{state}", this.b(var3, var2, var1));
      String var5 = var2.Ht();
      var4.put("{skill_level}", this.dS(var5));
      var4.put("{skill_color}", this.dR(var5));
      var4.put("{easy_marker}", var5.equals("EASY") ? "§a► " : "§8  ");
      var4.put("{medium_marker}", var5.equals("MEDIUM") ? "§e► " : "§8  ");
      var4.put("{hard_marker}", var5.equals("HARD") ? "§6► " : "§8  ");
      var4.put("{pro_marker}", var5.equals("PRO") ? "§c► " : "§8  ");
      var4.put("{place_delay}", this.ae(var2.HJ(), var2.HK()));
      var4.put("{break_delay}", this.ae(var2.HM(), var2.HN()));
      var4.put("{realism_profile}", this.b(var2));
      var4.put("{fov_degrees}", String.format(Locale.US, "%.1f", var2.HH()));
      var4.put("{value}", this.a(var3, var2));
      var4.put("{bar}", this.b(var3, var2));
      return var4;
   }

   private String ae(long var1, long var3) {
      long var5 = Math.max(1L, Math.min(var1, var3));
      long var7 = Math.max(1L, Math.max(var1, var3));
      return var5 == var7 ? String.valueOf(var5) : var5 + "-" + var7;
   }

   private String b(qQ var1) {
      if (var1 == null) {
         return nY.z("default", "Default");
      } else {
         return !var1.HV()
            ? nY.z("clean-no-misses", "Clean / no misses")
            : var1.HO() + "% hesitate, " + var1.HR() + "% miss, " + var1.HU() + "% pearl restraint";
      }
   }

   private String dR(String var1) {
      if (var1 == null) {
         return "§7";
      } else {
         String var2 = var1.toUpperCase();

         return switch (var2) {
            case "EASY" -> "§a";
            case "MEDIUM" -> "§e";
            case "HARD" -> "§6";
            case "PRO" -> "§c";
            default -> "§d";
         };
      }
   }

   private String b(String var1, qQ var2, nM var3) {
      return switch (var1) {
         case "enabled" -> this.n(var3.wP());
         case "pearls" -> this.n(var2.Hx());
         case "mace" -> this.n(var2.Hy());
         case "gapples" -> this.n(var2.Hz());
         case "shield_breaker" -> this.n(var3.wy());
         case "strafe" -> this.n(var2.HC());
         case "obsidian" -> this.n(var2.HA());
         case "anchoring" -> this.n(var2.HD());
         default -> "";
      };
   }

   private String n(boolean var1) {
      return var1 ? nY.z("on", "&aON") : nY.z("off", "&cOFF");
   }

   private String N(boolean var1) {
      return var1 ? nY.z("enabled", "&a&lENABLED") : nY.z("disabled", "&c&lDISABLED");
   }

   private String dS(String var1) {
      if (var1 == null) {
         return "";
      } else {
         String var2 = var1.toUpperCase(Locale.ROOT);

         return switch (var2) {
            case "EASY" -> nY.z("skill.easy", "EASY");
            case "MEDIUM" -> nY.z("skill.medium", "MEDIUM");
            case "HARD" -> nY.z("skill.hard", "HARD");
            case "PRO" -> nY.z("skill.pro", "PRO");
            default -> var1;
         };
      }
   }

   private String a(String var1, qQ var2) {
      return switch (var1) {
         case "aggression" -> String.format("%.1f", var2.Hv());
         case "pearl_cooldown" -> String.format("%.1f", var2.HG() / 1000.0);
         case "heal_threshold" -> String.valueOf((int)(var2.HE() * 100.0));
         default -> "";
      };
   }

   private String b(String var1, qQ var2) {
      double var3;
      double var5;
      double var7;
      String var9;
      switch (var1) {
         case "aggression":
            var3 = var2.Hv();
            var5 = 0.5;
            var7 = 2.0;
            var9 = "§6";
            break;
         case "heal_threshold":
            var3 = var2.HE();
            var5 = 0.2;
            var7 = 0.8;
            var9 = "§c";
            break;
         default:
            return "";
      }

      return this.b(var3, var5, var7, var9);
   }

   private String b(double var1, double var3, double var5, String var7) {
      byte var8 = 20;
      double var9 = (var1 - var3) / (var5 - var3);
      int var11 = (int)Math.round(var9 * var8);
      var11 = Math.max(0, Math.min(var8, var11));
      StringBuilder var12 = new StringBuilder("§8[");

      for (int var13 = 0; var13 < var8; var13++) {
         if (var13 < var11) {
            var12.append(var7).append("|");
         } else {
            var12.append("§7|");
         }
      }

      var12.append("§8]");
      return var12.toString();
   }

   private ItemStack a(tc var1, Map<String, String> var2, Material var3) {
      ItemStack var4 = new ItemStack(var3, var1.Ms());
      ItemMeta var5 = var4.getItemMeta();
      if (var5 != null) {
         String var6 = var1.jx();
         ArrayList var7 = new ArrayList<>(var1.Mr());

         for (Entry var9 : var2.entrySet()) {
            var6 = var6.replace((CharSequence)var9.getKey(), (CharSequence)var9.getValue());
            var7.replaceAll(var1x -> var1x.replace((CharSequence)var9.getKey(), (CharSequence)var9.getValue()));
         }

         var5.setDisplayName(var6);
         var5.setLore(var7);
         var5.addItemFlags(ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_ENCHANTS);
         var4.setItemMeta(var5);
      }

      return var4;
   }

   private void a(Inventory var1, nM var2, qQ var3) {
      var1.setItem(4, this.a(Material.END_CRYSTAL, "§d§lCrystal PvP Settings", Arrays.asList("§7Configure Crystal PvP combat")));
      var1.setItem(
         10,
         this.a(var2.wP() ? Material.LIME_DYE : Material.RED_DYE, "§eCrystal PvP: " + (var2.wP() ? "§a§lON" : "§c§lOFF"), Arrays.asList("§eClick to toggle"))
      );
      var1.setItem(
         16,
         this.a(
            var3.HD() ? Material.RESPAWN_ANCHOR : Material.RED_DYE,
            "§5Anchoring Mode: " + (var3.HD() ? "§aON" : "§cOFF"),
            Arrays.asList("§7Use glowstone and respawn anchors", "§7when they beat crystals.")
         )
      );
      var1.setItem(34, this.a(Material.STRUCTURE_VOID, "§c§lReset Settings", Arrays.asList("§7Reset all settings to", "§7default values")));
      var1.setItem(40, this.a(Material.BARRIER, "§c§lClose", Arrays.asList("§7Close this menu")));
   }

   private ItemStack a(Material var1, String var2, List<String> var3) {
      ItemStack var4 = new ItemStack(var1);
      ItemMeta var5 = var4.getItemMeta();
      if (var5 != null) {
         var5.setDisplayName(var2);
         var5.setLore(var3);
         var5.addItemFlags(ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_ENCHANTS);
         var4.setItemMeta(var5);
      }

      return var4;
   }

   @EventHandler
   public void onInventoryClick(InventoryClickEvent var1) {
      if (var1.getWhoClicked() instanceof Player var2) {
         if (var1.getInventory().getHolder() instanceof qV var14) {
            if (this.cLV.BH().b(var2, var1.getInventory())) {
               var1.setCancelled(true);
            } else {
               var1.setCancelled(true);
               long var15 = System.currentTimeMillis();
               Long var6 = this.cLZ.get(var2.getUniqueId());
               if (var6 == null || var15 - var6 >= 250L) {
                  this.cLZ.put(var2.getUniqueId(), var15);
                  int var7 = var1.getRawSlot();
                  if (var7 >= 0 && var7 < var1.getInventory().getSize()) {
                     ud var8 = uk.Oa().getById(var14.Fq());
                     if (var8 != null && var8.o(nM.class)) {
                        nM var9 = var8.ah(nM.class);
                        if (var9 == null) {
                           var2.closeInventory();
                        } else {
                           qQ var10 = var9.wQ();
                           sV var11 = this.cLV.Bt().LU();
                           String var12 = null;
                           if (var7 == 38) {
                              var12 = "open_bot_inventory";
                           } else if (var7 == 42) {
                              var12 = "despawn_bot";
                           } else if (var11 == null && var7 == 16) {
                              var12 = "toggle_anchoring";
                           } else if (var11 == null && var7 == 34) {
                              var12 = "reset_settings";
                           } else if (var11 == null && var7 == 10) {
                              var12 = "toggle_enabled";
                           } else if (var11 != null) {
                              tc var13 = var11.cZ(var7);
                              if (var13 != null) {
                                 var12 = var13.Mu();
                              }
                           }

                           if (var12 != null && !var12.equals("none")) {
                              boolean var16 = this.a(var12, var2, var8, var9, var10, var1);
                              if (var16) {
                                 this.a(var1.getInventory(), var9, var11);
                                 ti.f(var1.getInventory());
                                 var2.playSound(var2.getLocation(), Sound.UI_BUTTON_CLICK, 0.5F, 1.2F);
                              }
                           }
                        }
                     } else {
                        var2.closeInventory();
                     }
                  }
               }
            }
         }
      }
   }

   @EventHandler
   public void onInventoryClose(InventoryCloseEvent var1) {
      if (var1.getPlayer() instanceof Player var2) {
         if (var1.getInventory().getHolder() instanceof qV) {
            this.cLW.remove(var2.getUniqueId());
            this.cLZ.remove(var2.getUniqueId());
         }

         this.cLX.remove(var2.getUniqueId());
      }
   }

   private boolean a(String var1, Player var2, ud var3, nM var4, qQ var5, InventoryClickEvent var6) {
      switch (var1) {
         case "close":
            var2.closeInventory();
            return false;
         case "despawn_bot":
            var2.closeInventory();
            this.cLW.remove(var2.getUniqueId());
            this.cLX.remove(var2.getUniqueId());
            this.cLV.BE().a(var3, oi.MANUAL);
            var2.sendMessage(this.cLV.BE().j(var4));
            var2.playSound(var2.getLocation(), Sound.ENTITY_GENERIC_EXPLODE, 0.5F, 1.2F);
            return false;
         case "open_bot_inventory":
            this.cLV.BH().d(var2, var3, var4);
            return false;
         case "toggle_enabled":
            boolean var19 = !var4.wP();
            var4.y1(var19);
            this.cLV.BE().b(var3, var4);
            if (var3.nv() && var3.jw() instanceof Player var21) {
               if (var19) {
                  this.cLV.Bv().r(var21, var4);
               } else {
                  this.cLV.Bv().s(var21, var4);
               }
            }

            return true;
         case "cycle_skill":
            var5.Hu();
            return true;
         case "adjust_aggression":
            double var17 = var5.Hv();
            if (var6.isShiftClick()) {
               var17 = 1.0;
            } else if (var6.isRightClick()) {
               var17 = Math.max(0.5, var17 - 0.1);
            } else {
               var17 = Math.min(2.0, var17 + 0.1);
            }

            var5.ai(var17);
            return true;
         case "toggle_pearls":
            var5.G(!var5.Hx());
            return true;
         case "adjust_pearl_cooldown":
            long var15 = var5.HG();
            if (var6.isShiftClick()) {
               var15 = 1800L;
            } else if (var6.isRightClick()) {
               var15 = Math.max(1000L, var15 - 250L);
            } else {
               var15 = Math.min(3000L, var15 + 250L);
            }

            var5.bn(var15);
            return true;
         case "toggle_mace":
            var5.H(!var5.Hy());
            return true;
         case "toggle_gapples":
            var5.I(!var5.Hz());
            return true;
         case "toggle_shield_breaker":
            var4.v0(!var4.wy());
            return true;
         case "adjust_heal_threshold":
            double var13 = var5.HE();
            if (var6.isShiftClick()) {
               var13 = 0.4;
            } else if (var6.isRightClick()) {
               var13 = Math.max(0.2, var13 - 0.1);
            } else {
               var13 = Math.min(0.8, var13 + 0.1);
            }

            var5.aj(var13);
            return true;
         case "toggle_strafe":
            var5.L(!var5.HC());
            return true;
         case "toggle_obsidian":
            var5.J(!var5.HA());
            return true;
         case "toggle_anchoring":
            var5.M(!var5.HD());
            if (var3.nv() && var3.jw() instanceof Player var12 && var4.wP()) {
               this.cLV.Bv().r(var12, var4);
            }

            return true;
         case "reset_settings":
            var5.HX();
            if (var3.nv() && var3.jw() instanceof Player var9 && var4.wP()) {
               this.cLV.Bv().r(var9, var4);
            }

            var2.playSound(var2.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.8F, 0.5F);
            return true;
         default:
            return false;
      }
   }
}
