/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.DyeColor
 *  org.bukkit.entity.Sheep
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.entity.SheepDyeWoolEvent
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.practicebot.x.nL;
import org.bukkit.DyeColor;
import org.bukkit.entity.Sheep;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.SheepDyeWoolEvent;

@TraitName(value="woolcolor")
public class WoolColor
extends Trait {
    private DyeColor color = DyeColor.WHITE;
    boolean sheep = false;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;

    public WoolColor() {
        super($e$0);
    }

    public DyeColor getColor() {
        return this.color;
    }

    @Override
    public void load(DataKey dataKey) {
        try {
            this.color = DyeColor.valueOf((String)dataKey.getString(""));
        }
        catch (Exception exception) {
            this.color = DyeColor.WHITE;
        }
    }

    @EventHandler
    private void onSheepDyeWool(SheepDyeWoolEvent sheepDyeWoolEvent) {
        sheepDyeWoolEvent.setCancelled(true);
    }

    @Override
    public void onSpawn() {
        if (this.npc.jw() instanceof Sheep) {
            ((Sheep)this.npc.jw()).setColor(this.color);
            this.sheep = true;
        } else {
            this.sheep = false;
        }
    }

    @Override
    public void save(DataKey dataKey) {
        dataKey.setString("", this.color.name());
    }

    public void setColor(DyeColor dyeColor) {
        this.color = dyeColor;
        if (this.sheep) {
            ((Sheep)this.npc.jw()).setColor(dyeColor);
        }
    }

    public String toString() {
        return $e$1 + this.color.name() + $e$2;
    }

    static {
        $e$0 = nL.h("pdnuvRY4IUb6", 2105868515);
        $e$1 = nL.h("felZeew2aHiO9Q==", 48700785);
        $e$2 = nL.h("qw==", -1861003656);
    }
}

