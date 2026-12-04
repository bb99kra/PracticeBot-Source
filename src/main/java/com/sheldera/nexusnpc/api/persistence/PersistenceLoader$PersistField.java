package com.sheldera.nexusnpc.api.persistence;

import com.sheldera.nexusnpc.api.util.DataKey;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.util.Map;
import org.bukkit.Keyed;

class PersistenceLoader$PersistField {
   private boolean aHp;
   Object aHq;
   final Persister<?> aHr;
   final Field aHs;
   final String aHt;
   final Persist aHu;
   private static final Object aHv = new Object();

   private PersistenceLoader$PersistField(Field var1) {
      this.aHs = var1;
      this.aHu = var1.getAnnotation(Persist.class);
      this.aHt = this.aHu.value().equals(aHw) ? var1.getName() : this.aHu.value();
      Class var2 = var1.getType();
      if (var1.getGenericType() instanceof ParameterizedType) {
         int var3 = Map.class.isAssignableFrom(var1.getType()) ? 1 : 0;
         var2 = (Class)((ParameterizedType)var1.getGenericType()).getActualTypeArguments()[var3];
      }

      if (this.aHu.nH() != Object.class) {
         var2 = this.aHu.nH();
      }

      this.aHr = (Persister<?>)(this.aHu.nG() ? new PersistenceLoader$PersistenceLoaderPersister(var2) : PersistenceLoader.a(var1, var2));
   }

   public <T> T get(Object var1) {
      try {
         return (T)this.aHs.get(var1);
      } catch (Exception var3) {
         var3.printStackTrace();
         return (T)aHv;
      }
   }

   public Class<?> nI() {
      return this.aHu.nE();
   }

   public DataKey m(DataKey var1) {
      return this.aHu.namespace().isEmpty() ? var1 : var1.y0(aHx + this.aHu.namespace());
   }

   public Class<?> nJ() {
      return this.aHs.getType();
   }

   public Class<?> nK() {
      return this.aHu.nH() == Object.class ? this.nJ() : this.aHu.nH();
   }

   public boolean z(Object var1) {
      return this.aHq != null && this.aHq.equals(var1);
   }

   public boolean nL() {
      return this.aHu.required();
   }

   public void aa(Object var1) {
      if (!this.aHp) {
         try {
            this.aHq = this.aHs.get(var1);
            this.aHp = true;
            if (this.aHq != null
               && !this.aHq.getClass().isPrimitive()
               && !(this.aHq instanceof Number)
               && !(this.aHq instanceof Enum)
               && !(this.aHq instanceof Boolean)
               && !(this.aHq instanceof String)
               && (!PersistenceLoader.awQ || !(this.aHq instanceof Keyed))) {
               this.aHq = null;
            }
         } catch (Exception var3) {
            var3.printStackTrace();
         }
      }
   }

   public void set(Object var1, Object var2) {
      try {
         this.aHs.set(var1, var2);
      } catch (Exception var4) {
         var4.printStackTrace();
      }
   }
}
