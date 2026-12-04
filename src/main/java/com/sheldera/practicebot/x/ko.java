package com.sheldera.practicebot.x;

import com.google.common.collect.Iterables;
import com.sheldera.nexusnpc.api.ai.Navigator;
import com.sheldera.nexusnpc.api.ai.PathStrategy;
import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import java.util.ListIterator;
import org.bukkit.Bukkit;
import org.bukkit.Location;

class ko implements Behavior {
   boolean bwg;
   private final Location bwh;
   kv bwi;
   private ListIterator<kv> bwj;
   private boolean apl;

   ko(kl var1) {
      this.bwk = var1;
      this.bwg = true;
      this.bwh = new Location(null, 0.0, 0.0, 0.0);
   }

   private void sd() {
      if (this.bwj == null) {
         this.bwj = this.sf();
      } else if (!this.bwj.hasNext()) {
         this.bwj = this.se();
      }
   }

   private Navigator jn() {
      return this.bwk.npc.jn();
   }

   private ListIterator<kv> se() {
      kr var1 = new kr(this.bwk, this.sf());
      Bukkit.getPluginManager().callEvent(var1);
      return var1.si();
   }

   private ListIterator<kv> sf() {
      if (this.bwk.cycle && this.bwg) {
         this.bwg = false;
      } else {
         this.bwg = true;
      }

      return new kp(this);
   }

   public boolean iH() {
      return this.apl;
   }

   public void rT() {
      this.bwj = this.sf();
      if (this.bwi != null && this.bwk.npc != null && this.bwk.npc.jn().isNavigating()) {
         this.bwk.npc.jn().cancelNavigation();
      }
   }

   @Override
   public void reset() {
      this.bwi = null;
   }

   @Override
   public BehaviorStatus run() {
      return !this.apl && this.jn().isNavigating() ? BehaviorStatus.RUNNING : BehaviorStatus.SUCCESS;
   }

   public void q(boolean var1) {
      this.apl = var1;
      if (var1 && this.bwi != null) {
         if (this.bwk.npc != null && this.bwk.npc.jn().isNavigating()) {
            this.bwk.npc.jn().cancelNavigation();
         }

         this.bwj.previous();
      }
   }

   @Override
   public boolean shouldExecute() {
      if (!this.apl && this.bwi == null && this.bwk.npc.nv() && !this.jn().isNavigating()) {
         this.sd();
         boolean var1 = this.bwj.hasNext();
         if (!var1) {
            return false;
         } else {
            kv var2 = this.bwj.next();
            Location var3 = this.bwk.npc.jw().getLocation(this.bwh);
            if (var3.getWorld() == var2.getLocation().getWorld() && !this.bwk.npc.jn().iK().a(var3, var2.getLocation())) {
               this.bwi = var2;
               if (this.bwk.cachePaths) {
                  kq var4 = new kq(var3, this.bwi);
                  Iterable var5 = this.bwk.bvB.get(var4);
                  if (var5 != null) {
                     if (Iterables.size(var5) != 0 && var4.a(var3.getWorld(), var5)) {
                        this.jn().a(var5);
                     } else {
                        this.bwk.bvB.remove(var4);
                     }
                  }
               }

               if (!this.jn().isNavigating()) {
                  if (this.bwk.pathfind) {
                     this.jn().d(lp.g(this.bwi.getLocation().getBlock()));
                  } else {
                     this.jn().setTarget(lp.g(this.bwi.getLocation().getBlock()));
                  }
               }

               PathStrategy var6 = this.jn().iL();
               this.jn().iK().a(var3x -> {
                  kv var4x = this.bwi;
                  if (var3x == null && var4x != null) {
                     var4x.by(this.bwk.npc);
                     if (this.bwk.cachePaths && var6 != null && var6.getPath() != null) {
                        Iterable var5x = var6.getPath();
                        if (Iterables.size(var5x) > 0) {
                           this.bwk.bvB.put(new kq(var3, var4x), var5x);
                        }
                     }
                  }
               });
               return true;
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }
}
