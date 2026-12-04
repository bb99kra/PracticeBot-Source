package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.expr.ExpressionRegistry;
import com.sheldera.nexusnpc.api.expr.ExpressionRegistry$ExpressionValue;
import com.sheldera.nexusnpc.api.expr.ExpressionScope;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import java.time.Duration;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

public class BehaviorRegistry {
   private final Map<String, BehaviorRegistry$BehaviorFactory> aqr = new HashMap<>();
   private final ExpressionRegistry aqs;
   final BehaviorSignals aqt;

   public BehaviorRegistry(ExpressionRegistry var1) {
      this.aqs = var1;
      this.aqt = new BehaviorSignals();
      this.jA();
   }

   public BehaviorRegistry(ExpressionRegistry var1, BehaviorSignals var2) {
      this.aqs = var1;
      this.aqt = var2;
      this.jA();
   }

   public Behavior a(String var1, DataKey var2, BehaviorRegistry$BehaviorContext var3) {
      BehaviorRegistry$BehaviorFactory var4 = this.aqr.get(var1.toLowerCase(Locale.ROOT));
      return var4 == null ? null : var4.create(var2, var3);
   }

   public ExpressionRegistry ig() {
      return this.aqs;
   }

   public BehaviorSignals jz() {
      return this.aqt;
   }

   public boolean bs(String var1) {
      return this.aqr.containsKey(var1.toLowerCase(Locale.ROOT));
   }

   protected int a(String var1, ExpressionScope var2) {
      if (var1 != null && !var1.isEmpty()) {
         int var3 = SpigotUtil.d1(var1);
         if (var3 >= 0) {
            return var3;
         } else {
            ExpressionRegistry$ExpressionValue var4 = this.aqs.k1(var1);
            return (int)var4.c(var2);
         }
      } else {
         return 20;
      }
   }

   public void a(String var1, BehaviorRegistry$BehaviorFactory var2) {
      this.aqr.put(var1.toLowerCase(), var2);
   }

   public void jA() {
      this.a(aqu, (var1, var2) -> {
         String var3 = var1 != null ? var1.getString("") : ari;
         ExpressionRegistry$ExpressionValue var4 = this.aqs.k1(var3);
         return new BehaviorRegistry$1(this, var4, var2, var3);
      });
      this.a(aqv, (var1, var2) -> {
         String var3 = var2.a(0, "", var1, "");
         if (var3.isEmpty() && var1 != null) {
            var3 = var1.getString("");
         }

         ExpressionRegistry$ExpressionValue var4 = this.aqs.k1(var3);
         return () -> {
            String var3x = var4.d(var2.jF());
            this.aqt.j(var2.getNPC(), var3x);
            return BehaviorStatus.SUCCESS;
         };
      });
      this.a(aqw, (var1, var2) -> {
         String var3 = var2.a(0, arg, var1, null);
         String var4 = var2.a(1, arh, var1, null);
         if (var3 != null && var4 != null) {
            ExpressionRegistry$ExpressionValue var5 = this.aqs.k1(var3);
            ExpressionRegistry$ExpressionValue var6 = this.aqs.k1(var4);
            return () -> {
               Object var4x = var5.a(var2.jF());
               NPC var5x = null;
               if (var4x instanceof String var6x) {
                  try {
                     UUID var7 = UUID.fromString(var6x);
                     var5x = NexusCoreAPI.il().o(var7);
                  } catch (IllegalArgumentException var10) {
                     try {
                        int var8 = Integer.parseInt(var6x);
                        var5x = NexusCoreAPI.il().N(var8);
                     } catch (NumberFormatException var9) {
                     }
                  }
               } else if (var4x instanceof Number) {
                  int var11 = ((Number)var4x).intValue();
                  var5x = NexusCoreAPI.il().N(var11);
               }

               if (var5x == null) {
                  return BehaviorStatus.FAILURE;
               } else {
                  this.aqt.d(var5x.iE(), var6.d(var2.jF()));
                  return BehaviorStatus.SUCCESS;
               }
            };
         } else {
            return null;
         }
      });
      this.a(aqx, (var1, var2) -> {
         String var3 = var2.a(0, "", var1, "");
         if (var3.isEmpty() && var1 != null) {
            var3 = var1.getString("");
         }

         ExpressionRegistry$ExpressionValue var4 = this.aqs.k1(var3);
         return () -> {
            String var3x = var4.d(var2.jF());
            this.aqt.bt(var3x);
            return BehaviorStatus.SUCCESS;
         };
      });
      this.a(aqy, (var1, var2) -> {
         String var3 = var2.a(0, "", var1, "");
         if (var3.isEmpty() && var1 != null) {
            var3 = var1.getString("");
         }

         ExpressionRegistry$ExpressionValue var4 = this.aqs.k1(var3);
         return new BehaviorRegistry$2(this, var2, var4);
      });
      this.a(aqz, (var0, var1) -> () -> BehaviorStatus.SUCCESS);
      this.a(aqA, (var1, var2) -> {
         String var3 = var2.a(0, arf, var1, aqM);
         ExpressionRegistry$ExpressionValue var4 = NexusCoreAPI.ig().k1(var3);
         return var1 != null && var1.oo() ? new BehaviorRegistry$3(this, var4, var2) : null;
      });
      this.a(aqB, (var0, var1) -> () -> BehaviorStatus.FAILURE);
      this.a(aqC, (var1, var2) -> {
         String var3 = var2.a(0, aqZ, var1, null);
         String var4 = var2.a(1, are, var1, null);
         if (var3 != null && var4 != null) {
            ExpressionRegistry$ExpressionValue var5 = this.aqs.k1(var4);
            return () -> {
               Object var3x = var5.a(var2.jF());
               var2.getMemory().a(var3, var3x);
               return BehaviorStatus.SUCCESS;
            };
         } else {
            return null;
         }
      });
      this.a(aqD, (var1, var2) -> {
         String var3 = var2.a(0, ard, var1, null);
         if (var3 == null) {
            return null;
         } else {
            ExpressionRegistry$ExpressionValue var4 = this.aqs.k1(var3);
            return new BehaviorRegistry$4(this, var4, var2);
         }
      });
      this.a(aqE, (var1, var2) -> {
         String var3 = var2.a(0, aqZ, var1, null);
         String var4 = var2.a(1, ara, var1, arb);
         if (var3 == null) {
            return null;
         } else {
            ExpressionRegistry$ExpressionValue var5 = this.aqs.k1(var4);
            String var6 = arc + var3;
            return () -> {
               long var3x = (long)var2.getMemory().c(var6, 0.0);
               Duration var5x = SpigotUtil.a(var5.d(var2.jF()), TimeUnit.MILLISECONDS);
               if (System.currentTimeMillis() - var3x >= var5x.toMillis()) {
                  var2.getMemory().a(var6, System.currentTimeMillis());
                  return BehaviorStatus.SUCCESS;
               } else {
                  return BehaviorStatus.FAILURE;
               }
            };
         }
      });
      this.a(aqF, (var0, var1) -> {
         String var2 = var1.a(0, aqZ, var0, null);
         return var2 == null ? null : () -> {
            var1.getMemory().n0(var2);
            return BehaviorStatus.SUCCESS;
         };
      });
      this.a(aqG, (var0, var1) -> () -> {
         var1.getMemory().clear();
         return BehaviorStatus.SUCCESS;
      });
      this.a(aqH, (var1, var2) -> {
         String var3 = null;
         String var4 = null;
         String var5 = null;
         String var6 = null;
         String var7 = null;
         String var8 = null;
         String[] var9 = var2.jE();
         if (var9 != null && var9.length >= 3) {
            var3 = var9[0];
            var4 = var9[1];
            var5 = var9[2];

            for (int var10 = 3; var10 < var9.length; var10++) {
               String var11 = var9[var10];
               if (var11.contains(aqU)) {
                  String[] var12 = var11.split(aqU, 2);
                  String var13 = var12[0].toLowerCase();
                  String var14 = var12[1];
                  switch (var13) {
                     case aqV:
                        var6 = var14;
                        break;
                     case aqW:
                        var7 = var14;
                        break;
                     case aqX:
                     case aqY:
                        var8 = var14;
                  }
               }
            }
         } else if (var1 != null) {
            var3 = var1.getString(aqL, null);
            var4 = var1.getString(aqN, null);
            var5 = var1.getString(aqP, null);
            var6 = var1.getString(aqV, null);
            var7 = var1.getString(aqW, null);
            var8 = var1.getString(aqX, null);
         }

         if (var3 != null && var4 != null && var5 != null) {
            ExpressionRegistry$ExpressionValue var17 = this.aqs.k1(var3);
            ExpressionRegistry$ExpressionValue var18 = this.aqs.k1(var4);
            ExpressionRegistry$ExpressionValue var19 = this.aqs.k1(var5);
            ExpressionRegistry$ExpressionValue var20 = var6 != null ? this.aqs.k1(var6) : null;
            ExpressionRegistry$ExpressionValue var21 = var7 != null ? this.aqs.k1(var7) : null;
            ExpressionRegistry$ExpressionValue var15 = var8 != null ? this.aqs.k1(var8) : null;
            return new BehaviorRegistry$5(this, var2, var17, var18, var19, var20, var21, var15);
         } else {
            return null;
         }
      });
      this.a(aqI, (var1, var2) -> {
         Map var3 = var2.a(1, var1);
         String var4 = var2.a(var3, aqK, aqR);
         String var5 = var2.a(var3, aqM, aqS);
         if (var4 == null) {
            var4 = aqT;
         }

         ExpressionRegistry$ExpressionValue var6 = this.aqs.k1(var4);
         ExpressionRegistry$ExpressionValue var7 = this.aqs.k1(var5);
         return new BehaviorRegistry$6(this, var2, var6, var7);
      });
      this.a(aqJ, (var1, var2) -> {
         Map var3 = var2.a(3, var1);
         String var4 = var2.a(var3, aqK, aqL);
         String var5 = var2.a(var3, aqM, aqN);
         String var6 = var2.a(var3, aqO, aqP);
         String var7 = var2.a(var3, aqQ, aqR);
         if (var4 != null && var5 != null && var6 != null) {
            if (var7 == null) {
               var7 = aqQ;
            }

            ExpressionRegistry$ExpressionValue var8 = this.aqs.k1(var4);
            ExpressionRegistry$ExpressionValue var9 = this.aqs.k1(var5);
            ExpressionRegistry$ExpressionValue var10 = this.aqs.k1(var6);
            ExpressionRegistry$ExpressionValue var11 = this.aqs.k1(var7);
            return new BehaviorRegistry$7(this, var2, var8, var9, var10, var11);
         } else {
            return null;
         }
      });
   }
}
