package com.sheldera.nexusnpc.api.expr;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ExpressionRegistry {
   private String aAD;
   private final Map<String, ExpressionEngine> aAE;
   private static final Pattern aAF = Pattern.compile(ExpressionRegistry.aAL);

   public ExpressionRegistry() {
      this.aAD = aAG;
      this.aAE = new HashMap<>();
   }

   public String j0(String var1) {
      return this.k0(var1) ? var1 : '`' + var1 + '`';
   }

   public CompiledExpression i1(String var1) {
      if (this.aAD == null) {
         throw new ExpressionEngine$ExpressionCompileException(aAH);
      } else {
         Matcher var2 = aAF.matcher(var1);
         if (!var2.matches()) {
            throw new ExpressionEngine$ExpressionCompileException(aAI + var1);
         } else {
            String var3 = var2.group(1).toLowerCase(Locale.ROOT);
            String var4 = var2.group(2);
            String var5 = this.aAD;
            if (this.aAE.containsKey(var3)) {
               var5 = var3;
            }

            ExpressionEngine var6 = this.aAE.get(var5);
            if (var6 == null) {
               throw new ExpressionEngine$ExpressionCompileException(aAJ + var5);
            } else {
               return var6.i1(var4);
            }
         }
      }
   }

   public String lO() {
      return this.aAD;
   }

   public ExpressionEngine j1(String var1) {
      return this.aAE.get(var1.toLowerCase(Locale.ROOT));
   }

   public boolean k0(String var1) {
      return var1 != null && aAF.matcher(var1).matches();
   }

   public ExpressionRegistry$ExpressionValue k1(String var1) {
      if (this.k0(var1)) {
         try {
            return new ExpressionRegistry$ExpressionValue(this.i1(var1));
         } catch (ExpressionEngine$ExpressionCompileException var3) {
            var3.printStackTrace();
            return new ExpressionRegistry$ExpressionValue(var1);
         }
      } else {
         return new ExpressionRegistry$ExpressionValue(var1);
      }
   }

   public void a(ExpressionEngine var1) {
      this.aAE.put(var1.jx().toLowerCase(Locale.ROOT), var1);
   }

   public void l0(String var1) {
      if (!this.aAE.containsKey(var1.toLowerCase(Locale.ROOT))) {
         throw new IllegalArgumentException(aAK + var1);
      } else {
         this.aAD = var1.toLowerCase(Locale.ROOT);
      }
   }
}
