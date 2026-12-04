package com.sheldera.practicebot.x;

import org.bukkit.block.Block;

record rC(boolean cQx, String cQy, Block cQz) {
   static rC dW(String var0) {
      return new rC(false, var0, null);
   }

   static rC a(String var0, Block var1) {
      return new rC(true, var0, var1);
   }

   public boolean Jl() {
      return this.cQx;
   }

   public String hk() {
      return this.cQy;
   }

   public Block Jk() {
      return this.cQz;
   }
}
