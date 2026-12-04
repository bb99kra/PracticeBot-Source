package com.sheldera.nexusnpc.api.util;

import com.google.common.base.Splitter;
import com.google.common.collect.Maps;
import com.google.common.primitives.Doubles;
import com.google.common.primitives.Ints;
import com.google.common.primitives.Longs;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import java.util.stream.Collectors;

public class MemoryDataKey extends DataKey {
   private final String aJa;
   private final Map<String, Object> aJb;
   private static final char aJc = '\u0000';
   private static final Splitter aJd = Splitter.on('\u0000');

   public MemoryDataKey() {
      this(new HashMap<>(), "", "");
   }

   public MemoryDataKey(Map<String, Object> var1) {
      this(var1, "", "");
   }

   private MemoryDataKey(Map<String, Object> var1, String var2, String var3) {
      super(var2);
      this.aJb = var1;
      this.aJa = var3;
   }

   public MemoryDataKey os() {
      return new MemoryDataKey(this.b(this.ot()), "", "");
   }

   private Map<String, Object> b(Map<String, Object> var1) {
      HashMap var2 = Maps.newHashMapWithExpectedSize(var1.size());

      for (Entry var4 : var1.entrySet()) {
         Object var5 = var4.getValue();
         if (var5 instanceof Map) {
            var2.put((String)var4.getKey(), this.b((Map<String, Object>)var5));
         } else {
            var2.put((String)var4.getKey(), var5);
         }
      }

      return var2;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         MemoryDataKey var2 = (MemoryDataKey)var1;
         return Objects.equals(this.ou(), var2.ou()) && this.aJb == var2.aJb;
      } else {
         return false;
      }
   }

   @Override
   public boolean getBoolean(String var1) {
      Object var2 = this.y1(var1);
      if (var2 instanceof Boolean) {
         return (Boolean)var2;
      } else {
         return var2 != null ? Boolean.parseBoolean(var2.toString()) : false;
      }
   }

   private Map<String, Object> ot() {
      if (this.aIz.isEmpty()) {
         return this.aJb;
      } else {
         var1 = this.aJb;
         String[] var2 = this.aIz.split(aJe);

         for (String var6 : var2) {
            if (!(var1.get(var6) instanceof Map var1)) {
               return Collections.emptyMap();
            }
         }

         return var1;
      }
   }

   private String ou() {
      return this.aIz.replace('\u0000', '.');
   }

   @Override
   public double getDouble(String var1) {
      return this.getDouble(var1, 0.0);
   }

   @Override
   public double getDouble(String var1, double var2) {
      Object var4 = this.y1(var1);
      if (var4 instanceof Number) {
         return ((Number)var4).doubleValue();
      } else {
         if (var4 != null) {
            String var5 = var4.toString();
            if (!var5.isEmpty()) {
               Double var6 = Doubles.tryParse(var5);
               return var6 != null ? var6 : var2;
            }
         }

         return var2;
      }
   }

   @Override
   public DataKey y0(String var1) {
      return this.a(this.aJb, "", var1);
   }

   @Override
   public int getInt(String var1) {
      return this.getInt(var1, 0);
   }

   @Override
   public int getInt(String var1, int var2) {
      Object var3 = this.y1(var1);
      if (var3 instanceof Number) {
         return ((Number)var3).intValue();
      } else {
         if (var3 != null) {
            String var4 = var3.toString();
            if (!var4.isEmpty()) {
               Integer var5 = Ints.tryParse(var4);
               return var5 != null ? var5 : var2;
            }
         }

         return var2;
      }
   }

   @Override
   public long getLong(String var1) {
      return this.getLong(var1, 0L);
   }

   @Override
   public long getLong(String var1, long var2) {
      Object var4 = this.y1(var1);
      if (var4 instanceof Number) {
         return ((Number)var4).longValue();
      } else {
         if (var4 != null) {
            String var5 = var4.toString();
            if (!var5.isEmpty()) {
               Long var6 = Longs.tryParse(var5);
               return var6 != null ? var6 : var2;
            }
         }

         return var2;
      }
   }

   @Override
   public String ol() {
      return this.ou();
   }

   @Override
   public Object y1(String var1) {
      return var1 != null && !var1.isEmpty() ? this.D(var1) : this.ov();
   }

   public MemoryDataKey C(String var1) {
      return var1 != null && !var1.isEmpty() ? this.a(this.aJb, this.aIz, var1) : this;
   }

   @Override
   public String getString(String var1) {
      Object var2 = this.y1(var1);
      return var2 != null && !(var2 instanceof Map) ? var2.toString() : "";
   }

   @Override
   public Iterable<DataKey> om() {
      Map var1 = this.ot();
      return var1 != null && !var1.isEmpty() ? var1.keySet().stream().map(var1x -> {
         String var2 = this.aIz.isEmpty() ? var1x : this.aIz + '\u0000' + var1x;
         return new MemoryDataKey(this.aJb, var2, var1x);
      }).collect(Collectors.toList()) : Collections.emptyList();
   }

   private Object ov() {
      if (this.aIz.isEmpty()) {
         return this.aJb;
      } else {
         var1 = this.aJb;
         String[] var2 = this.aIz.split(aJe);

         for (int var3 = 0; var3 < var2.length - 1; var3++) {
            if (!(var1.get(var2[var3]) instanceof Map var1)) {
               return null;
            }
         }

         return var1.get(var2[var2.length - 1]);
      }
   }

   @Override
   public Map<String, Object> on() {
      Map var1 = this.ot();
      return var1 == null ? Collections.emptyMap() : this.b(var1);
   }

   @Override
   public int hashCode() {
      String var1 = this.ou();
      return 31 * (var1 == null ? 0 : var1.hashCode()) + System.identityHashCode(this.aJb);
   }

   @Override
   public boolean oo() {
      Map var1 = this.ot();
      return var1 != null && !var1.isEmpty();
   }

   @Override
   public boolean A(String var1) {
      return var1 != null && !var1.isEmpty() ? this.D(var1) != null : !this.ot().isEmpty();
   }

   @Override
   public String name() {
      return this.aJa;
   }

   private MemoryDataKey a(Map<String, Object> var1, String var2, String var3) {
      String[] var4 = var3.split(aJf);
      StringBuilder var5 = new StringBuilder(var2);

      for (String var9 : var4) {
         if (var5.length() > 0) {
            var5.append('\u0000');
         }

         var5.append(var9);
      }

      String var10 = var4[var4.length - 1];
      return new MemoryDataKey(var1, var5.toString(), var10);
   }

   private Object D(String var1) {
      var2 = this.ot();
      if (var2 == null) {
         return null;
      } else {
         String[] var3 = var1.split(aJf);

         for (int var4 = 0; var4 < var3.length - 1; var4++) {
            if (!(var2.get(var3[var4]) instanceof Map var2)) {
               return null;
            }
         }

         return var2.get(var3[var3.length - 1]);
      }
   }

   @Override
   public void B(String var1) {
      this.g(var1, null);
   }

   @Override
   public void setBoolean(String var1, boolean var2) {
      this.g(var1, var2);
   }

   @Override
   public void setDouble(String var1, double var2) {
      this.g(var1, var2);
   }

   @Override
   public void setInt(String var1, int var2) {
      this.g(var1, var2);
   }

   @Override
   public void setLong(String var1, long var2) {
      this.g(var1, var2);
   }

   @Override
   public void b(String var1, Map<String, Object> var2) {
      this.g(var1, var2);
   }

   @Override
   public void g(String var1, Object var2) {
      String var3;
      if (var1 == null || var1.isEmpty()) {
         var3 = this.aIz;
      } else if (this.aIz.isEmpty()) {
         var3 = var1.replace('.', '\u0000');
      } else {
         var3 = this.aIz + '\u0000' + var1.replace('.', '\u0000');
      }

      if (var3.isEmpty()) {
         if (var2 == null) {
            this.aJb.clear();
         } else if (var2 instanceof Map) {
            this.aJb.clear();
            this.aJb.putAll((Map<? extends String, ? extends Object>)var2);
         }

         throw new IllegalStateException(aJg);
      } else {
         String[] var4 = var3.split(aJe);
         Map var5 = this.aJb;

         for (int var6 = 0; var6 < var4.length - 1; var6++) {
            Object var7 = var5.get(var4[var6]);
            if (!(var7 instanceof Map)) {
               if (var2 == null) {
                  return;
               }

               var7 = new HashMap();
               var5.put(var4[var6], var7);
            }

            var5 = (Map)var7;
         }

         String var8 = var4[var4.length - 1];
         if (var2 == null) {
            var5.remove(var8);
         } else {
            var5.put(var8, var2);
         }
      }
   }

   @Override
   public void setString(String var1, String var2) {
      this.g(var1, var2);
   }

   @Override
   public String toString() {
      return aJh + this.ou() + aJi;
   }
}
