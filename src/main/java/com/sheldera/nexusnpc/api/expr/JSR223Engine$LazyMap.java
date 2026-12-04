package com.sheldera.nexusnpc.api.expr;

import java.util.HashMap;

class JSR223Engine$LazyMap extends HashMap<String, Object> {
   private static final long serialVersionUID = -3871567433295428695L;

   @Override
   public Object get(Object var1) {
      Object var2 = super.get(var1);
      return var2 instanceof JSR223Engine$LazyValue ? ((JSR223Engine$LazyValue)var2).ag() : var2;
   }
}
