/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 *  org.bukkit.ChatColor
 *  org.bukkit.Material
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.x;

import com.google.common.base.Joiner;
import com.sheldera.nexusnpc.api.gui.InputMenus;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.gui.InventoryMenuSlot;
import com.sheldera.nexusnpc.api.gui.Menu;
import com.sheldera.nexusnpc.api.gui.MenuContext;
import com.sheldera.nexusnpc.api.gui.NexusInventoryClickEvent;
import com.sheldera.practicebot.x.jJ;
import com.sheldera.practicebot.x.jO;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.Consumer;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.ItemStack;

@Menu(mm="Item editor", mk={4, 9})
public class jK
extends InventoryMenuPage {
    private jJ bth;
    private Consumer<jO> aBD;
    private MenuContext aBH;
    private static final /* synthetic */ String bti;
    private static final /* synthetic */ String btj;
    private static final /* synthetic */ String btk;
    private static final /* synthetic */ String btl;
    private static final /* synthetic */ String btm;
    private static final /* synthetic */ String btn;

    public jK() {
    }

    public jK(jJ jJ2, Consumer<jO> consumer) {
        this.bth = jJ2;
        this.aBD = consumer;
    }

    @Override
    public void a(MenuContext menuContext) {
        this.aBH = menuContext;
        for (int i2 = 0; i2 < 27; ++i2) {
            InventoryMenuSlot inventoryMenuSlot = menuContext.K(i2);
            inventoryMenuSlot.clear();
            if (i2 < this.bth.items.size()) {
                inventoryMenuSlot.c(this.bth.items.get(i2).clone());
            }
            inventoryMenuSlot.b((NexusInventoryClickEvent nexusInventoryClickEvent) -> {
                nexusInventoryClickEvent.setCurrentItem(nexusInventoryClickEvent.mF());
                nexusInventoryClickEvent.setCancelled(true);
            });
        }
        menuContext.K(28).a(new ItemStack(Material.ANVIL), bti, this.bth.requireUndamaged ? ChatColor.GREEN + btj : ChatColor.RED + btk);
        menuContext.K(28).a(InputMenus.a(bl2 -> {
            this.bth.requireUndamaged = bl2;
        }, this.bth.requireUndamaged));
        menuContext.K(29).a(new ItemStack(Material.BOOK), btl, Joiner.on((String)btm).join(this.bth.metaFilter));
        menuContext.K(29).a((NexusInventoryClickEvent nexusInventoryClickEvent) -> menuContext.mq().a(InputMenus.a(() -> Joiner.on((char)',').join(this.bth.metaFilter), string -> {
            this.bth.metaFilter = string == null ? null : Arrays.asList(string.split(btn));
        })));
    }

    @Override
    public void a(HumanEntity humanEntity) {
        ArrayList<ItemStack> arrayList = new ArrayList<ItemStack>();
        for (int i2 = 0; i2 < 27; ++i2) {
            if (this.aBH.K(i2).getCurrentItem() == null) continue;
            arrayList.add(this.aBH.K(i2).getCurrentItem().clone());
        }
        this.bth.m(arrayList);
        this.aBD.accept(arrayList.isEmpty() ? null : this.bth);
    }

    static {
        bti = nL.h("aebLpjQxMUNNpGKnApVZ9HxAow==", 2086645805);
        btj = nL.h("tfY=", 668897283);
        btk = nL.h("HCRC", 1753256161);
        btl = nL.h("7kwTdhmpOoPRL8+AzET+aF4stXKWhL1NdrJp", 64613030);
        btm = nL.h("cw==", 1211324501);
        btn = nL.h("NQ==", -901564051);
    }
}

