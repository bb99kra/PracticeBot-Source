package nexus.libs.kyori.option;

import java.util.Objects;
import java.util.Set;
import nexus.libs.kyori.option.value.ValueType;

final class OptionSchemaImpl$MutableImpl implements OptionSchema$Mutable {
   OptionSchemaImpl$MutableImpl(OptionSchemaImpl var1) {
      this.this$0 = var1;
   }

   <T> Option<T> register(String var1, ValueType<T> var2, T var3) {
      OptionImpl var4 = new OptionImpl<>(Objects.requireNonNull(var1, "id"), Objects.requireNonNull(var2, "type"), var3);
      if (this.this$0.options.putIfAbsent(var1, var4) != null) {
         throw new IllegalStateException("Key " + var1 + " has already been used. Option keys must be unique within a schema.");
      } else {
         return var4;
      }
   }

   @Override
   public Option<String> stringOption(String var1, String var2) {
      return this.register(var1, ValueType.stringType(), var2);
   }

   @Override
   public Option<Boolean> booleanOption(String var1, boolean var2) {
      return this.register(var1, ValueType.booleanType(), var2);
   }

   @Override
   public Option<Integer> intOption(String var1, int var2) {
      return this.register(var1, ValueType.integerType(), var2);
   }

   @Override
   public Option<Double> doubleOption(String var1, double var2) {
      return this.register(var1, ValueType.doubleType(), var2);
   }

   @Override
   public <E extends Enum<E>> Option<E> enumOption(String var1, Class<E> var2, E var3) {
      return this.register(var1, ValueType.enumType(var2), (E)var3);
   }

   @Override
   public OptionSchema frozenView() {
      return this.this$0;
   }

   @Override
   public Set<Option<?>> knownOptions() {
      return this.this$0.knownOptions();
   }

   @Override
   public boolean has(Option<?> var1) {
      return this.this$0.has(var1);
   }

   @Override
   public OptionState$Builder stateBuilder() {
      return this.this$0.stateBuilder();
   }

   @Override
   public OptionState$VersionedBuilder versionedStateBuilder() {
      return this.this$0.versionedStateBuilder();
   }

   @Override
   public OptionState emptyState() {
      return this.this$0.emptyState();
   }

   @Override
   public String toString() {
      return "MutableImpl{schema=" + this.this$0 + "}";
   }
}
