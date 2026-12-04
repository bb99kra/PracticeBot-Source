package com.sheldera.nexusnpc.api.command;

import com.sheldera.nexusnpc.api.util.Messaging;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.List;

public class Injector {
   private final Class<?>[] ayi;
   private final List<Object> args;
   private static final Lookup ayj = MethodHandles.lookup();

   public Injector(Object... var1) {
      this.args = Arrays.asList(var1);
      this.ayi = new Class[var1.length];

      for (int var2 = 0; var2 < var1.length; var2++) {
         this.ayi[var2] = var1[var2].getClass();
      }
   }

   public Object a(Class<?> var1) {
      try {
         return ayj.findConstructor(var1, MethodType.methodType(void.class, this.ayi)).invokeWithArguments(this.args);
      } catch (IllegalAccessException | NoSuchMethodException var5) {
         try {
            Constructor var3 = var1.getDeclaredConstructor();
            var3.setAccessible(true);
            return var3.newInstance();
         } catch (Exception var4) {
            Messaging.f(ayk + var1 + ayl);
            var4.printStackTrace();
            return null;
         }
      } catch (Throwable var6) {
         Messaging.f(ayk + var1 + ayl);
         var6.printStackTrace();
         return null;
      }
   }
}
