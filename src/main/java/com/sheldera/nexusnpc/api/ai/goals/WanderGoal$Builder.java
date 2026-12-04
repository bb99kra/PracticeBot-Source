package com.sheldera.nexusnpc.api.ai.goals;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.practicebot.x.bg;
import java.util.function.Function;
import java.util.function.Supplier;
import org.bukkit.Location;
import org.bukkit.block.Block;

public class WanderGoal$Builder {
   private int delay = 10;
   private Function<Block, Boolean> filter;
   private final NPC aqf;
   private boolean pathfind = true;
   private Function<NPC, Location> aqd;
   private Supplier<bg<Boolean>> aqg;
   private Supplier<Object> aqh;
   private int xrange = 10;
   private int yrange = 2;

   WanderGoal$Builder(NPC var1) {
      this.aqf = var1;
   }

   public WanderGoal jt() {
      return new WanderGoal(this.aqf, this.pathfind, this.xrange, this.yrange, this.aqg, this.aqh, this.delay, this.filter, this.aqd);
   }

   public WanderGoal$Builder z0(int var1) {
      this.delay = var1;
      return this;
   }

   public WanderGoal$Builder e(Function<NPC, Location> var1) {
      this.aqd = var1;
      return this;
   }

   public WanderGoal$Builder f(Function<Block, Boolean> var1) {
      this.filter = var1;
      return this;
   }

   public WanderGoal$Builder w(boolean var1) {
      this.pathfind = var1;
      return this;
   }

   public WanderGoal$Builder d(Supplier<Iterable<Location>> var1) {
      this.aqg = () -> {
         bg var2 = bg.n(3);

         for (Location var4 : (Iterable)var1.get()) {
            long[] var5 = new long[]{var4.getBlockX() - this.xrange, var4.getBlockY() - this.yrange, var4.getBlockZ() - this.xrange};
            long[] var6 = new long[]{var4.getBlockX() + this.xrange, var4.getBlockY() + this.yrange, var4.getBlockZ() + this.xrange};
            var2.b(var5, var6, true);
         }

         return var2;
      };
      return this;
   }

   public WanderGoal$Builder e(Supplier<bg<Boolean>> var1) {
      this.aqg = var1;
      return this;
   }

   public WanderGoal$Builder f(Supplier<Object> var1) {
      this.aqh = var1;
      return this;
   }

   public WanderGoal$Builder z1(int var1) {
      this.xrange = var1;
      return this;
   }

   public WanderGoal$Builder A(int var1) {
      this.yrange = var1;
      return this;
   }
}
