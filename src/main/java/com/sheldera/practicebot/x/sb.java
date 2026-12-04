package com.sheldera.practicebot.x;

import org.bukkit.Location;
import org.bukkit.block.Block;

public record sb(Block cUx, Block cUy, Location cUz, double cUA, double cUB, double cUC, boolean cUD, boolean cUE, boolean cUF, boolean cUG, boolean cUH) {
   public boolean Kj() {
      return this.cUG && this.cUx != null;
   }

   public Location Kk() {
      return this.cUx.getLocation().add(0.5, 0.5, 0.5);
   }

   public Block Kl() {
      return this.cUx;
   }

   public Block Km() {
      return this.cUy;
   }

   public Location Kn() {
      return this.cUz;
   }

   public double Jr() {
      return this.cUA;
   }

   public double Js() {
      return this.cUB;
   }

   public double Dk() {
      return this.cUC;
   }

   public boolean Ko() {
      return this.cUD;
   }

   public boolean Kp() {
      return this.cUE;
   }

   public boolean Kq() {
      return this.cUF;
   }

   public boolean Kr() {
      return this.cUG;
   }

   public boolean Ks() {
      return this.cUH;
   }
}
