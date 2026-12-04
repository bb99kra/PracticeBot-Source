/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Villager$Profession
 */
package com.sheldera.nexusnpc.api.util;

import com.sheldera.nexusnpc.api.util.OldEnumCompat$Methods;
import com.sheldera.nexusnpc.api.util.OldEnumCompat$ReflectiveOldEnum;
import org.bukkit.entity.Villager;

public class OldEnumCompat$VillagerProfessionEnum
extends OldEnumCompat$ReflectiveOldEnum<Villager.Profession> {
    private static final OldEnumCompat$Methods aLs = new OldEnumCompat$Methods(Villager.Profession.class);

    public OldEnumCompat$VillagerProfessionEnum(Villager.Profession profession) {
        super(profession, aLs);
    }

    public static OldEnumCompat$VillagerProfessionEnum P(String string) {
        return OldEnumCompat$VillagerProfessionEnum.a(string, aLs, object -> new OldEnumCompat$VillagerProfessionEnum((Villager.Profession)object));
    }

    public static OldEnumCompat$VillagerProfessionEnum[] oA() {
        return OldEnumCompat$VillagerProfessionEnum.a(aLs, object -> new OldEnumCompat$VillagerProfessionEnum((Villager.Profession)object));
    }
}

