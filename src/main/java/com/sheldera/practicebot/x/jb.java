/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Material
 *  org.bukkit.event.inventory.InventoryType
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.gui.InventoryMenuSlot;
import com.sheldera.nexusnpc.api.gui.Menu;
import com.sheldera.nexusnpc.api.gui.MenuContext;
import com.sheldera.nexusnpc.api.gui.NexusInventoryClickEvent;
import com.sheldera.practicebot.x.ja;
import com.sheldera.practicebot.x.jc;
import com.sheldera.practicebot.x.jd;
import com.sheldera.practicebot.x.je;
import com.sheldera.practicebot.x.jf;
import com.sheldera.practicebot.x.nL;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

@Menu(mm="NPC Shop Contents Editor", mn=InventoryType.CHEST, mk={5, 9})
public class jb
extends InventoryMenuPage {
    private jc bpK;
    private MenuContext aBH;
    private int QH = 0;
    private final ja bpL;
    private static final /* synthetic */ String bpM;
    private static final /* synthetic */ String bpN;
    private static final /* synthetic */ String bpO;
    private static final /* synthetic */ String bpP;
    private static final /* synthetic */ String bpQ;
    private static final /* synthetic */ String bpR;
    private static final /* synthetic */ String bpS;
    private static final /* synthetic */ String bpT;
    private static final /* synthetic */ String bpU;

    public jb(ja ja2) {
        this.bpL = ja2;
    }

    public void aE(int n2) {
        Consumer<NexusInventoryClickEvent> consumer;
        InventoryMenuSlot inventoryMenuSlot;
        this.QH = n2;
        this.aBH.setTitle(bpM + (n2 + 1) + bpN + (this.bpL.pages.size() + 1) + bpO);
        je je2 = this.bpL.aD(this.QH);
        int n3 = 0;
        while (n3 < this.aBH.getInventory().getSize()) {
            inventoryMenuSlot = this.aBH.K(n3);
            inventoryMenuSlot.clear();
            if (je2.aF(n3) != null) {
                inventoryMenuSlot.c(je2.aF(n3).ad(null));
            }
            int n4 = n3++;
            inventoryMenuSlot.b(nexusInventoryClickEvent -> {
                jc jc3 = je2.aF(n4);
                if (jc3 != null && nexusInventoryClickEvent.isShiftClick() && nexusInventoryClickEvent.mF().getType() == Material.AIR && jc3.display != null) {
                    this.bpK = jc3.qO();
                    if (!nexusInventoryClickEvent.isRightClick()) {
                        je2.a(n4, null);
                        inventoryMenuSlot.c((ItemStack)null);
                    }
                    nexusInventoryClickEvent.getView().setCursor(jc3.ad(null));
                    nexusInventoryClickEvent.setCancelled(true);
                    return;
                }
                if (jc3 == null) {
                    if (this.bpK != null && nexusInventoryClickEvent.mF().getType() != Material.AIR && nexusInventoryClickEvent.mF().equals((Object)this.bpK.ad(null))) {
                        je2.a(n4, this.bpK);
                        inventoryMenuSlot.c(this.bpK.ad(null));
                        this.bpK = null;
                        return;
                    }
                    jc3 = new jc();
                    if (nexusInventoryClickEvent.getCursor() != null) {
                        jc3.j(nexusInventoryClickEvent.getCursor());
                    }
                }
                this.aBH.mo();
                this.aBH.mq().a(new jd(jc3, jc2 -> {
                    if (jc2 == null) {
                        je2.aG(n4);
                    } else {
                        je2.a(n4, (jc)jc2);
                    }
                }));
            });
        }
        InventoryMenuSlot inventoryMenuSlot2 = this.aBH.K(this.bpL.qN().prevSlotIndex);
        inventoryMenuSlot = this.aBH.K(this.bpL.qN().editSlotIndex);
        InventoryMenuSlot inventoryMenuSlot3 = this.aBH.K(this.bpL.qN().nextSlotIndex);
        if (this.QH > 0) {
            inventoryMenuSlot2.a(je2.b(null, this.bpL.qN().prevSlotIndex), bpP + n2 + bpO);
            consumer = inventoryMenuSlot2.mh().get(0);
            inventoryMenuSlot2.b(nexusInventoryClickEvent -> {
                if (nexusInventoryClickEvent.isShiftClick()) {
                    consumer.accept((NexusInventoryClickEvent)((Object)nexusInventoryClickEvent));
                    return;
                }
                nexusInventoryClickEvent.setCancelled(true);
                this.aE(this.QH - 1);
            });
        }
        inventoryMenuSlot3.a(je2.b(null, this.bpL.qN().nextSlotIndex), this.QH + 1 >= this.bpL.pages.size() ? bpQ : bpR + (n2 + 1) + bpO);
        consumer = inventoryMenuSlot3.mh().get(0);
        inventoryMenuSlot3.b(nexusInventoryClickEvent -> {
            if (nexusInventoryClickEvent.isShiftClick()) {
                consumer.accept((NexusInventoryClickEvent)((Object)nexusInventoryClickEvent));
                return;
            }
            nexusInventoryClickEvent.setCancelled(true);
            this.aE(this.QH + 1);
        });
        Consumer<NexusInventoryClickEvent> consumer2 = inventoryMenuSlot.mh().get(0);
        inventoryMenuSlot.a(new ItemStack(Material.BOOK), bpS);
        inventoryMenuSlot.b(nexusInventoryClickEvent -> {
            if (nexusInventoryClickEvent.isShiftClick()) {
                consumer2.accept((NexusInventoryClickEvent)((Object)nexusInventoryClickEvent));
                return;
            }
            this.aBH.mq().a(new jf(this.bpL.aD(this.QH)));
        });
    }

    @Override
    public Inventory q1(String string) {
        return Bukkit.createInventory(null, (int)this.bpL.qN().inventorySize, (String)bpT);
    }

    @Override
    public void a(MenuContext menuContext) {
        this.aBH = menuContext;
        if (menuContext.mp().containsKey(bpU)) {
            int n2 = (Integer)menuContext.mp().remove(bpU);
            this.bpL.g0(n2);
            this.QH = Math.max(this.QH - 1, 0);
        }
        this.aE(this.QH);
    }

    static {
        bpM = nL.h("4haq9Kibiz0jp8rQJOmOsnVk1N3CaDc/oNw=", -1312244008);
        bpN = nL.h("0Q==", -846513264);
        bpO = nL.h("sA==", 514180266);
        bpP = nL.h("Q9xXZm7dMt7zQcP1zb0/", 215890347);
        bpQ = nL.h("rwVaETS9vLU=", 1978461925);
        bpR = nL.h("SahXPK9GuOo+MVk=", 1687471038);
        bpS = nL.h("b7z25PwKE8vq", -1526704781);
        bpT = nL.h("3Xf4j2WXUPrY8G3akSTBZ/LcNSoeDTj+", 1400017720);
        bpU = nL.h("VIap58WbG1mThA==", 766691834);
    }
}

