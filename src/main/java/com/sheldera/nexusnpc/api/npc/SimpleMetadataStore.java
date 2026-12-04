package com.sheldera.nexusnpc.api.npc;

import com.google.common.primitives.Primitives;
import com.sheldera.nexusnpc.api.util.DataKey;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;

public class SimpleMetadataStore implements MetadataStore {
   private final Map<String, SimpleMetadataStore$MetadataObject> aFg = new HashMap<>();
   private final SimpleMetadataStore$MetadataObject[] aFh = new SimpleMetadataStore$MetadataObject[NPC$Metadata.values().length];
   private long aeZ;

   private void y(Object var1) {
      Objects.requireNonNull(var1, aFi);
      boolean var2 = var1 instanceof String || var1 instanceof Boolean || var1 instanceof Number;
      if (!var2) {
         throw new IllegalArgumentException(aFj);
      }
   }

   @Override
   public MetadataStore no() {
      SimpleMetadataStore var1 = new SimpleMetadataStore();
      var1.aFg.putAll(this.aFg);
      System.arraycopy(this.aFh, 0, var1.aFh, 0, this.aFh.length);
      var1.aeZ = this.aeZ;
      return var1;
   }

   @Override
   public <T> T a(NPC$Metadata var1) {
      Objects.requireNonNull(var1, aFk);
      SimpleMetadataStore$MetadataObject var2 = this.aFh[var1.ordinal()];
      return (T)(var2 == null ? null : var2.aFo);
   }

   @Override
   public <T> T a(NPC$Metadata var1, T var2) {
      Object var3 = this.a(var1);
      return (T)(var3 == null ? var2 : var3);
   }

   @Override
   public <T> T l1(String var1) {
      Objects.requireNonNull(var1, aFk);
      SimpleMetadataStore$MetadataObject var2 = this.aFg.get(var1);
      return (T)(var2 == null ? null : var2.aFo);
   }

   @Override
   public <T> T b(String var1, T var2) {
      Object var3 = this.l1(var1);
      return (T)(var3 == null ? var2 : var3);
   }

   @Override
   public boolean b(NPC$Metadata var1) {
      Objects.requireNonNull(var1, aFk);
      return this.aFh[var1.ordinal()] != null;
   }

   @Override
   public boolean has(String var1) {
      Objects.requireNonNull(var1, aFk);
      return this.aFg.containsKey(var1);
   }

   @Override
   public void a(DataKey var1) {
      this.aFg.entrySet().removeIf(var0 -> var0.getValue().aFn);

      for (int var2 = 0; var2 < this.aFh.length; var2++) {
         SimpleMetadataStore$MetadataObject var3 = this.aFh[var2];
         if (var3 != null && var3.aFn) {
            this.aFh[var2] = null;
         }
      }

      for (DataKey var6 : var1.om()) {
         NPC$Metadata var4 = NPC$Metadata.byKey(var6.name());
         if (var4 != null) {
            this.aFh[var4.ordinal()] = new SimpleMetadataStore$MetadataObject(var6.y1(""), true);
         } else {
            this.aFg.put(var6.name(), new SimpleMetadataStore$MetadataObject(var6.y1(""), true));
         }
      }

      this.aeZ++;
   }

   @Override
   public void c(NPC$Metadata var1) {
      Objects.requireNonNull(var1, aFk);
      if (this.aFh[var1.ordinal()] != null) {
         this.aFh[var1.ordinal()] = null;
         this.aeZ++;
      }
   }

   @Override
   public void n0(String var1) {
      Objects.requireNonNull(var1, aFk);
      if (this.aFg.remove(var1) != null) {
         this.aeZ++;
      }
   }

   @Override
   public void b(DataKey var1) {
      Objects.requireNonNull(var1, aFk);

      for (Entry var3 : this.aFg.entrySet()) {
         if (((SimpleMetadataStore$MetadataObject)var3.getValue()).aFn) {
            var1.g((String)var3.getKey(), ((SimpleMetadataStore$MetadataObject)var3.getValue()).aFo);
         }
      }

      NPC$Metadata[] var5 = NPC$Metadata.values();

      for (int var6 = 0; var6 < this.aFh.length; var6++) {
         SimpleMetadataStore$MetadataObject var4 = this.aFh[var6];
         if (var4 != null && var4.aFn) {
            var1.g(var5[var6].getKey(), var4.aFo);
         }
      }
   }

   @Override
   public void b(NPC$Metadata var1, Object var2) {
      Objects.requireNonNull(var1, aFk);
      if (var2 == null) {
         this.c(var1);
      } else {
         if (!var1.accepts((Class<? extends Object>)var2.getClass())) {
            throw new IllegalArgumentException(aFl + var1.getType());
         }

         this.a(var1, var2, false);
      }
   }

   @Override
   public void a(String var1, Object var2) {
      Objects.requireNonNull(var1, aFk);
      if (var2 == null) {
         this.n0(var1);
      } else {
         this.a(var1, var2, false);
      }
   }

   @Override
   public void c(NPC$Metadata var1, Object var2) {
      Objects.requireNonNull(var1, aFk);
      if (var2 == null) {
         this.c(var1);
      } else {
         if (!var1.accepts((Class<? extends Object>)var2.getClass())) {
            throw new IllegalArgumentException(aFl + var1.getType());
         }

         if (var1.getType().getRawType() != String.class && !var1.getType().isPrimitive() && !Primitives.isWrapperType(var1.getType().getRawType())) {
            throw new IllegalArgumentException(var1 + aFm + var2);
         }

         this.a(var1, var2, true);
      }
   }

   @Override
   public void f(String var1, Object var2) {
      Objects.requireNonNull(var1, aFk);
      if (var2 == null) {
         this.n0(var1);
      } else {
         this.y(var2);
         this.a(var1, var2, true);
      }
   }

   @Override
   public int size() {
      int var1 = this.aFg.size();

      for (SimpleMetadataStore$MetadataObject var5 : this.aFh) {
         if (var5 != null) {
            var1++;
         }
      }

      return var1;
   }

   @Override
   public long hl() {
      return this.aeZ;
   }

   private void a(NPC$Metadata var1, Object var2, boolean var3) {
      SimpleMetadataStore$MetadataObject var4 = this.aFh[var1.ordinal()];
      if (var4 == null || var4.aFn != var3 || !Objects.equals(var4.aFo, var2)) {
         this.aFh[var1.ordinal()] = new SimpleMetadataStore$MetadataObject(var2, var3);
         this.aeZ++;
      }
   }

   private void a(String var1, Object var2, boolean var3) {
      SimpleMetadataStore$MetadataObject var4 = this.aFg.get(var1);
      if (var4 == null || var4.aFn != var3 || !Objects.equals(var4.aFo, var2)) {
         this.aFg.put(var1, new SimpleMetadataStore$MetadataObject(var2, var3));
         this.aeZ++;
      }
   }
}
