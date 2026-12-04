package com.sheldera.practicebot.x;

import java.io.Externalizable;
import java.io.ObjectInput;
import java.io.ObjectOutput;

public interface i {
   i aa = new j();

   Object g(Object var1);

   Object a(Externalizable var1);

   void b(Externalizable var1);

   String as();

   int at();

   int au();

   void av();

   void a(ac<?> var1, int var2);

   void a(ac<?> var1, int var2, int var3, Object var4);

   <T> ac<T> aw();

   void ax();

   static void a(Object[] var0, ObjectOutput var1) {
      var1.writeShort(var0.length);

      for (int var2 = 0; var2 < var0.length; var2++) {
         Object var3 = var0[var2];
         int var4 = var3 != null ? (Integer)var3 : -1;
         var1.writeInt(var4);
      }
   }

   static Object[] a(ObjectInput var0) {
      short var1 = var0.readShort();
      Object[] var2 = new Object[var1];

      for (int var3 = 0; var3 < var1; var3++) {
         int var4 = var0.readInt();
         var2[var3] = var4 == -1 ? null : var4;
      }

      return var2;
   }
}
