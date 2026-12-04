package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.util.BoundingBox;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.data.BlockData;

public abstract class CachingChunkBlockSource<T> extends BlockSource {
   private final Map<CachingChunkBlockSource$ChunkCoord, CachingChunkBlockSource<T>.ChunkCache> aur = new HashMap<>();
   private final Object[][] aus;
   private final int aut;
   private final int auu;
   protected final World auv;
   private static boolean auw = true;
   private static boolean auxx = true;

   protected CachingChunkBlockSource(Location var1, float var2) {
      this(var1.getWorld(), var1.getBlockX(), var1.getBlockZ(), var2);
   }

   protected CachingChunkBlockSource(World var1, int var2, int var3, float var4) {
      this(var1, (int)(var2 - var4), (int)(var3 - var4), (int)(var2 + var4), (int)(var3 + var4));
   }

   protected CachingChunkBlockSource(World var1, int var2, int var3, int var4, int var5) {
      this.auv = var1;
      this.aut = var2 >> 4;
      this.auu = var3 >> 4;
      int var6 = var4 >> 4;
      int var7 = var5 >> 4;
      this.aus = new Object[var6 - this.aut + 1][var7 - this.auu + 1];

      for (int var8 = this.aut; var8 < var6; var8++) {
         for (int var9 = this.auu; var9 < var7; var9++) {
            this.aus[var8 - this.aut][var9 - this.auu] = this.v(var8, var9);
         }
      }
   }

   protected abstract BlockData a(T var1, int var2, int var3, int var4);

   @Override
   public BlockData o(int var1, int var2, int var3) {
      if (!this.B(var2)) {
         return null;
      } else {
         Object var4 = this.w(var1, var3);
         return var4 != null ? this.a((T)var4, var1, var2, var3) : this.auv.getBlockData(var1, var2, var3);
      }
   }

   protected abstract T v(int var1, int var2);

   @Override
   public BoundingBox p(int var1, int var2, int var3) {
      if (!this.B(var2)) {
         return BoundingBox.aIu;
      } else {
         Object var4 = this.w(var1, var3);
         if (var4 != null) {
            return this.b((T)var4, var1 & 15, var2, var3 & 15);
         } else {
            return !auw ? null : BoundingBox.a(this.auv.getBlockAt(var1, var2, var3).getBoundingBox());
         }
      }
   }

   protected abstract BoundingBox b(T var1, int var2, int var3, int var4);

   protected abstract int c(T var1, int var2, int var3, int var4);

   @Override
   public Material q(int var1, int var2, int var3) {
      if (!this.B(var2)) {
         return Material.AIR;
      } else {
         Object var4 = this.w(var1, var3);
         if (var4 != null) {
            return this.d((T)var4, var1, var2, var3);
         } else {
            return auxx ? this.auv.getType(var1, var2, var3) : this.auv.getBlockAt(var1, var2, var3).getType();
         }
      }
   }

   private T w(int var1, int var2) {
      int var3 = (var1 >> 4) - this.aut;
      int var4 = (var2 >> 4) - this.auu;
      if (var3 >= 0 && var3 < this.aus.length) {
         Object[] var5 = this.aus[var3];
         if (var4 >= 0 && var4 < var5.length) {
            return (T)var5[var4];
         }
      }

      CachingChunkBlockSource$ChunkCoord var7 = new CachingChunkBlockSource$ChunkCoord(var1 >> 4, var2 >> 4);
      CachingChunkBlockSource$ChunkCache var6 = this.aur.get(var7);
      if (var6 == null) {
         this.aur.put(var7, new CachingChunkBlockSource$ChunkCache(this));
      } else {
         if (var6.auC != null) {
            return var6.auC;
         }

         if (++var6.auB >= 2) {
            return var6.auC = this.v(var1 >> 4, var2 >> 4);
         }
      }

      return null;
   }

   protected abstract Material d(T var1, int var2, int var3, int var4);

   @Override
   public boolean B(int var1) {
      return SpigotUtil.a(var1, this.auv);
   }

   static {
      try {
         Class.forName(auy).getMethod(auz, int.class, int.class, int.class);
      } catch (SecurityException | ClassNotFoundException | NoSuchMethodException var2) {
         auxx = false;
      }

      try {
         Block.class.getMethod(auA);
      } catch (SecurityException | NoSuchMethodException var1) {
         auw = false;
      }
   }
}
