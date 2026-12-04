package nexus.libs.kyori.option.value;

abstract class ValueTypeImpl<T> implements ValueType<T> {
   private final Class<T> type;

   ValueTypeImpl(Class<T> var1) {
      this.type = var1;
   }

   @Override
   public Class<T> type() {
      return this.type;
   }

   static IllegalArgumentException doNotKnowHowToTurn(String var0, Class<?> var1, String var2) {
      throw new IllegalArgumentException("Do not know how to turn value '" + var0 + "' into a " + var1.getName() + (var2 == null ? "" : ": " + var2));
   }
}
