package com.sheldera.nexusnpc.api.expr;

import com.google.common.primitives.Doubles;

public class ExpressionRegistry$ExpressionValue {
   private final CompiledExpression aAM;
   private final Object aAN;

   ExpressionRegistry$ExpressionValue(CompiledExpression var1) {
      this.aAM = var1;
      this.aAN = null;
   }

   ExpressionRegistry$ExpressionValue(Object var1) {
      this.aAM = null;
      this.aAN = var1;
   }

   public Object a(ExpressionScope var1) {
      return this.aAM != null ? this.aAM.a(var1) : this.aAN;
   }

   public boolean b(ExpressionScope var1) {
      if (this.aAM != null) {
         return this.aAM.b(var1);
      } else if (this.aAN instanceof Boolean) {
         return (Boolean)this.aAN;
      } else if (this.aAN instanceof Number) {
         return ((Number)this.aAN).doubleValue() != 0.0;
      } else {
         return !(this.aAN instanceof String) ? this.aAN != null : Boolean.parseBoolean((String)this.aAN) || !((String)this.aAN).isEmpty();
      }
   }

   public double c(ExpressionScope var1) {
      if (this.aAM != null) {
         return this.aAM.c(var1);
      } else if (this.aAN instanceof Number) {
         return ((Number)this.aAN).doubleValue();
      } else {
         return this.aAN instanceof String ? Doubles.tryParse(this.aAN.toString()) : 0.0;
      }
   }

   public String d(ExpressionScope var1) {
      if (this.aAM != null) {
         return this.aAM.d(var1);
      } else {
         return this.aAN == null ? "" : this.aAN.toString();
      }
   }

   public boolean lP() {
      return this.aAM != null;
   }
}
