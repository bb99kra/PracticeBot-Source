package nexus.libs.kyori.option.value;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

final class ValueTypeImpl$EnumType<E extends Enum<E>> extends ValueTypeImpl<E> {
   private final Map<String, E> values = new HashMap<>();

   ValueTypeImpl$EnumType(Class<E> var1) {
      super(var1);

      for (Enum var5 : (Enum[])var1.getEnumConstants()) {
         this.values.put(var5.name().toLowerCase(Locale.ROOT), (E)var5);
      }
   }

   public E parse(String var1) {
      Enum var2 = this.values.get(var1.toLowerCase(Locale.ROOT));
      if (var2 == null) {
         throw doNotKnowHowToTurn(var1, this.type(), null);
      } else {
         return (E)var2;
      }
   }
}
