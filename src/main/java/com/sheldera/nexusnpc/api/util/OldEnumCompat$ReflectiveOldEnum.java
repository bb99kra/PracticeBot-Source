package com.sheldera.nexusnpc.api.util;

import java.lang.reflect.Array;
import java.util.function.Function;

abstract class OldEnumCompat$ReflectiveOldEnum<T> {
   private final T aLq;
   private final OldEnumCompat$Methods aLr;

   OldEnumCompat$ReflectiveOldEnum(T var1, OldEnumCompat$Methods var2) {
      this.aLq = (T)var1;
      this.aLr = var2;
   }

   @Override
   public boolean equals(Object var1) {
      try {
         return (boolean)OldEnumCompat.aLb.invoke((Object)var1);
      } catch (Throwable var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public T oy() {
      return this.aLq;
   }

   @Override
   public int hashCode() {
      try {
         return (int)OldEnumCompat.aLc.invoke((Object)this.aLq);
      } catch (Throwable var2) {
         var2.printStackTrace();
         return 0;
      }
   }

   public String name() {
      try {
         return (String)this.aLr.aLk.invoke((Object)this.aLq);
      } catch (Throwable var2) {
         var2.printStackTrace();
         return null;
      }
   }

   @Override
   public String toString() {
      try {
         return (String)OldEnumCompat.aLd.invoke((Object)this.aLq);
      } catch (Throwable var2) {
         var2.printStackTrace();
         return "";
      }
   }

   protected static <T> T a(String var0, OldEnumCompat$Methods var1, Function<Object, T> var2) {
      try {
         return (T)var2.apply((Object)var1.aLl.invoke((String)var0));
      } catch (IllegalArgumentException var4) {
         throw var4;
      } catch (Throwable var5) {
         var5.printStackTrace();
         return null;
      }
   }

   protected static <T> T[] a(OldEnumCompat$Methods var0, Function<Object, T> var1) {
      try {
         Object[] var2 = (Object[])var0.aLm.invoke();
         Object[] var3 = (Object[])Array.newInstance(var1.apply(var2[0]).getClass(), var2.length);

         for (int var4 = 0; var4 < var2.length; var4++) {
            var3[var4] = var1.apply(var2[var4]);
         }

         return (T[])var3;
      } catch (Throwable var5) {
         var5.printStackTrace();
         return null;
      }
   }
}
