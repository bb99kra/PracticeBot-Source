package com.sheldera.nexusnpc.api.astar;

import com.google.common.collect.Maps;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.function.Supplier;

public class SimpleAStarStorage implements AStarStorage {
   private final Map<AStarNode, Float> atr = Maps.newHashMapWithExpectedSize(512);
   private final Map<AStarNode, Float> ats = Maps.newHashMapWithExpectedSize(128);
   private final Queue<AStarNode> att = new PriorityQueue<>(128);
   public static final Supplier<AStarStorage> atu = SimpleAStarStorage::new;

   @Override
   public void e(AStarNode var1) {
      this.ats.remove(var1);
      this.atr.put(var1, var1.atf);
   }

   @Override
   public AStarNode jR() {
      return this.att.peek();
   }

   @Override
   public void f(AStarNode var1) {
      this.att.offer(var1);
      this.ats.put(var1, var1.atf);
      this.atr.remove(var1);
   }

   @Override
   public AStarNode jX() {
      return this.att.poll();
   }

   @Override
   public boolean g(AStarNode var1) {
      Float var2 = this.ats.get(var1);
      if (var2 != null && var2 > var1.atf) {
         this.ats.remove(var1);
         var2 = null;
      }

      Float var3 = this.atr.get(var1);
      if (var3 != null && var3 > var1.atf) {
         this.atr.remove(var1);
         var3 = null;
      }

      return var3 == null && var2 == null;
   }

   @Override
   public String toString() {
      return atv + this.atr + atw + this.ats + atx;
   }
}
