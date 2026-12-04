/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Cat$Type
 */
package com.sheldera.nexusnpc.api.util;

import com.sheldera.nexusnpc.api.util.OldEnumCompat$Methods;
import com.sheldera.nexusnpc.api.util.OldEnumCompat$ReflectiveOldEnum;
import org.bukkit.entity.Cat;

public class OldEnumCompat$CatTypeEnum
extends OldEnumCompat$ReflectiveOldEnum<Cat.Type> {
    private static final OldEnumCompat$Methods aLh = new OldEnumCompat$Methods(Cat.Type.class);

    public OldEnumCompat$CatTypeEnum(Cat.Type type) {
        super(type, aLh);
    }

    public static OldEnumCompat$CatTypeEnum N(String string) {
        return OldEnumCompat$CatTypeEnum.a(string, aLh, object -> new OldEnumCompat$CatTypeEnum((Cat.Type)object));
    }

    public static OldEnumCompat$CatTypeEnum[] ox() {
        return OldEnumCompat$CatTypeEnum.a(aLh, object -> new OldEnumCompat$CatTypeEnum((Cat.Type)object));
    }
}

