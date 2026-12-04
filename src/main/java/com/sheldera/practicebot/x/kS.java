package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import java.util.Objects;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.World;

public class kS {
   public final UUID bzg;
   public final int bzh;
   public final int bzi;
   private static boolean bzj = true;

   public kS(Chunk var1) {
      this(var1.getWorld().getUID(), var1.getX(), var1.getZ());
   }

   public kS(Location var1) {
      this(var1.getWorld().getUID(), var1.getBlockX() >> 4, var1.getBlockZ() >> 4);
   }

   public kS(UUID var1, int var2, int var3) {
      this.bzh = var2;
      this.bzi = var3;
      this.bzg = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         kS var2 = (kS)var1;
         return !Objects.equals(this.bzg, var2.bzg) ? false : this.bzh == var2.bzh && this.bzi == var2.bzi;
      } else {
         return false;
      }
   }

   public Chunk sC() {
      World var1 = this.getWorld();
      return var1 != null ? var1.getChunkAt(this.bzh, this.bzi) : null;
   }

   public World getWorld() {
      return Bukkit.getWorld(this.bzg);
   }

   @Override
   public int hashCode() {
      return 31 * (31 * (31 + (this.bzg == null ? 0 : this.bzg.hashCode())) + this.bzh) + this.bzi;
   }

   public void av(boolean var1) {
      if (bzj) {
         Chunk var2 = this.sC();
         if (var2 != null) {
            NexusCoreAPI.in().i(() -> var2.setForceLoaded(var1));
         }
      }
   }

   @Override
   public String toString() {
      return bzk + this.bzh + bzl + this.bzi + bzm;
   }

   static {
      try {
         Chunk.class.getMethod(bzn, boolean.class);
      } catch (SecurityException | NoSuchMethodException var1) {
         bzj = false;
      }
   }
}
