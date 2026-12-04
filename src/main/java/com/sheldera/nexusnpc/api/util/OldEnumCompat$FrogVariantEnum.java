package com.sheldera.nexusnpc.api.util;

import org.bukkit.entity.Frog.Variant;

public class OldEnumCompat$FrogVariantEnum extends OldEnumCompat$ReflectiveOldEnum<Variant> {
   private static final OldEnumCompat$Methods aLi = new OldEnumCompat$Methods(Variant.class);

   public OldEnumCompat$FrogVariantEnum(Variant var1) {
      super(var1, aLi);
   }

   public static OldEnumCompat$FrogVariantEnum O(String var0) {
      return (OldEnumCompat$FrogVariantEnum)a(var0, aLi, var0x -> new OldEnumCompat$FrogVariantEnum((Variant)var0x));
   }

   public static OldEnumCompat$FrogVariantEnum[] oz() {
      return (OldEnumCompat$FrogVariantEnum[])a(aLi, var0 -> new OldEnumCompat$FrogVariantEnum((Variant)var0));
   }
}
