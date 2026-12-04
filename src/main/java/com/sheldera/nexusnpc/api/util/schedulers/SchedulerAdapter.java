package com.sheldera.nexusnpc.api.util.schedulers;

import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;

public interface SchedulerAdapter {
   default void a(Entity var1, Runnable var2) {
      if (this.i(var1)) {
         var2.run();
      } else {
         this.b(var1, var2);
      }
   }

   default void a(Location var1, Runnable var2) {
      if (this.k(var1)) {
         var2.run();
      } else {
         this.b(var1, var2);
      }
   }

   boolean e(Block var1);

   boolean i(Entity var1);

   boolean k(Location var1);

   boolean b(World var1, int var2, int var3);

   SchedulerTask b(Entity var1, Runnable var2);

   default SchedulerTask a(Entity var1, Runnable var2, Runnable var3) {
      return this.b(var1, var2);
   }

   SchedulerTask a(Entity var1, Runnable var2, long var3);

   SchedulerTask a(Entity var1, Runnable var2, long var3, long var5);

   default SchedulerTask a(Entity var1, Runnable var2, Runnable var3, long var4, long var6) {
      return this.a(var1, var2, var4, var6);
   }

   SchedulerTask b(Location var1, Runnable var2);

   SchedulerTask a(World var1, int var2, int var3, Runnable var4);

   SchedulerTask a(Location var1, Runnable var2, long var3);

   SchedulerTask a(World var1, int var2, int var3, Runnable var4, long var5);

   SchedulerTask a(Location var1, Runnable var2, long var3, long var5);

   SchedulerTask a(World var1, int var2, int var3, Runnable var4, long var5, long var7);

   SchedulerTask i(Runnable var1);

   SchedulerTask j(Runnable var1);

   SchedulerTask a(Runnable var1, long var2);

   SchedulerTask b(Runnable var1, long var2);

   SchedulerTask a(Runnable var1, long var2, long var4);

   SchedulerTask b(Runnable var1, long var2, long var4);
}
