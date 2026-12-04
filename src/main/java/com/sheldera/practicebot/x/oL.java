package com.sheldera.practicebot.x;

import org.bukkit.Location;
import org.bukkit.util.Vector;

final class oL {
   final Location czc;
   final Vector czd;
   volatile Location cyV;
   volatile double cze;
   volatile boolean czf;
   volatile boolean czg;

   oL(Location var1, Location var2, Vector var3) {
      this.czc = var1.clone();
      this.cyV = var2.clone();
      this.czd = var3 == null ? new Vector() : var3.clone().setY(0.0);
   }
}
