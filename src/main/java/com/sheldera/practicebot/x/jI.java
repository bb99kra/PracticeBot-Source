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
import com.sheldera.practicebot.x.jH;
import com.sheldera.practicebot.x.jO;
import com.sheldera.practicebot.x.jP;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.function.Consumer;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.ItemStack;

public class jI
implements jP {
    private static final /* synthetic */ String bsS;
    private static final /* synthetic */ String bsT;

    @Override
    public boolean f(HumanEntity humanEntity) {
        return humanEntity.hasPermission(bsS);
    }

    @Override
    public InventoryMenuPage a(jO jO2, Consumer<jO> consumer) {
        jH jH2 = jO2 == null ? new jH() : (jH)jO2;
        return InputMenus.a(() -> Integer.toString(jH2.exp), string -> {
            try {
                int n2 = Integer.parseInt(string);
                if (n2 < 0) {
                    return false;
                }
                jH2.exp = n2;
            }
            catch (NumberFormatException numberFormatException) {
                return false;
            }
            consumer.accept(jH2);
            return true;
        });
    }

    @Override
    public ItemStack a(jO jO2) {
        String string = null;
        if (jO2 != null) {
            jH jH2 = (jH)jO2;
            string = jH2.qF();
        }
        return lp.c(Material.EXPERIENCE_BOTTLE, bsT, string);
    }

    @Override
    public boolean b(jO jO2) {
        return jO2 instanceof jH;
    }

    static {
        bsS = nL.h("KoZkxVLw8u/8NEAMcgdMGj8Uj0z27SzwodGkqs53/LQdh19HtHZslGs=", -1059052042);
        bsT = nL.h("O+dLlHurTd0=", -334341918);
    }
}

