package com.sheldera.nexusnpc.api.astar.pathfinder;

class CachingChunkBlockSource$ChunkCoord {
   int auD;
   int auE;

   public CachingChunkBlockSource$ChunkCoord(int var1, int var2) {
      this.auD = var1;
      this.auE = var2;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else {
         CachingChunkBlockSource$ChunkCoord var2 = (CachingChunkBlockSource$ChunkCoord)var1;
         return this.auD == var2.auD && this.auE == var2.auE;
      }
   }

   @Override
   public int hashCode() {
      return 31 * 31 * this.auD + this.auE;
   }
}
