package com.sheldera.nexusnpc.api.util;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;

public class OldEnumCompat {
   static final MethodHandle aLb = a(Object.class, OldEnumCompat.aLe, Object.class);
   static final MethodHandle aLc = a(Object.class, OldEnumCompat.aLf);
   static final MethodHandle aLd = a(Object.class, OldEnumCompat.aLg);

   static MethodHandle a(Class<?> var0, String var1, Class<?>... var2) {
      try {
         Method var3 = null;

         try {
            var3 = var0.getMethod(var1, var2);
         } catch (Exception var5) {
            var5.printStackTrace();
         }

         return MethodHandles.publicLookup().unreflect(var3);
      } catch (Exception var6) {
         var6.printStackTrace();
         return null;
      }
   }
}
