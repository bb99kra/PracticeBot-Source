package com.sheldera.nexusnpc.api.hpastar;

class HPACluster$GraphFrontierNode implements Comparable<HPACluster$GraphFrontierNode> {
   final float aDj;
   final HPAGraphNode aDk;

   HPACluster$GraphFrontierNode(HPAGraphNode var1, float var2) {
      this.aDk = var1;
      this.aDj = var2;
   }

   public int a(HPACluster$GraphFrontierNode var1) {
      return Float.compare(this.aDj, var1.aDj);
   }
}
