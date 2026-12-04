package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.templates.Template;
import com.sheldera.nexusnpc.api.trait.trait.Equipment;
import com.sheldera.nexusnpc.api.trait.trait.Equipment$EquipmentSlot;
import com.sheldera.nexusnpc.api.trait.trait.MobType;
import com.sheldera.nexusnpc.api.trait.trait.Owner;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

final class fd implements Listener {
   private static final int[] QK = new int[]{10, 11, 12, 13, 14, 15, 16, 19, 20, 21, 22, 23, 24, 25, 28, 29, 30, 31, 32, 33, 34, 37, 38, 39, 40, 41, 42, 43};
   private static final int[] QL = new int[]{28, 29, 30, 31, 32, 33, 34, 37, 38, 39, 40, 41, 42, 43};
   private static final int[] QM = new int[]{10, 11, 12, 13, 14, 15, 16, 19, 20, 21, 22, 23, 24, 25, 28, 29, 30, 31, 32, 33, 34, 37, 38, 39, 40, 41, 42, 43};
   private static final Map<Integer, Equipment$EquipmentSlot> QN;
   private final eD QO;
   private final eZ QP;
   private final Map<UUID, Long> QQ = new ConcurrentHashMap<>();
   private final eY QR;
   private final NamespacedKey QS;
   private final eK QT;
   private final Map<UUID, ff> QU = new ConcurrentHashMap<>();
   private final fl QV;
   private final fu QW;
   private final fI QX;
   private final Map<UUID, fi> QY = new ConcurrentHashMap<>();
   private final Map<UUID, fj> QZ = new ConcurrentHashMap<>();
   private final fw Ra;
   private final fk Rb;
   private final Set<UUID> Rc = ConcurrentHashMap.newKeySet();
   private final fH Rd;

   fd(fw var1, fI var2, eD var3, eY var4, fk var5, eK var6, fl var7, fH var8, fu var9) {
      this.Ra = var1;
      this.QX = var2;
      this.QO = var3;
      this.QR = var4;
      this.QT = var6;
      this.QV = var7;
      this.Rd = var8;
      this.Rb = var5;
      this.QW = var9;
      this.QS = new NamespacedKey(var1, Re);
      this.QP = new eZ(var5);
   }

   void fQ() {
      this.QP.fQ();
      this.QQ.clear();
      this.QU.clear();
      this.QZ.clear();
      this.QY.clear();
      this.Rc.clear();
   }

   eZ gF() {
      return this.QP;
   }

   void b(CommandSender var1, int var2) {
      if (!(var1 instanceof Player var3)) {
         this.QW.g(var1, Rf);
      } else {
         this.a(var3, () -> this.a(var3, var2, true));
      }
   }

   void b(CommandSender var1, NPC var2) {
      if (!(var1 instanceof Player)) {
         this.QW.g(var1, Rg);
      } else {
         this.a((Player)var1, var2, fc.EDITOR, 0, true);
      }
   }

   void c(CommandSender var1, NPC var2) {
      if (!(var1 instanceof Player)) {
         this.QW.g(var1, Rh);
      } else {
         this.a((Player)var1, var2, fc.EQUIPMENT, 0, true);
      }
   }

   void a(CommandSender var1, NPC var2, eG var3) {
      if (!(var1 instanceof Player var4)) {
         this.QW.g(var1, Ri);
      } else {
         this.QU.put(var4.getUniqueId(), new ff(var3));
         this.a(var4, () -> this.a(var4, var2, var3, true));
      }
   }

   @EventHandler(
      priority = EventPriority.HIGHEST
   )
   public void onChatInput(AsyncPlayerChatEvent var1) {
      fj var2 = this.QZ.remove(var1.getPlayer().getUniqueId());
      if (var2 != null) {
         var1.setCancelled(true);
         String var3 = var1.getMessage() == null ? "" : var1.getMessage().trim();
         this.a(var1.getPlayer(), () -> this.a(var1.getPlayer(), var2, var3));
      }
   }

   @EventHandler(
      priority = EventPriority.HIGHEST
   )
   public void onInventoryClick(InventoryClickEvent var1) {
      Inventory var2 = var1.getView().getTopInventory();
      if (var2.getHolder() instanceof fb) {
         fb var3 = (fb)var2.getHolder();
         if (var1.getWhoClicked() instanceof Player && var3.gE().equals(var1.getWhoClicked().getUniqueId())) {
            Player var4 = (Player)var1.getWhoClicked();
            if (var1.getRawSlot() < var2.getSize()) {
               var1.setCancelled(true);
               if (var1.getRawSlot() >= 0 && !this.QP.a(var4, var2)) {
                  if (var3.gC() != fc.GRAPH && var3.gC() != fc.GRAPH_PALETTE) {
                     boolean var6 = this.b(var4);
                     if (var6 && !this.a(var1.getCurrentItem())) {
                        this.a(var4, var3, var1.getRawSlot(), var1.getClick(), var1.getCursor());
                     }
                  } else {
                     boolean var5 = this.b(var4);
                     if (var5 && !this.a(var1.getCurrentItem())) {
                        this.a(var4, var3, var1);
                     }
                  }
               }
            } else {
               if (var1.isShiftClick() || var3.gC() != fc.EQUIPMENT) {
                  var1.setCancelled(true);
               }
            }
         } else {
            var1.setCancelled(true);
         }
      }
   }

   @EventHandler(
      priority = EventPriority.HIGHEST
   )
   public void onInventoryDrag(InventoryDragEvent var1) {
      if (var1.getView().getTopInventory().getHolder() instanceof fb) {
         fb var2 = (fb)var1.getView().getTopInventory().getHolder();
         if (var2.gC() == fc.GRAPH) {
            var1.setCancelled(true);
            this.a(var1, var2);
         } else {
            for (Integer var4 : var1.getRawSlots()) {
               if (var4 < var1.getView().getTopInventory().getSize()) {
                  var1.setCancelled(true);
                  return;
               }
            }
         }
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public void onInventoryClose(InventoryCloseEvent var1) {
      if (var1.getInventory().getHolder() instanceof fb && var1.getPlayer() instanceof Player) {
         Player var2 = (Player)var1.getPlayer();
         this.c(var2);
         this.QP.a(var2.getUniqueId(), var1.getInventory());
         if (!this.Rc.remove(var2.getUniqueId())) {
            this.QP.a(var2);
         }
      }
   }

   @EventHandler
   public void onQuit(PlayerQuitEvent var1) {
      UUID var2 = var1.getPlayer().getUniqueId();
      this.QQ.remove(var2);
      this.QU.remove(var2);
      this.QZ.remove(var2);
      this.QY.remove(var2);
      this.Rc.remove(var2);
      this.QP.a(var2, null);
   }

   private void a(Player var1, NPC var2, fc var3, fg var4, String var5) {
      this.QZ.put(var1.getUniqueId(), new fj(var2 == null ? null : var2.iE(), var3, var4));
      this.Rc.add(var1.getUniqueId());
      var1.closeInventory();
      this.QW.g(var1, Rj);
      this.QW.g(var1, Rk + var5);
      this.QW.g(var1, Rl);
   }

   private void a(Player var1, NPC var2, eG var3, eO var4, String var5, String var6) {
      this.QY.put(var1.getUniqueId(), new fi(var3, var4, var5));
      this.a(var1, var2, fc.GRAPH, fg.GRAPH_NODE_VALUE, var6);
   }

   private void a(NPC var1, Consumer<fh> var2) {
      if (var1 != null) {
         Runnable var3 = () -> {
            if (this.QX.h(var1.iE()) == var1) {
               var2.accept(fh.a(var1, this.QO, this.QR, this.Rd));
            }
         };
         Entity var4 = var1.jw();
         if (var4 != null) {
            NexusCoreAPI.in().b(var4, var3);
         } else {
            NexusCoreAPI.in().i(var3);
         }
      }
   }

   private void a(Player var1, fj var2, String var3) {
      NPC var4 = var2.adH == null ? null : this.QX.h(var2.adH);
      if (Rm.equalsIgnoreCase(var3)) {
         if (var2.adJ == fg.GRAPH_NODE_VALUE && var4 != null) {
            fi var10 = this.QY.remove(var1.getUniqueId());
            eG var11 = var10 == null ? eG.RIGHT_CLICK : var10.adG;
            this.a(var1, var4, var11, true);
         } else {
            if (var4 == null) {
               this.a(var1, 0, true);
            } else {
               this.a(var1, var4, var2.adI, 0, true);
            }
         }
      } else if (var3.isEmpty() || var3.indexOf(10) >= 0 || var3.indexOf(13) >= 0) {
         this.QW.g(var1, Rn);
         this.a(var1, var4, var2.adI);
      } else if (var2.adJ == fg.CREATE_ID) {
         if (!var3.matches(Ro)) {
            this.QW.g(var1, Rp);
            this.a(var1, 0, true);
         } else {
            this.c(var1, Rq + var3);
            NexusCoreAPI.in().a(var1, () -> {
               NPC var3x = this.QX.bj(var3);
               if (var3x == null) {
                  this.a(var1, 0, true);
               } else {
                  this.a(var1, var3x, fc.EDITOR, 0, true);
               }
            }, 8L);
         }
      } else if (var4 == null) {
         this.QW.g(var1, Rr);
         this.a(var1, 0, true);
      } else if (var2.adJ == fg.GRAPH_NODE_VALUE) {
         fi var9 = this.QY.remove(var1.getUniqueId());
         if (var9 == null) {
            this.QW.g(var1, Rs);
            this.a((CommandSender)var1, var4, eG.RIGHT_CLICK);
         } else {
            try {
               if (var9.adE == null) {
                  this.QT.a(var4, var9.adG, var9.adF, var3);
               } else {
                  this.QT.a(var4, var9.adG, var9.adE, var3);
               }

               this.QU.put(var1.getUniqueId(), new ff(var9.adG));
               this.a(var1, var4, var9.adG, true);
            } catch (IllegalStateException | IllegalArgumentException var7) {
               this.QW.g(var1, Rt + var7.getMessage());
               this.a(var1, var4, var9.adG, true);
            }
         }
      } else if (var2.adJ != fg.VISUAL_MODEL && this.a(var2.adJ) == null) {
         String var8 = fI.s(var4);
         String var6 = var2.adJ.command(var8, var3);
         if (var6 == null) {
            this.QW.g(var1, Ru);
            this.a(var1, var4, var2.adI);
         } else {
            this.c(var1, var6);
            this.a(var1, var4, var2.adI);
         }
      } else {
         Equipment$EquipmentSlot var5 = this.a(var2.adJ);
         this.c(var4, () -> {
            this.QV.a(var4, var1, var5 == null ? abE : abF + var5.name().toLowerCase(Locale.ROOT));
            boolean var5x;
            if (var5 == null) {
               if (abG.equalsIgnoreCase(var3)) {
                  this.Rd.n(var4);
                  var5x = true;
               } else {
                  var5x = this.Rd.f(var4, var3);
               }
            } else if (abG.equalsIgnoreCase(var3)) {
               this.Rd.a(var4, var5);
               var5x = true;
            } else {
               int var6x = var3.indexOf(58);
               var5x = var6x > 0 && var6x + 1 < var3.length() && this.Rd.a(var4, var5, var3.substring(0, var6x), var3.substring(var6x + 1));
            }

            boolean var7x = var5x;
            this.a(var1, () -> {
               if (!var7x) {
                  this.QW.g(var1, abH);
               }

               this.a(var1, var4, fc.VISUALS, 0, true);
            });
         });
      }
   }

   private void c(Player var1, String var2) {
      Bukkit.dispatchCommand(var1, var2);
   }

   private void a(Player var1, NPC var2, fc var3, String var4) {
      this.c(var1, var4);
      NexusCoreAPI.in().a(var1, () -> this.a(var1, var2, var3, 0, false), 3L);
   }

   private ItemStack a(Equipment$EquipmentSlot var1, ItemStack var2) {
      if (var2 != null && !var2.getType().isAir()) {
         ItemStack var3 = var2.clone();
         ItemMeta var4 = var3.getItemMeta();
         if (var4 != null) {
            ArrayList var5 = var4.hasLore() && var4.getLore() != null ? new ArrayList<>(var4.getLore()) : new ArrayList();
            var5.add("");
            var5.add(this.an(Rz + this.b(var1)));
            var5.add(this.an(RA));
            var5.add(this.an(Ry));
            var4.setLore(var5);
            var3.setItemMeta(var4);
         }

         return var3;
      } else {
         return this.a(Material.WHITE_STAINED_GLASS_PANE, Rv + this.b(var1), Rw, "", Rx, Ry);
      }
   }

   private String b(Equipment$EquipmentSlot var1) {
      return this.ao(var1.name());
   }

   private void b(Inventory var1) {
      ItemStack var2 = this.a(Material.BLACK_STAINED_GLASS_PANE, RB);
      ItemMeta var3 = var2.getItemMeta();
      if (var3 != null) {
         var3.setHideTooltip(true);
         var2.setItemMeta(var3);
      }

      for (int var4 = 0; var4 < var1.getSize(); var4++) {
         var1.setItem(var4, var2);
      }
   }

   private boolean b(Player var1) {
      long var2 = System.nanoTime();
      Long var4 = this.QQ.put(var1.getUniqueId(), var2);
      return var4 == null || var2 - var4 >= 125000000L;
   }

   private boolean a(ItemStack var1) {
      if (var1 != null && !var1.getType().isAir()) {
         ItemMeta var2 = var1.getItemMeta();
         return var2 != null && var2.isHideTooltip();
      } else {
         return true;
      }
   }

   private void c(Player var1) {
      ItemStack var2 = var1.getOpenInventory().getCursor();
      if (this.b(var2) != null) {
         var1.getOpenInventory().setCursor(new ItemStack(Material.AIR));
      }
   }

   private String b(ItemStack var1) {
      if (var1 != null && !var1.getType().isAir()) {
         ItemMeta var2 = var1.getItemMeta();
         return var2 == null ? null : var2.getPersistentDataContainer().get(this.QS, PersistentDataType.STRING);
      } else {
         return null;
      }
   }

   private ItemStack a(eN var1, boolean var2) {
      ItemStack var4 = this.a(
         switch (var1.gp()) {
            case MESSAGE -> Material.WRITABLE_BOOK;
            case PLAYER_COMMAND -> Material.COMMAND_BLOCK;
            case CONSOLE_COMMAND -> Material.REPEATING_COMMAND_BLOCK;
            case TELEPORT -> Material.ENDER_PEARL;
            case WAIT -> Material.CLOCK;
            case SET_STATE, ADD_STATE, CLEAR_STATE -> Material.COMPARATOR;
            case CONDITION_PERMISSION, CONDITION_ITEM, CONDITION_STATE_EQUALS, CONDITION_STATE_AT_LEAST, CONDITION_CHANCE -> Material.OBSERVER;
            case LOOP -> Material.RECOVERY_COMPASS;
            case OPEN_SHOP -> Material.EMERALD;
            case END -> Material.BARRIER;
            default -> Material.REDSTONE_TORCH;
         },
         (var2 ? RC : RD) + RE + var1.id() + RB + this.ao(var1.gp().name()),
         var1.value().isEmpty() ? RF : Rk + var1.value(),
         RG + (var1.I().isEmpty() ? RH : RE + var1.I()),
         var1.gm().isEmpty() ? RI : RJ + var1.gm(),
         "",
         RK,
         RL,
         RM,
         RN,
         RO,
         RP
      );
      ItemMeta var5 = var4.getItemMeta();
      if (var5 != null) {
         var5.getPersistentDataContainer().set(this.QS, PersistentDataType.STRING, var1.id());
         if (var2) {
            var5.addEnchant(Enchantment.UNBREAKING, 1, true);
         }

         var4.setItemMeta(var5);
      }

      return var4;
   }

   private void a(InventoryDragEvent var1, fb var2) {
      if (var1.getWhoClicked() instanceof Player) {
         Player var3 = (Player)var1.getWhoClicked();
         String var4 = this.b(var1.getOldCursor());
         ff var5 = this.QU.get(var3.getUniqueId());
         NPC var6 = this.QX.h(var2.gA());
         if (var4 != null && var5 != null && var6 != null) {
            Integer var7 = null;

            for (Integer var9 : var1.getRawSlots()) {
               if (var9 >= 0 && var9 < 45) {
                  var7 = var9;
                  break;
               }
            }

            if (var7 != null) {
               int var10 = var7;
               var1.getView().setCursor(new ItemStack(Material.AIR));
               var5.abL = null;
               this.a(var3, var6, var5.abN, var4, var10);
            }
         }
      }
   }

   private void a(Player var1, fb var2, InventoryClickEvent var3) {
      NPC var4 = this.QX.h(var2.gA());
      if (var4 == null) {
         var1.closeInventory();
      } else if (var2.gC() == fc.GRAPH_PALETTE) {
         this.a(var1, var4, var3.getRawSlot());
      } else {
         ff var5 = this.QU.computeIfAbsent(var1.getUniqueId(), var0 -> new ff(eG.RIGHT_CLICK));
         int var6 = var3.getRawSlot();
         if (var6 >= 45) {
            this.c(var1);
            var5.abL = null;
            var5.abK = null;
            if (var6 != 45 && var6 != 46 && var6 != 47) {
               if (var6 == 48) {
                  this.b(var1, var4, var5.abN, true);
               } else if (var6 == 49) {
                  this.a(var1, var4, var5.abN);
               } else if (var6 == 51) {
                  this.a(var1, var4, fc.ACTIONS, 0, true);
               } else if (var6 == 52) {
                  this.c(var4, () -> {
                     this.QV.a(var4, var1, abD);
                     this.QT.a(var4, var5.abN);
                     this.a(var1, () -> this.a(var1, var4, var5.abN, false));
                  });
               } else if (var6 == 53) {
                  var1.closeInventory();
               }
            } else {
               var5.abN = var6 == 45 ? eG.ANY_CLICK : (var6 == 46 ? eG.LEFT_CLICK : eG.RIGHT_CLICK);
               this.a(var1, var4, var5.abN, true);
            }
         } else {
            String var7 = this.b(var3.getCurrentItem());
            String var8 = this.b(var3.getCursor());
            if (var8 != null && var6 < 45) {
               var3.getView().setCursor(new ItemStack(Material.AIR));
               var5.abL = null;
               this.a(var1, var4, var5.abN, var8, var6);
            } else if (var7 != null) {
               if (var5.abK != null) {
                  String var11 = var5.abK;
                  boolean var10 = var5.abM;
                  var5.abK = null;
                  this.c(var4, () -> {
                     this.QV.a(var4, var1, abC);

                     try {
                        this.QT.a(var4, var5.abN, var11, var7, var10);
                        this.a(var1, () -> this.a(var1, var4, var5.abN, false));
                     } catch (IllegalArgumentException var8x) {
                        this.a(var1, () -> {
                           this.QW.g(var1, Rt + var8x.getMessage());
                           this.a(var1, var4, var5.abN, false);
                        });
                     }
                  });
               } else {
                  ClickType var9 = var3.getClick();
                  if (var9 == ClickType.RIGHT || var9 == ClickType.SHIFT_RIGHT) {
                     var5.abK = var7;
                     var5.abM = var9 == ClickType.SHIFT_RIGHT;
                     this.QW.g(var1, RQ + (var5.abM ? RR : RS) + RT);
                  } else if (var9 == ClickType.MIDDLE) {
                     this.c(var4, () -> {
                        this.QV.a(var4, var1, abB);
                        this.QT.b(var4, var5.abN, var7);
                        this.a(var1, () -> this.a(var1, var4, var5.abN, false));
                     });
                  } else if (var9 == ClickType.DROP || var9 == ClickType.CONTROL_DROP) {
                     this.c(var4, () -> {
                        this.QV.a(var4, var1, abA);
                        this.QT.a(var4, var5.abN, var7);
                        this.a(var1, () -> this.a(var1, var4, var5.abN, false));
                     });
                  } else if (var9 == ClickType.DOUBLE_CLICK) {
                     this.a(var1, var4, var5.abN, var7);
                  } else if (var9 == ClickType.LEFT) {
                     if (var3.getCursor() != null && !var3.getCursor().getType().isAir()) {
                        this.QW.g(var1, RU);
                        return;
                     }

                     var5.abL = var7;
                     var3.getView().setCursor(var3.getCurrentItem().clone());
                     this.QW.g(var1, RV);
                  }
               }
            }
         }
      }
   }

   private void a(Player var1, NPC var2, int var3) {
      ff var4 = this.QU.computeIfAbsent(var1.getUniqueId(), var0 -> new ff(eG.RIGHT_CLICK));
      if (var3 == 45) {
         this.a(var1, var2, var4.abN, true);
      } else if (var3 == 49) {
         var1.closeInventory();
      } else {
         int var5 = var3 - 9;
         eO[] var6 = eO.values();
         if (var5 >= 0 && var5 < var6.length) {
            eO var7 = var6[var5];
            if (var7 != eO.END && var7 != eO.OPEN_SHOP && var7 != eO.LOOP) {
               this.a(var1, var2, var4.abN, var7, null, this.a(var7));
            } else {
               this.c(var2, () -> {
                  this.QV.a(var2, var1, abz);
                  this.QT.a(var2, var4.abN, var7, "");
                  this.a(var1, () -> this.a(var1, var2, var4.abN, true));
               });
            }
         }
      }
   }

   private void a(Player var1, NPC var2, eG var3, String var4) {
      this.c(var2, () -> {
         eN var5 = null;

         for (eN var7 : this.QT.d(var2, var3).gk()) {
            if (var7.id().equals(var4)) {
               var5 = var7;
               break;
            }
         }

         eN var8 = var5;
         if (var8 != null && var8.gp() != eO.END && var8.gp() != eO.OPEN_SHOP) {
            this.a(var1, () -> this.a(var1, var2, var3, var8.gp(), var8.id(), this.a(var8.gp()) + aby + var8.value()));
         }
      });
   }

   private String a(eO var1) {
      switch (var1) {
         case MESSAGE:
            return RW;
         case PLAYER_COMMAND:
         case CONSOLE_COMMAND:
            return RX;
         case TELEPORT:
            return RY;
         case WAIT:
            return RZ;
         case SET_STATE:
         case ADD_STATE:
         case CONDITION_STATE_EQUALS:
         case CONDITION_STATE_AT_LEAST:
            return Sa;
         case CLEAR_STATE:
            return Sb;
         case CONDITION_PERMISSION:
            return Sc;
         case CONDITION_ITEM:
            return Sd;
         case CONDITION_CHANCE:
            return Se;
         case LOOP:
         case OPEN_SHOP:
         case END:
         default:
            return Sh;
         case PLAY_SOUND:
            return Sf;
         case SEND_TO_SERVER:
            return Sg;
      }
   }

   private void a(Player var1, NPC var2, eG var3, String var4, int var5) {
      this.c(var2, () -> {
         this.QV.a(var2, var1, abx);

         try {
            this.QT.a(var2, var3, var4, var5 % 9, var5 / 9);
         } catch (IllegalArgumentException var7) {
            this.a(var1, () -> this.QW.g(var1, Rt + var7.getMessage()));
         }

         this.a(var1, () -> this.a(var1, var2, var3, false));
      });
   }

   private void c(NPC var1, Runnable var2) {
      Entity var3 = var1.jw();
      if (var3 == null) {
         NexusCoreAPI.in().i(var2);
      } else {
         NexusCoreAPI.in().b(var3, var2);
      }
   }

   private void a(Player var1, NPC var2, eG var3) {
      this.c(var2, () -> {
         eQ var4 = this.QT.a(this.QT.d(var2, var3));
         this.a(var1, () -> {
            if (var4.gq().isEmpty() && var4.gr().isEmpty()) {
               this.QW.g(var1, abu);
            } else {
               for (String var6 : var4.gq()) {
                  this.QW.g(var1, abv + var6);
               }

               for (String var8 : var4.gr()) {
                  this.QW.g(var1, abw + var8);
               }
            }

            this.a(var1, var2, var3, false);
         });
      });
   }

   private void b(Player var1, NPC var2, int var3) {
      String var4 = fI.s(var2);
      if (var3 == 20) {
         this.a(var1, var2, fc.ACTIONS, fg.ACTION_MESSAGE, Si);
      } else if (var3 == 22) {
         this.a(var1, var2, fc.ACTIONS, fg.ACTION_PLAYER_COMMAND, Sj);
      } else if (var3 == 24) {
         this.a(var1, var2, fc.ACTIONS, fg.ACTION_CONSOLE_COMMAND, Sk);
      } else if (var3 == 30) {
         this.a(var1, var2, fc.ACTIONS, fg.ACTION_TELEPORT, Sl);
      } else if (var3 == 32) {
         this.a(var1, var2, fc.ACTIONS, fg.COOLDOWN, Sm);
      } else if (var3 == 31) {
         this.a((CommandSender)var1, var2, eG.RIGHT_CLICK);
      } else if (var3 == 40) {
         this.a(var1, var2, fc.ACTIONS, Sn + var4 + So);
         this.c(var1, Sn + var4 + Sp);
         this.c(var1, Sn + var4 + Sq);
      } else if (var3 == 45) {
         this.a(var1, var2, fc.EDITOR, 0, true);
      } else if (var3 == 49) {
         var1.closeInventory();
      }
   }

   private void c(Player var1, NPC var2, int var3) {
      String var4 = fI.s(var2);
      if (var3 == 20) {
         this.a(var1, var2, fc.APPEARANCE, fg.DISPLAY_NAME, Sr);
      } else if (var3 == 22) {
         this.a(var1, var2, fc.APPEARANCE, fg.SKIN, Ss);
      } else if (var3 == 24) {
         this.a(var1, var2, fc.TYPES, 0, true);
      } else if (var3 == 29) {
         this.a(var1, var2, fc.POSES, 0, true);
      } else if (var3 == 31) {
         this.a(var1, var2, fc.APPEARANCE, fg.ROTATION, St);
      } else if (var3 == 33) {
         this.a(var1, var2, fc.APPEARANCE, Su + var4);
      } else if (var3 == 38) {
         this.a(var1, var2, fc.SKIN_LAYERS, 0, true);
      } else if (var3 == 40) {
         this.a(var1, var2, fc.APPEARANCE, fg.SCALE, Sv);
      } else if (var3 == 42) {
         this.a(var1, var2, fc.APPEARANCE, Sw + var4);
      } else if (var3 == 45) {
         this.a(var1, var2, fc.EDITOR, 0, true);
      } else if (var3 == 49) {
         var1.closeInventory();
      }
   }

   private void d(Player var1, NPC var2, int var3) {
      String var4 = fI.s(var2);
      if (var3 == 20) {
         this.a(var1, var2, fc.BEHAVIOR, Sx + var4);
      } else if (var3 == 22) {
         this.a(var1, var2, fc.BEHAVIOR, fg.LOOK_DISTANCE, Sy);
      } else if (var3 == 24) {
         this.a(var1, var2, fc.BEHAVIOR, Sz + var4);
      } else if (var3 == 29) {
         this.a(var1, var2, fc.BEHAVIOR, SA + var4 + SB);
      } else if (var3 == 31) {
         this.a(var1, var2, fc.BEHAVIOR, SA + var4 + SC);
      } else if (var3 == 33) {
         this.a(var1, var2, fc.BEHAVIOR, SD + var4 + SE);
      } else if (var3 == 40) {
         this.a(var1, var2, fc.BEHAVIOR, fg.COOLDOWN, SF);
      } else if (var3 == 42) {
         this.a(var1, var2, fc.BEHAVIOR, SG + var4 + SH);
      } else if (var3 == 45) {
         this.a(var1, var2, fc.EDITOR, 0, true);
      } else if (var3 == 49) {
         var1.closeInventory();
      }
   }

   private void e(Player var1, NPC var2, int var3) {
      if (var3 == 20) {
         this.a(var1, var2, fc.BLUEPRINTS, fg.BLUEPRINT_SAVE, SI);
      } else {
         int var4 = this.g(QL, var3);
         List var5 = this.gG();
         if (var4 >= 0 && var4 < var5.size()) {
            String var6 = ((Template)var5.get(var4)).nC().getKey();
            this.a(var1, var2, fc.BLUEPRINTS, SJ + fI.s(var2) + SK + var6);
         } else if (var3 == 45) {
            this.a(var1, var2, fc.EDITOR, 0, true);
         } else if (var3 == 49) {
            var1.closeInventory();
         }
      }
   }

   private void f(Player var1, NPC var2, int var3) {
      String var4 = fI.s(var2);
      if (var3 == 20) {
         this.a(var1, var2, fc.DIALOGUE, fg.DIALOGUE_ADD, SL);
      } else if (var3 == 22) {
         this.a(var1, var2, fc.DIALOGUE, fg.DIALOGUE_COOLDOWN, SM);
      } else if (var3 == 24) {
         this.a(var1, var2, fc.DIALOGUE, SN + var4 + SO);
      } else if (var3 == 45) {
         this.a(var1, var2, fc.EDITOR, 0, true);
      } else if (var3 == 49) {
         var1.closeInventory();
      }
   }

   private void g(Player var1, NPC var2, int var3) {
      String var4 = fI.s(var2);
      if (var3 == 20) {
         this.a(var1, var2, fc.HOLOGRAM, fg.HOLOGRAM_ADD, SP);
      } else if (var3 == 22) {
         this.a(var1, var2, fc.HOLOGRAM, fg.HOLOGRAM_HEIGHT, SQ);
      } else if (var3 == 24) {
         this.a(var1, var2, fc.HOLOGRAM, fg.HOLOGRAM_DISTANCE, SR);
      } else if (var3 == 30) {
         this.a(var1, var2, fc.HOLOGRAM, SS + var4 + SO);
      } else if (var3 == 45) {
         this.a(var1, var2, fc.EDITOR, 0, true);
      } else if (var3 == 49) {
         var1.closeInventory();
      }
   }

   private void h(Player var1, NPC var2, int var3) {
      String var4 = fI.s(var2);
      String var5 = null;
      if (var3 == 10) {
         var5 = SU;
      } else if (var3 == 12) {
         var5 = SV;
      } else if (var3 == 14) {
         var5 = SW;
      } else if (var3 == 16) {
         var5 = SX;
      } else if (var3 == 28) {
         var5 = SY;
      } else if (var3 == 30) {
         var5 = SZ;
      } else if (var3 == 32) {
         var5 = Ta;
      } else if (var3 == 34) {
         var5 = Tb;
      }

      if (var5 != null) {
         this.a(var1, var2, fc.MECHANICS, Tc + var4 + RB + var5);
      } else if (var3 == 19) {
         this.a(var1, var2, fc.MECHANICS, Tc + var4 + Td);
      } else if (var3 == 21) {
         this.a(var1, var2, fc.MECHANICS, Tc + var4 + Te);
      } else if (var3 == 23) {
         this.a(var1, var2, fc.MECHANICS, Tc + var4 + Tf);
      } else if (var3 == 25) {
         this.a(var1, var2, fc.MECHANICS, Tc + var4 + Tg);
      } else if (var3 == 38) {
         this.a(var1, var2, fc.MECHANICS, Tc + var4 + Th);
      } else if (var3 == 40) {
         this.a(var1, var2, fc.MECHANICS, fg.ACTIVATION_RANGE, Ti);
      } else if (var3 == 42) {
         this.a(var1, var2, fc.FORCEFIELD, 0, true);
      } else if (var3 == 44) {
         this.a(var1, var2, fc.HITBOX, 0, true);
      } else if (var3 == 45) {
         this.a(var1, var2, fc.EDITOR, 0, true);
      } else if (var3 == 49) {
         var1.closeInventory();
      }
   }

   private void i(Player var1, NPC var2, int var3) {
      String var4 = fI.s(var2);
      if (var3 == 20) {
         this.a(var1, var2, fc.OWNERSHIP, fg.OWNER, Tj);
      } else if (var3 == 24) {
         this.a(var1, var2, fc.OWNERSHIP, Tk + var4 + Tl);
      } else if (var3 == 45) {
         this.a(var1, var2, fc.EDITOR, 0, true);
      } else if (var3 == 49) {
         var1.closeInventory();
      }
   }

   private void j(Player var1, NPC var2, int var3) {
      String var4 = null;
      if (var3 == 20) {
         var4 = Tm;
      } else if (var3 == 22) {
         var4 = Tn;
      } else if (var3 == 24) {
         var4 = To;
      } else if (var3 == 30) {
         var4 = Tp;
      } else if (var3 == 32) {
         var4 = Tq;
      } else {
         if (var3 == 40) {
            this.a(var1, var2, fc.SKIN_LAYERS, Tr + fI.s(var2) + Ts);
            return;
         }

         if (var3 == 42) {
            this.a(var1, var2, fc.SKIN_LAYERS, Tr + fI.s(var2) + Tt);
            return;
         }
      }

      if (var4 != null) {
         this.a(var1, var2, fc.SKIN_LAYERS, Tr + fI.s(var2) + Tu + var4);
      } else if (var3 == 45) {
         this.a(var1, var2, fc.APPEARANCE, 0, true);
      } else if (var3 == 49) {
         var1.closeInventory();
      }
   }

   private void k(Player var1, NPC var2, int var3) {
      String var4 = fI.s(var2);
      if (var3 == 20) {
         this.a(var1, var2, fc.SOUND, Tv + var4 + Th);
      } else if (var3 == 22) {
         this.a(var1, var2, fc.SOUND, fg.SOUND_AMBIENT, Tw);
      } else if (var3 == 24) {
         this.a(var1, var2, fc.SOUND, fg.SOUND_HURT, Tw);
      } else if (var3 == 31) {
         this.a(var1, var2, fc.SOUND, fg.SOUND_DEATH, Tw);
      } else if (var3 == 40) {
         this.a(var1, var2, fc.SOUND, Tv + var4 + Tx);
      } else if (var3 == 45) {
         this.a(var1, var2, fc.EDITOR, 0, true);
      } else if (var3 == 49) {
         var1.closeInventory();
      }
   }

   private void a(Player var1, fb var2, int var3) {
      int var4 = this.g(QK, var3);
      List var5 = this.QX.hH();
      if (var4 >= 0) {
         int var8 = var2.gB() * QK.length + var4;
         if (var8 < var5.size()) {
            NPC var7 = this.QX.h(((fK)var5.get(var8)).hQ());
            if (var7 != null) {
               this.a(var1, var7, fc.EDITOR, 0, true);
            }
         }
      } else {
         int var6 = Math.max(0, (var5.size() - 1) / QK.length);
         if (var3 == 45 && var2.gB() > 0) {
            this.a(var1, var2.gB() - 1, true);
         } else if (var3 == 53 && var2.gB() < var6) {
            this.a(var1, var2.gB() + 1, true);
         } else if (var3 == 48) {
            this.a(var1, null, fc.BROWSER, fg.CREATE_ID, Ty);
         } else if (var3 == 49) {
            var1.closeInventory();
         }
      }
   }

   private void a(Player var1, fb var2, int var3, ClickType var4, ItemStack var5) {
      if (var2.gC() == fc.BROWSER) {
         this.a(var1, var2, var3);
      } else {
         NPC var6 = this.QX.h(var2.gA());
         if (var6 == null) {
            var1.closeInventory();
            this.QW.g(var1, Rr);
         } else {
            switch (var2.gC()) {
               case ACTIONS:
                  this.b(var1, var6, var3);
                  break;
               case APPEARANCE:
                  this.c(var1, var6, var3);
                  break;
               case BEHAVIOR:
                  this.d(var1, var6, var3);
                  break;
               case BLUEPRINTS:
                  this.e(var1, var6, var3);
                  break;
               case CONFIRM_DELETE:
                  this.l(var1, var6, var3);
                  break;
               case EDITOR:
                  this.m(var1, var6, var3);
                  break;
               case DIALOGUE:
                  this.f(var1, var6, var3);
                  break;
               case EQUIPMENT:
                  this.a(var1, var6, var3, var4, var5);
                  break;
               case FOLLOW:
                  this.p(var1, var6, var3);
                  break;
               case FORCEFIELD:
                  this.q(var1, var6, var3);
                  break;
               case HOLOGRAM:
                  this.g(var1, var6, var3);
                  break;
               case HITBOX:
                  this.r(var1, var6, var3);
                  break;
               case MECHANICS:
                  this.h(var1, var6, var3);
                  break;
               case OWNERSHIP:
                  this.i(var1, var6, var3);
                  break;
               case POSES:
                  this.n(var1, var6, var3);
                  break;
               case SKIN_LAYERS:
                  this.j(var1, var6, var3);
                  break;
               case SOUND:
                  this.k(var1, var6, var3);
                  break;
               case TYPES:
                  this.a(var1, var2, var6, var3);
                  break;
               case VISUALS:
                  this.a(var1, var6, var3, var4);
                  break;
               case VISIBILITY:
                  this.o(var1, var6, var3);
                  break;
               case WAYPOINTS:
                  this.s(var1, var6, var3);
            }
         }
      }
   }

   private void l(Player var1, NPC var2, int var3) {
      if (var3 == 22) {
         String var4 = fI.s(var2);
         this.Rc.add(var1.getUniqueId());
         var1.closeInventory();
         this.c(var1, Tz + var4);
         NexusCoreAPI.in().a(var1, () -> this.a(var1, 0, true), 4L);
      } else if (var3 == 30 || var3 == 45) {
         this.a(var1, var2, fc.EDITOR, 0, true);
      }
   }

   private void m(Player var1, NPC var2, int var3) {
      String var4 = fI.s(var2);
      if (var3 == 10) {
         this.a(var1, var2, fc.APPEARANCE, 0, true);
      } else if (var3 == 12) {
         this.a(var1, var2, fc.BEHAVIOR, 0, true);
      } else if (var3 == 14) {
         this.a(var1, var2, fc.VISIBILITY, 0, true);
      } else if (var3 == 16) {
         this.a(var1, var2, fc.MECHANICS, 0, true);
      } else if (var3 == 20) {
         this.a(var1, var2, fc.ACTIONS, 0, true);
      } else if (var3 == 22) {
         this.a(var1, var2, fc.DIALOGUE, 0, true);
      } else if (var3 == 24) {
         this.a(var1, var2, fc.HOLOGRAM, 0, true);
      } else if (var3 == 26) {
         this.a(var1, var2, fc.SOUND, 0, true);
      } else if (var3 == 29) {
         this.a(var1, var2, fc.EQUIPMENT, 0, true);
      } else if (var3 == 31) {
         this.a(var1, var2, fc.WAYPOINTS, 0, true);
      } else if (var3 == 33) {
         this.a(var1, var2, fc.BLUEPRINTS, 0, true);
      } else if (var3 == 35) {
         this.a(var1, var2, fc.VISUALS, 0, true);
      } else if (var3 == 36) {
         this.a(var1, var2, fc.OWNERSHIP, 0, true);
      } else if (var3 == 38) {
         this.a(var1, var2, fc.EDITOR, TA + var4);
      } else if (var3 == 40) {
         this.a(var1, var2, fc.EDITOR, TB + var4);
      } else if (var3 == 42) {
         this.a(var1, var2, fc.EDITOR, TC + var4);
      } else if (var3 == 47) {
         this.c(var1, TD + var4 + TE);
      } else if (var3 == 45) {
         this.a(var1, 0, true);
      } else if (var3 == 49) {
         this.a(var1, var2, fc.CONFIRM_DELETE, 0, true);
      } else if (var3 == 53) {
         var1.closeInventory();
      }
   }

   private void a(Player var1, NPC var2, int var3, ClickType var4) {
      if (var3 == 45) {
         this.a(var1, var2, fc.EDITOR, 0, true);
      } else if (var3 == 49) {
         var1.closeInventory();
      } else if (var3 == 48) {
         this.c(var2, () -> {
            this.QV.a(var2, var1, abt);
            this.Rd.n(var2);

            for (Equipment$EquipmentSlot var6x : Equipment$EquipmentSlot.values()) {
               if (!this.Rd.b(var2, var6x).isEmpty()) {
                  this.Rd.a(var2, var6x);
               }
            }

            this.a(var1, () -> this.a(var1, var2, fc.VISUALS, 0, false));
         });
      } else {
         fg var5 = this.w1(var3);
         if (var5 != null) {
            if (var4 == ClickType.RIGHT) {
               Equipment$EquipmentSlot var7 = this.a(var5);
               this.c(var2, () -> {
                  this.QV.a(var2, var1, var7 == null ? abr : abs);
                  if (var7 == null) {
                     this.Rd.n(var2);
                  } else {
                     this.Rd.a(var2, var7);
                  }

                  this.a(var1, () -> this.a(var1, var2, fc.VISUALS, 0, false));
               });
            } else {
               String var6 = var5 == fg.VISUAL_MODEL ? TF : TG;
               this.a(var1, var2, fc.VISUALS, var5, var6);
            }
         }
      }
   }

   private fg w1(int var1) {
      switch (var1) {
         case 10:
            return fg.VISUAL_MODEL;
         case 11:
         case 12:
         case 13:
         case 14:
         case 15:
         case 16:
         case 17:
         case 18:
         case 19:
         case 24:
         case 25:
         case 26:
         case 27:
         case 28:
         case 29:
         case 31:
         case 33:
         case 34:
         case 35:
         case 36:
         case 37:
         case 38:
         case 39:
         default:
            return null;
         case 20:
            return fg.VISUAL_HELMET;
         case 21:
            return fg.VISUAL_CHESTPLATE;
         case 22:
            return fg.VISUAL_LEGGINGS;
         case 23:
            return fg.VISUAL_BOOTS;
         case 30:
            return fg.VISUAL_HAND;
         case 32:
            return fg.VISUAL_OFF_HAND;
         case 40:
            return fg.VISUAL_BODY;
         case 41:
            return fg.VISUAL_SADDLE;
      }
   }

   private Equipment$EquipmentSlot a(fg var1) {
      switch (var1) {
         case VISUAL_BODY:
            return Equipment$EquipmentSlot.BODY;
         case VISUAL_BOOTS:
            return Equipment$EquipmentSlot.BOOTS;
         case VISUAL_CHESTPLATE:
            return Equipment$EquipmentSlot.CHESTPLATE;
         case VISUAL_HAND:
            return Equipment$EquipmentSlot.HAND;
         case VISUAL_HELMET:
            return Equipment$EquipmentSlot.HELMET;
         case VISUAL_LEGGINGS:
            return Equipment$EquipmentSlot.LEGGINGS;
         case VISUAL_MODEL:
         default:
            return null;
         case VISUAL_OFF_HAND:
            return Equipment$EquipmentSlot.OFF_HAND;
         case VISUAL_SADDLE:
            return Equipment$EquipmentSlot.SADDLE;
      }
   }

   private void a(Player var1, NPC var2, int var3, ClickType var4, ItemStack var5) {
      Equipment$EquipmentSlot var6 = QN.get(var3);
      if (var6 == null) {
         if (var3 == 45) {
            this.a(var1, var2, fc.EDITOR, 0, true);
         } else if (var3 == 48) {
            this.a(var1, var2);
         } else if (var3 == 49) {
            var1.closeInventory();
         }
      } else if (var4 == ClickType.RIGHT || var5 != null && !var5.getType().isAir()) {
         if (var4 == ClickType.RIGHT || var4 == ClickType.LEFT) {
            ItemStack var7 = var4 == ClickType.RIGHT ? null : var5.clone();
            if (var7 != null) {
               var7.setAmount(1);
            }

            boolean var9 = var1.hasPermission(TH) || var1.hasPermission(TI) || var1.hasPermission(TJ);
            boolean var10 = var1.hasPermission(TK);
            UUID var11 = var1.getUniqueId();
            Runnable var12 = () -> {
               Owner var8 = var2.n(Owner.class);
               boolean var9x = var8 == null || var8.isOwnedBy(var11) || var10;
               if (var9 && var9x) {
                  this.QV.a(var2, var1, abp + var6.name().toLowerCase(Locale.ROOT));

                  try {
                     var2.l(Equipment.class).set(var6, var7);
                  } catch (RuntimeException var11x) {
                     this.a(var1, () -> this.QW.g(var1, abq));
                     return;
                  }

                  if (var7 != null && this.c(var6)) {
                     this.a(var1, () -> var1.playSound(var1.getLocation(), Sound.ITEM_ARMOR_EQUIP_CHAIN, 0.8F, 1.0F));
                  }

                  NexusCoreAPI.in().a(var1, () -> this.a(var1, var2, fc.EQUIPMENT, 0, false), 2L);
               } else {
                  this.a(var1, () -> this.QW.g(var1, abo));
               }
            };
            Entity var13 = var2.jw();
            if (var13 == null) {
               NexusCoreAPI.in().i(var12);
            } else {
               NexusCoreAPI.in().b(var13, var12);
            }
         }
      }
   }

   private boolean c(Equipment$EquipmentSlot var1) {
      return var1 == Equipment$EquipmentSlot.HELMET
         || var1 == Equipment$EquipmentSlot.CHESTPLATE
         || var1 == Equipment$EquipmentSlot.LEGGINGS
         || var1 == Equipment$EquipmentSlot.BOOTS;
   }

   private void a(Player var1, NPC var2) {
      boolean var3 = var1.hasPermission(TH) || var1.hasPermission(TI) || var1.hasPermission(TJ);
      boolean var4 = var1.hasPermission(TK);
      UUID var5 = var1.getUniqueId();
      Runnable var6 = () -> {
         Owner var6x = var2.n(Owner.class);
         boolean var7x = var6x == null || var6x.isOwnedBy(var5) || var4;
         if (var3 && var7x) {
            Equipment var8 = var2.l(Equipment.class);
            this.QV.a(var2, var1, abm);

            for (Equipment$EquipmentSlot var12 : Equipment$EquipmentSlot.values()) {
               try {
                  var8.set(var12, null);
               } catch (RuntimeException var14) {
               }
            }

            this.a(var1, () -> {
               this.QW.g(var1, abn);
               this.a(var1, var2, fc.EQUIPMENT, 0, false);
            });
         } else {
            this.a(var1, () -> this.QW.g(var1, abo));
         }
      };
      Entity var7 = var2.jw();
      if (var7 == null) {
         NexusCoreAPI.in().i(var6);
      } else {
         NexusCoreAPI.in().b(var7, var6);
      }
   }

   private void n(Player var1, NPC var2, int var3) {
      if (var3 == 45) {
         this.a(var1, var2, fc.APPEARANCE, 0, true);
      } else {
         List var4 = fB.b(var2.l(MobType.class).getType());
         int var5 = this.g(QM, var3);
         if (var5 >= 0 && var5 < var4.size()) {
            this.a(var1, var2, fc.APPEARANCE, TL + fI.s(var2) + RB + (String)var4.get(var5));
         }
      }
   }

   private void a(Player var1, fb var2, NPC var3, int var4) {
      List var5 = this.gH();
      int var6 = Math.max(0, (var5.size() - 1) / QM.length);
      int var7 = this.g(QM, var4);
      if (var7 >= 0) {
         int var8 = var2.gB() * QM.length + var7;
         if (var8 < var5.size()) {
            this.c(var1, TM + fI.s(var3) + RB + ((EntityType)var5.get(var8)).name());
            NexusCoreAPI.in().a(var1, () -> this.a(var1, var3, fc.APPEARANCE, 0, true), 5L);
         }
      } else if (var4 == 45 && var2.gB() > 0) {
         this.a(var1, var3, fc.TYPES, var2.gB() - 1, true);
      } else if (var4 == 53 && var2.gB() < var6) {
         this.a(var1, var3, fc.TYPES, var2.gB() + 1, true);
      } else if (var4 == 49) {
         this.a(var1, var3, fc.APPEARANCE, 0, true);
      }
   }

   private void o(Player var1, NPC var2, int var3) {
      String var4 = fI.s(var2);
      if (var3 == 20) {
         this.a(var1, var2, fc.VISIBILITY, TN + var4 + TO);
      } else if (var3 == 22) {
         this.a(var1, var2, fc.VISIBILITY, TN + var4 + TP);
      } else if (var3 == 24) {
         this.a(var1, var2, fc.VISIBILITY, TN + var4 + TQ);
      } else if (var3 == 30) {
         this.a(var1, var2, fc.VISIBILITY, fg.VISIBILITY_DISTANCE, TS);
      } else if (var3 == 32) {
         this.a(var1, var2, fc.VISIBILITY, Sw + var4);
      } else if (var3 == 39) {
         this.a(var1, var2, fc.VISIBILITY, fg.VISIBILITY_ADD, TT);
      } else if (var3 == 41) {
         this.a(var1, var2, fc.VISIBILITY, fg.VISIBILITY_REMOVE, TU);
      } else if (var3 == 45) {
         this.a(var1, var2, fc.EDITOR, 0, true);
      } else if (var3 == 49) {
         var1.closeInventory();
      }
   }

   private void p(Player var1, NPC var2, int var3) {
      String var4 = fI.s(var2);
      if (var3 == 20) {
         this.a(var1, var2, fc.FOLLOW, TV + var4 + TW);
      } else if (var3 == 22) {
         this.a(var1, var2, fc.FOLLOW, TV + var4 + SC);
      } else if (var3 == 24) {
         this.a(var1, var2, fc.FOLLOW, TV + var4 + TX);
      } else if (var3 == 31) {
         this.a(var1, var2, fc.FOLLOW, fg.FOLLOW_DISTANCE, TY);
      } else if (var3 == 45) {
         this.a(var1, var2, fc.WAYPOINTS, 0, true);
      } else if (var3 == 49) {
         var1.closeInventory();
      }
   }

   private void q(Player var1, NPC var2, int var3) {
      String var4 = fI.s(var2);
      if (var3 == 20) {
         this.a(var2, var4x -> this.a(var1, () -> this.a(var1, var2, fc.FORCEFIELD, abl + var4 + RB + (var4x.acd ? abg : abh))));
      } else if (var3 == 22) {
         this.a(var1, var2, fc.FORCEFIELD, fg.FORCEFIELD_WIDTH, TZ);
      } else if (var3 == 24) {
         this.a(var1, var2, fc.FORCEFIELD, fg.FORCEFIELD_HEIGHT, Ua);
      } else if (var3 == 30) {
         this.a(var1, var2, fc.FORCEFIELD, fg.FORCEFIELD_STRENGTH, Ub);
      } else if (var3 == 32) {
         this.a(var1, var2, fc.FORCEFIELD, fg.FORCEFIELD_VERTICAL_STRENGTH, Uc);
      } else if (var3 == 45) {
         this.a(var1, var2, fc.MECHANICS, 0, true);
      } else if (var3 == 49) {
         var1.closeInventory();
      }
   }

   private void r(Player var1, NPC var2, int var3) {
      String var4 = fI.s(var2);
      if (var3 == 20) {
         this.a(var2, var4x -> this.a(var1, () -> this.a(var1, var2, fc.HITBOX, Uf + var4 + RB + (var4x.acs ? abg : abh))));
      } else if (var3 == 22) {
         this.a(var1, var2, fc.HITBOX, fg.HITBOX_SCALE, Ud);
      } else if (var3 == 24) {
         this.a(var1, var2, fc.HITBOX, fg.HITBOX_WIDTH, TZ);
      } else if (var3 == 30) {
         this.a(var1, var2, fc.HITBOX, fg.HITBOX_HEIGHT, Ua);
      } else if (var3 == 32) {
         this.a(var1, var2, fc.HITBOX, fg.HITBOX_OFFSET, Ue);
      } else if (var3 == 40) {
         this.a(var1, var2, fc.HITBOX, Uf + var4 + Tx);
      } else if (var3 == 45) {
         this.a(var1, var2, fc.MECHANICS, 0, true);
      } else if (var3 == 49) {
         var1.closeInventory();
      }
   }

   private void s(Player var1, NPC var2, int var3) {
      String var4 = fI.s(var2);
      if (var3 == 19) {
         this.a(var1, var2, fc.WAYPOINTS, SA + var4 + SB);
      } else if (var3 == 20) {
         this.a(var1, var2, fc.WAYPOINTS, SA + var4 + SC);
      } else if (var3 == 21) {
         this.a(var1, var2, fc.WAYPOINTS, SG + var4 + SH);
      } else if (var3 == 22) {
         this.a(var1, var2, fc.WAYPOINTS, SG + var4 + Ug);
      } else if (var3 == 23) {
         this.a(var1, var2, fc.WAYPOINTS, SG + var4 + SO);
      } else if (var3 == 28) {
         this.a(var1, var2, fc.WAYPOINTS, Uh + var4 + Ui);
      } else if (var3 == 29) {
         this.a(var1, var2, fc.WAYPOINTS, Uh + var4 + Uj);
      } else if (var3 == 30) {
         this.a(var2, var4x -> this.a(var1, () -> this.a(var1, var2, fc.WAYPOINTS, Uh + var4 + abi + (var4x.acr.equals(abj) ? abk : abj))));
      } else if (var3 == 31) {
         this.a(var1, var2, fc.WAYPOINTS, fg.HOME_DISTANCE, Uk);
      } else if (var3 == 32) {
         this.a(var1, var2, fc.WAYPOINTS, fg.HOME_DELAY, Ul);
      } else if (var3 == 37) {
         this.a(var2, var4x -> this.a(var1, () -> this.a(var1, var2, fc.WAYPOINTS, Um + var4 + RB + (var4x.adc ? abg : abh))));
      } else if (var3 == 38) {
         this.a(var1, var2, fc.WAYPOINTS, Um + var4 + Ug);
      } else if (var3 == 39) {
         this.a(var1, var2, fc.WAYPOINTS, Um + var4 + Un);
      } else if (var3 == 40) {
         this.a(var1, var2, fc.WAYPOINTS, fg.WANDER_RANGE, Uo);
      } else if (var3 == 41) {
         this.a(var1, var2, fc.WAYPOINTS, fg.WANDER_DELAY, Up);
      } else if (var3 == 42) {
         this.a(var1, var2, fc.WAYPOINTS, Um + var4 + Uq);
      } else if (var3 == 43) {
         this.a(var1, var2, fc.WAYPOINTS, Um + var4 + Ur);
      } else if (var3 == 46) {
         this.a(var1, var2, fc.FOLLOW, 0, true);
      } else if (var3 == 45) {
         this.a(var1, var2, fc.EDITOR, 0, true);
      } else if (var3 == 49) {
         var1.closeInventory();
      }
   }

   private int g(int[] var1, int var2) {
      for (int var3 = 0; var3 < var1.length; var3++) {
         if (var1[var3] == var2) {
            return var3;
         }
      }

      return -1;
   }

   private ItemStack a(Material var1, String var2, String... var3) {
      ItemStack var4 = new ItemStack(this.Rb.b(var1));
      ItemMeta var5 = var4.getItemMeta();
      if (var5 != null) {
         var5.setDisplayName(this.an(this.QW.ba(var2)));
         ArrayList var6 = new ArrayList();

         for (String var10 : var3) {
            var6.add(this.an(this.QW.ba(var10)));
         }

         var5.setLore(var6);
         var5.addItemFlags(ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_ENCHANTS, ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ADDITIONAL_TOOLTIP);
         var4.setItemMeta(var5);
      }

      return var4;
   }

   private ItemStack a(fK var1) {
      Material var2 = this.a(var1.hP());
      String var3 = var1.displayName().isEmpty() ? var1.hO() : var1.displayName();
      return this.a(var2, RD + var3, Us + var1.hO(), Ut + this.ao(var1.hP().name()), "", Uu);
   }

   private void a(Player var1, fb var2, Inventory var3, boolean var4) {
      var2.a(var3);
      if (var1.getOpenInventory().getTopInventory().getHolder() instanceof fb) {
         this.Rc.add(var1.getUniqueId());
         NexusCoreAPI.in().a(var1, () -> this.Rc.remove(var1.getUniqueId()), 1L);
      }

      this.QP.a(var1, var3, var4);
   }

   private void a(Player var1, NPC var2, fc var3, int var4, boolean var5) {
      this.a(var2, var6 -> this.a(var1, () -> {
         if (var1.isOnline()) {
            this.a(var1, var2, var6, var3, var4, var5);
         }
      }));
   }

   private void a(Player var1, NPC var2, fh var3, boolean var4) {
      fb var5 = this.a(var1, fc.ACTIONS, var2, 0);
      Inventory var6 = Bukkit.createInventory(var5, 54, this.am(Uv + var3.acM));
      this.b(var6);
      var6.setItem(4, this.a(Material.TRIPWIRE_HOOK, Uw, Ux + var3.abQ, Uy + var3.acB, Uz + var3.acL, UA + var3.abS + UB));
      var6.setItem(20, this.a(Material.WRITABLE_BOOK, UC, UD));
      var6.setItem(22, this.a(Material.COMMAND_BLOCK, UE, UF));
      var6.setItem(24, this.a(Material.REDSTONE_BLOCK, UG, UH));
      var6.setItem(30, this.a(Material.ENDER_PEARL, UJ, UK));
      var6.setItem(31, this.a(Material.RECOVERY_COMPASS, UL, UM, UN));
      var6.setItem(32, this.a(Material.CLOCK, UO, UQ + var3.abS + UB));
      var6.setItem(40, this.a(Material.BARRIER, UR, US));
      this.a(var6, UT);
      this.a(var1, var5, var6, var4);
   }

   private void a(Player var1, NPC var2, eG var3, boolean var4) {
      this.c(var2, () -> {
         eM var5 = this.QT.d(var2, var3);
         eQ var6 = this.QT.a(var5);
         this.a(var1, () -> this.a(var1, var2, var3, var5, var6, var4));
      });
   }

   private void b(Player var1, NPC var2, eG var3, boolean var4) {
      ff var5 = this.QU.computeIfAbsent(var1.getUniqueId(), var1x -> new ff(var3));
      var5.abN = var3;
      fb var6 = this.a(var1, fc.GRAPH_PALETTE, var2, 0);
      Inventory var7 = Bukkit.createInventory(var6, 54, this.am(UU + var3.name().toLowerCase(Locale.ROOT)));
      this.b(var7);
      eO[] var8 = eO.values();

      for (int var9 = 0; var9 < var8.length && var9 + 9 < 45; var9++) {
         eO var10 = var8[var9];
         var7.setItem(var9 + 9, this.a(this.c(var10), RD + this.ao(var10.name()), this.b(var10), UV));
      }

      var7.setItem(45, this.a(Material.ARROW, UW));
      var7.setItem(49, this.a(Material.BARRIER, UX));
      this.a(var1, var6, var7, var4);
   }

   private void a(Player var1, NPC var2, eG var3, eM var4, eQ var5, boolean var6) {
      ff var7 = this.QU.computeIfAbsent(var1.getUniqueId(), var1x -> new ff(var3));
      var7.abN = var3;
      fb var8 = this.a(var1, fc.GRAPH, var2, 0);
      Inventory var9 = Bukkit.createInventory(var8, 54, this.am(UY + var3.name().toLowerCase(Locale.ROOT)));
      ItemStack var10 = this.a(Material.GRAY_STAINED_GLASS_PANE, RB);
      ItemMeta var11 = var10.getItemMeta();
      if (var11 != null) {
         var11.setHideTooltip(true);
         var10.setItemMeta(var11);
      }

      for (int var12 = 0; var12 < 45; var12++) {
         var9.setItem(var12, var10);
      }

      for (eN var13 : var4.gk()) {
         int var14 = Math.max(0, Math.min(44, var13.go() * 9 + var13.gl()));
         var9.setItem(var14, this.a(var13, var4.gj().equals(var13.id())));
      }

      var9.setItem(45, this.a(Material.COMPARATOR, UZ, Va, var3.name()));
      var9.setItem(46, this.a(Material.IRON_SWORD, Vb, Vc, var3.name()));
      var9.setItem(47, this.a(Material.TRIPWIRE_HOOK, Vd, Ve, var3.name()));
      var9.setItem(48, this.a(Material.LIME_DYE, Vf, Vg));
      var9.setItem(
         49,
         this.a(
            var5.gq().isEmpty() ? Material.LIME_CONCRETE : Material.RED_CONCRETE, var5.gq().isEmpty() ? Vh : Vi, Vj + var5.gq().size(), Vk + var5.gr().size()
         )
      );
      var9.setItem(50, this.a(Material.BOOK, Vl, Vm, Vn, Vo, Vp, Vq));
      var9.setItem(51, this.a(Material.ARROW, Vr));
      var9.setItem(52, this.a(Material.LAVA_BUCKET, Vs, Vt));
      var9.setItem(53, this.a(Material.BARRIER, UX));
      this.a(var1, var8, var9, var6);
   }

   private String b(eO var1) {
      if (var1.isCondition()) {
         return Vu;
      } else if (var1 == eO.LOOP) {
         return Vv;
      } else {
         return var1 == eO.END ? Vw : Vx;
      }
   }

   private Material c(eO var1) {
      switch (var1) {
         case MESSAGE:
            return Material.WRITABLE_BOOK;
         case PLAYER_COMMAND:
            return Material.COMMAND_BLOCK;
         case CONSOLE_COMMAND:
            return Material.REPEATING_COMMAND_BLOCK;
         case TELEPORT:
            return Material.ENDER_PEARL;
         case WAIT:
            return Material.CLOCK;
         case SET_STATE:
         case ADD_STATE:
         case CLEAR_STATE:
         case CONDITION_PERMISSION:
         case CONDITION_ITEM:
         case CONDITION_STATE_EQUALS:
         case CONDITION_STATE_AT_LEAST:
         case CONDITION_CHANCE:
         default:
            return var1.isCondition() ? Material.OBSERVER : Material.COMPARATOR;
         case LOOP:
            return Material.RECOVERY_COMPASS;
         case OPEN_SHOP:
            return Material.EMERALD;
         case END:
            return Material.BARRIER;
      }
   }

   private void b(Player var1, NPC var2, fh var3, boolean var4) {
      fb var5 = this.a(var1, fc.APPEARANCE, var2, 0);
      Inventory var6 = Bukkit.createInventory(var5, 54, this.am(Vy + var3.acM));
      this.b(var6);
      var6.setItem(4, this.a(this.a(var3.acX), RD + var3.abW, Vz + this.ao(var3.acX.name()), VA + this.ao(var3.acJ)));
      var6.setItem(20, this.a(Material.NAME_TAG, VB, UQ + var3.abW, VC));
      var6.setItem(22, this.a(Material.PLAYER_HEAD, VD, VE));
      var6.setItem(24, this.a(this.a(var3.acX), VF, UQ + this.ao(var3.acX.name()), VG));
      var6.setItem(29, this.a(Material.ARMOR_STAND, VH, UQ + this.ao(var3.acJ)));
      var6.setItem(31, this.a(Material.COMPASS, VI, VJ));
      var6.setItem(33, this.a(Material.GLOWSTONE, VK, var3.aci));
      var6.setItem(38, this.a(Material.LEATHER_CHESTPLATE, VL, VM));
      var6.setItem(40, this.a(Material.SLIME_BALL, VN, VO));
      var6.setItem(42, this.a(Material.PLAYER_HEAD, VP, var3.acV));
      this.a(var6, UT);
      this.a(var1, var5, var6, var4);
   }

   private void c(Player var1, NPC var2, fh var3, boolean var4) {
      fb var5 = this.a(var1, fc.BEHAVIOR, var2, 0);
      Inventory var6 = Bukkit.createInventory(var5, 54, this.am(VQ + var3.acM));
      this.b(var6);
      var6.setItem(4, this.a(Material.RECOVERY_COMPASS, VR, VS + this.o(var3.acF), VT + var3.adh));
      var6.setItem(20, this.a(Material.ENDER_EYE, VU, var3.acD));
      var6.setItem(22, this.a(Material.SPYGLASS, VV, UQ + var3.acC));
      var6.setItem(24, this.a(Material.SLIME_BALL, VW, var3.abR));
      var6.setItem(29, this.a(Material.COMPASS, VX, VY));
      var6.setItem(31, this.a(Material.BARRIER, VZ, Wa));
      var6.setItem(33, this.a(Material.TOTEM_OF_UNDYING, Wb, UQ + (var3.acK < 0 ? Wc : var3.acK + Wd), We));
      var6.setItem(40, this.a(Material.CLOCK, Wf, UQ + var3.abS + UB));
      var6.setItem(42, this.a(Material.FILLED_MAP, Wg, Wh));
      this.a(var6, UT);
      this.a(var1, var5, var6, var4);
   }

   private void d(Player var1, NPC var2, fh var3, boolean var4) {
      fb var5 = this.a(var1, fc.BLUEPRINTS, var2, 0);
      Inventory var6 = Bukkit.createInventory(var5, 54, this.am(Wi + var3.acM));
      this.b(var6);
      List var7 = this.gG();
      var6.setItem(4, this.a(Material.KNOWLEDGE_BOOK, Wj, Wk, Wl + var7.size(), Wm));
      var6.setItem(20, this.a(Material.LIME_DYE, Wn, Wo));

      for (int var8 = 0; var8 < var7.size() && var8 < QL.length; var8++) {
         Template var9 = (Template)var7.get(var8);
         var6.setItem(QL[var8], this.a(Material.PAPER, RD + var9.nC().getKey(), Wp + var3.acM));
      }

      this.a(var6, UT);
      this.a(var1, var5, var6, var4);
   }

   private void e(Player var1, NPC var2, fh var3, boolean var4) {
      fb var5 = this.a(var1, fc.DIALOGUE, var2, 0);
      Inventory var6 = Bukkit.createInventory(var5, 54, this.am(Wq + var3.acM));
      this.b(var6);
      var6.setItem(4, this.a(Material.WRITABLE_BOOK, Wr, Ws + var3.abV.size(), UA + var3.abU + UB, Wt));
      var6.setItem(20, this.a(Material.LIME_DYE, Wu));
      var6.setItem(22, this.a(Material.CLOCK, Wv, UQ + var3.abU + UB));
      var6.setItem(24, this.a(Material.RED_DYE, Ww));

      for (int var7 = 0; var7 < var3.abV.size() && var7 < 7; var7++) {
         var6.setItem(28 + var7, this.a(Material.PAPER, Wx + (var7 + 1), Rv + var3.abV.get(var7)));
      }

      this.a(var6, UT);
      this.a(var1, var5, var6, var4);
   }

   private void f(Player var1, NPC var2, fh var3, boolean var4) {
      fb var5 = this.a(var1, fc.HOLOGRAM, var2, 0);
      Inventory var6 = Bukkit.createInventory(var5, 54, this.am(Wy + var3.acM));
      this.b(var6);
      var6.setItem(4, this.a(Material.ARMOR_STAND, Wz, Ws + var3.acl.size(), WA + var3.ack, WB + var3.acm));
      var6.setItem(20, this.a(Material.LIME_DYE, WC));
      var6.setItem(22, this.a(Material.REPEATER, WD, UQ + var3.ack));
      var6.setItem(24, this.a(Material.SPYGLASS, WE, UQ + var3.acm));
      var6.setItem(30, this.a(Material.RED_DYE, WF));

      for (int var7 = 0; var7 < var3.acl.size() && var7 < 7; var7++) {
         var6.setItem(37 + var7, this.a(Material.PAPER, Wx + (var7 + 1), Rv + var3.acl.get(var7)));
      }

      this.a(var6, UT);
      this.a(var1, var5, var6, var4);
   }

   private void g(Player var1, NPC var2, fh var3, boolean var4) {
      fb var5 = this.a(var1, fc.MECHANICS, var2, 0);
      Inventory var6 = Bukkit.createInventory(var5, 54, this.am(WG + var3.acM));
      this.b(var6);
      var6.setItem(4, this.a(Material.PISTON, WH, WI));
      var6.setItem(10, this.a(Material.COMPARATOR, WJ, var3.acE));
      var6.setItem(12, this.a(Material.ANVIL, WK, var3.gravity));
      var6.setItem(14, this.a(Material.ELYTRA, WL, var3.abY));
      var6.setItem(16, this.a(Material.TOTEM_OF_UNDYING, WM, var3.acx));
      var6.setItem(19, this.a(Material.PISTON, WN, var3.acz));
      var6.setItem(21, this.a(Material.LEAD, WO, var3.acA));
      var6.setItem(23, this.a(Material.LODESTONE, WP, var3.acy));
      var6.setItem(25, this.a(Material.ENDER_EYE, WQ, var3.acH));
      var6.setItem(28, this.a(Material.TARGET, WR, var3.acW));
      var6.setItem(30, this.a(Material.IRON_SWORD, WS, var3.abT));
      var6.setItem(32, this.a(Material.HOPPER, WT, var3.acI));
      var6.setItem(34, this.a(Material.HEART_OF_THE_SEA, WU, var3.acU));
      var6.setItem(38, this.a(Material.NOTE_BLOCK, WV, var3.acN));
      var6.setItem(40, this.a(Material.REPEATER, WW, UQ + var3.abO, WX));
      var6.setItem(42, this.a(Material.WIND_CHARGE, WY, WZ, Xa + this.o(var3.acd)));
      var6.setItem(44, this.a(Material.STRUCTURE_VOID, Xb, Xc, Xa + this.o(var3.acs)));
      this.a(var6, UT);
      this.a(var1, var5, var6, var4);
   }

   private void h(Player var1, NPC var2, fh var3, boolean var4) {
      fb var5 = this.a(var1, fc.OWNERSHIP, var2, 0);
      Inventory var6 = Bukkit.createInventory(var5, 54, this.am(Xd + var3.acM));
      this.b(var6);
      var6.setItem(4, this.a(Material.NAME_TAG, Xe, UQ + var3.acG));
      var6.setItem(20, this.a(Material.PLAYER_HEAD, Xf, Xg));
      var6.setItem(24, this.a(Material.COMMAND_BLOCK, Xh, Xi));
      this.a(var6, UT);
      this.a(var1, var5, var6, var4);
   }

   private void i(Player var1, NPC var2, fh var3, boolean var4) {
      fb var5 = this.a(var1, fc.SKIN_LAYERS, var2, 0);
      Inventory var6 = Bukkit.createInventory(var5, 54, this.am(Xj + var3.acM));
      this.b(var6);
      var6.setItem(4, this.a(Material.LEATHER_CHESTPLATE, Xk, Xl));
      var6.setItem(20, this.a(Material.ELYTRA, Xm, var3.acO));
      var6.setItem(22, this.a(Material.LEATHER_HELMET, Xn, var3.acP));
      var6.setItem(24, this.a(Material.LEATHER_CHESTPLATE, Xo, var3.acQ));
      var6.setItem(30, this.a(Material.LEATHER_CHESTPLATE, Xp, var3.acS));
      var6.setItem(32, this.a(Material.LEATHER_LEGGINGS, Xq, var3.acR));
      var6.setItem(40, this.a(Material.LIME_DYE, Xr));
      var6.setItem(42, this.a(Material.GRAY_DYE, Xs));
      this.a(var6, Xt);
      this.a(var1, var5, var6, var4);
   }

   private void j(Player var1, NPC var2, fh var3, boolean var4) {
      fb var5 = this.a(var1, fc.SOUND, var2, 0);
      Inventory var6 = Bukkit.createInventory(var5, 54, this.am(Xu + var3.acM));
      this.b(var6);
      var6.setItem(4, this.a(Material.JUKEBOX, Xv, Xw));
      var6.setItem(20, this.a(Material.NOTE_BLOCK, WV, var3.acN));
      var6.setItem(22, this.a(Material.MUSIC_DISC_CAT, Xx, UQ + var3.abP));
      var6.setItem(24, this.a(Material.MUSIC_DISC_11, Xy, UQ + var3.acT));
      var6.setItem(31, this.a(Material.MUSIC_DISC_13, Xz, UQ + var3.acj));
      var6.setItem(40, this.a(Material.RED_DYE, XA, XB));
      this.a(var6, UT);
      this.a(var1, var5, var6, var4);
   }

   private void a(Player var1, int var2, boolean var3) {
      List var4 = this.QX.hH();
      int var5 = Math.max(0, (var4.size() - 1) / QK.length);
      int var6 = Math.max(0, Math.min(var5, var2));
      fb var7 = new fb(var1.getUniqueId(), fc.BROWSER, null, var6);
      Inventory var8 = Bukkit.createInventory(var7, 54, this.am(XC + (var6 + 1) + XD + (var5 + 1)));
      this.b(var8);
      int var9 = var6 * QK.length;

      for (int var10 = 0; var10 < QK.length; var10++) {
         int var11 = var9 + var10;
         if (var11 >= var4.size()) {
            break;
         }

         var8.setItem(QK[var10], this.a((fK)var4.get(var11)));
      }

      var8.setItem(4, this.a(Material.NETHER_STAR, XE, XF, XG + var4.size()));
      var8.setItem(45, this.a(var6 > 0 ? Material.ARROW : Material.GRAY_DYE, var6 > 0 ? XH : XI));
      var8.setItem(48, this.a(Material.LIME_DYE, XJ, XK));
      var8.setItem(49, this.a(Material.BARRIER, UX));
      var8.setItem(53, this.a(var6 < var5 ? Material.ARROW : Material.GRAY_DYE, var6 < var5 ? XL : XM));
      this.a(var1, var7, var8, var3);
   }

   private void k(Player var1, NPC var2, fh var3, boolean var4) {
      fb var5 = this.a(var1, fc.CONFIRM_DELETE, var2, 0);
      Inventory var6 = Bukkit.createInventory(var5, 45, this.am(XN + var3.acM));
      this.b(var6);
      var6.setItem(13, this.a(Material.TNT, XO, XP, XQ + var3.acM));
      var6.setItem(22, this.a(Material.RED_CONCRETE, XR, XS));
      var6.setItem(30, this.a(Material.LIME_CONCRETE, XT));
      this.a(var1, var5, var6, var4);
   }

   private void l(Player var1, NPC var2, fh var3, boolean var4) {
      fb var5 = this.a(var1, fc.EDITOR, var2, 0);
      Inventory var6 = Bukkit.createInventory(var5, 54, this.am(XU + var3.acM));
      this.b(var6);
      var6.setItem(4, this.a(this.a(var3.acX), XV + var3.abW, XW + var3.acM, Ut + this.ao(var3.acX.name()), XX + (var3.spawned ? XY : XZ)));
      var6.setItem(10, this.a(Material.AMETHYST_SHARD, Ya, Yb));
      var6.setItem(12, this.a(Material.RECOVERY_COMPASS, VR, Yc));
      var6.setItem(14, this.a(Material.ENDER_EYE, Yd, Ye));
      var6.setItem(16, this.a(Material.PISTON, Yf, Yg));
      var6.setItem(20, this.a(Material.TRIPWIRE_HOOK, Yh, Yi));
      var6.setItem(22, this.a(Material.WRITABLE_BOOK, Yj, Yk));
      var6.setItem(24, this.a(Material.ARMOR_STAND, Yl, Ym));
      var6.setItem(26, this.a(Material.JUKEBOX, Yn, Yo));
      var6.setItem(29, this.a(Material.NETHERITE_CHESTPLATE, Yp, Yq));
      var6.setItem(31, this.a(Material.FILLED_MAP, Yr, Ys));
      var6.setItem(33, this.a(Material.KNOWLEDGE_BOOK, Yt, Yu));
      var6.setItem(35, this.a(Material.ITEM_FRAME, Yv, Yw));
      var6.setItem(36, this.a(Material.NAME_TAG, Yx, Yy));
      var6.setItem(38, this.a(Material.ENDER_PEARL, Yz));
      var6.setItem(40, this.a(Material.LODESTONE, YA));
      var6.setItem(42, this.a(Material.ANVIL, YB, YC));
      var6.setItem(47, this.a(Material.EMERALD, YD, YE));
      var6.setItem(45, this.a(Material.ARROW, YF));
      var6.setItem(49, this.a(Material.RED_CONCRETE, YG));
      var6.setItem(53, this.a(Material.BARRIER, UX));
      this.a(var1, var5, var6, var4);
   }

   private void m(Player var1, NPC var2, fh var3, boolean var4) {
      fb var5 = this.a(var1, fc.VISUALS, var2, 0);
      Inventory var6 = Bukkit.createInventory(var5, 54, this.am(YH + var3.acM));
      this.b(var6);
      var6.setItem(4, this.a(Material.PAINTING, YI, YJ, YK));
      var6.setItem(10, this.a(Material.ARMOR_STAND, YL, UQ + this.al(var3.adl), YM, Ry));

      for (Entry var8 : QN.entrySet()) {
         int var9 = (Integer)var8.getKey();
         Equipment$EquipmentSlot var10 = (Equipment$EquipmentSlot)var8.getValue();
         var6.setItem(
            var9,
            this.a(
               var3.abX.get(var10) == null ? Material.ITEM_FRAME : var3.abX.get(var10).getType(), RD + this.b(var10), YN + this.al(var3.adk.get(var10)), YO, Ry
            )
         );
      }

      var6.setItem(37, this.a(Material.PAPER, YP, YQ));
      var6.setItem(39, this.a(Material.ORANGE_DYE, YR, YS));
      var6.setItem(43, this.a(Material.NETHER_STAR, YT, YU));
      var6.setItem(48, this.a(Material.LAVA_BUCKET, YV, YW));
      this.a(var6, UT);
      this.a(var1, var5, var6, var4);
   }

   private String al(String var1) {
      return var1 != null && !var1.isEmpty() ? var1 : YX;
   }

   private ItemStack a(Material var1, String var2, String var3) {
      boolean var4 = this.Rd.bg(var3);
      return this.a(var1, (var4 ? RC : YY) + var2, var4 ? YZ : Za);
   }

   private void n(Player var1, NPC var2, fh var3, boolean var4) {
      fb var5 = this.a(var1, fc.EQUIPMENT, var2, 0);
      Inventory var6 = Bukkit.createInventory(var5, 54, this.am(Zb + var3.acM));
      this.b(var6);
      var6.setItem(4, this.a(Material.NETHERITE_CHESTPLATE, Zc, Zd, Ze, Zf));

      for (Entry var8 : QN.entrySet()) {
         var6.setItem((Integer)var8.getKey(), this.a((Equipment$EquipmentSlot)var8.getValue(), var3.abX.get(var8.getValue())));
      }

      var6.setItem(48, this.a(Material.LAVA_BUCKET, Zg, Zh));
      this.a(var6, UT);
      this.a(var1, var5, var6, var4);
   }

   private void o(Player var1, NPC var2, fh var3, boolean var4) {
      fb var5 = this.a(var1, fc.FOLLOW, var2, 0);
      Inventory var6 = Bukkit.createInventory(var5, 54, this.am(Zi + var3.acM));
      this.b(var6);
      var6.setItem(4, this.a(Material.LEAD, Zj, Zk + this.o(var3.aca), Zl + var3.acc, Zm + var3.abZ, Zn + this.o(var3.acb)));
      var6.setItem(20, this.a(Material.PLAYER_HEAD, Zo, Zp));
      var6.setItem(22, this.a(Material.BARRIER, Zq));
      var6.setItem(24, this.a(Material.IRON_SWORD, Zr, var3.acb));
      var6.setItem(31, this.a(Material.SPYGLASS, Zs, UQ + var3.abZ));
      this.a(var6, Zt);
      this.a(var1, var5, var6, var4);
   }

   private void p(Player var1, NPC var2, fh var3, boolean var4) {
      fb var5 = this.a(var1, fc.FORCEFIELD, var2, 0);
      Inventory var6 = Bukkit.createInventory(var5, 54, this.am(Zu + var3.acM));
      this.b(var6);
      var6.setItem(4, this.a(Material.WIND_CHARGE, Zv, Zw, Xa + this.o(var3.acd)));
      var6.setItem(20, this.a(Material.LEVER, Zx, var3.acd));
      var6.setItem(22, this.a(Material.PISTON, Zy, UQ + var3.ach));
      var6.setItem(24, this.a(Material.LIGHTNING_ROD, Zz, UQ + var3.ace));
      var6.setItem(30, this.a(Material.SLIME_BALL, ZA, UQ + var3.acf));
      var6.setItem(32, this.a(Material.FIREWORK_ROCKET, ZB, UQ + var3.acg));
      this.a(var6, ZC);
      this.a(var1, var5, var6, var4);
   }

   private void q(Player var1, NPC var2, fh var3, boolean var4) {
      fb var5 = this.a(var1, fc.HITBOX, var2, 0);
      Inventory var6 = Bukkit.createInventory(var5, 54, this.am(ZD + var3.acM));
      this.b(var6);
      var6.setItem(4, this.a(Material.STRUCTURE_VOID, Xb, ZE, Xa + this.o(var3.acs)));
      var6.setItem(20, this.a(Material.LEVER, ZF, var3.acs));
      var6.setItem(22, this.a(Material.SPYGLASS, VN, UQ + var3.acv));
      var6.setItem(24, this.a(Material.PISTON, Zy, UQ + var3.acw));
      var6.setItem(30, this.a(Material.LIGHTNING_ROD, Zz, UQ + var3.act));
      var6.setItem(32, this.a(Material.RECOVERY_COMPASS, ZG, UQ + var3.acu));
      var6.setItem(40, this.a(Material.BRUSH, ZH, ZI));
      this.a(var6, ZC);
      this.a(var1, var5, var6, var4);
   }

   private void a(Player var1, NPC var2, fh var3, fc var4, int var5, boolean var6) {
      switch (var4) {
         case ACTIONS:
            this.a(var1, var2, var3, var6);
            break;
         case APPEARANCE:
            this.b(var1, var2, var3, var6);
            break;
         case BEHAVIOR:
            this.c(var1, var2, var3, var6);
            break;
         case BLUEPRINTS:
            this.d(var1, var2, var3, var6);
            break;
         case CONFIRM_DELETE:
            this.k(var1, var2, var3, var6);
            break;
         case EDITOR:
         default:
            this.l(var1, var2, var3, var6);
            break;
         case DIALOGUE:
            this.e(var1, var2, var3, var6);
            break;
         case EQUIPMENT:
            this.n(var1, var2, var3, var6);
            break;
         case FOLLOW:
            this.o(var1, var2, var3, var6);
            break;
         case FORCEFIELD:
            this.p(var1, var2, var3, var6);
            break;
         case HOLOGRAM:
            this.f(var1, var2, var3, var6);
            break;
         case HITBOX:
            this.q(var1, var2, var3, var6);
            break;
         case MECHANICS:
            this.g(var1, var2, var3, var6);
            break;
         case OWNERSHIP:
            this.h(var1, var2, var3, var6);
            break;
         case POSES:
            this.r(var1, var2, var3, var6);
            break;
         case SKIN_LAYERS:
            this.i(var1, var2, var3, var6);
            break;
         case SOUND:
            this.j(var1, var2, var3, var6);
            break;
         case TYPES:
            this.a(var1, var2, var3, var5, var6);
            break;
         case VISUALS:
            this.m(var1, var2, var3, var6);
            break;
         case VISIBILITY:
            this.s(var1, var2, var3, var6);
            break;
         case WAYPOINTS:
            this.t(var1, var2, var3, var6);
            break;
         case GRAPH:
            ff var7 = this.QU.get(var1.getUniqueId());
            this.a(var1, var2, var7 == null ? eG.RIGHT_CLICK : var7.abN, var6);
            break;
         case GRAPH_PALETTE:
            ff var8 = this.QU.get(var1.getUniqueId());
            this.b(var1, var2, var8 == null ? eG.RIGHT_CLICK : var8.abN, var6);
      }
   }

   private void r(Player var1, NPC var2, fh var3, boolean var4) {
      fb var5 = this.a(var1, fc.POSES, var2, 0);
      Inventory var6 = Bukkit.createInventory(var5, 54, this.am(ZJ + var3.acM));
      this.b(var6);
      List var7 = fB.b(var3.acX);

      for (int var8 = 0; var8 < var7.size() && var8 < QM.length; var8++) {
         String var9 = (String)var7.get(var8);
         var6.setItem(
            QM[var8], this.a(Material.ARMOR_STAND, (var9.equalsIgnoreCase(var3.acJ) ? RC : RD) + this.ao(var9), var9.equalsIgnoreCase(var3.acJ) ? ZK : ZL)
         );
      }

      var6.setItem(45, this.a(Material.ARROW, ZM));
      var6.setItem(49, this.a(Material.BARRIER, UX));
      this.a(var1, var5, var6, var4);
   }

   private void a(Player var1, NPC var2, fh var3, int var4, boolean var5) {
      List var6 = this.gH();
      int var7 = Math.max(0, (var6.size() - 1) / QM.length);
      int var8 = Math.max(0, Math.min(var7, var4));
      fb var9 = this.a(var1, fc.TYPES, var2, var8);
      Inventory var10 = Bukkit.createInventory(var9, 54, this.am(ZN + (var8 + 1) + XD + (var7 + 1)));
      this.b(var10);
      int var11 = var8 * QM.length;

      for (int var12 = 0; var12 < QM.length; var12++) {
         int var13 = var11 + var12;
         if (var13 >= var6.size()) {
            break;
         }

         EntityType var14 = (EntityType)var6.get(var13);
         var10.setItem(QM[var12], this.a(this.a(var14), (var14 == var3.acX ? RC : RD) + this.ao(var14.name()), var14 == var3.acX ? ZO : ZP));
      }

      var10.setItem(45, this.a(var8 > 0 ? Material.ARROW : Material.GRAY_DYE, var8 > 0 ? XH : XI));
      var10.setItem(49, this.a(Material.ARROW, ZM));
      var10.setItem(53, this.a(var8 < var7 ? Material.ARROW : Material.GRAY_DYE, var8 < var7 ? XL : XM));
      this.a(var1, var9, var10, var5);
   }

   private void s(Player var1, NPC var2, fh var3, boolean var4) {
      fb var5 = this.a(var1, fc.VISIBILITY, var2, 0);
      Inventory var6 = Bukkit.createInventory(var5, 54, this.am(ZQ + var3.acM));
      this.b(var6);
      var6.setItem(4, this.a(Material.ENDER_EYE, ZR, ZS + this.ao(var3.acY), ZT + var3.acZ, ZU + this.o(var3.acV)));
      var6.setItem(20, this.a(Material.LIME_DYE, ZV, ZW, var3.acY));
      var6.setItem(22, this.a(Material.PLAYER_HEAD, ZX, ZY, var3.acY));
      var6.setItem(24, this.a(Material.WRITABLE_BOOK, ZZ, aaa, var3.acY));
      var6.setItem(30, this.a(Material.SPYGLASS, aab, UQ + var3.acZ));
      var6.setItem(32, this.a(Material.ENDER_EYE, VP, var3.acV));
      var6.setItem(39, this.a(Material.LIME_DYE, aac));
      var6.setItem(41, this.a(Material.RED_DYE, aad));
      this.a(var6, UT);
      this.a(var1, var5, var6, var4);
   }

   private void t(Player var1, NPC var2, fh var3, boolean var4) {
      fb var5 = this.a(var1, fc.WAYPOINTS, var2, 0);
      Inventory var6 = Bukkit.createInventory(var5, 54, this.am(aae + var3.acM));
      this.b(var6);
      var6.setItem(4, this.a(Material.RECOVERY_COMPASS, Yr, aaf + this.ao(var3.adj), aag + this.o(var3.acF), aah + var3.adh, aai + (var3.acn ? var3.acq : aaj)));
      var6.setItem(19, this.a(Material.COMPASS, VX, aak));
      var6.setItem(20, this.a(Material.BARRIER, aal));
      var6.setItem(21, this.a(Material.LIME_DYE, aam, aan));
      var6.setItem(22, this.a(Material.CLOCK, aao, var3.adi));
      var6.setItem(23, this.a(Material.RED_DYE, aap, aaq));
      var6.setItem(28, this.a(Material.LODESTONE, aar, aas));
      var6.setItem(29, this.a(Material.ENDER_PEARL, aat, aau + (var3.acn ? var3.acq : aaj)));
      var6.setItem(30, this.a(Material.RAIL, aav, UQ + this.ao(var3.acr), aaw));
      var6.setItem(31, this.a(Material.SPYGLASS, aax, UQ + var3.acp));
      var6.setItem(32, this.a(Material.CLOCK, aay, UQ + var3.aco));
      var6.setItem(37, this.a(Material.ALLAY_SPAWN_EGG, aaz, var3.adc));
      var6.setItem(38, this.a(Material.CLOCK, aaA, var3.ade));
      var6.setItem(39, this.a(Material.COMPASS, aaB, var3.add));
      var6.setItem(40, this.a(Material.FILLED_MAP, aaC, aaD + var3.adf, aaE + var3.adg));
      var6.setItem(41, this.a(Material.REPEATER, aaF, UQ + var3.adb));
      var6.setItem(42, this.a(Material.LIME_DYE, aaG, aaH + var3.ada));
      var6.setItem(43, this.a(Material.RED_DYE, aaI));
      var6.setItem(46, this.a(Material.LEAD, aaJ, Zl + var3.acc, WX));
      this.a(var6, UT);
      this.a(var1, var5, var6, var4);
   }

   private void a(Player var1, NPC var2, fc var3) {
      NexusCoreAPI.in().a(var1, () -> {
         if (var2 != null && this.QX.h(var2.iE()) != null) {
            this.a(var1, var2, var3, 0, true);
         } else {
            this.a(var1, 0, true);
         }
      }, 4L);
   }

   private void a(Player var1, Runnable var2) {
      if (var1 != null && var1.isOnline()) {
         NexusCoreAPI.in().b(var1, var2);
      }
   }

   private fb a(Player var1, fc var2, NPC var3, int var4) {
      return new fb(var1.getUniqueId(), var2, var3 == null ? null : var3.iE(), var4);
   }

   private ItemStack a(Material var1, String var2, String var3, String var4) {
      boolean var5 = var3.equalsIgnoreCase(var4);
      return this.a(var1, (var5 ? RC : RD) + var2, var5 ? aaK : aaL);
   }

   private void a(Inventory var1, String var2) {
      var1.setItem(45, this.a(Material.ARROW, RD + var2));
      var1.setItem(49, this.a(Material.BARRIER, UX));
   }

   private Material a(EntityType var1) {
      if (var1 != null) {
         Material var2 = Material.matchMaterial(var1.name() + aaM);
         if (var2 != null) {
            return var2;
         }

         if (var1 == EntityType.PLAYER) {
            return Material.PLAYER_HEAD;
         }
      }

      return Material.NAME_TAG;
   }

   private ItemStack a(Material var1, String var2, boolean var3) {
      ItemStack var4 = this.a(var1, var2, Xa + (var3 ? aaN : aaO), aaP);
      if (var3) {
         ItemMeta var5 = var4.getItemMeta();
         if (var5 != null) {
            var5.addEnchant(Enchantment.UNBREAKING, 1, true);
            var5.addItemFlags(ItemFlag.HIDE_ENCHANTS);
            var4.setItemMeta(var5);
         }
      }

      return var4;
   }

   private List<Template> gG() {
      ArrayList var1 = new ArrayList<>(this.Ra.io().nD());
      Collections.sort(var1, (var0, var1x) -> var0.nC().toString().compareToIgnoreCase(var1x.nC().toString()));
      return var1;
   }

   private List<EntityType> gH() {
      ArrayList var1 = new ArrayList();

      for (EntityType var5 : EntityType.values()) {
         if (var5 != EntityType.UNKNOWN && (var5 == EntityType.PLAYER || var5.isSpawnable())) {
            var1.add(var5);
         }
      }

      Collections.sort(var1, (var0, var1x) -> var0.name().compareToIgnoreCase(var1x.name()));
      return var1;
   }

   private String am(String var1) {
      return this.QW.az(var1);
   }

   private String an(String var1) {
      return ChatColor.translateAlternateColorCodes(
         '&',
         var1.replace(XV, RD)
            .replace(aaQ, "")
            .replace(RD, aaR)
            .replace(Rv, aaS)
            .replace(Rk, aaT)
            .replace(aaU, aaV)
            .replace(RC, aaW)
            .replace(Rt, aaX)
            .replace(YY, aaY)
            .replace(aaZ, aba)
            .replace(abb, abc)
      );
   }

   private String o(boolean var1) {
      return var1 ? abd : Wc;
   }

   private String ao(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         String[] var2 = var1.toLowerCase(Locale.ROOT).split(abf);
         StringBuilder var3 = new StringBuilder();

         for (String var7 : var2) {
            if (!var7.isEmpty()) {
               if (var3.length() > 0) {
                  var3.append(' ');
               }

               var3.append(Character.toUpperCase(var7.charAt(0))).append(var7.substring(1));
            }
         }

         return var3.toString();
      } else {
         return abe;
      }
   }

   static {
      HashMap var0 = new HashMap();
      var0.put(20, Equipment$EquipmentSlot.HELMET);
      var0.put(21, Equipment$EquipmentSlot.CHESTPLATE);
      var0.put(22, Equipment$EquipmentSlot.LEGGINGS);
      var0.put(23, Equipment$EquipmentSlot.BOOTS);
      var0.put(30, Equipment$EquipmentSlot.HAND);
      var0.put(32, Equipment$EquipmentSlot.OFF_HAND);
      var0.put(40, Equipment$EquipmentSlot.BODY);
      var0.put(41, Equipment$EquipmentSlot.SADDLE);
      QN = Collections.unmodifiableMap(var0);
   }
}
