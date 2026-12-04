package com.sheldera.nexusnpc.api.expr;

import com.sheldera.nexusnpc.api.npc.MetadataStore;
import com.sheldera.nexusnpc.api.npc.SimpleMetadataStore;
import com.sheldera.nexusnpc.api.util.DataKey;
import java.util.ArrayList;
import java.util.List;

public class Memory {
   private final MetadataStore aBn;

   public Memory() {
      this.aBn = new SimpleMetadataStore();
   }

   public Memory(MetadataStore var1) {
      this.aBn = var1;
   }

   public void clear() {
      for (String var2 : this.lU()) {
         this.aBn.n0(var2);
      }
   }

   public Object l1(String var1) {
      return this.aBn.l1(var1);
   }

   public Object b(String var1, Object var2) {
      return this.aBn.b(var1, var2);
   }

   public boolean getBoolean(String var1) {
      Object var2 = this.aBn.l1(var1);
      return var2 instanceof Boolean ? (Boolean)var2 : false;
   }

   public boolean getBoolean(String var1, boolean var2) {
      Object var3 = this.aBn.l1(var1);
      return var3 instanceof Boolean ? (Boolean)var3 : var2;
   }

   public Iterable<String> lU() {
      return new ArrayList<>();
   }

   public List<Object> o1(String var1) {
      Object var2 = this.aBn.l1(var1);
      if (var2 instanceof List) {
         return (List<Object>)var2;
      } else {
         ArrayList var3 = new ArrayList();
         this.aBn.a(var1, var3);
         return var3;
      }
   }

   public double p0(String var1) {
      Object var2 = this.aBn.l1(var1);
      return var2 instanceof Number ? ((Number)var2).doubleValue() : 0.0;
   }

   public double c(String var1, double var2) {
      Object var4 = this.aBn.l1(var1);
      return var4 instanceof Number ? ((Number)var4).doubleValue() : var2;
   }

   public MetadataStore lV() {
      return this.aBn;
   }

   public String getString(String var1) {
      Object var2 = this.aBn.l1(var1);
      return var2 != null ? var2.toString() : null;
   }

   public String getString(String var1, String var2) {
      Object var3 = this.aBn.l1(var1);
      return var3 != null ? var3.toString() : var2;
   }

   public boolean has(String var1) {
      return this.aBn.has(var1);
   }

   private boolean w(Object var1) {
      return var1 instanceof String || var1 instanceof Number || var1 instanceof Boolean || var1 instanceof Character;
   }

   private boolean x(Object var1) {
      if (this.w(var1)) {
         return true;
      } else if (var1 instanceof List) {
         for (Object var4 : (List)var1) {
            if (var4 != null && !this.w(var4)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public void c(String var1, Object var2) {
      if (var2 != null && !this.w(var2)) {
         throw new IllegalArgumentException(aBo);
      } else {
         this.o1(var1).add(var2);
      }
   }

   public void p1(String var1) {
      this.o1(var1).clear();
   }

   public boolean d(String var1, Object var2) {
      return this.o1(var1).contains(var2);
   }

   public Object d(String var1, int var2) {
      List var3 = this.o1(var1);
      return var2 >= 0 && var2 < var3.size() ? var3.get(var2) : null;
   }

   public boolean e(String var1, Object var2) {
      List var3 = this.o1(var1);
      return var3.remove(var2);
   }

   public Object e(String var1, int var2) {
      List var3 = this.o1(var1);
      return var2 >= 0 && var2 < var3.size() ? var3.remove(var2) : null;
   }

   public void a(String var1, int var2, Object var3) {
      if (var3 != null && !this.w(var3)) {
         throw new IllegalArgumentException(aBo);
      } else {
         List var4 = this.o1(var1);

         while (var4.size() <= var2) {
            var4.add(null);
         }

         var4.set(var2, var3);
      }
   }

   public int q0(String var1) {
      return this.o1(var1).size();
   }

   public void a(DataKey var1) {
      this.aBn.a(var1);
   }

   public void n0(String var1) {
      this.aBn.n0(var1);
   }

   public void b(DataKey var1) {
      this.aBn.b(var1);
   }

   public void a(String var1, Object var2) {
      if (var2 == null) {
         this.aBn.n0(var1);
      } else if (!this.x(var2)) {
         throw new IllegalArgumentException(aBp + var2.getClass().getName());
      } else {
         if (var2 instanceof List) {
            this.aBn.a(var1, var2);
         } else {
            this.aBn.f(var1, var2);
         }
      }
   }

   public int size() {
      return this.aBn.size();
   }
}
