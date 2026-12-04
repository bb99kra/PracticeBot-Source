/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 *  org.bukkit.event.entity.EntityResurrectEvent
 *  org.bukkit.event.inventory.InventoryCloseEvent
 *  org.bukkit.event.inventory.InventoryOpenEvent
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.InventoryHolder
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.nN;
import com.sheldera.practicebot.x.ox;
import com.sheldera.practicebot.x.qU;
import com.sheldera.practicebot.x.tk;
import com.sheldera.practicebot.x.tl;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.uk;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.HumanEntity;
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

public class tH
implements Listener {
    private final PracticeBotPlugin dlp;

    public tH(PracticeBotPlugin practiceBotPlugin) {
        this.dlp = practiceBotPlugin;
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onInventoryOpen(InventoryOpenEvent inventoryOpenEvent) {
        int n2 = ox.a(inventoryOpenEvent.getInventory().getHolder());
        if (n2 >= 0 && this.dlp.BG() != null) {
            this.dlp.BG().cs(n2);
        }
    }

    @EventHandler
    public void onInventoryClose(InventoryCloseEvent inventoryCloseEvent) {
        if (!this.dlp.Bf()) {
            return;
        }
        if (!this.dlp.Br()) {
            return;
        }
        Inventory inventory = inventoryCloseEvent.getInventory();
        InventoryHolder inventoryHolder = inventory.getHolder();
        HumanEntity humanEntity = inventoryCloseEvent.getPlayer();
        if (humanEntity instanceof Player) {
            int n2;
            Player player = (Player)humanEntity;
            boolean bl2 = this.dlp.BH().at(player.getUniqueId());
            this.dlp.BH().b(player.getUniqueId(), inventory);
            this.dlp.BD().c((Entity)player, () -> {
                try {
                    player.clearActiveItem();
                }
                catch (Exception exception) {
                    // empty catch block
                }
            });
            if (inventoryHolder instanceof tl) {
                qU qU2 = this.dlp.Bw();
                if (qU2 != null) {
                    qU2.af(player.getUniqueId());
                }
                if (this.dlp.By() != null) {
                    this.dlp.By().af(player.getUniqueId());
                }
                if (this.dlp.BA() != null) {
                    this.dlp.BA().af(player.getUniqueId());
                }
                if (this.dlp.BC() != null) {
                    this.dlp.BC().af(player.getUniqueId());
                }
            }
            if ((n2 = ox.a(inventoryHolder)) >= 0 && this.dlp.BG() != null) {
                this.dlp.BG().k(player, n2);
                this.dlp.BD().c((Entity)player, () -> {
                    InventoryHolder inventoryHolder = player.getOpenInventory().getTopInventory().getHolder();
                    int n3 = ox.a(inventoryHolder);
                    if (n3 == n2) {
                        this.dlp.BG().cs(n2);
                    }
                });
            }
            if (this.c(inventoryHolder) && !bl2) {
                this.dlp.BD().c((Entity)player, () -> {
                    if (!player.isOnline()) {
                        return;
                    }
                    InventoryHolder inventoryHolder = player.getOpenInventory().getTopInventory().getHolder();
                    if (!this.c(inventoryHolder)) {
                        this.dlp.BH().aH(player);
                    }
                });
            }
        }
        if (inventoryHolder instanceof tk) {
            this.dlp.Bd();
        }
    }

    private boolean c(InventoryHolder inventoryHolder) {
        return inventoryHolder != null && inventoryHolder.getClass().getName().startsWith("com.sheldera.practicebot.");
    }

    @EventHandler(priority=EventPriority.MONITOR)
    public void onEntityResurrect(EntityResurrectEvent entityResurrectEvent) {
        if (!this.dlp.Bf()) {
            return;
        }
        if (!this.dlp.Br()) {
            return;
        }
        if (entityResurrectEvent.isCancelled()) {
            return;
        }
        if (!uk.Oa().f((Entity)entityResurrectEvent.getEntity())) {
            return;
        }
        ud ud2 = uk.Oa().at((Entity)entityResurrectEvent.getEntity());
        if (ud2 == null || !ud2.o(nM.class)) {
            return;
        }
        nM nM2 = ud2.ah(nM.class);
        if (nM2 == null) {
            return;
        }
        if (nM2.tL()) {
            entityResurrectEvent.setCancelled(true);
            return;
        }
        Entity entity = ud2.jw();
        if (!(entity instanceof Player)) {
            return;
        }
        Player player = (Player)entity;
        if (nM2.tU()) {
            return;
        }
        nM2.wk();
        int n2 = nM2.wj();
        if (n2 > 0) {
            nN nN2 = this.ad(nM2);
            if (this.dlp.Bs().e(nN2)) {
                long l2 = System.currentTimeMillis();
                long l3 = this.dlp.Bs().f(nN2);
                long l4 = this.bv(this.dlp.Bs().g(nN2));
                long l5 = nM2.k(l2, l3);
                if (nM2.wP()) {
                    this.dlp.Bv().o0(player);
                }
                float[] fArray = nM2.wP() ? this.dlp.Bv().n1(player) : null;
                nM2.b(fArray == null ? player.getLocation().getYaw() : fArray[0], fArray == null ? player.getLocation().getPitch() : fArray[1]);
                ud2.NX().cancelNavigation();
                if (l4 > 0L) {
                    this.dlp.BD().b((Entity)player, () -> this.c(ud2, player, nM2, l5), 1L);
                }
                this.a(ud2, player, nM2, nN2, l5, l3);
                long l6 = l4 > 0L ? Math.max(2L, l4) : 1L;
                this.dlp.BD().b((Entity)player, () -> this.d(ud2, player, nM2, l5), l6);
            } else {
                this.dlp.BD().b((Entity)player, () -> this.n(ud2, player, nM2), 1L);
            }
        }
    }

    private nN ad(nM nM2) {
        return nM2.tp() == nN.CPVP || nM2.wP() ? nN.CPVP : nN.NORMAL;
    }

    private long bv(long l2) {
        if (l2 <= 0L) {
            return 0L;
        }
        return Math.max(1L, (l2 + 49L) / 50L);
    }

    private void j(ud ud2, Player player) {
        if (this.k(ud2, player)) {
            player.getInventory().setItemInOffHand(new ItemStack(Material.AIR));
        }
    }

    private void c(ud ud2, Player player, nM nM2, long l2) {
        if (this.f(ud2, player, nM2, l2)) {
            player.getInventory().setItemInOffHand(new ItemStack(Material.AIR));
        }
    }

    private void n(ud ud2, Player player, nM nM2) {
        if (this.k(ud2, player) && nM2.wj() > 0 && !"none".equalsIgnoreCase(nM2.wi())) {
            player.getInventory().setItemInOffHand(new ItemStack(Material.TOTEM_OF_UNDYING));
        }
    }

    private void d(ud ud2, Player player, nM nM2, long l2) {
        if (this.f(ud2, player, nM2, l2)) {
            this.n(ud2, player, nM2);
        }
    }

    private void a(ud ud2, Player player, nM nM2, nN nN2, long l2, long l3) {
        if (nN2 != nN.CPVP || !this.dlp.Bs().yH()) {
            return;
        }
        ItemStack itemStack = this.af(player.getInventory().getItemInMainHand());
        if (itemStack != null) {
            nM2.p(itemStack);
        }
        long l4 = Math.max(1L, this.bv(this.dlp.Bs().yI()));
        long l5 = Math.max(l4 + 1L, this.bv(l3) + 1L);
        this.dlp.BD().b((Entity)player, () -> this.e(ud2, player, nM2, l2), l4);
        this.dlp.BD().b((Entity)player, () -> this.a(ud2, player, nM2, l2, itemStack), l5);
    }

    private void e(ud ud2, Player player, nM nM2, long l2) {
        if (this.f(ud2, player, nM2, l2) && nM2.wj() > 0 && !"none".equalsIgnoreCase(nM2.wi())) {
            player.getInventory().setItemInMainHand(new ItemStack(Material.TOTEM_OF_UNDYING));
        }
    }

    private void a(ud ud2, Player player, nM nM2, long l2, ItemStack itemStack) {
        if (!this.f(ud2, player, nM2, l2)) {
            return;
        }
        ItemStack itemStack2 = player.getInventory().getItemInMainHand();
        if (itemStack2 == null || itemStack2.getType() == Material.TOTEM_OF_UNDYING) {
            ItemStack itemStack3;
            ItemStack itemStack4 = nM2.tC();
            ItemStack itemStack5 = itemStack3 = itemStack4 != null ? itemStack4 : itemStack;
            if (nM2.wP() && nM2.wj() > 0) {
                player.getInventory().setItemInMainHand(new ItemStack(Material.TOTEM_OF_UNDYING));
            } else if (itemStack3 != null) {
                player.getInventory().setItemInMainHand(itemStack3.clone());
            } else {
                player.getInventory().setItemInMainHand(new ItemStack(Material.AIR));
            }
        }
        nM2.tD();
    }

    private boolean f(ud ud2, Player player, nM nM2, long l2) {
        return this.k(ud2, player) && nM2 != null && nM2.ah(l2);
    }

    private ItemStack cloneOrNull(ItemStack itemStack) {
        return itemStack == null || itemStack.getType() == Material.AIR ? null : itemStack.clone();
    }

    private ItemStack af(ItemStack itemStack) {
        ItemStack itemStack2 = this.cloneOrNull(itemStack);
        return itemStack2 == null || itemStack2.getType() == Material.TOTEM_OF_UNDYING ? null : itemStack2;
    }

    private boolean k(ud ud2, Player player) {
        return ud2 != null && player != null && ud2.nv() && player.isValid();
    }
}

