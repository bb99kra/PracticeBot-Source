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

public class pz implements Listener {
   private static final long cEz = 250L;
   private final PracticeBotPlugin cEA;
   private final Map<UUID, Integer> cEB = new ConcurrentHashMap<>();
   private final Map<UUID, Integer> cEC = new ConcurrentHashMap<>();
   private final Map<UUID, Long> cED = new ConcurrentHashMap<>();

   public pz(PracticeBotPlugin var1) {
      this.cEA = var1;
   }

   public boolean cy(int var1) {
      return this.cEB.containsValue(var1) || this.cEC.containsValue(var1);
   }

   public void b(UUID var1, int var2) {
      this.cEC.put(var1, var2);
   }

   public void af(UUID var1) {
      this.cEC.remove(var1);
   }

   public void a(Player var1, ud var2, nM var3) {
      if (!this.cEA.Bf()) {
         var1.sendMessage(this.cEA.Bo());
      } else {
         sV var4 = this.cEA.Bt().LW();
         int var5 = var4 != null ? var4.getSize() : 54;
         String var6 = var4 != null ? var4.getTitle() : "§c§lCart PvP Settings";
         Inventory var7 = Bukkit.createInventory(new pA(var2.mY()), var5, var6);
         if (var4 == null || var4.LI()) {
            ItemStack var8 = var4 != null ? var4.LD() : this.b(Material.GRAY_STAINED_GLASS_PANE, " ");

            for (int var9 = 0; var9 < var5; var9++) {
               var7.setItem(var9, var8);
            }
         }

         this.a(var7, var3, var4);
         this.cEB.put(var1.getUniqueId(), var2.mY());
         ti.f(var7);
         this.cEA.BH().b(var1, var7, true);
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
               Material.TNT_MINECART,
               "§c§lCart PvP Settings",
               "§7Status: " + this.D(var2.uQ()),
               "§7Skill: §f" + this.cA(var2.uR()),
               "§7Aggression: §f" + this.cC(var2.uS())
            )
         );
         var1.setItem(10, this.b(var2.uQ() ? Material.LIME_DYE : Material.RED_DYE, "§eCart PvP: " + this.D(var2.uQ()), "§eClick to toggle"));
         var1.setItem(12, this.b(Material.EXPERIENCE_BOTTLE, "§bSkill: §f" + this.cA(var2.uR()), "§eClick to cycle"));
         var1.setItem(14, this.b(Material.IRON_SWORD, "§cAggression: §f" + this.cC(var2.uS()), "§eClick to cycle"));
         var1.setItem(16, this.b(Material.CLOCK, "§dHumanization: §f" + var2.vw() + "%", "§eLeft/Right: +/- 5%"));
         var1.setItem(19, this.b(Material.RAIL, "Pre-Cart", var2.vc()));
         var1.setItem(20, this.b(Material.BOW, "Pre-Rail", var2.vd()));
         var1.setItem(21, this.b(Material.TNT_MINECART, "True Insta-Cart", var2.ve()));
         var1.setItem(22, this.b(Material.CROSSBOW, "Crossbow Cart", var2.vf()));
         var1.setItem(23, this.b(Material.ENDER_PEARL, "Pearl Cart", var2.vg()));
         var1.setItem(24, this.b(Material.OBSIDIAN, "Block Cart", var2.vh()));
         var1.setItem(25, this.b(Material.FEATHER, "Ledge Cart", var2.vi()));
         var1.setItem(26, this.b(Material.MINECART, "Chain Cart", var2.vj()));
         var1.setItem(28, this.b(Material.ENDER_PEARL, "General Pearls", var2.uX()));
         var1.setItem(29, this.b(Material.GOLDEN_APPLE, "Golden Apples", var2.uY()));
         var1.setItem(30, this.b(Material.NETHERITE_SWORD, "Melee Pressure", var2.uZ()));
         var1.setItem(31, this.b(Material.OBSIDIAN, "Obsidian Platforms", var2.va()));
         var1.setItem(32, this.b(Material.TARGET, "Defensive Awareness", var2.vb()));
         var1.setItem(33, this.b(Material.ENDER_CHEST, "Infinite Inventory", var2.vt()));
         var1.setItem(34, this.b(Material.RECOVERY_COMPASS, "Adaptive Mind Games", var2.vv()));
         var1.setItem(40, this.b(Material.STRUCTURE_VOID, "§c§lReset Settings", "§7Reset all Cart settings.", "§eClick to reset"));
         var1.setItem(47, this.b(Material.CHEST, "§6Bot Inventory", "§7Open equipment settings."));
         var1.setItem(49, this.b(Material.BARRIER, "§cClose", "§7Close this menu."));
         var1.setItem(51, this.b(Material.REDSTONE_BLOCK, "§cDespawn Bot", "§7Remove this bot."));
      }
   }

   private Map<String, String> a(nM var1, String var2) {
      HashMap var3 = new HashMap();
      var3.put("{status}", this.D(var1.uQ()));
      var3.put("{skill}", this.cA(var1.uR()));
      var3.put("{skill_color}", this.cB(var1.uR()));
      var3.put("{aggression}", this.cC(var1.uS()));
      var3.put("{aggression_color}", this.cD(var1.uS()));
      var3.put("{place_chance}", String.valueOf(var1.uT()));
      var3.put("{ignite_chance}", String.valueOf(var1.uU()));
      var3.put("{pre_cart_frequency}", String.valueOf(var1.vk()));
      var3.put("{pre_rail_frequency}", String.valueOf(var1.vl()));
      var3.put("{insta_frequency}", String.valueOf(var1.vm()));
      var3.put("{crossbow_frequency}", String.valueOf(var1.vn()));
      var3.put("{pearl_cart_frequency}", String.valueOf(var1.vo()));
      var3.put("{block_cart_frequency}", String.valueOf(var1.vp()));
      var3.put("{ledge_cart_frequency}", String.valueOf(var1.vq()));
      var3.put("{chain_cart_frequency}", String.valueOf(var1.vr()));
      var3.put("{defense_chance}", String.valueOf(var1.vs()));
      var3.put("{humanization}", String.valueOf(var1.vw()));

      var3.put("{state}", switch (var2) {
         case "enabled" -> this.D(var1.uQ());
         case "stacking" -> this.D(var1.uW());
         case "pearls" -> this.D(var1.uX());
         case "gapples" -> this.D(var1.uY());
         case "melee" -> this.D(var1.uZ());
         case "obsidian" -> this.D(var1.va());
         case "avoid_carts" -> this.D(var1.vb());
         case "pre_cart" -> this.D(var1.vc());
         case "pre_rail" -> this.D(var1.vd());
         case "insta_cart" -> this.D(var1.ve());
         case "crossbow" -> this.D(var1.vf());
         case "pearl_cart" -> this.D(var1.vg());
         case "block_cart" -> this.D(var1.vh());
         case "ledge_cart" -> this.D(var1.vi());
         case "chain_cart" -> this.D(var1.vj());
         case "defensive_awareness" -> this.D(var1.vb());
         case "infinite_inventory" -> this.D(var1.vt());
         case "adaptive_mind_games" -> this.D(var1.vv());
         default -> "";
      });
      return var3;
   }

   private String a(String var1, nM var2) {
      return switch (var1) {
         case "enabled" -> C(var2.uQ());
         case "stacking" -> C(var2.uW());
         case "pearls" -> C(var2.uX());
         case "gapples" -> C(var2.uY());
         case "melee", "melee_pressure" -> C(var2.uZ());
         case "obsidian", "obsidian_platform" -> C(var2.va());
         case "avoid_carts", "defensive_awareness" -> C(var2.vb());
         case "pre_cart" -> C(var2.vc());
         case "pre_rail" -> C(var2.vd());
         case "insta_cart" -> C(var2.ve());
         case "crossbow" -> C(var2.vf());
         case "pearl_cart" -> C(var2.vg());
         case "block_cart" -> C(var2.vh());
         case "ledge_cart" -> C(var2.vi());
         case "chain_cart" -> C(var2.vj());
         case "infinite_inventory" -> C(var2.vt());
         case "adaptive_mind_games" -> C(var2.vv());
         case "skill" -> "level_" + Math.max(0, var2.uR());
         case "aggression" -> "level_" + Math.max(0, var2.uS());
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
         if (var1.getInventory().getHolder() instanceof pA var14) {
            if (this.cEA.BH().b(var2, var1.getInventory())) {
               var1.setCancelled(true);
            } else {
               var1.setCancelled(true);
               if (!this.cEA.Bf()) {
                  var2.closeInventory();
                  var2.sendMessage(this.cEA.Bo());
               } else {
                  long var15 = System.currentTimeMillis();
                  Long var6 = this.cED.get(var2.getUniqueId());
                  if (var6 == null || var15 - var6 >= 250L) {
                     this.cED.put(var2.getUniqueId(), var15);
                     int var7 = var1.getRawSlot();
                     if (var7 >= 0 && var7 < var1.getInventory().getSize()) {
                        ud var8 = uk.Oa().getById(var14.Fq());
                        if (var8 != null && var8.o(nM.class)) {
                           nM var9 = var8.ah(nM.class);
                           if (var9 != null && var9.ut()) {
                              sV var10 = this.cEA.Bt().LW();
                              tc var11 = var10 == null ? null : var10.cZ(var7);
                              if (this.cEA.BH().b(var2, var11)) {
                                 String var12 = this.cz(var7);
                                 if (var12 != null && !var12.equals("none")) {
                                    boolean var13 = this.a(var12, var2, var8, var9, var1);
                                    if (var13) {
                                       this.a(var1.getInventory(), var9, this.cEA.Bt().LW());
                                       ti.f(var1.getInventory());
                                       this.cEA.BH().a(var2, var11, this.cEA.Bs().yQ());
                                    } else if (!var12.equals("open_bot_inventory")
                                       && !var12.equals("close")
                                       && var11 != null
                                       && var11.Mw() != null
                                       && !var11.Mw().isBlank()) {
                                       this.cEA.BH().a(var2, var11, null);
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
      sV var2 = this.cEA.Bt().LW();
      if (var2 != null) {
         tc var3 = var2.cZ(var1);
         return var3 != null ? var3.Mu() : null;
      } else {
         return switch (var1) {
            case 10 -> "toggle_enabled";
            default -> null;
            case 12 -> "cycle_skill";
            case 14 -> "cycle_aggression";
            case 16 -> "adjust_humanization";
            case 19 -> "toggle_pre_cart";
            case 20 -> "toggle_pre_rail";
            case 21 -> "toggle_insta_cart";
            case 22 -> "toggle_crossbow";
            case 23 -> "toggle_pearl_cart";
            case 24 -> "toggle_block_cart";
            case 25 -> "toggle_ledge_cart";
            case 26 -> "toggle_chain_cart";
            case 28 -> "toggle_pearls";
            case 29 -> "toggle_gapples";
            case 30 -> "toggle_melee";
            case 31 -> "toggle_obsidian";
            case 32 -> "toggle_defensive_awareness";
            case 33 -> "toggle_infinite_inventory";
            case 34 -> "toggle_adaptive_mind_games";
            case 40 -> "reset_settings";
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
            this.cEA.BH().d(var2, var3, var4);
            return false;
         case "despawn_bot":
            var2.closeInventory();
            this.cEB.remove(var2.getUniqueId());
            this.cEC.remove(var2.getUniqueId());
            this.cEA.BE().a(var3, oi.MANUAL);
            var2.sendMessage(this.cEA.BE().j(var4));
            var2.playSound(var2.getLocation(), Sound.ENTITY_GENERIC_EXPLODE, 0.45F, 1.2F);
            return false;
         case "toggle_enabled":
            var4.d1(!var4.uQ());
            var4.bb(false);
            var4.bd(false);
            var4.be(false);
            var4.bc(false);
            var4.y1(false);
            var4.bq(false);
            var4.m0(false);
            var4.bg(false);
            this.cEA.BE().b(var3, var4);
            if (var3.nv() && var3.jw() instanceof Player var10 && this.cEA.Bz() != null) {
               this.cEA.Bz().i(var10, var4);
               this.cEA.Bz().h(var10, var4);
            }

            return true;
         case "cycle_skill":
            if (var5.isShiftClick()) {
               var4.aX(this.b(var4.uT(), var5));
            } else {
               var4.aV(this.a(var4.uR(), var5));
            }

            return true;
         case "cycle_aggression":
            if (var5.isShiftClick()) {
               var4.aY(this.b(var4.uU(), var5));
            } else {
               var4.aW(this.a(var4.uS(), var5));
               var4.cf(Math.min(2, var4.uS()));
            }

            return true;
         case "toggle_pearls":
            var4.e1(!var4.uX());
            return true;
         case "toggle_gapples":
            var4.f0(!var4.uY());
            return true;
         case "toggle_melee":
            var4.f1(!var4.uZ());
            return true;
         case "toggle_obsidian":
            var4.g0(!var4.va());
            return true;
         case "toggle_avoid_carts":
            var4.g1(!var4.vb());
            return true;
         case "adjust_humanization":
            var4.bI(this.b(var4.vw(), var5));
            return true;
         case "toggle_pre_cart":
            if (var5.isShiftClick()) {
               var4.aZ(this.b(var4.vk(), var5));
            } else {
               var4.h0(!var4.vc());
            }

            return true;
         case "toggle_pre_rail":
            if (var5.isShiftClick()) {
               var4.bA(this.b(var4.vl(), var5));
            } else {
               var4.h1(!var4.vd());
            }

            return true;
         case "toggle_insta_cart":
            if (var5.isShiftClick()) {
               var4.bB(this.b(var4.vm(), var5));
            } else {
               var4.i0(!var4.ve());
            }

            return true;
         case "toggle_crossbow":
            if (var5.isShiftClick()) {
               var4.bC(this.b(var4.vn(), var5));
            } else {
               var4.i1(!var4.vf());
            }

            return true;
         case "toggle_pearl_cart":
            if (var5.isShiftClick()) {
               var4.bD(this.b(var4.vo(), var5));
            } else {
               var4.j0(!var4.vg());
            }

            return true;
         case "toggle_block_cart":
            if (var5.isShiftClick()) {
               var4.bE(this.b(var4.vp(), var5));
            } else {
               var4.j1(!var4.vh());
            }

            return true;
         case "toggle_ledge_cart":
            if (var5.isShiftClick()) {
               var4.bF(this.b(var4.vq(), var5));
            } else {
               var4.k0(!var4.vi());
            }

            return true;
         case "toggle_chain_cart":
         case "toggle_stacking":
            if (var5.isShiftClick()) {
               var4.bG(this.b(var4.vr(), var5));
            } else {
               var4.k1(!var4.vj());
            }

            return true;
         case "toggle_defensive_awareness":
            if (var5.isShiftClick()) {
               var4.bH(this.b(var4.vs(), var5));
            } else {
               var4.g1(!var4.vb());
            }

            return true;
         case "toggle_infinite_inventory":
            var4.l0(!var4.vt());
            return true;
         case "toggle_adaptive_mind_games":
            var4.l1(!var4.vv());
            return true;
         case "reset_settings":
            this.cEA.Bs().b(var4);
            if (var3.nv() && var3.jw() instanceof Player var8 && this.cEA.Bz() != null) {
               this.cEA.Bz().i(var8, var4);
               this.cEA.Bz().h(var8, var4);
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
         if (var1.getInventory().getHolder() instanceof pA) {
            this.cEB.remove(var2.getUniqueId());
            this.cED.remove(var2.getUniqueId());
         }

         this.cEC.remove(var2.getUniqueId());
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
