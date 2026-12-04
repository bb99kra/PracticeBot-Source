/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.EnderCrystal
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.nL;
import org.bukkit.entity.EnderCrystal;

@TraitName(value="endercrystaltrait")
public class EnderCrystalTrait
extends Trait {
    @Persist
    private boolean showBase;
    private static boolean SUPPORT_SHOW_BOTTOM;
    private static final /* synthetic */ String $e$0;

    public EnderCrystalTrait() {
        super($e$0);
    }

    public boolean isShowBase() {
        return this.showBase;
    }

    @Override
    public void onSpawn() {
        this.updateModifiers();
    }

    public void setShowBase(boolean bl2) {
        this.showBase = bl2;
        this.updateModifiers();
    }

    private void updateModifiers() {
        if (!(this.npc.getCosmeticEntity() instanceof EnderCrystal) || !SUPPORT_SHOW_BOTTOM) {
            return;
        }
        EnderCrystal enderCrystal = (EnderCrystal)this.npc.getCosmeticEntity();
        try {
            enderCrystal.setShowingBottom(this.showBase);
        }
        catch (NoSuchMethodError noSuchMethodError) {
            SUPPORT_SHOW_BOTTOM = false;
        }
    }

    static {
        $e$0 = nL.h("hzFcfodjPnlZ2O0WE9Xe2fk=", 1656847330);
        SUPPORT_SHOW_BOTTOM = true;
    }
}

