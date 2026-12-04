package nexus.libs.kyori.option.value;

class ValueTypeImpl$Types$2 extends ValueTypeImpl<Boolean> {
   ValueTypeImpl$Types$2(Class var1) {
      super(var1);
   }

   public Boolean parse(String var1) {
      if (var1.equalsIgnoreCase("true")) {
         return Boolean.TRUE;
      } else if (var1.equalsIgnoreCase("false")) {
         return Boolean.FALSE;
      } else {
         throw doNotKnowHowToTurn(var1, Boolean.class, null);
      }
   }
}
