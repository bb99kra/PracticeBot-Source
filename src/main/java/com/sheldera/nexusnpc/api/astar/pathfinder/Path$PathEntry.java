package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import org.bukkit.block.Block;
import org.bukkit.util.Vector;

class Path$PathEntry {
   Block avO;
   final List<PathPoint$PathCallback> avP;
   final Vector avQ;

   Path$PathEntry(Vector var1, List<PathPoint$PathCallback> var2, List var3) {
      this.avR = var1;
      this.avQ = var2;
      this.avP = var3;
   }

   public void ae(NPC var1) {
      if (this.avP != null) {
         if (this.avO == null) {
            this.avO = var1.jw().getWorld().getBlockAt(this.avQ.getBlockX(), this.avQ.getBlockY(), this.avQ.getBlockZ());
         }

         for (PathPoint$PathCallback var3 : this.avP) {
            var3.b(var1, this.avO);
         }
      }
   }

   public void run(NPC var1) {
      if (this.avP != null) {
         if (this.avR.avM == null) {
            this.avR.avM = Arrays.stream(this.avR.avN)
               .map(var1x -> var1.jw().getWorld().getBlockAt(var1x.avQ.getBlockX(), var1x.avQ.getBlockY(), var1x.avQ.getBlockZ()))
               .collect(Collectors.toList());
            this.avO = var1.jw().getWorld().getBlockAt(this.avQ.getBlockX(), this.avQ.getBlockY(), this.avQ.getBlockZ());
         }

         for (PathPoint$PathCallback var3 : this.avP) {
            var3.a(var1, this.avO, this.avR.avM, this.avR.index);
         }
      }
   }

   @Override
   public String toString() {
      return this.avQ.toString();
   }
}
