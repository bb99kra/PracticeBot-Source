package com.sheldera.nexusnpc.api.util;

import org.bukkit.entity.Villager.Type;

public class OldEnumCompat$VillagerTypeEnum extends OldEnumCompat$ReflectiveOldEnum<Type> {
   private static final OldEnumCompat$Methods aLt = new OldEnumCompat$Methods(Type.class);

   public OldEnumCompat$VillagerTypeEnum(Type var1) {
      super(var1, aLt);
   }

   public static OldEnumCompat$VillagerTypeEnum Q(String var0) {
      return (OldEnumCompat$VillagerTypeEnum)a(var0, aLt, var0x -> new OldEnumCompat$VillagerTypeEnum((Type)var0x));
   }

   public static OldEnumCompat$VillagerTypeEnum[] oB() {
      return (OldEnumCompat$VillagerTypeEnum[])a(aLt, var0 -> new OldEnumCompat$VillagerTypeEnum((Type)var0));
   }
}
