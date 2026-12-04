package com.sheldera.practicebot.x;

import java.util.Iterator;
import net.minecraft.world.level.pathfinder.PathEntity;
import net.minecraft.world.level.pathfinder.PathPoint;
import org.bukkit.util.Vector;

public class mc implements Iterator<Vector> {
   PathPoint bRy;
   int dB;

   mc(mb var1, int var2, PathEntity var3) {
      this.bRz = var2;
      this.bRA = var3;
      this.bRy = this.bRz > 0 ? this.bRA.a(0) : null;
      this.dB = 0;
   }

   @Override
   public boolean hasNext() {
      return this.bRy != null;
   }

   public Vector next() {
      PathPoint var1 = this.bRy;
      this.bRy = this.dB + 1 < this.bRz ? this.bRA.a(++this.dB) : null;
      return new Vector(var1.a, var1.b, var1.c);
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }
}
