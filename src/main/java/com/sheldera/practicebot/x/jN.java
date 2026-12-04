/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.milkbowl.vault.economy.Economy
 *  org.bukkit.Bukkit
 *  org.bukkit.Material
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.InputMenus;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.jM;
import com.sheldera.practicebot.x.jO;
import com.sheldera.practicebot.x.jP;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.function.Consumer;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.ItemStack;

public class jN
implements jP {
    private Boolean btw;
    private static final /* synthetic */ String btx;
    private static final /* synthetic */ String bty;
    private static final /* synthetic */ String btz;
    private static final /* synthetic */ String btA;

    public jN() {
        try {
            Class.forName(btx);
        }
        catch (ClassNotFoundException classNotFoundException) {
            this.btw = false;
        }
    }

    @Override
    public boolean f(HumanEntity humanEntity) {
        return humanEntity.hasPermission(bty);
    }

    @Override
    public InventoryMenuPage a(jO jO2, Consumer<jO> consumer) {
        jM jM2 = jO2 == null ? new jM() : (jM)jO2;
        return InputMenus.a(() -> Double.toString(jM2.money), string -> {
            if (string == null) {
                jM2.money = 0.0;
                return false;
            }
            try {
                double d2 = Double.parseDouble(Messaging.K(string));
                if (d2 < 0.0) {
                    return false;
                }
                jM2.money = d2;
            }
            catch (NumberFormatException numberFormatException) {
                return false;
            }
            consumer.accept(jM2);
            return true;
        });
    }

    @Override
    public ItemStack a(jO jO2) {
        if (this.btw == null) {
            try {
                this.btw = Bukkit.getServicesManager().getRegistration(Economy.class) != null && Bukkit.getServicesManager().getRegistration(Economy.class).getProvider() != null;
            }
            catch (Throwable throwable) {
                this.btw = false;
                Messaging.f(btz);
                throwable.printStackTrace();
            }
        }
        if (!this.btw.booleanValue()) {
            return null;
        }
        String string = null;
        if (jO2 != null) {
            jM jM2 = (jM)jO2;
            string = jM2.qF();
        }
        return lp.c(Material.GOLD_INGOT, btA, string);
    }

    @Override
    public boolean b(jO jO2) {
        return jO2 instanceof jM;
    }

    static {
        btx = nL.h("FyNbkn6wWMOxvLzcGYKs+yaMuy1qr/9JqoDn+++4G89cHQ==", 853337343);
        bty = nL.h("uQnmijWdcg3T+bs2STy+o9qhM972aGkv0ZVuxqccwZGWoxWYFiWuhGdn6w==", 506846934);
        btz = nL.h("Ih1I1OGbEFyVVFRgpE0gixvGFC7bIvQC7C3+EGLpNBqLi2tytpHQtK5RLOCaxloMODOuQexXHvDCs3NTquy3zRMZXMFaTCTCjGkx4/M=", -272607382);
        btA = nL.h("gK78w1c=", -1472987817);
    }
}

