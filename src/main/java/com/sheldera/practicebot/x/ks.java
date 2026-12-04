package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.goals.WanderGoal;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.protection.managers.RegionManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;

public class ks implements kx {
   WanderGoal bwp;
   @Persist
   int delay = -1;
   NPC npc;
   @Persist
   boolean pathfind = true;
   private boolean apl;
   @Persist
   final List<Location> regionCentres = new ArrayList<>();
   private bg<Boolean> bwq = bg.n(3);
   @Persist
   private String worldguardRegion;
   private Object bwr;
   @Persist
   int xrange = 25;
   @Persist
   int yrange = 3;

   public void s(Location var1) {
      this.regionCentres.add(var1);
      this.sq();
   }

   public void m(Collection<Location> var1) {
      this.regionCentres.addAll(var1);
      this.sq();
   }

   @Override
   public kw a(CommandSender var1, CommandContext var2) {
      return new kt(this, var1);
   }

   public int sk() {
      return this.delay;
   }

   public List<Location> sl() {
      return new ku(this);
   }

   public Object sm() {
      if (this.worldguardRegion == null) {
         return null;
      } else if (this.bwr != null) {
         return this.bwr;
      } else {
         try {
            RegionManager var1 = WorldGuard.getInstance().getPlatform().getRegionContainer().get(BukkitAdapter.adapt(this.npc.nr().getWorld()));
            return this.bwr = var1.getRegion(this.worldguardRegion);
         } catch (Throwable var2) {
            var2.printStackTrace();
            return null;
         }
      }
   }

   public int sn() {
      return this.xrange;
   }

   public int so() {
      return this.yrange;
   }

   public boolean sp() {
      return this.pathfind;
   }

   @Override
   public boolean iH() {
      return this.apl;
   }

   @Override
   public void load(DataKey var1) {
      this.sq();
   }

   @Override
   public void onRemove() {
      this.bwr = null;
      if (this.bwp != null) {
         this.bwp.pause();
         this.npc.mW().b(this.bwp);
         this.bwp = null;
      }
   }

   @Override
   public void bx(NPC var1) {
      this.npc = var1;
      if (this.bwp == null) {
         this.bwp = WanderGoal.ab(var1)
            .z1(this.xrange)
            .A(this.yrange)
            .w(this.pathfind)
            .e(() -> this.regionCentres.isEmpty() ? null : this.bwq)
            .z0(this.delay)
            .f(this::sm)
            .jt();
         if (this.apl) {
            this.bwp.pause();
         }
      } else {
         var1.mW().b(this.bwp);
      }

      var1.mW().a(this.bwp);
   }

   void sq() {
      this.bwq = bg.n(3);

      for (Location var2 : this.regionCentres) {
         long[] var3 = new long[]{var2.getBlockX() - this.xrange, var2.getBlockY() - this.yrange, var2.getBlockZ() - this.xrange};
         long[] var4 = new long[]{var2.getBlockX() + this.xrange, var2.getBlockY() + this.yrange, var2.getBlockZ() + this.xrange};
         this.bwq.b(var3, var4, true);
      }
   }

   public void t(Location var1) {
      this.regionCentres.remove(var1);
      this.sq();
   }

   public void n(Collection<Location> var1) {
      this.regionCentres.removeAll(var1);
      this.sq();
   }

   @Override
   public void save(DataKey var1) {
   }

   public void setDelay(int var1) {
      this.delay = var1;
      if (this.bwp != null) {
         this.bwp.setDelay(var1);
      }
   }

   public void v(boolean var1) {
      this.pathfind = var1;
      if (this.bwp != null) {
         this.bwp.v(var1);
      }
   }

   @Override
   public void q(boolean var1) {
      this.apl = var1;
      if (this.bwp != null) {
         if (var1) {
            this.bwp.pause();
         } else {
            this.bwp.js();
         }
      }
   }

   public void bG(String var1) {
      this.worldguardRegion = var1;
      this.bwr = null;
   }

   public void s(int var1, int var2) {
      this.xrange = var1;
      this.yrange = var2;
      if (this.bwp != null) {
         this.bwp.s(var1, var2);
      }
   }
}
