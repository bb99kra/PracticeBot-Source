package com.sheldera.nexusnpc.api.expr;

import java.util.Locale;
import java.util.Map;
import java.util.function.Supplier;
import javax.script.Bindings;
import javax.script.Compilable;
import javax.script.CompiledScript;
import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import javax.script.ScriptException;
import javax.script.SimpleBindings;

public class JSR223Engine implements ExpressionEngine {
   private final boolean aAS;
   private final ScriptEngine aAT;
   private final String aAU;

   public JSR223Engine(ScriptEngine var1) {
      this.aAT = var1;
      this.aAU = var1.getFactory().getEngineName().toLowerCase(Locale.ROOT);
      this.aAS = var1 instanceof Compilable;
   }

   @Override
   public CompiledExpression i1(String var1) {
      if (this.aAS) {
         try {
            CompiledScript var2 = ((Compilable)this.aAT).compile(var1);
            return new JSR223Engine$JSR223CompiledExpression(var2);
         } catch (ScriptException var3) {
            throw new ExpressionEngine$ExpressionCompileException(aAV + var1, var3);
         }
      } else {
         return new JSR223Engine$JSR223InterpretedExpression(this.aAT, var1);
      }
   }

   @Override
   public String jx() {
      return this.aAU;
   }

   static Bindings e(ExpressionScope var0) {
      SimpleBindings var1 = new SimpleBindings();
      if (var0.getNPC() != null) {
         var1.put(aAW, var0.getNPC());
      }

      if (var0.getMemory() != null) {
         var1.put(aAX, var0.getMemory());
      }

      if (var0.le() != null) {
         var1.put(aAY, new JSR223Engine$PapiFunction(var0.le()));
      }

      for (String var3 : var0.lR()) {
         if (var3.contains(aAZ)) {
            String[] var10 = var3.split(aBa);
            Object var5 = var1;

            for (int var6 = 0; var6 < var10.length - 1; var6++) {
               Object var7 = var5.get(var10[var6]);
               Object var8;
               if (var7 instanceof Map) {
                  var8 = (Map)var7;
               } else {
                  var8 = new JSR223Engine$LazyMap();
                  var5.put(var10[var6], var8);
               }

               var5 = var8;
            }

            if (var0.m1(var3)) {
               Object var11 = var0.l1(var3);
               if (var11 != null) {
                  var5.put(var10[var10.length - 1], var11);
               }
            } else {
               Supplier var12 = var0.m0(var3);
               if (var12 != null) {
                  var5.put(var10[var10.length - 1], new JSR223Engine$LazyValue(var12));
               }
            }
         } else if (var0.m1(var3)) {
            Object var4 = var0.l1(var3);
            if (var4 != null) {
               var1.put(var3, var4);
            }
         } else {
            Supplier var9 = var0.m0(var3);
            if (var9 != null) {
               var1.put(var3, new JSR223Engine$LazyValue(var9));
            }
         }
      }

      return var1;
   }

   public static JSR223Engine lT() {
      ScriptEngineManager var0 = new ScriptEngineManager();
      ScriptEngine var1 = var0.getEngineByName(aBb);
      if (var1 == null) {
         var1 = var0.getEngineByName(aBc);
      }

      if (var1 == null) {
         var1 = var0.getEngineByName(aBd);
      }

      if (var1 == null) {
         throw new IllegalStateException(aBe);
      } else {
         return new JSR223Engine(var1);
      }
   }
}
