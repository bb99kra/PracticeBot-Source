package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.exception.CommandException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.Messaging;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

public class kl implements ky {
   final Map<kq, Iterable<Vector>> bvB = new HashMap<>();
   @Persist
   boolean cachePaths = gw.DEFAULT_CACHE_WAYPOINT_PATHS.asBoolean();
   ko bvC;
   @Persist
   boolean cycle;
   NPC npc;
   @Persist
   boolean pathfind = true;
   @Persist(
      value = "points",
      nG = true,
      nH = kv.class
   )
   final List<kv> waypoints = new ArrayList<>();

   public void f(kv var1) {
      this.waypoints.add(var1);
      if (this.bvC != null) {
         this.bvC.rT();
      }
   }

   public boolean rU() {
      return this.cachePaths;
   }

   @Override
   public kw a(CommandSender var1, CommandContext var2) {
      if (var2.a('h')) {
         try {
            if (var2.kC() != null) {
               this.waypoints.add(new kv(var2.kC()));
            }
         } catch (CommandException var4) {
            Messaging.c(var1, var4.getMessage());
         }

         return null;
      } else if (var2.bz(bvD)) {
         try {
            Location var3 = var2.d0(var2.bv(bvD));
            if (var3 != null) {
               this.waypoints.add(new kv(var3));
            }
         } catch (CommandException var5) {
            Messaging.c(var1, var5.getMessage());
         }

         return null;
      } else if (var2.a('c')) {
         this.waypoints.clear();
         this.bvB.clear();
         return null;
      } else if (var2.a('l')) {
         if (this.waypoints.size() > 0) {
            this.waypoints.remove(this.waypoints.size() - 1);
         }

         return null;
      } else if (var2.a('p')) {
         this.q(!this.iH());
         return null;
      } else if (var2.a('k')) {
         this.cachePaths = !this.cachePaths;
         return null;
      } else if (var2.a('f')) {
         this.pathfind = !this.pathfind;
         return null;
      } else if (!(var1 instanceof Player)) {
         Messaging.a(var1, bvE);
         return null;
      } else {
         return new kn(this, (Player)var1);
      }
   }

   public boolean rV() {
      return this.cycle;
   }

   public kv rQ() {
      return this.bvC != null && this.bvC.bwi != null ? this.bvC.bwi : null;
   }

   @Override
   public boolean iH() {
      return this.bvC == null ? false : this.bvC.iH();
   }

   @Override
   public void load(DataKey var1) {
   }

   @Override
   public void onRemove() {
      if (this.bvC != null) {
         this.bvC.rT();
         this.npc.mW().b(this.bvC);
         this.bvC = null;
      }
   }

   @Override
   public void bx(NPC var1) {
      this.npc = var1;
      if (this.bvC == null) {
         this.bvC = new ko(this);
         var1.mW().a(this.bvC);
      }
   }

   public boolean rW() {
      return this.pathfind;
   }

   @Override
   public void save(DataKey var1) {
   }

   public void at(boolean var1) {
      this.cachePaths = var1;
      if (this.bvC != null) {
         this.bvC.rT();
      }
   }

   public void au(boolean var1) {
      this.cycle = var1;
      if (this.bvC != null) {
         this.bvC.rT();
      }
   }

   public void v(boolean var1) {
      this.pathfind = var1;
   }

   @Override
   public void q(boolean var1) {
      if (this.bvC != null) {
         this.bvC.q(var1);
      }
   }

   @Override
   public Iterable<kv> rO() {
      return new km(this);
   }
}
