package nexus.libs.kyori.option.value;

class ValueTypeImpl$Types$3 extends ValueTypeImpl<Integer> {
   ValueTypeImpl$Types$3(Class var1) {
      super(var1);
   }

   public Integer parse(String var1) {
      try {
         return Integer.decode(var1);
      } catch (NumberFormatException var3) {
         throw doNotKnowHowToTurn(var1, Integer.class, var3.getMessage());
      }
   }
}
