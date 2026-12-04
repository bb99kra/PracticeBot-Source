/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Villager$Type
 */
package com.sheldera.nexusnpc.api.util;

import com.sheldera.nexusnpc.api.util.OldEnumCompat$Methods;
import com.sheldera.nexusnpc.api.util.OldEnumCompat$ReflectiveOldEnum;
import org.bukkit.entity.Villager;

public class OldEnumCompat$VillagerTypeEnum
extends OldEnumCompat$ReflectiveOldEnum<Villager.Type> {
    private static final OldEnumCompat$Methods aLt = new OldEnumCompat$Methods(Villager.Type.class);

    public OldEnumCompat$VillagerTypeEnum(Villager.Type type) {
        super(type, aLt);
    }

    public static OldEnumCompat$VillagerTypeEnum Q(String string) {
        return OldEnumCompat$VillagerTypeEnum.a(string, aLt, object -> new OldEnumCompat$VillagerTypeEnum((Villager.Type)object));
    }

    public static OldEnumCompat$VillagerTypeEnum[] oB() {
        return OldEnumCompat$VillagerTypeEnum.a(aLt, object -> new OldEnumCompat$VillagerTypeEnum((Villager.Type)object));
    }
}

