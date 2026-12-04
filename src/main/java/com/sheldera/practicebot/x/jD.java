/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChatColor
 *  org.bukkit.Material
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.InputMenus;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.gui.Menu;
import com.sheldera.nexusnpc.api.gui.MenuContext;
import com.sheldera.practicebot.x.jC;
import com.sheldera.practicebot.x.jO;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.function.Consumer;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.ItemStack;

@Menu(mm="Command editor", mk={4, 9})
public class jD
extends InventoryMenuPage {
    private jC bsy;
    private Consumer<jO> aBD;
    private static final /* synthetic */ String bsz;
    private static final /* synthetic */ String bsA;
    private static final /* synthetic */ String bsB;
    private static final /* synthetic */ String bsC;
    private static final /* synthetic */ String bsD;
    private static final /* synthetic */ String bsE;
    private static final /* synthetic */ String bsF;
    private static final /* synthetic */ String bsG;
    private static final /* synthetic */ String bsH;
    private static final /* synthetic */ String bsI;
    private static final /* synthetic */ String bsJ;

    public jD() {
    }

    public jD(jC jC2, Consumer<jO> consumer) {
        this.bsy = jC2;
        this.aBD = consumer;
    }

    @Override
    public void a(MenuContext menuContext) {
        for (int i2 = 0; i2 < 27; ++i2) {
            int n2 = i2;
            menuContext.K(i2).clear();
            if (i2 < this.bsy.commands.size()) {
                menuContext.K(i2).a(new ItemStack(Material.FEATHER), bsz, bsA + this.bsy.commands.get(i2));
            }
            menuContext.K(i2).b(nexusInventoryClickEvent -> {
                if (nexusInventoryClickEvent.isRightClick()) {
                    nexusInventoryClickEvent.setCancelled(true);
                    if (n2 < this.bsy.commands.size()) {
                        this.bsy.commands.remove(n2);
                        menuContext.K(n2).c((ItemStack)null);
                    }
                    return;
                }
                menuContext.mq().a(InputMenus.a(() -> n2 < this.bsy.commands.size() ? this.bsy.commands.get(n2) : "", string -> {
                    if (string == null) {
                        if (n2 < this.bsy.commands.size()) {
                            this.bsy.commands.remove(n2);
                        }
                        return;
                    }
                    if (n2 < this.bsy.commands.size()) {
                        this.bsy.commands.set(n2, (String)string);
                    } else {
                        this.bsy.commands.add((String)string);
                    }
                }));
            });
        }
        menuContext.K(30).a(new ItemStack(lp.c(bsB, bsC)), bsD, this.bsy.server ? ChatColor.GREEN + bsE : ChatColor.RED + bsF);
        menuContext.K(30).a(InputMenus.a(bl2 -> {
            this.bsy.server = bl2;
        }, this.bsy.server));
        menuContext.K(31).a(new ItemStack(lp.c(bsG, bsH)), bsI, this.bsy.op ? ChatColor.GREEN + bsE : ChatColor.RED + bsF);
        menuContext.K(31).a(InputMenus.a(bl2 -> {
            this.bsy.op = bl2;
            return bl2 != false ? ChatColor.GREEN + bsE : ChatColor.RED + bsJ;
        }, this.bsy.server));
    }

    @Override
    public void a(HumanEntity humanEntity) {
        this.aBD.accept(this.bsy.commands.isEmpty() ? null : this.bsy);
    }

    static {
        bsz = nL.h("mzf14tnLBDPce/rGwjU=", -281508451);
        bsA = nL.h("zx/QEpIzPEBV0fmIRnm9DuGGwu31Dq0GIoXSDO+MLLf4", -870733934);
        bsB = nL.h("2uz+pUnglHpCql1GeQ==", 827143435);
        bsC = nL.h("jKcVWsdOsw==", 1443614136);
        bsD = nL.h("cdu7EJBjGIot8BEJe3XGM/D0gJw6rw==", 1429572048);
        bsE = nL.h("sFk=", 1327559576);
        bsF = nL.h("jF0u", -797540212);
        bsG = nL.h("8evhSHJXPkO/EQ==", -153077763);
        bsH = nL.h("PR8K2FvOvFzaGr0EJ46OYZht+w==", -646284765);
        bsI = nL.h("pAmiRQ3IfgK1jjq2zlkIPeJo", -590822462);
        bsJ = nL.h("pVYE", -1760671502);
    }
}

