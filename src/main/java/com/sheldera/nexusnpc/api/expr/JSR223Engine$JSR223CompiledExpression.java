package com.sheldera.nexusnpc.api.expr;

import javax.script.Bindings;
import javax.script.CompiledScript;
import javax.script.ScriptException;

class JSR223Engine$JSR223CompiledExpression implements CompiledExpression {
   private final CompiledScript aBf;

   JSR223Engine$JSR223CompiledExpression(CompiledScript var1) {
      this.aBf = var1;
   }

   @Override
   public Object a(ExpressionScope var1) {
      try {
         Bindings var2 = JSR223Engine.e(var1);
         return this.aBf.eval(var2);
      } catch (ScriptException var3) {
         var3.printStackTrace();
         return null;
      }
   }
}
