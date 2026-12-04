package com.sheldera.nexusnpc.api.astar;

import com.sheldera.nexusnpc.api.astar.pathfinder.VectorNode;
import it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.function.Supplier;
import org.bukkit.util.Vector;

public class PackedAStarStorage implements AStarStorage {
   private final Long2FloatOpenHashMap atj = new Long2FloatOpenHashMap();
   private final Long2FloatOpenHashMap atk = new Long2FloatOpenHashMap();
   private final Queue<AStarNode> atl = new PriorityQueue<>(128);
   public static final Supplier<AStarStorage> atm = PackedAStarStorage::new;
   private static final float atn = 1.0F;

   @Override
   public void e(AStarNode var1) {
      long var2 = this.a((VectorNode)var1);
      this.atk.remove(var2);
      this.atj.put(var2, var1.atf);
   }

   @Override
   public AStarNode jR() {
      return this.atl.peek();
   }

   @Override
   public void f(AStarNode var1) {
      long var2 = this.a((VectorNode)var1);
      this.atl.offer(var1);
      this.atk.put(var2, var1.atf);
      this.atj.remove(var2);
   }

   private long a(VectorNode var1) {
      Vector var2 = var1.ke();
      return (var2.getBlockX() & 67108863L) << 38 | (var2.getBlockZ() & 67108863L) << 12 | var2.getBlockY() & 4095L;
   }

   @Override
   public AStarNode jX() {
      return this.atl.poll();
   }

   @Override
   public boolean g(AStarNode var1) {
      long var2 = this.a((VectorNode)var1);
      float var4 = this.atk.get(var2);
      if (var4 - 1.0F > var1.atf) {
         this.atk.remove(var2);
         var4 = 0.0F;
      }

      float var5 = this.atj.get(var2);
      if (var5 - 1.0F > var1.atf) {
         this.atj.remove(var2);
         var5 = 0.0F;
      }

      return var5 == 0.0F && var4 == 0.0F;
   }

   @Override
   public String toString() {
      return ato + this.atj + atp + this.atk + atq;
   }
}
