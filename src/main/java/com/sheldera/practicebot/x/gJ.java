/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.inventory.InventoryType
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.InputMenus;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.gui.InventoryMenuSlot;
import com.sheldera.nexusnpc.api.gui.Menu;
import com.sheldera.nexusnpc.api.gui.MenuContext;
import com.sheldera.nexusnpc.api.gui.NexusInventoryClickEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.practicebot.x.gK;
import com.sheldera.practicebot.x.gL;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.ItemStack;

@Menu(mm="Configure NPC", mn=InventoryType.CHEST, mk={5, 9})
public class gJ
extends InventoryMenuPage {
    private NPC npc;
    private static final Map<Integer, gL> beL;
    private static final /* synthetic */ String beM;
    private static final /* synthetic */ String beN;
    private static final /* synthetic */ String beO;

    private gJ() {
        throw new UnsupportedOperationException();
    }

    public gJ(NPC nPC) {
        this.npc = nPC;
    }

    @Override
    public void a(MenuContext menuContext) {
        for (Map.Entry<Integer, gL> entry : beL.entrySet()) {
            gL gL2 = entry.getValue();
            InventoryMenuSlot inventoryMenuSlot = menuContext.K(entry.getKey());
            inventoryMenuSlot.c(new ItemStack(gL2.beU, 1));
            inventoryMenuSlot.b(nexusInventoryClickEvent -> gL2.beT.accept(new gK(menuContext, this.npc, inventoryMenuSlot, (NexusInventoryClickEvent)((Object)nexusInventoryClickEvent))));
            gL2.beT.accept(new gK(menuContext, this.npc, inventoryMenuSlot, null));
        }
    }

    static {
        beM = nL.h("znCVO5NZjhNJfAzjrCI=", 962428965);
        beN = nL.h("8SjAGKqK2K8=", -1662764666);
        beO = nL.h("Xg0X+A==", 13138421);
        beL = new HashMap<Integer, gL>();
        beL.put(0, new gL(lp.c(beN, beO), gK2 -> {
            gK2.beS.setDescription(beM + gK2.beR.jx());
            if (gK2.beQ != null) {
                gK2.beP.mq().a(InputMenus.a(() -> gK2.beR.jx(), (String string) -> gK2.beR.s0((String)string)));
            }
        }));
    }
}

