package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer;
import java.util.Objects;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.util.Vector;

class kq {
   private final Vector bwm;
   private final Vector bwn;

   public kq(Location var1, kv var2) {
      this(new Vector(var1.getBlockX(), var1.getBlockY(), var1.getBlockZ()), var2.getLocation().toVector());
   }

   public kq(Vector var1, Vector var2) {
      this.bwm = var1;
      this.bwn = var2;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         kq var2 = (kq)var1;
         return Objects.equals(this.bwm, var2.bwm) && Objects.equals(this.bwn, var2.bwn);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      byte var1 = 31;
      int var2 = var1 + (this.bwm == null ? 0 : this.bwm.hashCode());
      return var1 * var2 + (this.bwn == null ? 0 : this.bwn.hashCode());
   }

   public boolean a(World var1, Iterable<Vector> var2) {
      for (Vector var4 : var2) {
         if (!MinecraftBlockExaminer.b(var1.getBlockAt(var4.getBlockX(), var4.getBlockY() - 1, var4.getBlockZ()))) {
            return false;
         }
      }

      return true;
   }
}
