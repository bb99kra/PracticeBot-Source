package nexus.libs.kyori.option;

import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.SortedMap;

final class OptionStateImpl$VersionedImpl implements OptionState$Versioned {
   private final OptionSchema schema;
   private final SortedMap<Integer, OptionState> sets;
   private final int targetVersion;
   private final OptionState filtered;

   OptionStateImpl$VersionedImpl(OptionSchema var1, SortedMap<Integer, OptionState> var2, int var3, OptionState var4) {
      this.schema = var1;
      this.sets = var2;
      this.targetVersion = var3;
      this.filtered = var4;
   }

   @Override
   public OptionSchema schema() {
      return this.schema;
   }

   @Override
   public boolean has(Option<?> var1) {
      return this.filtered.has(var1);
   }

   @Override
   public <V> V value(Option<V> var1) {
      return this.filtered.value(var1);
   }

   @Override
   public Map<Integer, OptionState> childStates() {
      return Collections.unmodifiableSortedMap(this.sets.headMap(this.targetVersion + 1));
   }

   @Override
   public OptionState$Versioned at(int var1) {
      return new OptionStateImpl$VersionedImpl(this.schema, this.sets, var1, flattened(this.schema, this.sets, var1));
   }

   public static OptionState flattened(OptionSchema var0, SortedMap<Integer, OptionState> var1, int var2) {
      SortedMap var3 = var1.headMap(var2 + 1);
      OptionState$Builder var4 = var0.stateBuilder();

      for (OptionState var6 : var3.values()) {
         var4.values(var6);
      }

      return var4.build();
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         OptionStateImpl$VersionedImpl var2 = (OptionStateImpl$VersionedImpl)var1;
         return this.targetVersion == var2.targetVersion
            && Objects.equals(this.schema, var2.schema)
            && Objects.equals(this.sets, var2.sets)
            && Objects.equals(this.filtered, var2.filtered);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.schema, this.sets, this.targetVersion, this.filtered);
   }

   @Override
   public String toString() {
      return this.getClass().getSimpleName()
         + "{schema="
         + this.schema
         + ", sets="
         + this.sets
         + ", targetVersion="
         + this.targetVersion
         + ", filtered="
         + this.filtered
         + '}';
   }
}
