/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.Material
 *  org.bukkit.OfflinePlayer
 *  org.bukkit.Sound
 *  org.bukkit.command.CommandSender
 *  org.bukkit.enchantments.Enchantment
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 *  org.bukkit.event.inventory.InventoryClickEvent
 *  org.bukkit.event.inventory.InventoryCloseEvent
 *  org.bukkit.event.inventory.InventoryDragEvent
 *  org.bukkit.event.player.PlayerQuitEvent
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.InventoryHolder
 *  org.bukkit.inventory.ItemFlag
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.ItemMeta
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.Placeholders;
import com.sheldera.practicebot.x.eZ;
import com.sheldera.practicebot.x.fE;
import com.sheldera.practicebot.x.fG;
import com.sheldera.practicebot.x.fu;
import com.sheldera.practicebot.x.jO;
import com.sheldera.practicebot.x.ja;
import com.sheldera.practicebot.x.jc;
import com.sheldera.practicebot.x.je;
import com.sheldera.practicebot.x.jg;
import com.sheldera.practicebot.x.jj;
import com.sheldera.practicebot.x.lu;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

final class fF
implements Listener {
    private static final long ame = 120000000L;
    private final eZ amf;
    private final fu amg;
    private final Map<UUID, fG> amh = new ConcurrentHashMap<UUID, fG>();
    private static final /* synthetic */ String ami;
    private static final /* synthetic */ String amj;
    private static final /* synthetic */ String amk;
    private static final /* synthetic */ String aml;
    private static final /* synthetic */ String amm;
    private static final /* synthetic */ String amn;
    private static final /* synthetic */ String amo;
    private static final /* synthetic */ String amp;
    private static final /* synthetic */ String amq;
    private static final /* synthetic */ String amr;
    private static final /* synthetic */ String ams;
    private static final /* synthetic */ String amt;

    fF(eZ eZ2, fu fu2) {
        this.amf = eZ2;
        this.amg = fu2;
    }

    void fR() {
        lu.a(this::open);
    }

    void fQ() {
        lu.a(null);
        this.amh.clear();
    }

    private boolean open(ja ja2, jj jj2, Player player) {
        if (ja2 == null || jj2 == null || player == null) {
            return false;
        }
        NexusCoreAPI.in().b((Entity)player, () -> {
            if (!player.isOnline()) {
                return;
            }
            fG fG2 = new fG(ja2, jj2);
            this.amh.put(player.getUniqueId(), fG2);
            this.a(player, fG2, 0, true);
        });
        return true;
    }

    @EventHandler(priority=EventPriority.HIGHEST)
    public void onClick(InventoryClickEvent inventoryClickEvent) {
        Inventory inventory = inventoryClickEvent.getView().getTopInventory();
        if (!(inventory.getHolder() instanceof fE)) {
            return;
        }
        inventoryClickEvent.setCancelled(true);
        fE fE2 = (fE)inventory.getHolder();
        if (!(inventoryClickEvent.getWhoClicked() instanceof Player) || !fE2.gE().equals(inventoryClickEvent.getWhoClicked().getUniqueId())) {
            return;
        }
        Player player = (Player)inventoryClickEvent.getWhoClicked();
        if (inventoryClickEvent.getRawSlot() < 0 || inventoryClickEvent.getRawSlot() >= inventory.getSize() || this.amf.a(player, inventory)) {
            return;
        }
        fG fG2 = this.amh.get(player.getUniqueId());
        if (fG2 == null || !fG2.amw.jx().equals(fE2.hC()) || fG2.QH != fE2.gB() || !this.a(fG2)) {
            return;
        }
        int n2 = inventoryClickEvent.getRawSlot();
        int n3 = fG2.amw.qN().getPreviousSlotIndex();
        int n4 = fG2.amw.qN().getNextSlotIndex();
        if (n2 == n3 && fG2.QH > 0) {
            fG2.amu = null;
            this.a(player, fG2, fG2.QH - 1, true);
            return;
        }
        if (n2 == n4 && fG2.QH + 1 < fG2.amw.qL().size()) {
            fG2.amu = null;
            this.a(player, fG2, fG2.QH + 1, true);
            return;
        }
        jc jc2 = fG2.amw.qL().get(fG2.QH).aF(n2);
        if (jc2 == null || jc2.ad(player) == null) {
            return;
        }
        boolean bl2 = fG2.amu == jc2;
        jc2.a(fG2.amw, fG2.storage, player, inventoryClickEvent.isShiftClick(), bl2);
        if (jc2.qS() && !bl2) {
            fG2.amu = jc2;
            this.a(player, fG2, fG2.QH, false);
        } else {
            fG2.amu = null;
        }
    }

    @EventHandler(priority=EventPriority.HIGHEST)
    public void onDrag(InventoryDragEvent inventoryDragEvent) {
        if (inventoryDragEvent.getView().getTopInventory().getHolder() instanceof fE) {
            inventoryDragEvent.setCancelled(true);
        }
    }

    @EventHandler(priority=EventPriority.MONITOR)
    public void onPurchase(jg jg2) {
        Player player = jg2.le();
        fG fG2 = this.amh.get(player.getUniqueId());
        if (fG2 == null || fG2.amw != jg2.qZ()) {
            return;
        }
        fG2.amu = null;
        player.playSound(player.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 0.35f, 1.65f);
        NexusCoreAPI.in().a((Entity)player, () -> {
            if (player.isOnline() && player.getOpenInventory().getTopInventory().getHolder() instanceof fE) {
                this.a(player, fG2, fG2.QH, false);
            }
        }, 1L);
    }

    @EventHandler(priority=EventPriority.MONITOR)
    public void onClose(InventoryCloseEvent inventoryCloseEvent) {
        if (!(inventoryCloseEvent.getInventory().getHolder() instanceof fE) || !(inventoryCloseEvent.getPlayer() instanceof Player)) {
            return;
        }
        Player player = (Player)inventoryCloseEvent.getPlayer();
        this.amf.a(player.getUniqueId(), inventoryCloseEvent.getInventory());
        NexusCoreAPI.in().a((Entity)player, () -> {
            if (!(player.getOpenInventory().getTopInventory().getHolder() instanceof fE)) {
                this.amh.remove(player.getUniqueId());
                this.amf.a(player);
            }
        }, 1L);
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent playerQuitEvent) {
        this.amh.remove(playerQuitEvent.getPlayer().getUniqueId());
        this.amf.a(playerQuitEvent.getPlayer().getUniqueId(), null);
    }

    private boolean a(fG fG2) {
        long l2 = System.nanoTime();
        if (l2 - fG2.amv < 120000000L) {
            return false;
        }
        fG2.amv = l2;
        return true;
    }

    private ItemStack a(jc jc2, Player player, boolean bl2) {
        ArrayList<String> arrayList;
        ItemStack itemStack = jc2.ad(player);
        if (itemStack == null || itemStack.getType().isAir()) {
            return null;
        }
        ItemMeta itemMeta = (itemStack = itemStack.clone()).getItemMeta();
        if (itemMeta == null) {
            return itemStack;
        }
        ArrayList<String> arrayList2 = arrayList = itemMeta.hasLore() && itemMeta.getLore() != null ? new ArrayList<String>(itemMeta.getLore()) : new ArrayList<String>();
        if (!jc2.qP().isEmpty() || !jc2.qQ().isEmpty()) {
            arrayList.add("");
        }
        this.a(arrayList, ChatColor.RED + ami, jc2.qP());
        this.a(arrayList, ChatColor.GREEN + amj, jc2.qQ());
        arrayList.add("");
        if (bl2) {
            arrayList.add(ChatColor.GOLD + amk);
            itemMeta.addEnchant(Enchantment.UNBREAKING, 1, true);
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ENCHANTS});
        } else {
            arrayList.add(ChatColor.YELLOW + aml);
        }
        if (jc2.qR()) {
            arrayList.add(ChatColor.DARK_GRAY + amm);
        }
        itemMeta.setLore(arrayList);
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    private void a(List<String> list, String string, List<jO> list2) {
        if (list2.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list2.size(); ++i2) {
            String string2 = list2.get(i2).qF();
            list.add((i2 == 0 ? string : ChatColor.DARK_GRAY + amn) + string2);
        }
    }

    private ItemStack hD() {
        ItemStack itemStack = new ItemStack(Material.BLACK_STAINED_GLASS_PANE);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setHideTooltip(true);
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    private ItemStack b(Material material, String string, String string2) {
        ItemStack itemStack = new ItemStack(material);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setDisplayName(ChatColor.AQUA + string);
            ArrayList<String> arrayList = new ArrayList<String>();
            arrayList.add(ChatColor.GRAY + string2);
            itemMeta.setLore(arrayList);
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    private void a(Player player, fG fG2, int n2, boolean bl2) {
        int n3;
        int n4;
        if (fG2.amw.qL().isEmpty()) {
            player.closeInventory();
            this.amg.a((CommandSender)player, amo);
            return;
        }
        fG2.QH = n4 = Math.max(0, Math.min(n2, fG2.amw.qL().size() - 1));
        je je2 = fG2.amw.qL().get(n4);
        int n5 = fG2.amw.qN().getInventorySize();
        fE fE2 = new fE(player.getUniqueId(), fG2.amw.jx(), n4);
        String string = je2.getTitle().isEmpty() ? fG2.amw.getTitle() : je2.getTitle();
        String string2 = string.isEmpty() ? amp : Placeholders.a(string, (OfflinePlayer)player);
        if ((string2 = Messaging.H(string2)).length() > 32) {
            string2 = string2.substring(0, 32);
        }
        Inventory inventory = Bukkit.createInventory((InventoryHolder)fE2, (int)n5, (String)string2);
        fE2.a(inventory);
        ItemStack itemStack = this.hD();
        for (n3 = 0; n3 < n5; ++n3) {
            inventory.setItem(n3, itemStack);
        }
        for (n3 = 0; n3 < n5; ++n3) {
            ItemStack itemStack2;
            jc jc2 = je2.aF(n3);
            if (jc2 == null || (itemStack2 = this.a(jc2, player, fG2.amu == jc2)) == null) continue;
            inventory.setItem(n3, itemStack2);
        }
        n3 = fG2.amw.qN().getPreviousSlotIndex();
        int n6 = fG2.amw.qN().getNextSlotIndex();
        if (n4 > 0) {
            inventory.setItem(n3, this.b(Material.ARROW, amq, amr + n4 + ams + fG2.amw.qL().size()));
        }
        if (n4 + 1 < fG2.amw.qL().size()) {
            inventory.setItem(n6, this.b(Material.ARROW, amt, amr + (n4 + 2) + ams + fG2.amw.qL().size()));
        }
        this.amf.a(player, inventory, bl2);
    }

    static {
        ami = nL.h("XRvLXfbO", -351311719);
        amj = nL.h("2aMksLRGgd0U", -2099115505);
        amk = nL.h("yUO/DoC+Icfm1tTYZorigoXGnJ+GAA==", 1629723674);
        aml = nL.h("+dmxJTmN8UZBodE8wlMouno=", 1363705777);
        amm = nL.h("sjNhXPaTZdGj5M8hsZOQ8swa0nYCkPXiUrhxGQk2FnVjpOE8EQ==", 1841716865);
        amn = nL.h("/W0=", 1440319641);
        amo = nL.h("tesJ5/85XUgIpg==", 2025492443);
        amp = nL.h("v+d/ZX8RQkQg2A==", -832414096);
        amq = nL.h("EV+zb0q91ADanFdRag==", -1104472029);
        amr = nL.h("3TVZuwU=", 1886335467);
        ams = nL.h("j1hVwQ==", -1598455577);
        amt = nL.h("IJFwWKHAXXRi", -306521966);
    }
}

