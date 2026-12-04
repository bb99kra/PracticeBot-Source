package com.sheldera.nexusnpc.api.expr;

import com.sheldera.nexusnpc.api.util.Placeholders;
import org.bukkit.entity.Player;

class JSR223Engine$PapiFunction {
   private final Player aBl;

   JSR223Engine$PapiFunction(Player var1) {
      this.aBl = var1;
   }

   public Object n1(String var1) {
      return this.o0(var1);
   }

   public Object o0(String var1) {
      return var1 == null ? "" : Placeholders.a(var1, this.aBl);
   }

   @Override
   public String toString() {
      return aBm;
   }
}
