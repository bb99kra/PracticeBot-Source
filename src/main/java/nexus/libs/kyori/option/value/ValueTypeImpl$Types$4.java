package nexus.libs.kyori.option.value;

class ValueTypeImpl$Types$4 extends ValueTypeImpl<Double> {
   ValueTypeImpl$Types$4(Class var1) {
      super(var1);
   }

   public Double parse(String var1) {
      try {
         return Double.parseDouble(var1);
      } catch (NumberFormatException var3) {
         throw doNotKnowHowToTurn(var1, Double.class, var3.getMessage());
      }
   }
}
