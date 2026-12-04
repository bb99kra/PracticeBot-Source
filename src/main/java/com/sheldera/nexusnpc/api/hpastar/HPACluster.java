package com.sheldera.nexusnpc.api.hpastar;

import it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class HPACluster {
   final int aCR;
   final int aCS;
   final int aCT;
   final int aCU;
   final int aCV;
   private final HPAGraph aCW;
   private boolean aCX;
   private final int level;
   private final List<HPAGraphNode> aCY = new ArrayList<>();
   private final Long2ObjectOpenHashMap<HPAGraphNode> aCZ = new Long2ObjectOpenHashMap();
   private final byte[] aDa;
   private static final float[] aDb;
   private static final int[][] aDc;
   private static final float aDd = (float)Math.sqrt(2.0);

   public HPACluster(HPAGraph var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      this.aCW = var1;
      this.level = var2;
      this.aCS = var3;
      this.aCR = var4;
      this.aCT = var5;
      this.aCU = var6;
      this.aCV = var7;
      this.aDa = new byte[var3 * var4 * var3];
      Arrays.fill(this.aDa, (byte)-1);
   }

   private HPAGraphNode[] a(HPAEntrance var1) {
      if (var1.aDq == var1.aDp) {
         if (var1.aui - var1.aug > 6) {
            return new HPAGraphNode[]{this.u(var1.aug, var1.aDq, var1.auh), this.u(var1.aui, var1.aDq, var1.auh)};
         } else if (var1.auj - var1.auh > 6) {
            return new HPAGraphNode[]{this.u(var1.aug, var1.aDq, var1.auh), this.u(var1.aug, var1.aDq, var1.auj)};
         } else {
            int var5 = (int)(var1.aug == var1.aui ? var1.aug : Math.floor((var1.aug + var1.aui) / 2.0));
            int var6 = (int)(var1.auh == var1.auj ? var1.auh : Math.floor((var1.auh + var1.auj) / 2.0));
            return new HPAGraphNode[]{this.u(var5, var1.aDq, var6)};
         }
      } else {
         int var2 = (int)Math.floor((var1.aug + var1.aui) / 2.0);
         int var3 = (int)Math.floor((var1.aDq + var1.aDp) / 2.0);
         int var4 = (int)Math.floor((var1.auh + var1.auj) / 2.0);
         return new HPAGraphNode[]{this.u(var2, var3, var4)};
      }
   }

   private void a(HPAGraphNode var1) {
      long var2 = w(var1.aEk, var1.aEl, var1.aEm);
      HPAGraphNode var4 = (HPAGraphNode)this.aCZ.put(var2, var1);
      if (var4 != null) {
         throw new IllegalStateException();
      } else {
         this.aCY.add(var1);
      }
   }

   public void h(List<HPACluster> var1) {
      for (HPACluster var3 : var1) {
         for (HPAGraphNode var5 : var3.aCY) {
            if (var5.aEk == this.aCT
               || var5.aEm == this.aCV
               || var5.aEl == this.aCU
               || var5.aEk == this.aCT + this.aCS - 1
               || var5.aEm == this.aCV + this.aCS - 1
               || var5.aEl == this.aCU + this.aCR - 1) {
               this.a(var5);

               for (HPAGraphEdge var7 : var5.M(this.level - 1)) {
                  if (var7.aEh == HPAGraphEdge$EdgeType.INTER) {
                     var7.aEf.a(this.level, var7.aEg, var7.aEh, var7.aEi);
                  }
               }
            }
         }
      }

      for (int var8 = 0; var8 < this.aCY.size(); var8++) {
         HPAGraphNode var9 = this.aCY.get(var8);
         Long2ObjectOpenHashMap var10 = new Long2ObjectOpenHashMap();

         for (int var11 = var8 + 1; var11 < this.aCY.size(); var11++) {
            HPAGraphNode var12 = this.aCY.get(var11);
            HPAGraphNode var13 = (HPAGraphNode)var10.put(w(var12.aEk, var12.aEl, var12.aEm), var12);
            if (var13 != null) {
               throw new IllegalStateException();
            }
         }

         if (!var10.isEmpty()) {
            this.b(var9, var10);
         }
      }
   }

   public void a(HPACluster var1, HPACluster$Direction var2) {
      HPAEntrance var3 = null;
      switch (var2) {
         case DOWN:
            for (int var18 = 0; var18 < this.aCS; var18++) {
               for (int var27 = 0; var27 < this.aCS; var27++) {
                  if (this.v(var18, 0, var27) && var1.v(var18, this.aCR - 1, var27)) {
                     if (var3 == null) {
                        var3 = new HPAEntrance();
                        var3.aDq = var3.aDp = 0;
                        var3.aug = var18;
                        var3.auh = var27;
                     }

                     var3.aui = var18;
                     var3.auj = var27;
                  } else if (var3 != null) {
                     this.a(var1, var3, var3.aug, var3.aui, this.aCR - 1, this.aCR - 1, var3.auh, var3.auj);
                     var3 = null;
                  }
               }
            }

            if (var3 != null) {
               this.a(var1, var3, var3.aug, var3.aui, this.aCR - 1, this.aCR - 1, var3.auh, var3.auj);
            }
            break;
         case EAST:
            for (int var16 = 0; var16 < this.aCR; var16++) {
               for (int var25 = 0; var25 < this.aCS; var25++) {
                  if (this.v(this.aCS - 1, var16, var25) && var1.v(0, var16, var25)) {
                     if (var3 == null) {
                        var3 = new HPAEntrance();
                        var3.aDq = var3.aDp = var16;
                        var3.aug = var3.aui = this.aCS - 1;
                        var3.auh = var25;
                     }

                     var3.auj = var25;
                  } else if (var3 != null) {
                     this.a(var1, var3, 0, 0, var3.aDq, var3.aDp, var3.auh, var3.auj);
                     var3 = null;
                  }
               }

               if (var3 != null) {
                  this.a(var1, var3, 0, 0, var3.aDq, var3.aDp, var3.auh, var3.auj);
                  var3 = null;
               }
            }

            for (int var17 = 0; var17 < this.aCR; var17++) {
               for (int var26 = 0; var26 < this.aCS; var26++) {
                  if (this.v(this.aCS - 1, var17, var26)) {
                     int var30 = var17 + 1;
                     if (var30 < this.aCR && var1.v(0, var30, var26)) {
                        HPAGraphNode var36 = this.u(this.aCS - 1, var17, var26);
                        HPAGraphNode var43 = var1.u(0, var30, var26);
                        var36.a(this.level, var43, HPAGraphEdge$EdgeType.INTER, aDd);
                     }

                     int var37 = var17 - 1;
                     if (var37 >= 0 && var1.v(0, var37, var26)) {
                        HPAGraphNode var44 = this.u(this.aCS - 1, var17, var26);
                        HPAGraphNode var47 = var1.u(0, var37, var26);
                        var44.a(this.level, var47, HPAGraphEdge$EdgeType.INTER, aDd);
                     }
                  }
               }
            }
            break;
         case NORTH:
            for (int var14 = 0; var14 < this.aCR; var14++) {
               for (int var23 = 0; var23 < this.aCS; var23++) {
                  if (this.v(var23, var14, this.aCS - 1) && var1.v(var23, var14, 0)) {
                     if (var3 == null) {
                        var3 = new HPAEntrance();
                        var3.aDq = var3.aDp = var14;
                        var3.auh = var3.auj = this.aCS - 1;
                        var3.aug = var23;
                     }

                     var3.aui = var23;
                  } else if (var3 != null) {
                     this.a(var1, var3, var3.aug, var3.aui, var3.aDq, var3.aDp, 0, 0);
                     var3 = null;
                  }
               }

               if (var3 != null) {
                  this.a(var1, var3, var3.aug, var3.aui, var3.aDq, var3.aDp, 0, 0);
                  var3 = null;
               }
            }

            for (int var15 = 0; var15 < this.aCR; var15++) {
               for (int var24 = 0; var24 < this.aCS; var24++) {
                  if (this.v(var24, var15, this.aCS - 1)) {
                     int var29 = var15 + 1;
                     if (var29 < this.aCR && var1.v(var24, var29, 0)) {
                        HPAGraphNode var34 = this.u(var24, var15, this.aCS - 1);
                        HPAGraphNode var41 = var1.u(var24, var29, 0);
                        var34.a(this.level, var41, HPAGraphEdge$EdgeType.INTER, aDd);
                     }

                     int var35 = var15 - 1;
                     if (var35 >= 0 && var1.v(var24, var35, 0)) {
                        HPAGraphNode var42 = this.u(var24, var15, this.aCS - 1);
                        HPAGraphNode var46 = var1.u(var24, var35, 0);
                        var42.a(this.level, var46, HPAGraphEdge$EdgeType.INTER, aDd);
                     }
                  }
               }
            }
            break;
         case SOUTH:
            for (int var12 = 0; var12 < this.aCR; var12++) {
               for (int var21 = 0; var21 < this.aCS; var21++) {
                  if (this.v(var21, var12, 0) && var1.v(var21, var12, this.aCS - 1)) {
                     if (var3 == null) {
                        var3 = new HPAEntrance();
                        var3.aDq = var3.aDp = var12;
                        var3.auh = var3.auj = 0;
                        var3.aug = var21;
                     }

                     var3.aui = var21;
                  } else if (var3 != null) {
                     this.a(var1, var3, var3.aug, var3.aui, var3.aDq, var3.aDp, this.aCS - 1, this.aCS - 1);
                     var3 = null;
                  }
               }

               if (var3 != null) {
                  this.a(var1, var3, var3.aug, var3.aui, var3.aDq, var3.aDp, this.aCS - 1, this.aCS - 1);
                  var3 = null;
               }
            }

            for (int var13 = 0; var13 < this.aCR; var13++) {
               for (int var22 = 0; var22 < this.aCS; var22++) {
                  if (this.v(var22, var13, 0)) {
                     int var28 = var13 + 1;
                     if (var28 < this.aCR && var1.v(var22, var28, this.aCS - 1)) {
                        HPAGraphNode var32 = this.u(var22, var13, 0);
                        HPAGraphNode var39 = var1.u(var22, var28, this.aCS - 1);
                        var32.a(this.level, var39, HPAGraphEdge$EdgeType.INTER, aDd);
                     }

                     int var33 = var13 - 1;
                     if (var33 >= 0 && var1.v(var22, var33, this.aCS - 1)) {
                        HPAGraphNode var40 = this.u(var22, var13, 0);
                        HPAGraphNode var45 = var1.u(var22, var33, this.aCS - 1);
                        var40.a(this.level, var45, HPAGraphEdge$EdgeType.INTER, aDd);
                     }
                  }
               }
            }
            break;
         case UP:
            for (int var11 = 0; var11 < this.aCS; var11++) {
               for (int var20 = 0; var20 < this.aCS; var20++) {
                  if (this.v(var11, this.aCR - 1, var20) && var1.v(var11, 0, var20)) {
                     if (var3 == null) {
                        var3 = new HPAEntrance();
                        var3.aDq = var3.aDp = this.aCR - 1;
                        var3.aug = var11;
                        var3.auh = var20;
                     }

                     var3.aui = var11;
                     var3.auj = var20;
                  } else if (var3 != null) {
                     this.a(var1, var3, var3.aug, var3.aui, 0, 0, var3.auh, var3.auj);
                     var3 = null;
                  }
               }
            }

            if (var3 != null) {
               this.a(var1, var3, var3.aug, var3.aui, 0, 0, var3.auh, var3.auj);
            }
            break;
         case WEST:
            for (int var4 = 0; var4 < this.aCR; var4++) {
               for (int var5 = 0; var5 < this.aCS; var5++) {
                  if (this.v(0, var4, var5) && var1.v(this.aCS - 1, var4, var5)) {
                     if (var3 == null) {
                        var3 = new HPAEntrance();
                        var3.aDq = var3.aDp = var4;
                        var3.aug = var3.aui = 0;
                        var3.auh = var5;
                     }

                     var3.auj = var5;
                  } else if (var3 != null) {
                     this.a(var1, var3, this.aCS - 1, this.aCS - 1, var3.aDq, var3.aDp, var3.auh, var3.auj);
                     var3 = null;
                  }
               }

               if (var3 != null) {
                  this.a(var1, var3, this.aCS - 1, this.aCS - 1, var3.aDq, var3.aDp, var3.auh, var3.auj);
                  var3 = null;
               }
            }

            for (int var10 = 0; var10 < this.aCR; var10++) {
               for (int var19 = 0; var19 < this.aCS; var19++) {
                  if (this.v(0, var10, var19)) {
                     int var6 = var10 + 1;
                     if (var6 < this.aCR && var1.v(this.aCS - 1, var6, var19)) {
                        HPAGraphNode var7 = this.u(0, var10, var19);
                        HPAGraphNode var8 = var1.u(this.aCS - 1, var6, var19);
                        var7.a(this.level, var8, HPAGraphEdge$EdgeType.INTER, aDd);
                     }

                     int var31 = var10 - 1;
                     if (var31 >= 0 && var1.v(this.aCS - 1, var31, var19)) {
                        HPAGraphNode var38 = this.u(0, var10, var19);
                        HPAGraphNode var9 = var1.u(this.aCS - 1, var31, var19);
                        var38.a(this.level, var9, HPAGraphEdge$EdgeType.INTER, aDd);
                     }
                  }
               }
            }
      }
   }

   public void a(HPACluster var1, int var2, int var3, float var4) {
      int var5 = var2 > 0 ? this.aCS - 1 : 0;
      int var6 = var3 > 0 ? this.aCS - 1 : 0;
      int var7 = var2 > 0 ? 0 : var1.aCS - 1;
      int var8 = var3 > 0 ? 0 : var1.aCS - 1;

      for (int var9 = 0; var9 < this.aCR; var9++) {
         if (this.v(var5, var9, var6) && var1.v(var7, var9, var8)) {
            HPAGraphNode var10 = this.u(var5, var9, var6);
            HPAGraphNode var11 = var1.u(var7, var9, var8);
            var10.a(this.level, var11, HPAGraphEdge$EdgeType.INTER, var4);
         }
      }
   }

   private void a(HPACluster var1, HPAEntrance var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      HPAGraphNode[] var9 = this.a(var2);
      HPAEntrance var10 = new HPAEntrance();
      var10.aug = var3;
      var10.aui = var4;
      var10.aDq = var5;
      var10.aDp = var6;
      var10.auh = var7;
      var10.auj = var8;
      HPAGraphNode[] var11 = var1.a(var10);

      for (int var12 = 0; var12 < var9.length; var12++) {
         var9[var12].a(this.level, var11[var12], HPAGraphEdge$EdgeType.INTER, 1.0F);
      }
   }

   public void mJ() {
      for (int var1 = 0; var1 < this.aCY.size(); var1++) {
         HPAGraphNode var2 = this.aCY.get(var1);
         Long2ObjectOpenHashMap var3 = new Long2ObjectOpenHashMap();

         for (int var4 = var1 + 1; var4 < this.aCY.size(); var4++) {
            HPAGraphNode var5 = this.aCY.get(var4);
            HPAGraphNode var6 = (HPAGraphNode)var3.put(w(var5.aEk, var5.aEl, var5.aEm), var5);
            if (var6 != null) {
               throw new IllegalStateException();
            }
         }

         if (!var3.isEmpty()) {
            this.a(var2, var3);
         }
      }

      this.aCX = true;
   }

   private void a(HPAGraphNode var1, Long2ObjectOpenHashMap<HPAGraphNode> var2) {
      Long2FloatOpenHashMap var3 = new Long2FloatOpenHashMap();
      var3.defaultReturnValue(Float.POSITIVE_INFINITY);
      PriorityQueue var4 = new PriorityQueue();
      long var5 = w(var1.aEk, var1.aEl, var1.aEm);
      var3.put(var5, 0.0F);
      var4.add(new HPACluster$IntraFrontierNode(var1.aEk, var1.aEl, var1.aEm, 0.0F));

      while (!var4.isEmpty() && !var2.isEmpty()) {
         HPACluster$IntraFrontierNode var7 = (HPACluster$IntraFrontierNode)var4.poll();
         long var8 = w(var7.aDm, var7.aDn, var7.aDo);
         if (!(var7.aDl > var3.get(var8))) {
            HPAGraphNode var10 = (HPAGraphNode)var2.remove(var8);
            if (var10 != null) {
               var1.a(this.level, var10, HPAGraphEdge$EdgeType.INTRA, var7.aDl);
               if (var2.isEmpty()) {
                  break;
               }
            }

            for (int var11 = 0; var11 < aDc.length; var11++) {
               int var12 = var7.aDm + aDc[var11][0];
               int var13 = var7.aDn + aDc[var11][1];
               int var14 = var7.aDo + aDc[var11][2];
               if (var12 >= this.aCT
                  && var12 < this.aCT + this.aCS
                  && var13 >= this.aCU
                  && var13 < this.aCU + this.aCR
                  && var14 >= this.aCV
                  && var14 < this.aCV + this.aCS
                  && this.v(var12 - this.aCT, var13 - this.aCU, var14 - this.aCV)) {
                  float var15 = var7.aDl + aDb[var11];
                  long var16 = w(var12, var13, var14);
                  if (!(var15 >= var3.get(var16))) {
                     var3.put(var16, var15);
                     var4.add(new HPACluster$IntraFrontierNode(var12, var13, var14, var15));
                  }
               }
            }
         }
      }
   }

   private void b(HPAGraphNode var1, Long2ObjectOpenHashMap<HPAGraphNode> var2) {
      Long2FloatOpenHashMap var3 = new Long2FloatOpenHashMap();
      var3.defaultReturnValue(Float.POSITIVE_INFINITY);
      PriorityQueue var4 = new PriorityQueue();
      long var5 = w(var1.aEk, var1.aEl, var1.aEm);
      var3.put(var5, 0.0F);
      var4.add(new HPACluster$GraphFrontierNode(var1, 0.0F));

      while (!var4.isEmpty() && !var2.isEmpty()) {
         HPACluster$GraphFrontierNode var7 = (HPACluster$GraphFrontierNode)var4.poll();
         long var8 = w(var7.aDk.aEk, var7.aDk.aEl, var7.aDk.aEm);
         if (!(var7.aDj > var3.get(var8))) {
            HPAGraphNode var10 = (HPAGraphNode)var2.remove(var8);
            if (var10 != null) {
               var1.a(this.level, var10, HPAGraphEdge$EdgeType.INTRA, var7.aDj);
               if (var2.isEmpty()) {
                  break;
               }
            }

            for (HPAGraphEdge var12 : var7.aDk.M(this.level - 1)) {
               long var13 = w(var12.aEg.aEk, var12.aEg.aEl, var12.aEg.aEm);
               float var15 = var7.aDj + var12.aEi;
               if (!(var15 >= var3.get(var13))) {
                  var3.put(var13, var15);
                  var4.add(new HPACluster$GraphFrontierNode(var12.aEg, var15));
               }
            }
         }
      }
   }

   public boolean a(HPACluster var1) {
      return this.aCT + this.aCS > var1.aCT
         && this.aCU + this.aCR > var1.aCU
         && this.aCV + this.aCS > var1.aCV
         && var1.aCT >= this.aCT
         && var1.aCU >= this.aCU
         && var1.aCV >= this.aCV;
   }

   public boolean t(int var1, int var2, int var3) {
      return var1 >= this.aCT && var1 < this.aCT + this.aCS && var2 >= this.aCU && var2 < this.aCU + this.aCR && var3 >= this.aCV && var3 < this.aCV + this.aCS;
   }

   private HPAGraphNode u(int var1, int var2, int var3) {
      long var4 = w(this.aCT + var1, this.aCU + var2, this.aCV + var3);
      HPAGraphNode var6 = (HPAGraphNode)this.aCZ.get(var4);
      if (var6 != null) {
         return var6;
      } else {
         HPAGraphNode var7 = new HPAGraphNode(this.aCT + var1, this.aCU + var2, this.aCV + var3);
         this.a(var7);
         if (this.aCX) {
            Long2ObjectOpenHashMap var8 = new Long2ObjectOpenHashMap();

            for (HPAGraphNode var10 : this.aCY) {
               if (var10 != var7) {
                  HPAGraphNode var11 = (HPAGraphNode)var8.put(w(var10.aEk, var10.aEl, var10.aEm), var10);
                  if (var11 != null) {
                     throw new IllegalStateException();
                  }
               }
            }

            if (!var8.isEmpty()) {
               this.a(var7, var8);
            }
         }

         return var7;
      }
   }

   public boolean mK() {
      for (int var1 = 0; var1 < this.aCS; var1++) {
         for (int var2 = 0; var2 < this.aCR; var2++) {
            for (int var3 = 0; var3 < this.aCS; var3++) {
               if (this.v(var1, var2, var3)) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public void b(HPAGraphNode var1) {
      this.a(var1);
      Long2ObjectOpenHashMap var2 = new Long2ObjectOpenHashMap();

      for (HPAGraphNode var4 : this.aCY) {
         if (var4 != var1) {
            HPAGraphNode var5 = (HPAGraphNode)var2.put(w(var4.aEk, var4.aEl, var4.aEm), var4);
            if (var5 != null) {
               throw new IllegalStateException();
            }
         }
      }

      if (!var2.isEmpty()) {
         this.a(var1, var2);
      }
   }

   private boolean v(int var1, int var2, int var3) {
      int var4 = (var2 * this.aCS + var3) * this.aCS + var1;
      byte var5 = this.aDa[var4];
      if (var5 == -1) {
         var5 = (byte)(this.aCW.x(this.aCT + var1, this.aCU + var2, this.aCV + var3) ? 1 : 0);
         this.aDa[var4] = var5;
      }

      return var5 == 1;
   }

   public void a(HPAGraphNode... var1) {
      for (HPAGraphNode var5 : var1) {
         List var6 = var5.aEj;

         for (int var7 = 0; var7 < var6.size(); var7++) {
            List var8 = (List)var6.get(var7);

            for (HPAGraphEdge var10 : var8) {
               if (var7 < var10.aEg.aEj.size()) {
                  var10.aEg.aEj.get(var7).removeIf(var1x -> var1x.aEg == var5);
               }
            }

            var8.clear();
         }

         this.c(var5);
      }
   }

   private void c(HPAGraphNode var1) {
      this.aCY.remove(var1);
      this.aCZ.remove(w(var1.aEk, var1.aEl, var1.aEm));
   }

   @Override
   public String toString() {
      return aDe
         + this.level
         + aDf
         + this.aCT
         + aDg
         + this.aCU
         + aDg
         + this.aCV
         + aDh
         + (this.aCT + this.aCS - 1)
         + aDg
         + (this.aCU + this.aCR - 1)
         + aDg
         + (this.aCV + this.aCS - 1)
         + aDi;
   }

   private static long w(int var0, int var1, int var2) {
      return (var0 & 67108863L) << 34 | (var2 & 67108863L) << 8 | var1 & 255L;
   }

   static {
      int[][] var0 = new int[26][3];
      int var1 = 0;

      for (int var2 = -1; var2 <= 1; var2++) {
         for (int var3 = -1; var3 <= 1; var3++) {
            for (int var4 = -1; var4 <= 1; var4++) {
               if (var2 != 0 || var3 != 0 || var4 != 0) {
                  var0[var1][0] = var2;
                  var0[var1][1] = var3;
                  var0[var1][2] = var4;
                  var1++;
               }
            }
         }
      }

      aDc = var0;
      float[] var7 = new float[aDc.length];

      for (int var8 = 0; var8 < aDc.length; var8++) {
         int var9 = aDc[var8][0];
         int var5 = aDc[var8][1];
         int var6 = aDc[var8][2];
         var7[var8] = (float)Math.sqrt(var9 * var9 + var5 * var5 + var6 * var6);
      }

      aDb = var7;
   }
}
