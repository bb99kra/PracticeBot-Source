package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.UUID;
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

public class tJ implements Listener {
   private static final long dlr = 250L;
   private final PracticeBotPlugin dls;
   private final Map<UUID, Integer> dlt = new ConcurrentHashMap<>();
   private final Map<UUID, Integer> dlu = new ConcurrentHashMap<>();
   private final Map<UUID, Long> dlv = new ConcurrentHashMap<>();

   public tJ(PracticeBotPlugin var1) {
      this.dls = var1;
   }

   public boolean cy(int var1) {
      return this.dlt.containsValue(var1) || this.dlu.containsValue(var1);
   }

   public void b(UUID var1, int var2) {
      this.dlu.put(var1, var2);
   }

   public void af(UUID var1) {
      this.dlu.remove(var1);
   }

   public void a(Player var1, ud var2, nM var3) {
      if (!this.dls.Bf()) {
         var1.sendMessage(this.dls.Bo());
      } else {
         sV var4 = this.dls.Bt().LV();
         int var5 = var4 != null ? var4.getSize() : 54;
         String var6 = var4 != null ? var4.getTitle() : "§6§lMace PvP Settings";
         Inventory var7 = Bukkit.createInventory(new tK(var2.mY()), var5, var6);
         if (var4 == null || var4.LI()) {
            ItemStack var8 = var4 != null ? var4.LD() : this.b(Material.GRAY_STAINED_GLASS_PANE, " ");

            for (int var9 = 0; var9 < var5; var9++) {
               var7.setItem(var9, var8);
            }
         }

         this.a(var7, var3, var4);
         this.dlt.put(var1.getUniqueId(), var2.mY());
         ti.f(var7);
         this.dls.BH().b(var1, var7, true);
      }
   }

   private void a(Inventory var1, nM var2, sV var3) {
      if (var3 != null) {
         HashSet var4 = new HashSet();

         for (tc var6 : var3.LJ().values()) {
            int var7 = var6.Mp();
            if (var7 >= 0 && var7 < var1.getSize() && var4.add(var7)) {
               Map var8 = this.a(var2, var6.getKey());
               ItemStack var9 = var3.a(var6, this.a(var6.getKey(), var2), var8);
               var1.setItem(var7, var9);
            }
         }
      } else {
         var1.setItem(
            4,
            this.b(
               Material.MACE,
               "§6§lMace PvP Settings",
               "§7Status: " + this.D(var2.uv()),
               "§7Skill: §f" + this.cA(var2.ux()),
               "§7Aggression: §f" + this.cC(var2.uy())
            )
         );
         var1.setItem(10, this.b(var2.uv() ? Material.LIME_DYE : Material.RED_DYE, "§eMace PvP: " + this.D(var2.uv()), "§eClick to toggle"));
         var1.setItem(12, this.b(Material.EXPERIENCE_BOTTLE, "§bSkill: §f" + this.cA(var2.ux()), "§eClick to cycle"));
         var1.setItem(14, this.b(Material.IRON_SWORD, "§cAggression: §f" + this.cC(var2.uy()), "§eClick to cycle"));
         var1.setItem(19, this.b(Material.WIND_CHARGE, "Wind Takeoff", var2.uE()));
         var1.setItem(20, this.b(Material.ENDER_PEARL, "Pearl + Wind Reset", var2.uF()));
         var1.setItem(21, this.b(Material.ELYTRA, "Elytra", var2.uG()));
         var1.setItem(22, this.b(Material.SHIELD, "Shield Defense", var2.uH()));
         var1.setItem(23, this.b(Material.MACE, "Wind Burst Chain", var2.uN()));
         var1.setItem(24, this.b(Material.MACE, "Ground Breach Swapping", var2.uM()));
         var1.setItem(
            16, this.b(Material.PHANTOM_MEMBRANE, "§bLanding Chance: §f" + var2.uO() + "%", "§7Chance to land for ground combat.", "§eClick to cycle")
         );
         var1.setItem(25, this.b(Material.NETHERITE_AXE, "Axe Disable", var2.uL()));
         var1.setItem(28, this.b(Material.GOLDEN_APPLE, "Golden Apples", var2.uJ()));
         var1.setItem(30, this.b(Material.SPLASH_POTION, "Potions", var2.uK()));
         var1.setItem(32, this.b(Material.FEATHER, "Counter Slam", var2.uI()));
         var1.setItem(34, this.b(Material.STRUCTURE_VOID, "§c§lReset Settings", "§7Reset all Mace settings.", "§eClick to reset"));
         var1.setItem(47, this.b(Material.CHEST, "§6Bot Inventory", "§7Open equipment settings."));
         var1.setItem(49, this.b(Material.BARRIER, "§cClose", "§7Close this menu."));
         var1.setItem(51, this.b(Material.REDSTONE_BLOCK, "§cDespawn Bot", "§7Remove this bot."));
      }
   }

   private Map<String, String> a(nM var1, String var2) {
      HashMap var3 = new HashMap();
      var3.put("{status}", this.D(var1.uv()));
      var3.put("{skill}", this.cA(var1.ux()));
      var3.put("{skill_color}", this.cB(var1.ux()));
      var3.put("{aggression}", this.cC(var1.uy()));
      var3.put("{aggression_color}", this.cD(var1.uy()));
      var3.put("{landing_chance}", String.valueOf(var1.uO()));
      var3.put("{aim_chance}", String.valueOf(var1.uz()));
      var3.put("{stun_chance}", String.valueOf(var1.uA()));
      var3.put("{breach_chance}", String.valueOf(var1.uB()));
      var3.put("{pearl_chance}", String.valueOf(var1.uC()));

      var3.put("{state}", switch (var2) {
         case "enabled" -> this.D(var1.uv());
         case "ground_pop" -> this.D(var1.uE());
         case "pearls" -> this.D(var1.uF());
         case "elytra" -> this.D(var1.uG());
         case "shield_defense" -> this.D(var1.uH());
         case "counter_slam" -> this.D(var1.uI());
         case "gapples" -> this.D(var1.uJ());
         case "potions" -> this.D(var1.uK());
         case "axe_disable" -> this.D(var1.uL());
         case "breach_swap" -> this.D(var1.uM());
         case "wind_burst_chain" -> this.D(var1.uN());
         case "landing_chance" -> var1.uO() + "%";
         default -> "";
      });
      return var3;
   }

   private String a(String var1, nM var2) {
      return switch (var1) {
         case "enabled" -> C(var2.uv());
         case "ground_pop" -> C(var2.uE());
         case "pearls" -> C(var2.uF());
         case "elytra" -> C(var2.uG());
         case "shield_defense" -> C(var2.uH());
         case "counter_slam" -> C(var2.uI());
         case "gapples" -> C(var2.uJ());
         case "potions" -> C(var2.uK());
         case "axe_disable" -> C(var2.uL());
         case "breach_swap" -> C(var2.uM());
         case "wind_burst_chain" -> C(var2.uN());
         case "skill" -> "level_" + Math.max(0, var2.ux());
         case "aggression" -> "level_" + Math.max(0, var2.uy());
         default -> null;
      };
   }

   private static String C(boolean var0) {
      return var0 ? "enabled" : "disabled";
   }

   private ItemStack b(Material var1, String var2, boolean var3) {
      return this.b(var3 ? var1 : Material.RED_DYE, "§e" + var2 + ": " + this.D(var3), "§eClick to toggle");
   }

   private ItemStack b(Material var1, String var2, String... var3) {
      ItemStack var4 = new ItemStack(var1);
      ItemMeta var5 = var4.getItemMeta();
      if (var5 != null) {
         var5.setDisplayName(var2);
         var5.setLore(Arrays.asList(var3));
         var5.addItemFlags(ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_ENCHANTS, ItemFlag.HIDE_UNBREAKABLE);
         var4.setItemMeta(var5);
      }

      return var4;
   }

   @EventHandler
   public void onInventoryClick(InventoryClickEvent var1) {
      if (var1.getWhoClicked() instanceof Player var2) {
         if (var1.getInventory().getHolder() instanceof tK var14) {
            if (this.dls.BH().b(var2, var1.getInventory())) {
               var1.setCancelled(true);
            } else {
               var1.setCancelled(true);
               if (!this.dls.Bf()) {
                  var2.closeInventory();
                  var2.sendMessage(this.dls.Bo());
               } else {
                  long var15 = System.currentTimeMillis();
                  Long var6 = this.dlv.get(var2.getUniqueId());
                  if (var6 == null || var15 - var6 >= 250L) {
                     this.dlv.put(var2.getUniqueId(), var15);
                     int var7 = var1.getRawSlot();
                     if (var7 >= 0 && var7 < var1.getInventory().getSize()) {
                        ud var8 = uk.Oa().getById(var14.Fq());
                        if (var8 != null && var8.o(nM.class)) {
                           nM var9 = var8.ah(nM.class);
                           if (var9 != null && var9.us()) {
                              sV var10 = this.dls.Bt().LV();
                              tc var11 = var10 == null ? null : var10.cZ(var7);
                              if (this.dls.BH().b(var2, var11)) {
                                 String var12 = this.cz(var7);
                                 if (var12 != null && !var12.equals("none")) {
                                    boolean var13 = this.a(var12, var2, var8, var9, var1);
                                    if (var13) {
                                       this.a(var1.getInventory(), var9, this.dls.Bt().LV());
                                       ti.f(var1.getInventory());
                                       this.dls.BH().a(var2, var11, this.dls.Bs().yQ());
                                    } else if (!var12.equals("open_bot_inventory")
                                       && !var12.equals("close")
                                       && var11 != null
                                       && var11.Mw() != null
                                       && !var11.Mw().isBlank()) {
                                       this.dls.BH().a(var2, var11, null);
                                    }
                                 }
                              }
                           } else {
                              var2.closeInventory();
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
   }

   private String cz(int var1) {
      sV var2 = this.dls.Bt().LV();
      if (var2 != null) {
         tc var3 = var2.cZ(var1);
         return var3 != null ? var3.Mu() : null;
      } else {
         return switch (var1) {
            case 10 -> "toggle_enabled";
            default -> null;
            case 12 -> "cycle_skill";
            case 14 -> "cycle_aggression";
            case 16 -> "cycle_landing_chance";
            case 19 -> "toggle_ground_pop";
            case 20 -> "toggle_pearls";
            case 21 -> "toggle_elytra";
            case 22 -> "toggle_shield_defense";
            case 23 -> "toggle_wind_burst_chain";
            case 24 -> "toggle_breach_swap";
            case 25 -> "toggle_axe_disable";
            case 28 -> "toggle_gapples";
            case 30 -> "toggle_potions";
            case 32 -> "toggle_counter_slam";
            case 34 -> "reset_settings";
            case 47 -> "open_bot_inventory";
            case 49 -> "close";
            case 51 -> "despawn_bot";
         };
      }
   }

   private boolean a(String var1, Player var2, ud var3, nM var4, InventoryClickEvent var5) {
      switch (var1) {
         case "close":
            var2.closeInventory();
            return false;
         case "open_bot_inventory":
            this.dls.BH().d(var2, var3, var4);
            return false;
         case "despawn_bot":
            var2.closeInventory();
            this.dlt.remove(var2.getUniqueId());
            this.dlu.remove(var2.getUniqueId());
            this.dls.BE().a(var3, oi.MANUAL);
            var2.sendMessage(this.dls.BE().j(var4));
            var2.playSound(var2.getLocation(), Sound.ENTITY_GENERIC_EXPLODE, 0.45F, 1.2F);
            return false;
         case "toggle_enabled":
            var4.bq(!var4.uv());
            var4.bb(false);
            var4.bd(false);
            var4.be(false);
            var4.bc(false);
            var4.y1(false);
            var4.bg(false);
            this.dls.BE().b(var3, var4);
            if (var3.nv() && var3.jw() instanceof Player var10 && this.dls.Bx() != null) {
               this.dls.Bx().v(var10, var4);
               this.dls.Bx().u(var10, var4);
            }

            return true;
         case "cycle_skill":
            if (var5.isShiftClick()) {
               var4.aQ(this.b(var4.uz(), var5));
            } else {
               var4.aO(this.a(var4.ux(), var5));
            }

            return true;
         case "cycle_aggression":
            var4.aP(this.a(var4.uy(), var5));
            return true;
         case "toggle_ground_pop":
            var4.bs(!var4.uE());
            return true;
         case "toggle_pearls":
            if (var5.isShiftClick()) {
               var4.aT(this.b(var4.uC(), var5));
            } else {
               var4.bt(!var4.uF());
            }

            return true;
         case "toggle_elytra":
            var4.bu(!var4.uG());
            return true;
         case "toggle_shield_defense":
            var4.bv(!var4.uH());
            return true;
         case "toggle_counter_slam":
            var4.bw(!var4.uI());
            return true;
         case "toggle_gapples":
            var4.bx(!var4.uJ());
            return true;
         case "toggle_potions":
            var4.by(!var4.uK());
            return true;
         case "toggle_axe_disable":
            if (var5.isShiftClick()) {
               var4.aR(this.b(var4.uA(), var5));
            } else {
               var4.bz(!var4.uL());
            }

            return true;
         case "toggle_breach_swap":
            if (var5.isShiftClick()) {
               var4.aS(this.b(var4.uB(), var5));
            } else {
               var4.c0(!var4.uM());
            }

            return true;
         case "toggle_wind_burst_chain":
            var4.c1(!var4.uN());
            return true;
         case "cycle_landing_chance":
            var4.d0(var5.isRightClick());
            return true;
         case "reset_settings":
            this.dls.Bs().a(var4);
            if (var3.nv() && var3.jw() instanceof Player var8 && this.dls.Bx() != null) {
               this.dls.Bx().v(var8, var4);
               this.dls.Bx().u(var8, var4);
            }

            var2.playSound(var2.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.8F, 0.5F);
            return true;
         default:
            return false;
      }
   }

   private int a(int var1, InventoryClickEvent var2) {
      return var2.isRightClick() ? (var1 + 3) % 4 : (var1 + 1) % 4;
   }

   private int b(int var1, InventoryClickEvent var2) {
      int var3 = var2.isRightClick() ? -5 : 5;
      return Math.max(0, Math.min(100, var1 + var3));
   }

   @EventHandler
   public void onInventoryClose(InventoryCloseEvent var1) {
      if (var1.getPlayer() instanceof Player var2) {
         if (var1.getInventory().getHolder() instanceof tK) {
            this.dlt.remove(var2.getUniqueId());
            this.dlv.remove(var2.getUniqueId());
         }

         this.dlu.remove(var2.getUniqueId());
      }
   }

   private String D(boolean var1) {
      return var1 ? nY.z("on", "&aON") : nY.z("off", "&cOFF");
   }

   private String cA(int var1) {
      return switch (var1) {
         case 0 -> nY.z("skill.beginner", "Beginner");
         case 1 -> nY.z("skill.normal", "Normal");
         case 2 -> nY.z("skill.advanced", "Advanced");
         default -> nY.z("combat.pro", "Pro");
      };
   }

   private String cB(int var1) {
      return switch (var1) {
         case 0 -> "§a";
         case 1 -> "§e";
         case 2 -> "§6";
         default -> "§c";
      };
   }

   private String cC(int var1) {
      return switch (var1) {
         case 0 -> nY.z("combat.careful", "Careful");
         case 1 -> nY.z("combat.normal", "Normal");
         case 2 -> nY.z("combat.aggressive", "Aggressive");
         default -> nY.z("combat.relentless", "Relentless");
      };
   }

   private String cD(int var1) {
      return switch (var1) {
         case 0 -> "§a";
         case 1 -> "§e";
         case 2 -> "§6";
         default -> "§c";
      };
   }
}
