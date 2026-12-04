package com.sheldera.nexusnpc.api.expr;

import javax.script.Bindings;
import javax.script.ScriptEngine;
import javax.script.ScriptException;

class JSR223Engine$JSR223InterpretedExpression implements CompiledExpression {
   private final ScriptEngine aBg;
   private final String aBh;

   JSR223Engine$JSR223InterpretedExpression(ScriptEngine var1, String var2) {
      this.aBg = var1;
      this.aBh = var2;
   }

   @Override
   public Object a(ExpressionScope var1) {
      try {
         Bindings var2 = JSR223Engine.e(var1);
         return this.aBg.eval(this.aBh, var2);
      } catch (ScriptException var3) {
         var3.printStackTrace();
         return null;
      }
   }
}
