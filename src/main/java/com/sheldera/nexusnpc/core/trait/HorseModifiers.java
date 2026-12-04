/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.ChestedHorse
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Horse
 *  org.bukkit.entity.Horse$Color
 *  org.bukkit.entity.Horse$Style
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.nL;
import org.bukkit.entity.ChestedHorse;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Horse;
import org.bukkit.inventory.ItemStack;

@TraitName(value="horsemodifiers")
public class HorseModifiers
extends Trait {
    @Persist(value="armor")
    private ItemStack armor = null;
    @Persist(value="carryingChest")
    private boolean carryingChest;
    @Persist(value="color")
    private Horse.Color color = Horse.Color.CREAMY;
    @Persist(value="saddle")
    private ItemStack saddle = null;
    @Persist(value="style")
    private Horse.Style style = Horse.Style.NONE;
    @Persist(value="tamed")
    private boolean tamed;
    private static boolean SUPPORTS_CARRYING_CHEST;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;

    public HorseModifiers() {
        super($e$0);
    }

    public ItemStack getArmor() {
        return this.armor;
    }

    public Horse.Color getColor() {
        return this.color;
    }

    public ItemStack getSaddle() {
        return this.saddle;
    }

    public Horse.Style getStyle() {
        return this.style;
    }

    public boolean isTamed() {
        return this.tamed;
    }

    @Override
    public void onSpawn() {
        this.updateModifiers();
    }

    @Override
    public void run() {
        if (this.npc.getCosmeticEntity() instanceof Horse) {
            Horse horse = (Horse)this.npc.getCosmeticEntity();
            this.saddle = horse.getInventory().getSaddle();
            this.armor = horse.getInventory().getArmor();
        }
    }

    public void setArmor(ItemStack itemStack) {
        this.armor = itemStack;
    }

    public void setCarryingChest(boolean bl2) {
        this.carryingChest = bl2;
        this.updateModifiers();
    }

    public void setColor(Horse.Color color) {
        this.color = color;
        this.updateModifiers();
    }

    public void setSaddle(ItemStack itemStack) {
        this.saddle = itemStack;
    }

    public void setStyle(Horse.Style style) {
        this.style = style;
        this.updateModifiers();
    }

    public void setTamed(boolean bl2) {
        this.tamed = bl2;
        this.updateModifiers();
    }

    private void updateModifiers() {
        Entity entity = this.npc.getCosmeticEntity();
        if (entity instanceof Horse) {
            Horse horse = (Horse)entity;
            horse.setColor(this.color);
            horse.setStyle(this.style);
            horse.getInventory().setArmor(this.armor);
            horse.getInventory().setSaddle(this.saddle);
        }
        if (SUPPORTS_CARRYING_CHEST && entity instanceof ChestedHorse) {
            ((ChestedHorse)entity).setCarryingChest(this.carryingChest);
        }
    }

    static {
        $e$0 = nL.h("XHtx/XLcekZwjC2FL4k=", -2127992415);
        $e$1 = nL.h("4bygMSfO5TFFHv5/Yf0OILU3nfJAr38pH0dvy+p+", -1432333492);
        $e$2 = nL.h("G8hf6Iqkshoxy9U14psTrA==", -664856747);
        try {
            Class.forName($e$1).getMethod($e$2, Boolean.TYPE);
            SUPPORTS_CARRYING_CHEST = true;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

