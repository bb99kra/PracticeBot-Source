package com.sheldera.nexusnpc.api.hpastar;

class HPAGraph$LocalPathNode implements Comparable<HPAGraph$LocalPathNode> {
   final float aDV;
   final float aDW;
   final HPAGraph$LocalPathNode aDX;
   final int aDY;
   final int aDZ;
   final int aEa;

   HPAGraph$LocalPathNode(int var1, int var2, int var3, float var4, float var5, HPAGraph$LocalPathNode var6) {
      this.aDY = var1;
      this.aDZ = var2;
      this.aEa = var3;
      this.aDV = var4;
      this.aDW = var5;
      this.aDX = var6;
   }

   public int a(HPAGraph$LocalPathNode var1) {
      return Float.compare(this.aDV + this.aDW, var1.aDV + var1.aDW);
   }
}
