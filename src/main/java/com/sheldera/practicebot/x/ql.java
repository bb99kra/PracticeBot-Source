package com.sheldera.practicebot.x;

import org.bukkit.entity.Player;
import org.bukkit.util.BoundingBox;

final class ql {
   private Player OM;
   private Object cHM;
   private int tick;
   private boolean cHN;
   private boolean cHO;
   private double aIr;
   private double aIs;
   private double aIt;
   private double aIo;
   private double aIp;
   private double aIq;
   boolean cHP;
   boolean cHQ;
   boolean cHR;
   boolean cHS;

   private ql() {
   }

   boolean a(Player var1, Object var2, int var3, BoundingBox var4, boolean var5, boolean var6) {
      return this.OM == var1
         && this.cHM == var2
         && this.tick == var3
         && this.cHN == var5
         && this.cHO == var6
         && Double.doubleToLongBits(this.aIr) == Double.doubleToLongBits(var4.getMinX())
         && Double.doubleToLongBits(this.aIs) == Double.doubleToLongBits(var4.getMinY())
         && Double.doubleToLongBits(this.aIt) == Double.doubleToLongBits(var4.getMinZ())
         && Double.doubleToLongBits(this.aIo) == Double.doubleToLongBits(var4.getMaxX())
         && Double.doubleToLongBits(this.aIp) == Double.doubleToLongBits(var4.getMaxY())
         && Double.doubleToLongBits(this.aIq) == Double.doubleToLongBits(var4.getMaxZ());
   }

   void b(Player var1, Object var2, int var3, BoundingBox var4, boolean var5, boolean var6) {
      this.OM = var1;
      this.cHM = var2;
      this.tick = var3;
      this.cHN = var5;
      this.cHO = var6;
      this.aIr = var4.getMinX();
      this.aIs = var4.getMinY();
      this.aIt = var4.getMinZ();
      this.aIo = var4.getMaxX();
      this.aIp = var4.getMaxY();
      this.aIq = var4.getMaxZ();
      this.cHP = false;
      this.cHR = false;
   }
}
