package nexus.libs.kyori.option.value;

import java.util.Objects;

public interface ValueType<T> {
   static ValueType<String> stringType() {
      return ValueTypeImpl$Types.STRING;
   }

   static ValueType<Boolean> booleanType() {
      return ValueTypeImpl$Types.BOOLEAN;
   }

   static ValueType<Integer> integerType() {
      return ValueTypeImpl$Types.INT;
   }

   static ValueType<Double> doubleType() {
      return ValueTypeImpl$Types.DOUBLE;
   }

   static <E extends Enum<E>> ValueType<E> enumType(Class<E> var0) {
      return new ValueTypeImpl$EnumType<>(Objects.requireNonNull(var0, "enumClazz"));
   }

   Class<T> type();

   T parse(String var1);
}
