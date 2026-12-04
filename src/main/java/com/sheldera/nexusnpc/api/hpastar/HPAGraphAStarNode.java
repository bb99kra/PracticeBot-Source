package com.sheldera.nexusnpc.api.hpastar;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HPAGraphAStarNode implements Comparable<HPAGraphAStarNode> {
   private final HPAGraphEdge aEb;
   float atf;
   float atg;
   final HPAGraphNode aEc;
   HPAGraphAStarNode aEd;

   public HPAGraphAStarNode(HPAGraphNode var1, HPAGraphEdge var2) {
      this.aEc = var1;
      this.aEb = var2;
   }

   public int a(HPAGraphAStarNode var1) {
      return Float.compare(this.atf + this.atg, var1.atf + var1.atg);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         HPAGraphAStarNode var2 = (HPAGraphAStarNode)var1;
         return this.aEc.aEk == var2.aEc.aEk && this.aEc.aEl == var2.aEc.aEl && this.aEc.aEm == var2.aEc.aEm;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return 31 * (31 * (31 + this.aEc.aEk) + this.aEc.aEl) + this.aEc.aEm;
   }

   HPAGraphEdge mP() {
      return this.aEb;
   }

   public List<HPAGraphAStarNode> mQ() {
      ArrayList var1 = new ArrayList();

      for (HPAGraphAStarNode var2 = this; var2 != null; var2 = var2.aEd) {
         var1.add(var2);
      }

      Collections.reverse(var1);
      return var1;
   }

   @Override
   public String toString() {
      return (this.aEb != null ? this.aEb.aEf.toString() : "") + aEe + this.aEc.toString();
   }
}
