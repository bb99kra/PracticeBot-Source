package com.sheldera.practicebot.x;

import java.util.concurrent.atomic.AtomicIntegerArray;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.data.Waterlogged;

public final class qr {
   private static final int cID = 0;
   private static final int cIE = 1;
   private static final int cIF = 2;
   private static final AtomicIntegerArray cIG = new AtomicIntegerArray(Material.values().length);

   private qr() {
   }

   public static boolean p(Block var0) {
      if (var0 == null) {
         return false;
      } else {
         Material var1 = var0.getType();
         return var1 == Material.WATER || var1 == Material.BUBBLE_COLUMN || a(var0, var1);
      }
   }

   public static boolean c(Block var0) {
      if (var0 == null) {
         return false;
      } else {
         Material var1 = var0.getType();
         return var1 == Material.WATER || var1 == Material.LAVA || var1 == Material.BUBBLE_COLUMN || a(var0, var1);
      }
   }

   private static boolean a(Block var0, Material var1) {
      int var2 = var1.ordinal();
      int var3 = cIG.get(var2);
      if (var3 == 1) {
         return false;
      } else if (var0.getBlockData() instanceof Waterlogged var5) {
         if (var3 == 0) {
            cIG.compareAndSet(var2, 0, 2);
         }

         return var5.isWaterlogged();
      } else {
         if (var3 == 0) {
            cIG.compareAndSet(var2, 0, 1);
         }

         return false;
      }
   }
}
