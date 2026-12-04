/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.OfflinePlayer
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.inventory.InventoryType
 *  org.bukkit.inventory.Inventory
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.gui.InventoryMenuSlot;
import com.sheldera.nexusnpc.api.gui.Menu;
import com.sheldera.nexusnpc.api.gui.MenuContext;
import com.sheldera.nexusnpc.api.gui.NexusInventoryClickEvent;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.Placeholders;
import com.sheldera.practicebot.x.ja;
import com.sheldera.practicebot.x.jc;
import com.sheldera.practicebot.x.je;
import com.sheldera.practicebot.x.jj;
import com.sheldera.practicebot.x.kZ;
import com.sheldera.practicebot.x.nL;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;

@Menu(mm="Shop", mn=InventoryType.CHEST, mk={5, 9})
public class jl
extends InventoryMenuPage {
    private MenuContext aBH;
    private int brS = 0;
    private jc brT;
    private final Player brU;
    private final ja brV;
    private final jj brW;
    private static final /* synthetic */ String brX;
    private static final /* synthetic */ String brY;
    private static final /* synthetic */ String brZ;
    private static final /* synthetic */ String bsa;

    public jl(ja ja2, jj jj2, Player player) {
        this.brV = ja2;
        this.brU = player;
        this.brW = jj2;
    }

    public void aE(int n2) {
        Object object;
        this.brS = n2;
        je je2 = this.brV.pages.get(this.brS);
        if (je2.title != null && !je2.title.isEmpty()) {
            NexusCoreAPI.in().a((Entity)this.brU, () -> this.aBH.setTitle(Placeholders.a(je2.title, (OfflinePlayer)this.brU)), 1L);
        }
        for (int i2 = 0; i2 < this.aBH.getInventory().getSize(); ++i2) {
            this.aBH.K(i2).clear();
            object = je2.aF(i2);
            if (object == null) continue;
            this.aBH.K(i2).c(((jc)object).ad(this.brU));
            this.aBH.K(i2).b(arg_0 -> this.a((jc)object, arg_0));
        }
        InventoryMenuSlot inventoryMenuSlot = this.aBH.K(this.brV.qN().prevSlotIndex);
        object = this.aBH.K(this.brV.qN().nextSlotIndex);
        if (this.brS > 0) {
            inventoryMenuSlot.clear();
            inventoryMenuSlot.a(je2.c(this.brU, this.brV.qN().prevSlotIndex), brX + n2 + brY);
            inventoryMenuSlot.b((NexusInventoryClickEvent nexusInventoryClickEvent) -> {
                nexusInventoryClickEvent.setCancelled(true);
                this.aE(this.brS - 1);
            });
        }
        if (this.brS + 1 < this.brV.pages.size()) {
            ((InventoryMenuSlot)object).clear();
            ((InventoryMenuSlot)object).a(je2.b(this.brU, this.brV.qN().nextSlotIndex), brZ + (n2 + 1) + brY);
            ((InventoryMenuSlot)object).b((NexusInventoryClickEvent nexusInventoryClickEvent) -> {
                nexusInventoryClickEvent.setCancelled(true);
                this.aE(this.brS + 1);
            });
        }
    }

    @Override
    public Inventory q1(String string) {
        return Bukkit.createInventory(null, (int)this.brV.qN().inventorySize, (String)(this.brV.getTitle().isEmpty() ? bsa : Messaging.H(Placeholders.a(this.brV.getTitle(), (OfflinePlayer)this.brU))));
    }

    @Override
    public void a(MenuContext menuContext) {
        this.aBH = menuContext;
        this.aE(this.brS);
    }

    private /* synthetic */ void a(jc jc2, NexusInventoryClickEvent nexusInventoryClickEvent) {
        nexusInventoryClickEvent.setCancelled(true);
        jc2.a(this.brV, this.brW, (Player)nexusInventoryClickEvent.getWhoClicked(), new kZ(new Inventory[]{nexusInventoryClickEvent.getWhoClicked().getInventory()}), nexusInventoryClickEvent.isShiftClick(), this.brT == jc2);
        this.brT = jc2;
    }

    static {
        brX = nL.h("TlWEp6Z9brJcDtH2zCPg", -1882310369);
        brY = nL.h("3A==", 745552952);
        brZ = nL.h("bP2hbTKyULnCQio=", 586298142);
        bsa = nL.h("syj97w==", 1309789407);
    }
}

