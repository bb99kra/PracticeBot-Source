package com.sheldera.nexusnpc.api.expr;

public interface CompiledExpression {
   Object a(ExpressionScope var1);

   default boolean b(ExpressionScope var1) {
      Object var2 = this.a(var1);
      if (var2 == null) {
         return false;
      } else if (var2 instanceof Boolean) {
         return (Boolean)var2;
      } else if (var2 instanceof Number) {
         return ((Number)var2).doubleValue() != 0.0;
      } else {
         return var2 instanceof String ? !((String)var2).isEmpty() : true;
      }
   }

   default double c(ExpressionScope var1) {
      Object var2 = this.a(var1);
      if (var2 == null) {
         return 0.0;
      } else if (var2 instanceof Number) {
         return ((Number)var2).doubleValue();
      } else if (var2 instanceof Boolean) {
         return (Boolean)var2 ? 1.0 : 0.0;
      } else if (var2 instanceof String) {
         try {
            return Double.parseDouble((String)var2);
         } catch (NumberFormatException var4) {
            return 0.0;
         }
      } else {
         return 0.0;
      }
   }

   default String d(ExpressionScope var1) {
      Object var2 = this.a(var1);
      return var2 == null ? "" : var2.toString();
   }
}
