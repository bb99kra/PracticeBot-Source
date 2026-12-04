package com.sheldera.nexusnpc.api.util;

import java.lang.invoke.MethodHandle;

class OldEnumCompat$Methods {
   private final Class<?> aLj;
   final MethodHandle aLk;
   final MethodHandle aLl;
   final MethodHandle aLm;

   public OldEnumCompat$Methods(Class<?> var1) {
      this.aLj = var1;
      this.aLl = OldEnumCompat.a(var1, aLn, String.class);
      this.aLk = OldEnumCompat.a(var1, aLo);
      this.aLm = OldEnumCompat.a(var1, aLp);
   }
}
