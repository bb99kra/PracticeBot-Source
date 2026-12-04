/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.InputMenus;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.gui.Menu;
import com.sheldera.nexusnpc.api.gui.MenuContext;
import com.sheldera.practicebot.x.jO;
import com.sheldera.practicebot.x.jT;
import com.sheldera.practicebot.x.nL;
import java.util.function.Consumer;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.ItemStack;

@Menu(mm="Permissions editor", mk={3, 9})
public class jU
extends InventoryMenuPage {
    private jT btN;
    private Consumer<jO> aBD;
    private static final /* synthetic */ String btO;
    private static final /* synthetic */ String btP;

    public jU() {
    }

    public jU(jT jT2, Consumer<jO> consumer) {
        this.btN = jT2;
        this.aBD = consumer;
    }

    @Override
    public void a(MenuContext menuContext) {
        for (int i2 = 0; i2 < 27; ++i2) {
            int n2 = i2;
            menuContext.K(i2).clear();
            if (i2 < this.btN.permissions.size()) {
                menuContext.K(i2).a(new ItemStack(Material.FEATHER), btO, btP + this.btN.permissions.get(i2));
            }
            menuContext.K(i2).b(nexusInventoryClickEvent -> {
                if (nexusInventoryClickEvent.isRightClick()) {
                    nexusInventoryClickEvent.setCancelled(true);
                    if (n2 < this.btN.permissions.size()) {
                        this.btN.permissions.remove(n2);
                        menuContext.K(n2).c((ItemStack)null);
                    }
                    return;
                }
                menuContext.mq().a(InputMenus.a(() -> n2 < this.btN.permissions.size() ? this.btN.permissions.get(n2) : "", string -> {
                    if (string == null) {
                        if (n2 < this.btN.permissions.size()) {
                            this.btN.permissions.remove(n2);
                        }
                        return;
                    }
                    if (n2 < this.btN.permissions.size()) {
                        this.btN.permissions.set(n2, (String)string);
                    } else {
                        this.btN.permissions.add((String)string);
                    }
                }));
            });
        }
    }

    @Override
    public void a(HumanEntity humanEntity) {
        this.aBD.accept(this.btN.permissions.isEmpty() ? null : this.btN);
    }

    static {
        btO = nL.h("aDfkeyerrbVrJnhq6rbgvNM=", 1674463723);
        btP = nL.h("608uA5NCT6V3nhTEIjCWN0fmEiZxb53kKVqTcleuhVRs", 1087633408);
    }
}

