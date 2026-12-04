/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.primitives.Ints
 *  org.bukkit.ChatColor
 *  org.bukkit.Material
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.x;

import com.google.common.primitives.Ints;
import com.sheldera.nexusnpc.api.gui.InputMenus;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.gui.InventoryMenuSlot;
import com.sheldera.nexusnpc.api.gui.Menu;
import com.sheldera.nexusnpc.api.gui.MenuContext;
import com.sheldera.nexusnpc.api.gui.NexusInventoryClickEvent;
import com.sheldera.practicebot.x.jj;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.ItemStack;

@Menu(mm="Item storage", mk={4, 9})
public class jk
extends InventoryMenuPage {
    private MenuContext aBH;
    private jj storage;
    private static final /* synthetic */ String brL;
    private static final /* synthetic */ String brM;
    private static final /* synthetic */ String brN;
    private static final /* synthetic */ String brO;
    private static final /* synthetic */ String brP;
    private static final /* synthetic */ String brQ;
    private static final /* synthetic */ String brR;

    public jk() {
    }

    public jk(jj jj2) {
        this.storage = jj2;
    }

    @Override
    public void a(MenuContext menuContext) {
        this.aBH = menuContext;
        for (int i2 = 0; i2 < 27; ++i2) {
            InventoryMenuSlot inventoryMenuSlot = menuContext.K(i2);
            inventoryMenuSlot.clear();
            inventoryMenuSlot.b((NexusInventoryClickEvent nexusInventoryClickEvent) -> nexusInventoryClickEvent.setCancelled(false));
            if (i2 >= this.storage.inventory.size()) break;
            inventoryMenuSlot.c(this.storage.inventory.get(i2).clone());
        }
        menuContext.K(28).a(new ItemStack(Material.BEACON), brL, this.storage.rf() ? ChatColor.GREEN + brM : ChatColor.RED + brN);
        menuContext.K(28).a(InputMenus.a(bl2 -> this.storage.aq((boolean)bl2), this.storage.rf()));
        menuContext.K(29).a(new ItemStack(lp.c(brO, brP)), brQ, this.storage.re() == -1 ? ChatColor.GREEN + brR : ChatColor.YELLOW + "" + this.storage.re());
        menuContext.K(29).a((NexusInventoryClickEvent nexusInventoryClickEvent) -> menuContext.mq().a(InputMenus.a(() -> Integer.toString(this.storage.re()), string -> {
            if (Ints.tryParse((String)string) == null) {
                return false;
            }
            this.storage.aI(Ints.tryParse((String)string));
            return true;
        })));
    }

    @Override
    public void a(HumanEntity humanEntity) {
        ArrayList<ItemStack> arrayList = new ArrayList<ItemStack>();
        for (int i2 = 0; i2 < 27; ++i2) {
            if (this.aBH.K(i2).getCurrentItem() == null) continue;
            arrayList.add(this.aBH.K(i2).getCurrentItem().clone());
        }
        this.storage.l(arrayList);
    }

    static {
        brL = nL.h("zH+hXLYRntgjsoo/iA==", -1154180666);
        brM = nL.h("Ib0=", -639731702);
        brN = nL.h("b5fd", -971041700);
        brO = nL.h("XwFLFC/RWW35Ig==", -763482184);
        brP = nL.h("KxM8qp7RbJPBGS9bbVGQIAXcxg==", 1660972549);
        brQ = nL.h("0TtYdoS1Z1J7owlyg8/wqiIdG7k=", -1136295391);
        brR = nL.h("WJuwlNLSyxB1", 1181623520);
    }
}

