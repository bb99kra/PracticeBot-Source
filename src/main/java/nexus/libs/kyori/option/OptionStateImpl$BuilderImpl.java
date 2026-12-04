package nexus.libs.kyori.option;

import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import nexus.libs.kyori.option.value.ValueSource;

final class OptionStateImpl$BuilderImpl implements OptionState$Builder {
   private final OptionSchema schema;
   private final IdentityHashMap<Option<?>, Object> values = new IdentityHashMap<>();

   OptionStateImpl$BuilderImpl(OptionSchema var1) {
      this.schema = var1;
   }

   @Override
   public OptionState build() {
      return (OptionState)(this.values.isEmpty() ? this.schema.emptyState() : new OptionStateImpl(this.schema, this.values));
   }

   @Override
   public <V> OptionState$Builder value(Option<V> var1, V var2) {
      if (!this.schema.has(Objects.requireNonNull(var1, "option"))) {
         throw new IllegalStateException("Option '" + var1.id() + "' was not present in active schema");
      } else {
         if (var2 == null) {
            this.values.remove(var1);
         } else {
            this.values.put(var1, var2);
         }

         return this;
      }
   }

   private void putAll(Map<Option<?>, Object> var1) {
      for (Entry var3 : var1.entrySet()) {
         if (!this.schema.has((Option<?>)var3.getKey())) {
            throw new IllegalStateException("Option '" + ((Option)var3.getKey()).id() + "' was not present in active schema");
         }

         this.values.put((Option<?>)var3.getKey(), var3.getValue());
      }
   }

   @Override
   public OptionState$Builder values(OptionState var1) {
      if (var1 instanceof OptionStateImpl) {
         this.putAll(OptionStateImpl.access$000((OptionStateImpl)var1));
      } else {
         if (!(var1 instanceof OptionStateImpl$VersionedImpl)) {
            throw new IllegalArgumentException("existing set " + var1 + " is of an unknown implementation type");
         }

         this.putAll(OptionStateImpl.access$000((OptionStateImpl)OptionStateImpl$VersionedImpl.access$100((OptionStateImpl$VersionedImpl)var1)));
      }

      return this;
   }

   @Override
   public OptionState$Builder values(ValueSource var1) {
      for (Option var3 : this.schema.knownOptions()) {
         Object var4 = var1.value(var3);
         if (var4 != null) {
            this.values.put(var3, var4);
         }
      }

      return this;
   }
}
