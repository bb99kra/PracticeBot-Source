package nexus.libs.kyori.option;

import java.util.IdentityHashMap;
import java.util.Objects;

final class OptionStateImpl implements OptionState {
   private final OptionSchema schema;
   private final IdentityHashMap<Option<?>, Object> values;

   OptionStateImpl(OptionSchema var1, IdentityHashMap<Option<?>, Object> var2) {
      this.schema = var1;
      this.values = new IdentityHashMap<>(var2);
   }

   @Override
   public OptionSchema schema() {
      return this.schema;
   }

   @Override
   public boolean has(Option<?> var1) {
      return this.values.containsKey(Objects.requireNonNull(var1, "flag"));
   }

   @Override
   public <V> V value(Option<V> var1) {
      Object var2 = var1.valueType().type().cast(this.values.get(Objects.requireNonNull(var1, "flag")));
      return (V)(var2 == null ? var1.defaultValue() : var2);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         OptionStateImpl var2 = (OptionStateImpl)var1;
         return Objects.equals(this.values, var2.values);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.values);
   }

   @Override
   public String toString() {
      return this.getClass().getSimpleName() + "{values=" + this.values + '}';
   }
}
