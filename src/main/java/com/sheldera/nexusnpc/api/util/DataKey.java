package com.sheldera.nexusnpc.api.util;

import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.primitives.Ints;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Map;
import java.util.Objects;

public abstract class DataKey {
   protected final String aIz;

   protected DataKey(String var1) {
      this.aIz = var1;
   }

   public abstract DataKey oj();

   protected String x1(String var1) {
      if (var1.isEmpty()) {
         return this.aIz;
      } else if (var1.charAt(0) == '.') {
         return this.aIz.isEmpty() ? var1.substring(1) : this.aIz + var1;
      } else {
         return this.aIz.isEmpty() ? var1 : this.aIz + '.' + var1;
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         DataKey var2 = (DataKey)var1;
         return Objects.equals(this.aIz, var2.aIz);
      } else {
         return false;
      }
   }

   public abstract boolean getBoolean(String var1);

   public boolean getBoolean(String var1, boolean var2) {
      if (this.A(var1)) {
         return this.getBoolean(var1);
      } else {
         this.setBoolean(var1, var2);
         return var2;
      }
   }

   public abstract double getDouble(String var1);

   public double getDouble(String var1, double var2) {
      if (this.A(var1)) {
         return this.getDouble(var1);
      } else {
         this.setDouble(var1, var2);
         return var2;
      }
   }

   public abstract DataKey y0(String var1);

   public abstract int getInt(String var1);

   public int getInt(String var1, int var2) {
      if (this.A(var1)) {
         return this.getInt(var1);
      } else {
         this.setInt(var1, var2);
         return var2;
      }
   }

   public Iterable<DataKey> ok() {
      ArrayList var1 = Lists.newArrayList(Iterables.filter(this.om(), var0 -> Ints.tryParse(var0.name()) != null));
      var1.sort(Comparator.comparingInt(var0 -> Integer.parseInt(var0.name())));
      return var1;
   }

   public abstract long getLong(String var1);

   public long getLong(String var1, long var2) {
      if (this.A(var1)) {
         return this.getLong(var1);
      } else {
         this.setLong(var1, var2);
         return var2;
      }
   }

   public String ol() {
      return this.aIz;
   }

   public abstract Object y1(String var1);

   public <T> T z0(String var1) {
      return (T)this.y1(var1);
   }

   public DataKey S(int var1) {
      return this.z1(Integer.toString(var1));
   }

   public abstract DataKey z1(String var1);

   public abstract String getString(String var1);

   public String getString(String var1, String var2) {
      if (this.A(var1)) {
         return this.getString(var1);
      } else {
         this.setString(var1, var2);
         return var2;
      }
   }

   public abstract Iterable<DataKey> om();

   public abstract Map<String, Object> on();

   @Override
   public int hashCode() {
      return 31 + (this.aIz == null ? 0 : this.aIz.hashCode());
   }

   public boolean oo() {
      return this.om().iterator().hasNext();
   }

   public boolean op() {
      return this.A("");
   }

   public abstract boolean A(String var1);

   public abstract String name();

   public abstract void B(String var1);

   public abstract void setBoolean(String var1, boolean var2);

   public abstract void setDouble(String var1, double var2);

   public abstract void setInt(String var1, int var2);

   public abstract void setLong(String var1, long var2);

   public abstract void b(String var1, Map<String, Object> var2);

   public abstract void g(String var1, Object var2);

   public abstract void setString(String var1, String var2);
}
