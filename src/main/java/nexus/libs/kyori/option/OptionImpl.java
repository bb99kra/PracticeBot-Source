package nexus.libs.kyori.option;

import java.util.Objects;
import nexus.libs.kyori.option.value.ValueType;

final class OptionImpl<V> implements Option<V> {
   private final String id;
   private final ValueType<V> type;
   private final V defaultValue;

   OptionImpl(String var1, ValueType<V> var2, V var3) {
      this.id = var1;
      this.type = var2;
      this.defaultValue = (V)var3;
   }

   @Override
   public String id() {
      return this.id;
   }

   @Override
   public ValueType<V> valueType() {
      return this.type;
   }

   @Override
   public V defaultValue() {
      return this.defaultValue;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         OptionImpl var2 = (OptionImpl)var1;
         return Objects.equals(this.id, var2.id) && Objects.equals(this.type, var2.type);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.id, this.type);
   }

   @Override
   public String toString() {
      return this.getClass().getSimpleName() + "{id=" + this.id + ",type=" + this.type + ",defaultValue=" + this.defaultValue + '}';
   }
}
