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
import com.sheldera.practicebot.x.jF;
import com.sheldera.practicebot.x.jO;
import com.sheldera.practicebot.x.jP;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.function.Consumer;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.ItemStack;

public class jG
implements jP {
    private static final /* synthetic */ String bsO;
    private static final /* synthetic */ String bsP;

    @Override
    public boolean f(HumanEntity humanEntity) {
        return humanEntity.hasPermission(bsO);
    }

    @Override
    public InventoryMenuPage a(jO jO2, Consumer<jO> consumer) {
        jF jF2 = jO2 == null ? new jF() : (jF)jO2;
        return InputMenus.a(bsP, () -> jF2.condition, (String string) -> {
            jF2.bB((String)string);
            consumer.accept(jF2);
        });
    }

    @Override
    public ItemStack a(jO jO2) {
        String string = null;
        if (jO2 != null) {
            jF jF2 = (jF)jO2;
            string = jF2.qF();
        }
        return lp.c(Material.ENCHANTED_BOOK, bsP, string);
    }

    @Override
    public boolean b(jO jO2) {
        return jO2 instanceof jF;
    }

    static {
        bsO = nL.h("XvI787sdJbPdEqL+Wi1JuXzN9oYuLtkWdmW6fL3aPXhP8IsAlRBgWDmCOMgc+nQ=", -1989804740);
        bsP = nL.h("gL/RLxydRBPs", 558553185);
    }
}

