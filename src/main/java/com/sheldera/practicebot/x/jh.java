/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.milkbowl.vault.economy.Economy
 *  org.bukkit.Bukkit
 *  org.bukkit.Material
 *  org.bukkit.command.CommandSender
 *  org.bukkit.event.inventory.InventoryType
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.InputMenus;
import com.sheldera.nexusnpc.api.gui.InputMenus$Choice;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.gui.InventoryMenuSlot;
import com.sheldera.nexusnpc.api.gui.Menu;
import com.sheldera.nexusnpc.api.gui.MenuContext;
import com.sheldera.nexusnpc.api.gui.MenuSlot;
import com.sheldera.nexusnpc.api.gui.NexusInventoryClickEvent;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.core.trait.ShopTrait;
import com.sheldera.practicebot.x.ja;
import com.sheldera.practicebot.x.jb;
import com.sheldera.practicebot.x.ji;
import com.sheldera.practicebot.x.jj;
import com.sheldera.practicebot.x.jn;
import com.sheldera.practicebot.x.nL;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.ItemStack;

@Menu(mm="NPC Shop Editor", mn=InventoryType.CHEST, mk={2, 9})
public class jh
extends InventoryMenuPage {
    MenuContext aBH;
    private final ja brm;
    final jj brn;
    private final ShopTrait bro;
    private static final /* synthetic */ String brp;
    private static final /* synthetic */ String brq;
    private static final /* synthetic */ String brr;
    private static final /* synthetic */ String brs;
    private static final /* synthetic */ String brt;
    private static final /* synthetic */ String bru;
    private static final /* synthetic */ String brv;
    private static final /* synthetic */ String brw;
    private static final /* synthetic */ String brx;
    private static final /* synthetic */ String bry;
    private static final /* synthetic */ String brz;
    private static final /* synthetic */ String brA;
    private static final /* synthetic */ String brB;
    private static final /* synthetic */ String brC;
    private static final /* synthetic */ String brD;
    private static final /* synthetic */ String brE;
    private static final /* synthetic */ String brF;

    public jh(ShopTrait shopTrait, ja ja2) {
        this.bro = shopTrait;
        this.brm = ja2;
        this.brn = shopTrait != null && shopTrait.storage != null ? shopTrait.storage : ja2.storage;
    }

    @Override
    public void a(MenuContext menuContext) {
        this.aBH = menuContext;
        menuContext.K(0).setDescription(brp + this.brm.qM());
        menuContext.K(4).setDescription(brq + this.brm.getTitle());
        if (this.bro != null) {
            menuContext.K(6).setDescription(brr + this.brm.jx().equals(this.bro.rightClickShop));
            menuContext.K(8).setDescription(brs + (Object)((Object)this.brm.qN()));
        }
        boolean bl2 = false;
        try {
            if (Bukkit.getServicesManager().getRegistration(Economy.class).getProvider() != null) {
                bl2 = true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (bl2) {
            menuContext.K(12).c(new ItemStack(Material.EMERALD, 1));
            menuContext.K(12).setDescription(brt + this.brn.rc() + bru);
        }
    }

    @MenuSlot(lX={1, 3})
    public void m(InventoryMenuSlot inventoryMenuSlot, NexusInventoryClickEvent nexusInventoryClickEvent) {
        try {
            if (Bukkit.getServicesManager().getRegistration(Economy.class).getProvider() == null) {
                return;
            }
        }
        catch (Throwable throwable) {
            return;
        }
        new ji(this, nexusInventoryClickEvent);
    }

    @MenuSlot(lX={0, 2}, my=Material.FEATHER, mv=1, mm="<f>Edit shop items")
    public void n(InventoryMenuSlot inventoryMenuSlot, NexusInventoryClickEvent nexusInventoryClickEvent) {
        this.aBH.mq().a(new jb(this.brm));
    }

    @MenuSlot(lX={0, 0}, mw={"OAK_SIGN", "SIGN"}, mv=1)
    public void o(InventoryMenuSlot inventoryMenuSlot, NexusInventoryClickEvent nexusInventoryClickEvent) {
        this.aBH.mq().a(InputMenus.a(this.brm::qM, this.brm::aO));
    }

    @MenuSlot(lX={0, 8}, my=Material.CHEST, mv=1, mm="<f>Set shop type")
    public void p(InventoryMenuSlot inventoryMenuSlot, NexusInventoryClickEvent nexusInventoryClickEvent) {
        if (!nexusInventoryClickEvent.getWhoClicked().hasPermission(brv) && !nexusInventoryClickEvent.getWhoClicked().hasPermission(brw)) {
            nexusInventoryClickEvent.setCancelled(true);
            Messaging.b((CommandSender)nexusInventoryClickEvent.getWhoClicked(), brx, new Object[0]);
            return;
        }
        this.aBH.mq().a(InputMenus.a(bry, inputMenus$Choice -> this.brm.a((jn)((Object)((Object)inputMenus$Choice.ag()))), InputMenus$Choice.a(jn.DEFAULT, Material.CHEST, brz, this.brm.qN() == jn.DEFAULT), InputMenus$Choice.a(jn.CHEST_4X9, Material.CHEST, brA, this.brm.qN() == jn.CHEST_4X9), InputMenus$Choice.a(jn.CHEST_3X9, Material.CHEST, brB, this.brm.qN() == jn.CHEST_3X9), InputMenus$Choice.a(jn.CHEST_2X9, Material.CHEST, brC, this.brm.qN() == jn.CHEST_2X9), InputMenus$Choice.a(jn.CHEST_1X9, Material.CHEST, brD, this.brm.qN() == jn.CHEST_1X9), InputMenus$Choice.a(jn.TRADER, Material.EMERALD, brE, this.brm.qN() == jn.TRADER)));
    }

    @MenuSlot(lX={0, 4}, my=Material.NAME_TAG, mv=1)
    public void q(InventoryMenuSlot inventoryMenuSlot, NexusInventoryClickEvent nexusInventoryClickEvent) {
        this.aBH.mq().a(InputMenus.a(this.brm::getTitle, this.brm::setTitle));
    }

    @MenuSlot(lX={0, 6}, mw={"COMMAND_BLOCK", "COMMAND"}, mv=1)
    public void r(InventoryMenuSlot inventoryMenuSlot, NexusInventoryClickEvent nexusInventoryClickEvent) {
        if (!nexusInventoryClickEvent.getWhoClicked().hasPermission(brv) && !nexusInventoryClickEvent.getWhoClicked().hasPermission(brF)) {
            nexusInventoryClickEvent.setCancelled(true);
            Messaging.b((CommandSender)nexusInventoryClickEvent.getWhoClicked(), brx, new Object[0]);
            return;
        }
        nexusInventoryClickEvent.setCancelled(true);
        if (this.bro == null) {
            return;
        }
        this.bro.rightClickShop = this.brm.jx().equals(this.bro.rightClickShop) ? null : this.brm.name;
        this.aBH.K(6).setDescription(brr + this.brm.jx().equals(this.bro.rightClickShop));
    }

    @MenuSlot(lX={1, 1}, my=Material.ENDER_CHEST, mv=1, mm="<f>View inventory")
    public void s(InventoryMenuSlot inventoryMenuSlot, NexusInventoryClickEvent nexusInventoryClickEvent) {
        this.aBH.mq().a(this.brn.e(nexusInventoryClickEvent.getWhoClicked()));
    }

    static {
        brp = nL.h("4v6dxlyRICPoEv4KVwx3YAY5D+9Q/yttaf6tIh4GehDHRWloXkj4lP6+t/g=", 401623912);
        brq = nL.h("i5YdvEBo9ommjZOU+WT11GAQ2AhQAQ==", -1945677514);
        brr = nL.h("sV6TueeESbdsXlbAq+cfEOzqYx2EeOnQ6ttR4oSuMw==", 67207064);
        brs = nL.h("G2Bgjl3wW4alZBppFXdH+O/z/BU=", -659623077);
        brt = nL.h("QJ4EQUc/1zqb5Lgl6fWA+pY=", 1589940247);
        bru = nL.h("IGtJsvt5tCNmXfgBgEmTZWODmTZm011lZT/ZNBstp/2fyRLYe197ZMHFroZ1bK4=", 740039276);
        brv = nL.h("gC4II5E8gA/Ci3ypMek=", 480175366);
        brw = nL.h("qV1kQN8nqsC+1WMPA0F4MLM52OsL0sBMmuo8PiY3BWN4YJqR1Vg=", 1964267594);
        brx = nL.h("qjR25kQLGWL4595VNSlX5psc3Q4KKhketNiKvSTn7EEpaBpSQ4SO9ulcwijGf6YRKg==", 372877838);
        bry = nL.h("pK5TySQsg6ItG0oQ7g==", 1510815815);
        brz = nL.h("ImDnp/kTbtDNOxlvv65dlhes4g==", 1260479099);
        brA = nL.h("B4eUMh4uuWaq", -507683376);
        brB = nL.h("VIrfbBDN6FCj", -1526983406);
        brC = nL.h("xAW8Gfe09m4E", -526032667);
        brD = nL.h("9fSPnQGtXA2O", 224554471);
        brE = nL.h("qQHEdLX/", 1124549791);
        brF = nL.h("42fuqbEo0iHMvCO6tlU9is9yv5bmC/sSZ8kN3tu2hl/kd9E6j6FF2Cqn0Jg=", -902935795);
    }
}

