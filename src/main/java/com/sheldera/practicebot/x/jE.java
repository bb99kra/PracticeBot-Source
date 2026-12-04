/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.practicebot.x.jC;
import com.sheldera.practicebot.x.jD;
import com.sheldera.practicebot.x.jO;
import com.sheldera.practicebot.x.jP;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.function.Consumer;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.ItemStack;

public class jE
implements jP {
    private static final /* synthetic */ String bsK;
    private static final /* synthetic */ String bsL;
    private static final /* synthetic */ String bsM;
    private static final /* synthetic */ String bsN;

    @Override
    public boolean f(HumanEntity humanEntity) {
        return humanEntity.hasPermission(bsK);
    }

    @Override
    public InventoryMenuPage a(jO jO2, Consumer<jO> consumer) {
        return new jD(jO2 == null ? new jC() : (jC)jO2, consumer);
    }

    @Override
    public ItemStack a(jO jO2) {
        String string = null;
        if (jO2 != null) {
            jC jC2 = (jC)jO2;
            string = jC2.qF();
        }
        return lp.c(lp.c(bsL, bsM), bsN, string);
    }

    @Override
    public boolean b(jO jO2) {
        return jO2 instanceof jC;
    }

    static {
        bsK = nL.h("xbi7R7NKmeSgiEabZvfkHemhoUfSWzoieU8iZ2gQS3SIxHV4sthfpecz2zfP", -647268821);
        bsL = nL.h("QSBDxCra270uPdjtMA==", 275420581);
        bsM = nL.h("OCBJ/u/BWA==", -372064684);
        bsN = nL.h("prNr/ciGoQ==", 1791785957);
    }
}

