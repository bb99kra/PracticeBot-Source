package com.sheldera.nexusnpc.api.util;

import org.bukkit.entity.Villager.Profession;

public class OldEnumCompat$VillagerProfessionEnum extends OldEnumCompat$ReflectiveOldEnum<Profession> {
   private static final OldEnumCompat$Methods aLs = new OldEnumCompat$Methods(Profession.class);

   public OldEnumCompat$VillagerProfessionEnum(Profession var1) {
      super(var1, aLs);
   }

   public static OldEnumCompat$VillagerProfessionEnum P(String var0) {
      return (OldEnumCompat$VillagerProfessionEnum)a(var0, aLs, var0x -> new OldEnumCompat$VillagerProfessionEnum((Profession)var0x));
   }

   public static OldEnumCompat$VillagerProfessionEnum[] oA() {
      return (OldEnumCompat$VillagerProfessionEnum[])a(aLs, var0 -> new OldEnumCompat$VillagerProfessionEnum((Profession)var0));
   }
}
