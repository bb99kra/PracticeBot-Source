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

public class vu implements Listener {
   private static final long dCs = 250L;
   private final PracticeBotPlugin dCt;
   private final Map<UUID, Integer> dCu = new ConcurrentHashMap<>();
   private final Map<UUID, Integer> dCv = new ConcurrentHashMap<>();
   private final Map<UUID, Long> dCw = new ConcurrentHashMap<>();

   public vu(PracticeBotPlugin var1) {
      this.dCt = var1;
   }

   public boolean cy(int var1) {
      return this.dCu.containsValue(var1) || this.dCv.containsValue(var1);
   }

   public void b(UUID var1, int var2) {
      this.dCv.put(var1, var2);
   }

   public void af(UUID var1) {
      this.dCv.remove(var1);
   }

   public void a(Player var1, ud var2, nM var3) {
      if (!this.dCt.Bf()) {
         var1.sendMessage(this.dCt.Bo());
      } else {
         sV var4 = this.dCt.Bt().LX();
         int var5 = var4 != null ? var4.getSize() : 54;
         String var6 = var4 != null ? var4.getTitle() : "§b§lUHC Settings";
         Inventory var7 = Bukkit.createInventory(new vv(var2.mY()), var5, var6);
         if (var4 == null || var4.LI()) {
            ItemStack var8 = var4 != null ? var4.LD() : this.b(Material.GRAY_STAINED_GLASS_PANE, " ");

            for (int var9 = 0; var9 < var5; var9++) {
               var7.setItem(var9, var8);
            }
         }

         this.a(var7, var3, var4);
         this.dCu.put(var1.getUniqueId(), var2.mY());
         ti.f(var7);
         this.dCt.BH().b(var1, var7, true);
      }
   }

   private void a(Inventory var1, nM var2, sV var3) {
      if (var3 != null) {
         HashSet var4 = new HashSet();

         for (tc var6 : var3.LJ().values()) {
            int var7 = var6.Mp();
            if (var7 >= 0 && var7 < var1.getSize() && var4.add(var7) && !"fullbox_frequency".equals(var6.getKey())) {
               Map var8 = this.a(var2, var6.getKey());
               ItemStack var9 = var3.a(var6, this.a(var6.getKey(), var2), var8);
               var1.setItem(var7, var9);
            }
         }
      } else {
         var1.setItem(
            4,
            this.b(
               Material.GOLDEN_APPLE,
               "§b§lUHC Settings",
               "§7Status: " + this.D(var2.vy()),
               "§7Skill: §f" + this.cA(var2.vz()),
               "§7Aggression: §f" + this.cC(var2.vA())
            )
         );
         var1.setItem(10, this.b(var2.vy() ? Material.LIME_DYE : Material.RED_DYE, "§eUHC PvP: " + this.D(var2.vy()), "§eClick to toggle"));
         var1.setItem(12, this.b(Material.EXPERIENCE_BOTTLE, "§bSkill: §f" + this.cA(var2.vz()), "§eClick to cycle"));
         var1.setItem(14, this.b(Material.IRON_SWORD, "§cAggression: §f" + this.cC(var2.vA()), "§eClick to cycle"));
         var1.setItem(16, this.b(Material.ENDER_EYE, "Adaptive Mind Games", var2.vQ()));
         var1.setItem(19, this.b(Material.BOW, "Bow", var2.vD()));
         var1.setItem(20, this.b(Material.CROSSBOW, "Crossbow", var2.vE()));
         var1.setItem(21, this.a(Material.ARROW, "Ranged Frequency", var2.vP()));
         var1.setItem(22, this.b(Material.LAVA_BUCKET, "Lava Plays", var2.vF()));
         var1.setItem(23, this.b(Material.COBWEB, "Cobweb Traps", var2.vH()));
         var1.setItem(24, this.b(Material.WATER_BUCKET, "Water Plays", var2.vG()));
         var1.setItem(25, this.b(Material.GOLDEN_APPLE, "Golden Apples", var2.vI()));
         var1.setItem(26, this.b(Material.SHIELD, "Shield Defense", var2.vR()));
         var1.setItem(28, this.a(Material.COBWEB, "Cobweb Frequency", var2.vL()));
         var1.setItem(29, this.a(Material.LAVA_BUCKET, "Lava / Web+Lava Frequency", var2.vM()));
         var1.setItem(30, this.a(Material.IRON_SWORD, "Melee Accuracy", var2.vO()));
         var1.setItem(31, this.b(Material.DIAMOND_AXE, "Axe Disable", var2.vJ()));
         var1.setItem(32, this.b(Material.IRON_AXE, "Shield Stun", var2.vK()));
         var1.setItem(33, this.b(Material.ENDER_CHEST, "Infinite Inventory", var2.vS()));
         var1.setItem(34, this.b(Material.BLAZE_POWDER, nY.z("uhc.rage", "Rage"), var2.vT()));
         var1.setItem(35, this.b(Material.STRUCTURE_VOID, "§c§lReset Settings", "§7Reset all UHC settings.", "§eClick to reset"));
         var1.setItem(47, this.b(Material.CHEST, "§6Bot Inventory", "§7Open equipment settings."));
         var1.setItem(49, this.b(Material.BARRIER, "§cClose", "§7Close this menu."));
         var1.setItem(51, this.b(Material.REDSTONE_BLOCK, "§cDespawn Bot", "§7Remove this bot."));
      }
   }

   private Map<String, String> a(nM var1, String var2) {
      HashMap var3 = new HashMap();
      var3.put("{status}", this.D(var1.vy()));
      var3.put("{skill}", this.cA(var1.vz()));
      var3.put("{skill_color}", this.cB(var1.vz()));
      var3.put("{aggression}", this.cC(var1.vA()));
      var3.put("{aggression_color}", this.cD(var1.vA()));
      var3.put("{bow_chance}", String.valueOf(var1.vB()));
      var3.put("{web_trap_frequency}", String.valueOf(var1.vL()));
      var3.put("{web_lava_frequency}", String.valueOf(var1.vM()));
      var3.put("{fullbox_frequency}", "0");
      var3.put("{melee_accuracy}", String.valueOf(var1.vO()));
      var3.put("{ranged_frequency}", String.valueOf(var1.vP()));

      var3.put("{state}", switch (var2) {
         case "enabled" -> this.D(var1.vy());
         case "bow" -> this.D(var1.vD());
         case "crossbow" -> this.D(var1.vE());
         case "lava" -> this.D(var1.vF());
         case "water" -> this.D(var1.vG());
         case "webs" -> this.D(var1.vH());
         case "gapples" -> this.D(var1.vI());
         case "axe_disable" -> this.D(var1.vJ());
         case "shield_stun" -> this.D(var1.vK());
         case "adaptive_mind_games" -> this.D(var1.vQ());
         case "shield_defense" -> this.D(var1.vR());
         case "infinite_inventory" -> this.D(var1.vS());
         case "rage" -> this.D(var1.vT());
         default -> "";
      });
      return var3;
   }

   private String a(String var1, nM var2) {
      return switch (var1) {
         case "enabled" -> C(var2.vy());
         case "bow" -> C(var2.vD());
         case "crossbow" -> C(var2.vE());
         case "lava" -> C(var2.vF());
         case "water" -> C(var2.vG());
         case "webs" -> C(var2.vH());
         case "gapples" -> C(var2.vI());
         case "axe_disable" -> C(var2.vJ());
         case "shield_stun" -> C(var2.vK());
         case "adaptive_mind_games" -> C(var2.vQ());
         case "shield_defense" -> C(var2.vR());
         case "infinite_inventory" -> C(var2.vS());
         case "rage" -> C(var2.vT());
         case "skill" -> "level_" + Math.max(0, var2.vz());
         case "aggression" -> "level_" + Math.max(0, var2.vA());
         default -> null;
      };
   }

   private static String C(boolean var0) {
      return var0 ? "enabled" : "disabled";
   }

   private ItemStack b(Material var1, String var2, boolean var3) {
      return this.b(var3 ? var1 : Material.RED_DYE, "§e" + var2 + ": " + this.D(var3), "§eClick to toggle");
   }

   private ItemStack a(Material var1, String var2, int var3) {
      return this.b(var1, "§e" + var2 + ": §f" + var3 + "%", "§eLeft-click: +5%", "§eRight-click: -5%");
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
         if (var1.getInventory().getHolder() instanceof vv var14) {
            if (this.dCt.BH().b(var2, var1.getInventory())) {
               var1.setCancelled(true);
            } else {
               var1.setCancelled(true);
               if (!this.dCt.Bf()) {
                  var2.closeInventory();
                  var2.sendMessage(this.dCt.Bo());
               } else {
                  long var15 = System.currentTimeMillis();
                  Long var6 = this.dCw.get(var2.getUniqueId());
                  if (var6 == null || var15 - var6 >= 250L) {
                     this.dCw.put(var2.getUniqueId(), var15);
                     int var7 = var1.getRawSlot();
                     if (var7 >= 0 && var7 < var1.getInventory().getSize()) {
                        ud var8 = uk.Oa().getById(var14.Fq());
                        if (var8 != null && var8.o(nM.class)) {
                           nM var9 = var8.ah(nM.class);
                           if (var9 != null && var9.uu()) {
                              sV var10 = this.dCt.Bt().LX();
                              tc var11 = var10 == null ? null : var10.cZ(var7);
                              if (this.dCt.BH().b(var2, var11)) {
                                 String var12 = this.cz(var7);
                                 if (var12 != null && !var12.equals("none")) {
                                    boolean var13 = this.a(var12, var2, var8, var9, var1);
                                    if (var13) {
                                       this.a(var1.getInventory(), var9, this.dCt.Bt().LX());
                                       ti.f(var1.getInventory());
                                       this.dCt.BH().a(var2, var11, this.dCt.Bs().yQ());
                                    } else if (!var12.equals("open_bot_inventory")
                                       && !var12.equals("close")
                                       && var11 != null
                                       && var11.Mw() != null
                                       && !var11.Mw().isBlank()) {
                                       this.dCt.BH().a(var2, var11, null);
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
      sV var2 = this.dCt.Bt().LX();
      if (var2 != null) {
         tc var3 = var2.cZ(var1);
         return var3 != null ? var3.Mu() : null;
      } else {
         return switch (var1) {
            case 10 -> "toggle_enabled";
            default -> null;
            case 12 -> "cycle_skill";
            case 14 -> "cycle_aggression";
            case 16 -> "toggle_adaptive_mind_games";
            case 19 -> "toggle_bow";
            case 20 -> "toggle_crossbow";
            case 21 -> "adjust_ranged_frequency";
            case 22 -> "toggle_lava";
            case 23 -> "toggle_webs";
            case 24 -> "toggle_water";
            case 25 -> "toggle_gapples";
            case 26 -> "toggle_shield_defense";
            case 28 -> "adjust_web_trap_frequency";
            case 29 -> "adjust_web_lava_frequency";
            case 30 -> "adjust_melee_accuracy";
            case 31 -> "toggle_axe_disable";
            case 32 -> "toggle_shield_stun";
            case 33 -> "toggle_infinite_inventory";
            case 34 -> "toggle_rage";
            case 35 -> "reset_settings";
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
            this.dCt.BH().d(var2, var3, var4);
            return false;
         case "despawn_bot":
            var2.closeInventory();
            this.dCu.remove(var2.getUniqueId());
            this.dCv.remove(var2.getUniqueId());
            this.dCt.BE().a(var3, oi.MANUAL);
            var2.sendMessage(this.dCt.BE().j(var4));
            var2.playSound(var2.getLocation(), Sound.ENTITY_GENERIC_EXPLODE, 0.45F, 1.2F);
            return false;
         case "toggle_enabled":
            var4.m0(!var4.vy());
            var4.bb(false);
            var4.bd(false);
            var4.be(false);
            var4.bc(false);
            var4.y1(false);
            var4.bq(false);
            var4.d1(false);
            this.dCt.BE().b(var3, var4);
            if (var3.nv() && var3.jw() instanceof Player var10 && this.dCt.BB() != null) {
               if (var4.vy()) {
                  this.dCt.BB().as(var10, var4);
               } else {
                  this.dCt.BB().s(var3, var10, var4);
               }
            }

            this.dCt.BN().aq(var3);
            return true;
         case "cycle_skill":
            if (var5.isShiftClick()) {
               var4.bN(this.b(var4.vB(), var5));
            } else {
               var4.bL(this.a(var4.vz(), var5));
            }

            return true;
         case "cycle_aggression":
            var4.bM(this.a(var4.vA(), var5));
            var4.cf(Math.min(2, var4.vA()));
            return true;
         case "toggle_bow":
            if (var5.isShiftClick()) {
               var4.bN(this.b(var4.vB(), var5));
            } else {
               var4.m1(!var4.vD());
            }

            return true;
         case "toggle_crossbow":
            var4.n0(!var4.vE());
            return true;
         case "toggle_lava":
            var4.n1(!var4.vF());
            return true;
         case "toggle_water":
            var4.o0(!var4.vG());
            return true;
         case "toggle_webs":
            var4.o1(!var4.vH());
            return true;
         case "toggle_gapples":
            var4.p0(!var4.vI());
            return true;
         case "toggle_axe_disable":
            var4.p1(!var4.vJ());
            return true;
         case "toggle_shield_stun":
            var4.q0(!var4.vK());
            return true;
         case "adjust_web_trap_frequency":
            var4.bO(this.b(var4.vL(), var5));
            return true;
         case "adjust_web_lava_frequency":
            var4.bP(this.b(var4.vM(), var5));
            return true;
         case "adjust_fullbox_frequency":
            var4.bQ(0);
            return false;
         case "adjust_melee_accuracy":
            var4.bR(this.b(var4.vO(), var5));
            return true;
         case "adjust_ranged_frequency":
            var4.bS(this.b(var4.vP(), var5));
            return true;
         case "toggle_adaptive_mind_games":
            var4.q1(!var4.vQ());
            return true;
         case "toggle_shield_defense":
            var4.r0(!var4.vR());
            return true;
         case "toggle_infinite_inventory":
            var4.r1(!var4.vS());
            return true;
         case "toggle_rage":
            var4.s0(!var4.vT());
            return true;
         case "reset_settings":
            this.dCt.Bs().c(var4);
            if (var3.nv() && var3.jw() instanceof Player var8 && this.dCt.BB() != null) {
               this.dCt.BB().as(var8, var4);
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
         if (var1.getInventory().getHolder() instanceof vv) {
            this.dCu.remove(var2.getUniqueId());
            this.dCw.remove(var2.getUniqueId());
         }

         this.dCv.remove(var2.getUniqueId());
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
