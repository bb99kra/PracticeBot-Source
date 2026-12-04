package com.sheldera.practicebot.x;

import org.bukkit.util.Vector;

public final class se {
   public final Vector cVb;
   public final double cVc;
   public final boolean cVd;
   public final int cVe;
   public final int cVf;
   public final boolean cVg;

   public se(Vector var1, double var2, boolean var4, int var5, int var6) {
      this.cVb = var1;
      this.cVc = var2;
      this.cVd = var4;
      this.cVe = var5;
      this.cVf = var6;
      this.cVg = var6 > 0 && var6 < var5 - 2;
   }
}
