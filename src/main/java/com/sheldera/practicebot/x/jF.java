package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.expr.CompiledExpression;
import com.sheldera.nexusnpc.api.expr.ExpressionEngine$ExpressionCompileException;
import com.sheldera.nexusnpc.api.expr.ExpressionScope;
import com.sheldera.nexusnpc.api.persistence.Persist;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class jF extends jO {
   @Persist
   String condition;
   private CompiledExpression aAM;

   public jF() {
   }

   public jF(String var1) {
      this.condition = var1;
   }

   private void rr() {
      try {
         this.aAM = NexusCoreAPI.ig().i1(this.condition);
      } catch (ExpressionEngine$ExpressionCompileException var2) {
         var2.printStackTrace();
      }
   }

   @Override
   public String qF() {
      return this.condition;
   }

   @Override
   public int a(Entity var1, kZ var2) {
      return -1;
   }

   @Override
   public jQ a(jj var1, Entity var2, kZ var3, int var4) {
      if (this.condition == null) {
         return jQ.rA();
      } else {
         if (this.aAM == null) {
            this.rr();
         }

         return jQ.a(() -> this.aAM.b(ExpressionScope.p(var2 instanceof Player ? (Player)var2 : null)), () -> {}, () -> {});
      }
   }

   public void bB(String var1) {
      this.condition = NexusCoreAPI.ig().j0(var1);
      this.aAM = null;
   }

   @Override
   public jQ b(jj var1, Entity var2, kZ var3, int var4) {
      if (this.condition == null) {
         return jQ.rA();
      } else {
         if (this.aAM == null) {
            this.rr();
         }

         return jQ.a(() -> this.aAM.b(ExpressionScope.p(var2 instanceof Player ? (Player)var2 : null)), () -> {}, () -> {});
      }
   }
}
