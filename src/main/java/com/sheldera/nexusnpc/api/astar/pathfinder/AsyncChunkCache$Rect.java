package com.sheldera.nexusnpc.api.astar.pathfinder;

class AsyncChunkCache$Rect {
   final int aug;
   final int auh;
   final int aui;
   final int auj;

   AsyncChunkCache$Rect(int var1, int var2, int var3, int var4) {
      this.aug = var1;
      this.auh = var2;
      this.aui = var3;
      this.auj = var4;
   }

   boolean a(AsyncChunkCache$Rect var1) {
      return this.aui >= var1.aug && var1.aui >= this.aug && this.auj >= var1.auh && var1.auj >= this.auh;
   }

   @Override
   public String toString() {
      return auk + this.aug + aul + this.auh + aum + this.aui + aun + this.auj + auo;
   }
}
