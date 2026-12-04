package com.sheldera.nexusnpc.api.gui;

import java.lang.annotation.Annotation;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

class InventoryMenu$InventoryMenuInfo {
   final InventoryMenu$Invokable<ClickHandler>[] aCe;
   Constructor<? extends InventoryMenuPage> aCf;
   final Map<String, MethodHandle> aCg;
   Menu aCh;
   final InventoryMenu$Bindable<MenuPattern>[] aCi;
   final InventoryMenu$Bindable<MenuSlot>[] aCj;
   final InventoryMenu$Bindable<MenuTransition>[] aCk;
   private static Lookup ayj = MethodHandles.lookup();

   public InventoryMenu$InventoryMenuInfo(Class<?> var1) {
      this.aCi = this.a(var1, MenuPattern.class, InventoryMenuPattern.class);
      this.aCj = this.a(var1, MenuSlot.class, InventoryMenuSlot.class);
      this.aCk = this.a(var1, MenuTransition.class, InventoryMenuTransition.class);
      this.aCe = this.i(var1);
      this.aCg = this.j(var1);
   }

   public InventoryMenuPage md() {
      if (this.aCf == null) {
         throw new RuntimeException(aCl);
      } else {
         try {
            return this.aCf.newInstance();
         } catch (Exception var2) {
            throw new RuntimeException(var2);
         }
      }
   }

   private <T extends Annotation> InventoryMenu$Bindable<T>[] a(Class<?> var1, Class<T> var2, Class<?> var3) {
      ArrayList var4 = new ArrayList();

      for (Field var8 : var1.getDeclaredFields()) {
         var8.setAccessible(true);
         Annotation[] var9 = var8.getAnnotationsByType(var2);
         MethodHandle var10 = null;
         if (var8.getType() == var3) {
            try {
               var10 = ayj.unreflectSetter(var8);
            } catch (IllegalAccessException var15) {
               var15.printStackTrace();
            }
         }

         for (Annotation var14 : var9) {
            var4.add(new InventoryMenu$Bindable<>(var10, var14));
         }
      }

      ArrayList var16 = new ArrayList();
      var16.addAll(Arrays.asList(var1.getDeclaredConstructors()));
      var16.addAll(Arrays.asList(var1.getDeclaredMethods()));

      for (AccessibleObject var19 : var16) {
         var19.setAccessible(true);

         for (Annotation var26 : var19.getAnnotationsByType(var2)) {
            var4.add(new InventoryMenu$Bindable<>(null, var26));
         }
      }

      for (Annotation var24 : var1.getAnnotationsByType(var2)) {
         var4.add(new InventoryMenu$Bindable<>(null, var24));
      }

      return var4.toArray(new InventoryMenu$Bindable[0]);
   }

   private InventoryMenu$Invokable<ClickHandler>[] i(Class<?> var1) {
      ArrayList var2 = new ArrayList();

      for (Method var6 : var1.getDeclaredMethods()) {
         var6.setAccessible(true);

         for (ClickHandler var10 : var6.getAnnotationsByType(ClickHandler.class)) {
            try {
               var2.add(new InventoryMenu$Invokable<>(var10, ayj.unreflect(var6)));
            } catch (IllegalAccessException var12) {
               var12.printStackTrace();
            }
         }

         for (MenuSlot var17 : var6.getAnnotationsByType(MenuSlot.class)) {
            try {
               var2.add(new InventoryMenu$Invokable<>(new InventoryMenu$InventoryMenuInfo$1(this, var17), ayj.unreflect(var6)));
            } catch (IllegalAccessException var13) {
               var13.printStackTrace();
            }
         }
      }

      return var2.toArray(new InventoryMenu$Invokable[0]);
   }

   private Map<String, MethodHandle> j(Class<?> var1) {
      HashMap var2 = new HashMap();

      for (Field var6 : var1.getDeclaredFields()) {
         var6.setAccessible(true);
         if (var6.isAnnotationPresent(InjectContext.class)) {
            try {
               var2.put(var6.getName(), ayj.unreflectSetter(var6));
            } catch (IllegalAccessException var8) {
               var8.printStackTrace();
            }
         }
      }

      return var2;
   }

   public void a(Object var1, Map<String, Object> var2) {
      for (Entry var4 : this.aCg.entrySet()) {
         Object var5 = var2.get(var4.getKey());
         if (var5 != null) {
            try {
               ((MethodHandle)var4.getValue()).invoke((Object)var1, (Object)var5);
            } catch (Throwable var7) {
               var7.printStackTrace();
            }
         }
      }
   }
}
