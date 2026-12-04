package com.sheldera.nexusnpc.api.util;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;

public class SpigotUtil$InventoryViewAPI {
   private final InventoryView aMX;
   private static final MethodHandle aMY = a(InventoryView.class, SpigotUtil$InventoryViewAPI.aNd);
   private static final MethodHandle aMZ = a(Object.class, SpigotUtil$InventoryViewAPI.aNe, Object.class);
   private static final MethodHandle aNa = a(InventoryView.class, SpigotUtil$InventoryViewAPI.aNf);
   private static final MethodHandle aNb = a(Object.class, SpigotUtil$InventoryViewAPI.aNg);
   private static final MethodHandle aNc = a(InventoryView.class, SpigotUtil$InventoryViewAPI.aNh);

   public SpigotUtil$InventoryViewAPI(InventoryView var1) {
      this.aMX = var1;
   }

   public void close() {
      try {
         aMY.invoke((InventoryView)this.aMX);
      } catch (Throwable var2) {
         var2.printStackTrace();
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (this != var1 && var1 != null) {
         if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            SpigotUtil$InventoryViewAPI var2 = (SpigotUtil$InventoryViewAPI)var1;
            if (this.aMX == null) {
               if (var2.aMX != null) {
                  return false;
               }
            } else {
               try {
                  if (!(boolean)aMZ.invoke((InventoryView)this.aMX, (InventoryView)var2.aMX)) {
                     return false;
                  }
               } catch (Throwable var4) {
                  var4.printStackTrace();
                  return false;
               }
            }

            return true;
         }
      } else {
         return true;
      }
   }

   public Player le() {
      try {
         return (Player)aNa.invoke((InventoryView)this.aMX);
      } catch (Throwable var2) {
         var2.printStackTrace();
         return null;
      }
   }

   public Inventory oH() {
      try {
         return (Inventory)aNc.invoke((InventoryView)this.aMX);
      } catch (Throwable var2) {
         var2.printStackTrace();
         return null;
      }
   }

   public InventoryView oI() {
      return this.aMX;
   }

   @Override
   public int hashCode() {
      try {
         return 31 + (this.aMX == null ? 0 : (int)aNb.invoke((InventoryView)this.aMX));
      } catch (Throwable var2) {
         var2.printStackTrace();
         return 31;
      }
   }

   private static MethodHandle a(Class<?> var0, String var1, Class<?>... var2) {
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
