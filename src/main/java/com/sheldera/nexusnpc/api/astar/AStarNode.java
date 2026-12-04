package com.sheldera.nexusnpc.api.astar;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class AStarNode implements Comparable<AStarNode> {
   float atf;
   float atg;
   AStarNode ath;
   List<AStarNode> ati;

   public AStarNode(AStarNode var1) {
      this.ath = var1;
   }

   public abstract Plan jS();

   public int d(AStarNode var1) {
      return Float.compare(this.atf + this.atg, var1.atf + var1.atg);
   }

   @Override
   public abstract boolean equals(Object var1);

   public abstract Iterable<AStarNode> jT();

   protected AStarNode jU() {
      return this.ath;
   }

   protected float jV() {
      return this.atf + this.atg;
   }

   @Override
   public abstract int hashCode();

   protected <T extends AStarNode> Iterable<T> jW() {
      if (this.ati != null) {
         return (Iterable<T>)this.ati;
      } else {
         this.ati = new ArrayList<>();

         for (AStarNode var1 = this; var1 != null; var1 = var1.ath) {
            this.ati.add(var1);
         }

         Collections.reverse(this.ati);
         return (Iterable<T>)this.ati;
      }
   }
}
