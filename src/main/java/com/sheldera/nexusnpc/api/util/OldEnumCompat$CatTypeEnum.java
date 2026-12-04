package com.sheldera.nexusnpc.api.util;

import org.bukkit.entity.Cat.Type;

public class OldEnumCompat$CatTypeEnum extends OldEnumCompat$ReflectiveOldEnum<Type> {
   private static final OldEnumCompat$Methods aLh = new OldEnumCompat$Methods(Type.class);

   public OldEnumCompat$CatTypeEnum(Type var1) {
      super(var1, aLh);
   }

   public static OldEnumCompat$CatTypeEnum N(String var0) {
      return (OldEnumCompat$CatTypeEnum)a(var0, aLh, var0x -> new OldEnumCompat$CatTypeEnum((Type)var0x));
   }

   public static OldEnumCompat$CatTypeEnum[] ox() {
      return (OldEnumCompat$CatTypeEnum[])a(aLh, var0 -> new OldEnumCompat$CatTypeEnum((Type)var0));
   }
}
