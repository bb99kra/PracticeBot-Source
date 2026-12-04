/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.event.inventory.InventoryType
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.InputMenus;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.gui.InventoryMenuSlot;
import com.sheldera.nexusnpc.api.gui.Menu;
import com.sheldera.nexusnpc.api.gui.MenuContext;
import com.sheldera.nexusnpc.api.gui.MenuSlot;
import com.sheldera.nexusnpc.api.gui.NexusInventoryClickEvent;
import com.sheldera.practicebot.x.je;
import com.sheldera.practicebot.x.nL;
import org.bukkit.Material;
import org.bukkit.event.inventory.InventoryType;

@Menu(mm="NPC Shop Page Editor", mn=InventoryType.CHEST, mk={5, 9})
public class jf
extends InventoryMenuPage {
    private MenuContext aBH;
    private final je brf;
    private static final /* synthetic */ String brg;
    private static final /* synthetic */ String brh;

    public jf(je je2) {
        this.brf = je2;
    }

    @MenuSlot(lX={0, 4}, my=Material.FEATHER, mv=1)
    public void k(InventoryMenuSlot inventoryMenuSlot, NexusInventoryClickEvent nexusInventoryClickEvent) {
        this.aBH.mq().a(InputMenus.a(() -> this.brf.title, string -> {
            this.brf.title = string.isEmpty() ? null : string;
        }));
    }

    @Override
    public void a(MenuContext menuContext) {
        this.aBH = menuContext;
        menuContext.K(4).setDescription(brg + this.brf.title);
    }

    @MenuSlot(lX={4, 4}, my=Material.TNT, mv=1, mm="<c>Remove page")
    public void l(InventoryMenuSlot inventoryMenuSlot, NexusInventoryClickEvent nexusInventoryClickEvent) {
        this.aBH.mp().put(brh, this.brf.index);
        this.aBH.mq().mb();
    }

    static {
        brg = nL.h("osW5PptoapULZjsbZJBI4p5u8CiquT4UpuqbAS4=", 475574727);
        brh = nL.h("D/vyLXtQSrE/pw==", 1185960600);
    }
}

