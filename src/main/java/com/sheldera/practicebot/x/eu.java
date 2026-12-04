package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.command.Injector;
import java.lang.reflect.Constructor;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class eu extends Injector {
   private final Object[] pZ;

   public eu(Object... var1) {
      super(var1);
      this.pZ = (Object[])var1.clone();
   }

   @Override
   public Object a(Class<?> var1) {
      for (Constructor var5 : var1.getDeclaredConstructors()) {
         Class[] var6 = var5.getParameterTypes();
         if (this.a(var6)) {
            try {
               var5.setAccessible(true);
               return var5.newInstance(this.pZ);
            } catch (ReflectiveOperationException var8) {
               Logger.getLogger(var1.getName()).log(Level.SEVERE, qa + var1.getName(), (Throwable)var8);
               return null;
            }
         }
      }

      return super.a(var1);
   }

   private boolean a(Class<?>[] var1) {
      if (var1.length != this.pZ.length) {
         return false;
      } else {
         for (int var2 = 0; var2 < var1.length; var2++) {
            if (this.pZ[var2] == null) {
               if (var1[var2].isPrimitive()) {
                  return false;
               }
            } else if (!var1[var2].isAssignableFrom(this.pZ[var2].getClass())) {
               return false;
            }
         }

         return true;
      }
   }
}
