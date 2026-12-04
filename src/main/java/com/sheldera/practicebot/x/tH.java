package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityResurrectEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;

public class tH implements Listener {
   private final PracticeBotPlugin dlp;

   public tH(PracticeBotPlugin var1) {
      this.dlp = var1;
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onInventoryOpen(InventoryOpenEvent var1) {
      int var2 = ox.a(var1.getInventory().getHolder());
      if (var2 >= 0 && this.dlp.BG() != null) {
         this.dlp.BG().cs(var2);
      }
   }

   @EventHandler
   public void onInventoryClose(InventoryCloseEvent var1) {
      if (this.dlp.Bf()) {
         if (this.dlp.Br()) {
            Inventory var2 = var1.getInventory();
            InventoryHolder var3 = var2.getHolder();
            if (var1.getPlayer() instanceof Player var4) {
               boolean var7 = this.dlp.BH().at(var4.getUniqueId());
               this.dlp.BH().b(var4.getUniqueId(), var2);
               this.dlp.BD().c(var4, () -> {
                  try {
                     var4.clearActiveItem();
                  } catch (Exception var2x) {
                  }
               });
               if (var3 instanceof tl) {
                  qU var6 = this.dlp.Bw();
                  if (var6 != null) {
                     var6.af(var4.getUniqueId());
                  }

                  if (this.dlp.By() != null) {
                     this.dlp.By().af(var4.getUniqueId());
                  }

                  if (this.dlp.BA() != null) {
                     this.dlp.BA().af(var4.getUniqueId());
                  }

                  if (this.dlp.BC() != null) {
                     this.dlp.BC().af(var4.getUniqueId());
                  }
               }

               int var8 = ox.a(var3);
               if (var8 >= 0 && this.dlp.BG() != null) {
                  this.dlp.BG().k(var4, var8);
                  this.dlp.BD().c(var4, () -> {
                     InventoryHolder var3x = var4.getOpenInventory().getTopInventory().getHolder();
                     int var4x = ox.a(var3x);
                     if (var4x == var8) {
                        this.dlp.BG().cs(var8);
                     }
                  });
               }

               if (this.c(var3) && !var7) {
                  this.dlp.BD().c(var4, () -> {
                     if (var4.isOnline()) {
                        InventoryHolder var2x = var4.getOpenInventory().getTopInventory().getHolder();
                        if (!this.c(var2x)) {
                           this.dlp.BH().aH(var4);
                        }
                     }
                  });
               }
            }

            if (var3 instanceof tk) {
               this.dlp.Bd();
            }
         }
      }
   }

   private boolean c(InventoryHolder var1) {
      return var1 != null && var1.getClass().getName().startsWith("com.sheldera.practicebot.");
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public void onEntityResurrect(EntityResurrectEvent var1) {
      if (this.dlp.Bf()) {
         if (this.dlp.Br()) {
            if (!var1.isCancelled()) {
               if (uk.Oa().f(var1.getEntity())) {
                  ud var2 = uk.Oa().at(var1.getEntity());
                  if (var2 != null && var2.o(nM.class)) {
                     nM var3 = var2.ah(nM.class);
                     if (var3 != null) {
                        if (var3.tL()) {
                           var1.setCancelled(true);
                        } else if (var2.jw() instanceof Player var4) {
                           if (!var3.tU()) {
                              var3.wk();
                              int var18 = var3.wj();
                              if (var18 > 0) {
                                 nN var6 = this.ad(var3);
                                 if (this.dlp.Bs().e(var6)) {
                                    long var7 = System.currentTimeMillis();
                                    long var9 = this.dlp.Bs().f(var6);
                                    long var11 = this.bv(this.dlp.Bs().g(var6));
                                    long var13 = var3.k(var7, var9);
                                    if (var3.wP()) {
                                       this.dlp.Bv().o0(var4);
                                    }

                                    float[] var15 = var3.wP() ? this.dlp.Bv().n1(var4) : null;
                                    var3.b(var15 == null ? var4.getLocation().getYaw() : var15[0], var15 == null ? var4.getLocation().getPitch() : var15[1]);
                                    var2.NX().cancelNavigation();
                                    if (var11 > 0L) {
                                       this.dlp.BD().b(var4, () -> this.c(var2, var4, var3, var13), 1L);
                                    }

                                    this.a(var2, var4, var3, var6, var13, var9);
                                    long var16 = var11 > 0L ? Math.max(2L, var11) : 1L;
                                    this.dlp.BD().b(var4, () -> this.d(var2, var4, var3, var13), var16);
                                 } else {
                                    this.dlp.BD().b(var4, () -> this.n(var2, var4, var3), 1L);
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private nN ad(nM var1) {
      return var1.tp() != nN.CPVP && !var1.wP() ? nN.NORMAL : nN.CPVP;
   }

   private long bv(long var1) {
      return var1 <= 0L ? 0L : Math.max(1L, (var1 + 49L) / 50L);
   }

   private void j(ud var1, Player var2) {
      if (this.k(var1, var2)) {
         var2.getInventory().setItemInOffHand(new ItemStack(Material.AIR));
      }
   }

   private void c(ud var1, Player var2, nM var3, long var4) {
      if (this.f(var1, var2, var3, var4)) {
         var2.getInventory().setItemInOffHand(new ItemStack(Material.AIR));
      }
   }

   private void n(ud var1, Player var2, nM var3) {
      if (this.k(var1, var2) && var3.wj() > 0 && !"none".equalsIgnoreCase(var3.wi())) {
         var2.getInventory().setItemInOffHand(new ItemStack(Material.TOTEM_OF_UNDYING));
      }
   }

   private void d(ud var1, Player var2, nM var3, long var4) {
      if (this.f(var1, var2, var3, var4)) {
         this.n(var1, var2, var3);
      }
   }

   private void a(ud var1, Player var2, nM var3, nN var4, long var5, long var7) {
      if (var4 == nN.CPVP && this.dlp.Bs().yH()) {
         ItemStack var9 = this.af(var2.getInventory().getItemInMainHand());
         if (var9 != null) {
            var3.p(var9);
         }

         long var10 = Math.max(1L, this.bv(this.dlp.Bs().yI()));
         long var12 = Math.max(var10 + 1L, this.bv(var7) + 1L);
         this.dlp.BD().b(var2, () -> this.e(var1, var2, var3, var5), var10);
         this.dlp.BD().b(var2, () -> this.a(var1, var2, var3, var5, var9), var12);
      }
   }

   private void e(ud var1, Player var2, nM var3, long var4) {
      if (this.f(var1, var2, var3, var4) && var3.wj() > 0 && !"none".equalsIgnoreCase(var3.wi())) {
         var2.getInventory().setItemInMainHand(new ItemStack(Material.TOTEM_OF_UNDYING));
      }
   }

   private void a(ud var1, Player var2, nM var3, long var4, ItemStack var6) {
      if (this.f(var1, var2, var3, var4)) {
         ItemStack var7 = var2.getInventory().getItemInMainHand();
         if (var7 == null || var7.getType() == Material.TOTEM_OF_UNDYING) {
            ItemStack var8 = var3.tC();
            ItemStack var9 = var8 != null ? var8 : var6;
            if (var3.wP() && var3.wj() > 0) {
               var2.getInventory().setItemInMainHand(new ItemStack(Material.TOTEM_OF_UNDYING));
            } else if (var9 != null) {
               var2.getInventory().setItemInMainHand(var9.clone());
            } else {
               var2.getInventory().setItemInMainHand(new ItemStack(Material.AIR));
            }
         }

         var3.tD();
      }
   }

   private boolean f(ud var1, Player var2, nM var3, long var4) {
      return this.k(var1, var2) && var3 != null && var3.ah(var4);
   }

   private ItemStack cloneOrNull(ItemStack var1) {
      return var1 != null && var1.getType() != Material.AIR ? var1.clone() : null;
   }

   private ItemStack af(ItemStack var1) {
      ItemStack var2 = this.cloneOrNull(var1);
      return var2 != null && var2.getType() != Material.TOTEM_OF_UNDYING ? var2 : null;
   }

   private boolean k(ud var1, Player var2) {
      return var1 != null && var2 != null && var1.nv() && var2.isValid();
   }
}
