/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.gui.InputMenus;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.practicebot.x.gh;
import com.sheldera.practicebot.x.jO;
import com.sheldera.practicebot.x.jP;
import com.sheldera.practicebot.x.jR;
import com.sheldera.practicebot.x.ja;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.function.Consumer;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.ItemStack;

public class jS
implements jP {
    private static final /* synthetic */ String btI;
    private static final /* synthetic */ String btJ;

    @Override
    public boolean f(HumanEntity humanEntity) {
        return humanEntity.hasPermission(btI);
    }

    @Override
    public InventoryMenuPage a(jO jO2, Consumer<jO> consumer) {
        jR jR2 = jO2 == null ? new jR() : (jR)jO2;
        return InputMenus.a(() -> jR2.shopName, string -> {
            if (string == null || string.isEmpty()) {
                consumer.accept(null);
                return;
            }
            ja ja2 = ((gh)NexusCoreAPI.im()).pd().getShop((String)string);
            if (ja2 == null) {
                consumer.accept(null);
                return;
            }
            jR2.shopName = string;
            consumer.accept(jR2);
        });
    }

    @Override
    public ItemStack a(jO jO2) {
        String string = null;
        if (jO2 != null) {
            jR jR2 = (jR)jO2;
            string = jR2.qF();
        }
        return lp.c(Material.BOOKSHELF, btJ, string);
    }

    @Override
    public boolean b(jO jO2) {
        return jO2 instanceof jR;
    }

    static {
        btI = nL.h("IwK+ecb0OimJbxJ5xXOyuKzrKueY++yZdJvF6wmRh4pSEJNJKGsVE+gIofOdfgk=", 1498022443);
        btJ = nL.h("F4MtvImbePx3", 1719409497);
    }
}

