package com.sheldera.nexusnpc.api.npc;

import java.util.function.BiConsumer;
import org.bukkit.block.Block;
import org.bukkit.inventory.ItemStack;

public class BlockBreaker$BlockBreakerConfiguration {
   private BiConsumer<Block, ItemStack> aFb = Block::breakNaturally;
   private Runnable aFc;
   private ItemStack aFd;
   private float aFe = 1.0F;
   private double radius = 0.0;

   public BiConsumer<Block, ItemStack> ng() {
      return this.aFb;
   }

   public void a(BiConsumer<Block, ItemStack> var1) {
      this.aFb = var1;
   }

   public float nh() {
      return this.aFe;
   }

   public BlockBreaker$BlockBreakerConfiguration i(float var1) {
      this.aFe = var1;
      return this;
   }

   public Runnable ni() {
      return this.aFc;
   }

   public BlockBreaker$BlockBreakerConfiguration h(Runnable var1) {
      this.aFc = var1;
      return this;
   }

   public ItemStack nj() {
      return this.aFd;
   }

   public BlockBreaker$BlockBreakerConfiguration e(ItemStack var1) {
      this.aFd = var1;
      return this;
   }

   public double nk() {
      return this.radius;
   }

   public BlockBreaker$BlockBreakerConfiguration o(double var1) {
      this.radius = var1;
      return this;
   }
}
