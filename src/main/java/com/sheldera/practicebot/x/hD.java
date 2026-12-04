package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry$BehaviorContext;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.ai.tree.CoalescedBehavior;
import com.sheldera.nexusnpc.api.ai.tree.IfElse;
import com.sheldera.nexusnpc.api.ai.tree.InstantBehavior;
import com.sheldera.nexusnpc.api.ai.tree.InverterDecorator;
import com.sheldera.nexusnpc.api.ai.tree.Loop;
import com.sheldera.nexusnpc.api.ai.tree.ParallelBehaviorWrapper;
import com.sheldera.nexusnpc.api.ai.tree.ParallelComposite;
import com.sheldera.nexusnpc.api.ai.tree.Selector;
import com.sheldera.nexusnpc.api.ai.tree.Sequence;
import com.sheldera.nexusnpc.api.ai.tree.TimeoutDecorator;
import com.sheldera.nexusnpc.api.expr.CompiledExpression;
import com.sheldera.nexusnpc.api.expr.ExpressionEngine;
import com.sheldera.nexusnpc.api.expr.ExpressionEngine$ExpressionCompileException;
import com.sheldera.nexusnpc.api.expr.ExpressionRegistry;
import com.sheldera.nexusnpc.api.expr.ExpressionRegistry$ExpressionValue;
import com.sheldera.nexusnpc.api.expr.ExpressionScope;
import com.sheldera.nexusnpc.api.expr.Memory;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.Messaging;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class hD {
   private final BehaviorRegistry bjo;
   private static final Behavior bjp = new hG();

   public hD(BehaviorRegistry var1) {
      this.bjo = var1;
   }

   private List<Behavior> i(List<Behavior> var1) {
      ArrayList var2 = new ArrayList();
      ArrayList var3 = new ArrayList();

      for (Behavior var5 : var1) {
         if (var5 instanceof InstantBehavior) {
            var3.add(var5);
         } else {
            if (!var3.isEmpty()) {
               var2.add(var3.size() == 1 ? (Behavior)var3.get(0) : new CoalescedBehavior(var3));
               var3 = new ArrayList();
            }

            var2.add(var5);
         }
      }

      if (!var3.isEmpty()) {
         var2.add(var3.size() == 1 ? (Behavior)var3.get(0) : new CoalescedBehavior(var3));
      }

      return var2;
   }

   private Behavior a(String var1, BehaviorRegistry$BehaviorContext var2) {
      ExpressionRegistry var3 = this.bjo.ig();
      ExpressionRegistry$ExpressionValue var4 = var3.k1(var1);
      return new hE(this, var4, var2, var1);
   }

   private Behavior b(String var1, BehaviorRegistry$BehaviorContext var2) {
      ExpressionRegistry var3 = this.bjo.ig();
      ExpressionRegistry$ExpressionValue var4 = var3.k1(var1);
      return new hF(this, var4, var2, var1);
   }

   public Behavior a(DataKey var1, NPC var2, ExpressionScope var3, Memory var4) {
      var3.a(var4);
      var3.ag(var2);
      BehaviorRegistry$BehaviorContext var5 = new BehaviorRegistry$BehaviorContext(var2, var3, this.bjo.ig(), var4);
      return this.r(var1, var5);
   }

   private Supplier<Boolean> c(String var1, BehaviorRegistry$BehaviorContext var2) {
      ExpressionRegistry var3 = this.bjo.ig();
      if (var3.k0(var1)) {
         try {
            CompiledExpression var4 = var3.i1(var1);
            return () -> var4.b(var2.jF());
         } catch (ExpressionEngine$ExpressionCompileException var5) {
            var5.printStackTrace();
            return () -> false;
         }
      } else if (var1.equalsIgnoreCase(bjq) || var1.equals(bjr)) {
         return () -> true;
      } else {
         return !var1.equalsIgnoreCase(bjs) && !var1.equals(bjt) ? () -> {
            Object var2x = var2.jF().l1(var1);
            if (var2x instanceof Boolean) {
               return (Boolean)var2x;
            } else {
               return var2x instanceof Number ? ((Number)var2x).doubleValue() != 0.0 : var2x != null;
            }
         } : () -> false;
      }
   }

   private Behavior b(String var1, DataKey var2, BehaviorRegistry$BehaviorContext var3) {
      if (var1.startsWith(bju)) {
         String var15 = var1.substring(8).trim();
         ExpressionRegistry var18 = this.bjo.ig();
         ExpressionRegistry$ExpressionValue var20 = var18.k1(var15);
         int var21 = (int)var20.c(var3.jF());
         List var8 = this.q(var2, var3);
         Object var9 = var8.size() == 1 ? (Behavior)var8.get(0) : Sequence.c(this.i(var8));
         return new TimeoutDecorator((Behavior)var9, var21);
      } else if (var1.equalsIgnoreCase(bjv)) {
         List var14 = this.q(var2, var3);
         Object var17 = var14.size() == 1 ? (Behavior)var14.get(0) : Sequence.c(this.i(var14));
         return new InverterDecorator((Behavior)var17);
      } else if (var1.startsWith(bjw)) {
         String var13 = var1.substring(5).trim();
         Supplier var16 = this.c(var13, var3);
         List var19 = this.q(var2, var3);
         Object var7 = var19.size() == 1 ? (Behavior)var19.get(0) : Sequence.c(this.i(var19));
         return Loop.a((Behavior)var7, var16);
      } else if (var1.equalsIgnoreCase(bjx) || var1.equalsIgnoreCase(bjy)) {
         List var12 = this.q(var2, var3);
         return Sequence.c(this.i(var12));
      } else if (var1.equalsIgnoreCase(bjz) || var1.equalsIgnoreCase(bjA)) {
         List var11 = this.q(var2, var3);
         return Selector.b(var11).jM();
      } else if (!var1.equalsIgnoreCase(bjB)) {
         if (!var1.equalsIgnoreCase(bjC) && !var1.toLowerCase().startsWith(bjD)) {
            return this.c(var1, var2, var3);
         } else {
            String var10 = null;
            if (var1.length() > 5) {
               var10 = var1.substring(5).trim();
            }

            return this.a(var2, var10, var3);
         }
      } else {
         ArrayList var4 = new ArrayList();

         for (Behavior var6 : this.q(var2, var3)) {
            var4.add(new ParallelBehaviorWrapper(var6));
         }

         return new ParallelComposite(var4);
      }
   }

   private List<Behavior> q(DataKey var1, BehaviorRegistry$BehaviorContext var2) {
      ArrayList var3 = new ArrayList();
      DataKey var4 = null;
      DataKey var5 = null;

      for (DataKey var7 : var1.ok()) {
         if (var7.oo()) {
            var7 = var7.om().iterator().next();
         }

         if (var4 != null) {
            if (var7.name().equals(bjE)) {
               var5 = var7;
            }

            Behavior var8 = this.a(var4, var5, var2);
            if (var8 != null) {
               var3.add(var8);
            }

            var4 = null;
            var5 = null;
         } else if (var7.name().startsWith(bjF)) {
            var4 = var7;
         } else {
            Behavior var10 = this.r(var7, var2);
            if (var10 != null) {
               var3.add(var10);
            }
         }
      }

      if (var4 != null) {
         Behavior var9 = this.a(var4, var5, var2);
         if (var9 != null) {
            var3.add(var9);
         }
      }

      return var3;
   }

   private Behavior a(DataKey var1, String var2, BehaviorRegistry$BehaviorContext var3) {
      ExpressionRegistry var4 = this.bjo.ig();
      ArrayList var5 = new ArrayList();
      String var6 = var2 != null ? var2 : var4.lO();
      ExpressionEngine var7 = var4.j1(var6);
      if (var7 == null) {
         Messaging.f(bjG, var6);
         return bjp;
      } else {
         for (DataKey var9 : var1.ok()) {
            String var10 = var9.getString("");
            if (var10 != null && !var10.isEmpty()) {
               try {
                  var5.add(var7.i1(var10));
               } catch (ExpressionEngine$ExpressionCompileException var12) {
                  var12.printStackTrace();
               }
            }
         }

         return () -> {
            for (CompiledExpression var3x : var5) {
               var3x.a(var3.jF());
            }

            return BehaviorStatus.SUCCESS;
         };
      }
   }

   private Behavior a(DataKey var1, DataKey var2, BehaviorRegistry$BehaviorContext var3) {
      String var4 = var1.name().substring(3).trim();
      Supplier var5 = this.c(var4, var3);
      Object var6;
      if (var1.oo()) {
         ArrayList var7 = new ArrayList();

         for (DataKey var9 : var1.ok()) {
            if (var9.oo()) {
               var9 = var9.om().iterator().next();
            }

            Behavior var10 = this.r(var9, var3);
            if (var10 != null) {
               var7.add(var10);
            }
         }

         var6 = var7.size() == 1 ? (Behavior)var7.get(0) : Sequence.c(var7);
      } else {
         String var12 = var1.getString("");
         var6 = this.c(var12, null, var3);
      }

      Object var13 = null;
      if (var2 != null) {
         if (var2.oo()) {
            ArrayList var14 = new ArrayList();

            for (DataKey var17 : var2.ok()) {
               if (var17.oo()) {
                  var17 = var17.om().iterator().next();
               }

               Behavior var11 = this.r(var17, var3);
               if (var11 != null) {
                  var14.add(var11);
               }
            }

            var13 = var14.size() == 1 ? (Behavior)var14.get(0) : Sequence.c(var14);
         } else {
            String var15 = var2.getString("");
            if (var15 != null && !var15.isEmpty()) {
               var13 = this.c(var15, null, var3);
            }
         }
      }

      return IfElse.a(var5, (Behavior)var6, (Behavior)var13);
   }

   private String[] aH(String var1) {
      ArrayList var2 = new ArrayList();
      StringBuilder var3 = new StringBuilder();
      boolean var4 = false;
      char var5 = 0;
      boolean var6 = false;

      for (int var7 = 0; var7 < var1.length(); var7++) {
         char var8 = var1.charAt(var7);
         if (var6) {
            var3.append(var8);
            var6 = false;
         } else if (var8 == '\\') {
            var6 = true;
         } else if (var4 || var8 != '"' && var8 != '\'' && var8 != '`') {
            if (var4 && var8 == var5) {
               var4 = false;
               var5 = 0;
               if (var8 == '`') {
                  var3.append(var8);
               }
            } else if (var4 || !Character.isWhitespace(var8)) {
               var3.append(var8);
            } else if (var3.length() > 0) {
               var2.add(var3.toString());
               var3 = new StringBuilder();
            }
         } else {
            var4 = true;
            var5 = var8;
            if (var8 == '`') {
               var3.append(var8);
            }
         }
      }

      if (var3.length() > 0) {
         var2.add(var3.toString());
      }

      return var2.toArray(new String[0]);
   }

   private Behavior c(String var1, DataKey var2, BehaviorRegistry$BehaviorContext var3) {
      if (var1 == null || var1.isEmpty()) {
         return bjp;
      } else if (var1.startsWith(bjH)) {
         return this.a(var1.substring(1), var3);
      } else if (var1.startsWith(bjI)) {
         return this.b(var1, var3);
      } else {
         String[] var4 = this.aH(var1);
         String var5 = var4[0];
         if (var4.length > 1) {
            String[] var6 = new String[var4.length - 1];
            System.arraycopy(var4, 1, var6, 0, var4.length - 1);
            var3.b(var6);
         } else {
            var3.b(null);
         }

         Behavior var7 = this.bjo.a(var5, var2, var3);
         if (var7 == null) {
            Messaging.f(bjJ, var5);
            return bjp;
         } else {
            return var7;
         }
      }
   }

   private Behavior r(DataKey var1, BehaviorRegistry$BehaviorContext var2) {
      if (var1.oo()) {
         DataKey var8 = null;
         DataKey var4 = null;

         for (DataKey var6 : var1.om()) {
            String var7 = var6.name();
            if (var7.startsWith(bjF)) {
               var8 = var6;
            } else if (var7.equals(bjE)) {
               var4 = var6;
            }
         }

         return var8 != null ? this.a(var8, var4, var2) : this.b(var1.name(), var1, var2);
      } else {
         String var3 = var1.getString("");
         return var3 != null && !var3.isEmpty() ? this.c(var3, null, var2) : this.c(var1.name(), var1, var2);
      }
   }
}
