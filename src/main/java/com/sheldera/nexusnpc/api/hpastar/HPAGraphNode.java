package com.sheldera.nexusnpc.api.hpastar;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.bukkit.util.Vector;

public class HPAGraphNode {
   final List<List<HPAGraphEdge>> aEj = new ArrayList<>();
   final int aEk;
   final int aEl;
   final int aEm;

   public HPAGraphNode(int var1, int var2, int var3) {
      this.aEk = var1;
      this.aEl = var2;
      this.aEm = var3;
   }

   public void a(int var1, HPAGraphNode var2, HPAGraphEdge$EdgeType var3, float var4) {
      while (var1 >= this.aEj.size()) {
         this.aEj.add(new ArrayList<>());
      }

      while (var1 >= var2.aEj.size()) {
         var2.aEj.add(new ArrayList<>());
      }

      this.aEj.get(var1).add(new HPAGraphEdge(this, var2, var3, var4));
      var2.aEj.get(var1).add(new HPAGraphEdge(var2, this, var3, var4));
   }

   public double d(HPAGraphNode var1) {
      int var2 = this.aEk - var1.aEk;
      int var3 = this.aEl - var1.aEl;
      int var4 = this.aEm - var1.aEm;
      return Math.sqrt(var2 * var2 + var3 * var3 + var4 * var4);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         HPAGraphNode var2 = (HPAGraphNode)var1;
         return this.aEk == var2.aEk && this.aEl == var2.aEl && this.aEm == var2.aEm;
      } else {
         return false;
      }
   }

   public List<HPAGraphEdge> M(int var1) {
      return var1 >= this.aEj.size() ? Collections.emptyList() : this.aEj.get(var1);
   }

   @Override
   public int hashCode() {
      return 31 * (31 * (31 + this.aEk) + this.aEl) + this.aEm;
   }

   @Override
   public String toString() {
      return this.aEk + aEn + this.aEl + aEn + this.aEm;
   }

   public Vector mR() {
      return new Vector(this.aEk, this.aEl, this.aEm);
   }
}
