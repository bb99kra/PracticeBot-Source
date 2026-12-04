package com.sheldera.nexusnpc.api.astar.pathfinder;

import java.util.Objects;
import java.util.UUID;

class AsyncChunkCache$ChunkKey {
   public final int atS;
   public final int atT;
   public final UUID uuid;

   public AsyncChunkCache$ChunkKey(UUID var1, int var2, int var3) {
      this.uuid = var1;
      this.atS = var2;
      this.atT = var3;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return !(var1 instanceof AsyncChunkCache$ChunkKey var2) ? false : this.atS == var2.atS && this.atT == var2.atT && Objects.equals(this.uuid, var2.uuid);
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.uuid, this.atS, this.atT);
   }

   @Override
   public String toString() {
      return this.uuid + atU + this.atS + atV + this.atT;
   }
}
