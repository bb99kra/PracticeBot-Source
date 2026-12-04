/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.milkbowl.vault.permission.Permission
 *  org.bukkit.Bukkit
 *  org.bukkit.Material
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.practicebot.x.jO;
import com.sheldera.practicebot.x.jP;
import com.sheldera.practicebot.x.jT;
import com.sheldera.practicebot.x.jU;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.function.Consumer;
import net.milkbowl.vault.permission.Permission;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.ItemStack;

public class jV
implements jP {
    private Boolean btw;
    private static final /* synthetic */ String btQ;
    private static final /* synthetic */ String btR;

    @Override
    public boolean f(HumanEntity humanEntity) {
        return humanEntity.hasPermission(btQ);
    }

    @Override
    public InventoryMenuPage a(jO jO2, Consumer<jO> consumer) {
        return new jU(jO2 == null ? new jT() : (jT)jO2, consumer);
    }

    @Override
    public ItemStack a(jO jO2) {
        if (this.btw == null) {
            try {
                this.btw = Bukkit.getServicesManager().getRegistration(Permission.class) != null && Bukkit.getServicesManager().getRegistration(Permission.class).getProvider() != null;
            }
            catch (Throwable throwable) {
                this.btw = false;
            }
        }
        if (!this.btw.booleanValue()) {
            return null;
        }
        String string = null;
        if (jO2 != null) {
            jT jT2 = (jT)jO2;
            string = jT2.qF();
        }
        return lp.c(Material.PAPER, btR, string);
    }

    @Override
    public boolean b(jO jO2) {
        return jO2 instanceof jT;
    }

    static {
        btQ = nL.h("jaeUQTMaf71MseBgxa+LRhl6i8rOm7vX6ARnf7a3HDWLdUMsBWb8RrtspXTPvRhi", -1323374595);
        btR = nL.h("bYzZMUnFTCuFaQ==", -2853039);
    }
}

