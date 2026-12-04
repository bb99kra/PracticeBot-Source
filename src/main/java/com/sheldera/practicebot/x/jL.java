/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.practicebot.x.jJ;
import com.sheldera.practicebot.x.jK;
import com.sheldera.practicebot.x.jO;
import com.sheldera.practicebot.x.jP;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.function.Consumer;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.ItemStack;

public class jL
implements jP {
    private static final /* synthetic */ String bto;
    private static final /* synthetic */ String btp;

    @Override
    public boolean f(HumanEntity humanEntity) {
        return humanEntity.hasPermission(bto);
    }

    @Override
    public InventoryMenuPage a(jO jO2, Consumer<jO> consumer) {
        return new jK(jO2 == null ? new jJ() : (jJ)jO2, consumer);
    }

    @Override
    public ItemStack a(jO jO2) {
        String string = null;
        if (jO2 != null) {
            jJ jJ2 = (jJ)jO2;
            string = jJ2.qF();
        }
        return lp.c(Material.CHEST, btp, string);
    }

    @Override
    public boolean b(jO jO2) {
        return jO2 instanceof jJ;
    }

    static {
        bto = nL.h("trLnu2UEWx/w899Y8oz5bbFAMxwxWkrBEvU8tNVrSvPl3ykCDKxutmEo", 1870076035);
        btp = nL.h("d+++sA==", 1376777401);
    }
}

