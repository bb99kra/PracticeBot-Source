/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.bukkit.Bukkit
 *  org.bukkit.Material
 *  org.bukkit.NamespacedKey
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.HandlerList
 *  org.bukkit.event.Listener
 *  org.bukkit.event.inventory.InventoryClickEvent
 *  org.bukkit.event.inventory.InventoryCloseEvent
 *  org.bukkit.event.inventory.InventoryEvent
 *  org.bukkit.event.inventory.InventoryType$SlotType
 *  org.bukkit.event.inventory.TradeSelectEvent
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.Merchant
 *  org.bukkit.inventory.MerchantRecipe
 *  org.bukkit.inventory.meta.ItemMeta
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.jJ;
import com.sheldera.practicebot.x.jO;
import com.sheldera.practicebot.x.ja;
import com.sheldera.practicebot.x.jc;
import com.sheldera.practicebot.x.je;
import com.sheldera.practicebot.x.jj;
import com.sheldera.practicebot.x.kZ;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import java.lang.invoke.MethodHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.inventory.TradeSelectEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.Merchant;
import org.bukkit.inventory.MerchantRecipe;
import org.bukkit.inventory.meta.ItemMeta;

public class jm
implements Listener {
    private int bsb = -1;
    private final Player bsc;
    private int bsd = -1;
    private final ja bse;
    private final jj bsf;
    private final Map<Integer, jc> bsg;
    private final Object bsh;
    private static final MethodHandle bsi;
    private static final /* synthetic */ String bsj;
    private static final /* synthetic */ String bsk;
    private static final /* synthetic */ String bsl;
    private static final /* synthetic */ String bsm;

    public jm(ja ja2, jj jj2, Player player) {
        this.bse = ja2;
        this.bsc = player;
        this.bsf = jj2;
        HashMap<Integer, jc> hashMap = new HashMap<Integer, jc>();
        Merchant merchant = Bukkit.createMerchant((String)ja2.getTitle());
        ArrayList<MerchantRecipe> arrayList = new ArrayList<MerchantRecipe>();
        for (je je2 : ja2.pages) {
            for (jc jc2 : je2.items.values()) {
                ItemStack itemStack = jc2.ad(player);
                if (itemStack == null) continue;
                MerchantRecipe merchantRecipe = new MerchantRecipe(itemStack.clone(), 100000000);
                block2: for (jO jO2 : jc2.cost) {
                    if (!(jO2 instanceof jJ)) continue;
                    jJ jJ2 = (jJ)jO2;
                    for (ItemStack itemStack2 : jJ2.items) {
                        itemStack2 = itemStack2.clone();
                        if (jJ2.metaFilter.size() > 0) {
                            ItemMeta itemMeta = itemStack2.getItemMeta();
                            for (NamespacedKey namespacedKey : Lists.newArrayList((Iterable)itemMeta.getPersistentDataContainer().getKeys())) {
                                itemMeta.getPersistentDataContainer().remove(namespacedKey);
                            }
                            lc.a(itemMeta);
                            itemStack2.setItemMeta(itemMeta);
                        }
                        merchantRecipe.addIngredient(itemStack2);
                        if (merchantRecipe.getIngredients().size() != 2) continue;
                        continue block2;
                    }
                }
                if (merchantRecipe.getIngredients().size() == 0) continue;
                hashMap.put(arrayList.size(), jc2);
                arrayList.add(merchantRecipe);
            }
        }
        merchant.setRecipes(arrayList);
        this.bsg = hashMap;
        this.bsh = player.openMerchant(merchant, true);
    }

    private int l(ItemStack itemStack) {
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        for (Map.Entry<Integer, jc> entry : this.bsg.entrySet()) {
            ItemStack itemStack2 = entry.getValue().ad(this.bsc).clone();
            if (!itemStack.isSimilar(itemStack2)) continue;
            arrayList.add(entry.getKey());
        }
        if (arrayList.size() == 1) {
            return (Integer)arrayList.get(0);
        }
        return -1;
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent inventoryClickEvent) {
        int n2;
        try {
            if (!bsi.invoke(inventoryClickEvent).equals(this.bsh) || inventoryClickEvent.getSlotType() != InventoryType.SlotType.RESULT) {
                return;
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return;
        }
        inventoryClickEvent.setCancelled(true);
        if (inventoryClickEvent.getCurrentItem() != null && inventoryClickEvent.getCurrentItem().getType() != Material.AIR && (n2 = this.l(inventoryClickEvent.getCurrentItem())) != -1 && n2 != this.bsd) {
            this.bsd = n2;
            this.bsb = -1;
        }
        if (this.bsd == -1) {
            return;
        }
        if (!this.bsg.containsKey(this.bsd)) {
            Messaging.f(bsj, this.bsd, bsk, inventoryClickEvent.getWhoClicked());
            return;
        }
        if (!inventoryClickEvent.getAction().name().contains(bsl) || inventoryClickEvent.getCursor() != null && inventoryClickEvent.getCursor().getType() != Material.AIR) {
            return;
        }
        Inventory inventory = Bukkit.createInventory(null, (int)9);
        inventory.setItem(0, inventoryClickEvent.getClickedInventory().getItem(0));
        inventory.setItem(1, inventoryClickEvent.getClickedInventory().getItem(1));
        kZ kZ2 = new kZ(new Inventory[]{this.bsc.getInventory(), inventory});
        this.bsg.get(this.bsd).a(this.bse, this.bsf, this.bsc, kZ2, inventoryClickEvent.getClick().isShiftClick(), this.bsb == this.bsd);
        inventoryClickEvent.getClickedInventory().setItem(0, inventory.getItem(0));
        inventoryClickEvent.getClickedInventory().setItem(1, inventory.getItem(1));
        this.bsb = this.bsd;
    }

    @EventHandler
    public void onInventoryClose(InventoryCloseEvent inventoryCloseEvent) {
        if (!inventoryCloseEvent.getPlayer().equals((Object)this.bsc)) {
            return;
        }
        HandlerList.unregisterAll((Listener)this);
    }

    @EventHandler
    public void onTradeSelect(TradeSelectEvent tradeSelectEvent) {
        try {
            if (!bsi.invoke(tradeSelectEvent).equals(this.bsh)) {
                return;
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return;
        }
        this.bsd = tradeSelectEvent.getIndex();
        this.bsb = -1;
    }

    static {
        bsj = nL.h("bMEsvQ+CZSE463zZQUgm1u6OWvIC/Yk=", 1938636601);
        bsk = nL.h("gt74bQ==", -1979837251);
        bsl = nL.h("Aod3MUCt", -1221662821);
        bsm = nL.h("+yo1l+pulw==", -2080859917);
        bsi = lc.a(InventoryEvent.class, bsm, true, new Class[0]);
    }
}

