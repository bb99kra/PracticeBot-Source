/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Frog$Variant
 */
package com.sheldera.nexusnpc.api.util;

import com.sheldera.nexusnpc.api.util.OldEnumCompat$Methods;
import com.sheldera.nexusnpc.api.util.OldEnumCompat$ReflectiveOldEnum;
import org.bukkit.entity.Frog;

public class OldEnumCompat$FrogVariantEnum
extends OldEnumCompat$ReflectiveOldEnum<Frog.Variant> {
    private static final OldEnumCompat$Methods aLi = new OldEnumCompat$Methods(Frog.Variant.class);

    public OldEnumCompat$FrogVariantEnum(Frog.Variant variant) {
        super(variant, aLi);
    }

    public static OldEnumCompat$FrogVariantEnum O(String string) {
        return OldEnumCompat$FrogVariantEnum.a(string, aLi, object -> new OldEnumCompat$FrogVariantEnum((Frog.Variant)object));
    }

    public static OldEnumCompat$FrogVariantEnum[] oz() {
        return OldEnumCompat$FrogVariantEnum.a(aLi, object -> new OldEnumCompat$FrogVariantEnum((Frog.Variant)object));
    }
}

