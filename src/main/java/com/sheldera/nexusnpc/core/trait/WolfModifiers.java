/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.DyeColor
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Wolf
 *  org.bukkit.entity.Wolf$Variant
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.nL;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.DyeColor;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Wolf;

@TraitName(value="wolfmodifiers")
public class WolfModifiers
extends Trait {
    @Persist
    private boolean angry;
    @Persist(value="collarColor")
    private DyeColor collarColor = DyeColor.RED;
    @Persist
    private boolean interested;
    @Persist
    private boolean sitting;
    @Persist
    private boolean tamed;
    @Persist
    private String variant;
    private static boolean SUPPORT_SET_INTERESTED;
    private static final Map<String, Object> VARIANT_CACHE;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;

    public WolfModifiers() {
        super($e$0);
    }

    public DyeColor getCollarColor() {
        return this.collarColor;
    }

    public String getVariant() {
        return this.variant;
    }

    public boolean isAngry() {
        return this.angry;
    }

    public boolean isInterested() {
        return this.interested;
    }

    public boolean isSitting() {
        return this.sitting;
    }

    public boolean isTamed() {
        return this.tamed;
    }

    @Override
    public void onSpawn() {
        this.updateModifiers();
    }

    public void setAngry(boolean bl2) {
        this.angry = bl2;
        this.updateModifiers();
    }

    public void setCollarColor(DyeColor dyeColor) {
        this.collarColor = dyeColor;
        this.updateModifiers();
    }

    public void setInterested(boolean bl2) {
        this.interested = bl2;
        this.updateModifiers();
    }

    public void setSitting(boolean bl2) {
        this.sitting = bl2;
        this.updateModifiers();
    }

    public void setTamed(boolean bl2) {
        this.tamed = bl2;
        this.updateModifiers();
    }

    public void setVariant(String string) {
        this.variant = string;
        this.updateModifiers();
    }

    private void updateModifiers() {
        if (this.npc.getCosmeticEntity() instanceof Wolf) {
            Wolf wolf = (Wolf)this.npc.getCosmeticEntity();
            wolf.setCollarColor(this.collarColor);
            wolf.setSitting(this.sitting);
            wolf.setAngry(this.angry);
            if (this.angry) {
                wolf.setTarget((LivingEntity)wolf);
            }
            if (this.variant != null) {
                wolf.setVariant((Wolf.Variant)VARIANT_CACHE.computeIfAbsent(this.variant, string -> {
                    try {
                        return Wolf.Variant.class.getField(this.variant).get(null);
                    }
                    catch (Throwable throwable) {
                        throwable.printStackTrace();
                        return null;
                    }
                }));
            }
            wolf.setTamed(this.tamed);
            if (SUPPORT_SET_INTERESTED) {
                wolf.setInterested(this.interested);
            }
        }
    }

    static {
        $e$0 = nL.h("gxiFES2f6gRZTpDaIg==", 460508839);
        $e$1 = nL.h("0QJPzadxlQ0RYD+yuw==", 1121086181);
        SUPPORT_SET_INTERESTED = true;
        VARIANT_CACHE = new HashMap<String, Object>();
        try {
            Wolf.class.getMethod($e$1, Boolean.TYPE);
        }
        catch (Throwable throwable) {
            SUPPORT_SET_INTERESTED = false;
        }
    }
}

