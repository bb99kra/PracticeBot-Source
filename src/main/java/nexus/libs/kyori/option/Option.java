package nexus.libs.kyori.option;

import nexus.libs.kyori.option.value.ValueType;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface Option<V> {
   @Deprecated
   static Option<Boolean> booleanOption(String var0, boolean var1) {
      return OptionSchema.globalSchema().booleanOption(var0, var1);
   }

   @Deprecated
   static <E extends Enum<E>> Option<E> enumOption(String var0, Class<E> var1, E var2) {
      return OptionSchema.globalSchema().enumOption(var0, var1, (E)var2);
   }

   String id();

   @Deprecated
   default Class<V> type() {
      return this.valueType().type();
   }

   ValueType<V> valueType();

   V defaultValue();
}
