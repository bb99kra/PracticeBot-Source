package com.sheldera.practicebot.x;

import java.util.Iterator;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.Path;
import org.bukkit.util.Vector;

public class mQ implements Iterator<Vector> {
   Node bVK;
   int dB;

   mQ(mP var1, int var2, Path var3) {
      this.bVL = var2;
      this.bVM = var3;
      this.bVK = this.bVL > 0 ? this.bVM.getNode(0) : null;
      this.dB = 0;
   }

   @Override
   public boolean hasNext() {
      return this.bVK != null;
   }

   public Vector next() {
      Node var1 = this.bVK;
      this.bVK = this.dB + 1 < this.bVL ? this.bVM.getNode(++this.dB) : null;
      return new Vector(var1.x, var1.y, var1.z);
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }
}
