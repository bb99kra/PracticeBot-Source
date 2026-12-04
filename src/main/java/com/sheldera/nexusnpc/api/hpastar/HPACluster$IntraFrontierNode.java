package com.sheldera.nexusnpc.api.hpastar;

class HPACluster$IntraFrontierNode implements Comparable<HPACluster$IntraFrontierNode> {
   final float aDl;
   final int aDm;
   final int aDn;
   final int aDo;

   HPACluster$IntraFrontierNode(int var1, int var2, int var3, float var4) {
      this.aDm = var1;
      this.aDn = var2;
      this.aDo = var3;
      this.aDl = var4;
   }

   public int a(HPACluster$IntraFrontierNode var1) {
      return Float.compare(this.aDl, var1.aDl);
   }
}
