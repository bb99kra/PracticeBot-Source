package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.expr.CompiledExpression;
import com.sheldera.nexusnpc.api.expr.ExpressionScope;
import com.sheldera.nexusnpc.api.expr.Memory;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Placeholders;
import java.util.HashMap;
import java.util.function.Supplier;
import org.bukkit.entity.Player;
import team.unnamed.mocha.MochaEngine;
import team.unnamed.mocha.runtime.MochaFunction;
import team.unnamed.mocha.runtime.value.Function;
import team.unnamed.mocha.runtime.value.StringValue;

class hK implements CompiledExpression {
   private final MochaEngine<?> bkv;
   private final MochaFunction bkw;

   hK(MochaFunction var1, MochaEngine<?> var2) {
      this.bkw = var1;
      this.bkv = var2;
   }

   private void a(MochaEngine<?> var1, ExpressionScope var2) {
      Memory var3 = var2.getMemory();
      NPC var4 = var2.getNPC();
      var1.scope().set(bkx, hH.b(var3));
      var1.scope().set(bky, hH.c(var3));
      if (var4 != null) {
         var1.scope().set(bkz, hH.au(var4));
      }

      var1.scope().set(bkA, hH.pX());
      var1.scope().set(bkB, (Function)(var1x, var2x) -> {
         if (var2x.length() < 1) {
            return StringValue.of("");
         } else {
            String var3x = var2x.next().eval().getAsString();
            Player var4x = var2.le();
            return new hL(Placeholders.a(var3x, var4x));
         }
      });
   }

   private void b(MochaEngine<?> var1, ExpressionScope var2) {
      HashMap var3 = new HashMap();

      for (String var5 : var2.lR()) {
         String[] var6 = var5.split(bkC, 2);
         if (var6.length == 1) {
            if (var2.m1(var5)) {
               Object var7 = var2.l1(var5);
               if (var7 != null) {
                  var1.scope().set(var5, hH.am(var7));
               }
            } else {
               Supplier var10 = var2.m0(var5);
               if (var10 != null) {
                  var1.scope().set(var5, (Function)(var1x, var2x) -> hH.am(var10.get()));
               }
            }
         } else {
            String var11 = var6[0];
            String var8 = var6[1];
            hJ var9 = (hJ)var3.get(var11);
            if (var9 == null) {
               var9 = new hJ();
               var3.put(var11, var9);
               var1.scope().set(var11, var9);
            }

            this.a(var9, var8, var2, var5);
         }
      }
   }

   @Override
   public Object a(ExpressionScope var1) {
      this.b(this.bkv, var1);
      this.a(this.bkv, var1);

      try {
         return this.bkw.evaluate();
      } catch (Exception var3) {
         var3.printStackTrace();
         return 0.0;
      }
   }

   @Override
   public boolean b(ExpressionScope var1) {
      Object var2 = this.a(var1);
      if (var2 instanceof Boolean) {
         return (Boolean)var2;
      } else {
         return var2 instanceof Number ? ((Number)var2).doubleValue() != 0.0 : var2 != null;
      }
   }

   @Override
   public double c(ExpressionScope var1) {
      Object var2 = this.a(var1);
      if (var2 instanceof Number) {
         return ((Number)var2).doubleValue();
      } else if (var2 instanceof Boolean) {
         return (Boolean)var2 ? 1.0 : 0.0;
      } else {
         return 0.0;
      }
   }

   @Override
   public String d(ExpressionScope var1) {
      Object var2 = this.a(var1);
      return var2 == null ? "" : var2.toString();
   }

   private void a(hJ var1, String var2, ExpressionScope var3, String var4) {
      String[] var5 = var2.split(bkC, 2);
      String var6 = var5[0];
      if (var5.length == 1) {
         if (var3.m1(var4)) {
            Object var7 = var3.l1(var4);
            if (var7 != null) {
               var1.b(var6, hH.am(var7));
            }
         } else {
            Supplier var9 = var3.m0(var4);
            if (var9 != null) {
               var1.b(var6, var9);
            }
         }
      } else {
         if (!(var1.aI(var6) instanceof hJ var8)) {
            var8 = new hJ();
            var1.b(var6, var8);
         }

         this.a(var8, var5[1], var3, var4);
      }
   }

   @Override
   public String toString() {
      return bkD + this.bkw + bkE;
   }
}
