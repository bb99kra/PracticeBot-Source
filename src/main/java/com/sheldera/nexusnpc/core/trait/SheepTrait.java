/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.DyeColor
 *  org.bukkit.entity.Sheep
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.nL;
import org.bukkit.DyeColor;
import org.bukkit.entity.Sheep;

@TraitName(value="sheeptrait")
public class SheepTrait
extends Trait {
    @Persist(value="color")
    private DyeColor color = DyeColor.WHITE;
    @Persist(value="sheared")
    private boolean sheared = false;
    private static final /* synthetic */ String $e$0;

    public SheepTrait() {
        super($e$0);
    }

    public DyeColor getColor() {
        return this.color;
    }

    public boolean isSheared() {
        return this.sheared;
    }

    @Override
    public void run() {
        if (this.npc.getCosmeticEntity() instanceof Sheep) {
            Sheep sheep = (Sheep)this.npc.getCosmeticEntity();
            sheep.setSheared(this.sheared);
            sheep.setColor(this.color);
        }
    }

    public void setColor(DyeColor dyeColor) {
        this.color = dyeColor;
    }

    public void setSheared(boolean bl2) {
        this.sheared = bl2;
    }

    public boolean toggleSheared() {
        this.sheared = !this.sheared;
        return this.sheared;
    }

    static {
        $e$0 = nL.h("FlxHocy+KMsqXg==", 38526570);
    }
}

