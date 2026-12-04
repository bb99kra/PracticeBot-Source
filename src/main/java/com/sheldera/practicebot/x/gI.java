package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.astar.pathfinder.ChunkBlockSource;
import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Flag;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.command.exception.CommandException;
import com.sheldera.nexusnpc.api.command.exception.CommandUsageException;
import com.sheldera.nexusnpc.api.hpastar.HPAGraph;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.core.trait.waypoint.Waypoints;
import java.util.Iterator;
import java.util.List;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Requirements(
   kP = true,
   kQ = true
)
public class gI {
   @Command(
      km = {"waypoints", "wp"},
      kv = "add [x] [y] [z] (world) (--index idx)",
      kn = "",
      ks = {"add"},
      kr = 4,
      kq = 5,
      fO = "nexusnpc.waypoints.add"
   )
   public void c(CommandContext var1, CommandSender var2, NPC var3, @Flag(kL = {"index"}) Integer var4) {
      kx var5 = var3.l(Waypoints.class).getCurrentProvider();
      if (!(var5 instanceof kl)) {
         throw new CommandException();
      } else {
         List var6 = (List)((kl)var5).rO();
         World var7 = var1.ky() > 4 ? Bukkit.getWorld(var1.getString(4)) : var3.nr().getWorld();
         if (var7 == null) {
            throw new CommandException(beE);
         } else {
            Location var8 = new Location(var7, var1.D(1), var1.D(2), var1.D(3));
            if (var4 == null) {
               var4 = var6.size();
            }

            if (var4 <= var6.size() && var4 >= 0) {
               var6.add(var4, new kv(var8));
               Messaging.b(var2, beG, lp.x(var8), var4);
            } else {
               throw new CommandException(beF + var6.size());
            }
         }
      }
   }

   @Command(
      km = {"waypoints", "wp"},
      kv = "hpa",
      kn = "",
      ks = {"hpa"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.admin"
   )
   public void am(CommandContext var1, CommandSender var2, NPC var3) {
      if (var2.isOp()) {
         HPAGraph var4 = new HPAGraph(new ChunkBlockSource(var3.nr(), 16.0F), var3.nr().getBlockX(), var3.nr().getBlockY(), var3.nr().getBlockZ());
         var4.ab(var3.nr().getBlockX(), var3.nr().getBlockZ());
         System.out.println(var4.b(var3.nr(), ((Player)var2).getLocation()));
      }
   }

   @Command(
      km = {"waypoints", "wp"},
      kv = "provider [provider name]",
      kn = "",
      ks = {"provider"},
      kr = 1,
      kq = 2,
      fO = "nexusnpc.waypoints.provider"
   )
   public void an(CommandContext var1, CommandSender var2, NPC var3) {
      Waypoints var4 = var3.l(Waypoints.class);
      if (var1.ky() == 1) {
         Messaging.b(var2, beH, var4.getCurrentProviderName());
         var4.describeProviders(var2);
      } else {
         if (var2 instanceof Player && gR.r((Player)var2)) {
            gR.s((Player)var2);
         }

         boolean var5 = var4.setWaypointProvider(var1.getString(1));
         if (!var5) {
            throw new CommandException(beI);
         } else {
            Messaging.b(var2, beJ, var1.getString(1));
         }
      }
   }

   @Command(
      km = {"waypoints", "wp"},
      kv = "remove (x y z world) (--index idx)",
      kn = "",
      ks = {"remove"},
      kr = 1,
      kq = 5,
      fO = "nexusnpc.waypoints.remove"
   )
   public void d(CommandContext var1, CommandSender var2, NPC var3, @Flag(kL = {"index"}) Integer var4) {
      kx var5 = var3.l(Waypoints.class).getCurrentProvider();
      if (!(var5 instanceof kl)) {
         throw new CommandException();
      } else {
         List var6 = (List)((kl)var5).rO();
         if (var4 != null && var4 >= 0 && var4 < var6.size()) {
            var6.remove(var4.intValue());
            Messaging.b(var2, beK, var4);
         } else {
            if (var1.ky() < 4) {
               throw new CommandUsageException();
            }

            World var7 = var1.ky() > 4 ? Bukkit.getWorld(var1.getString(4)) : var3.nr().getWorld();
            if (var7 == null) {
               throw new CommandException(beE);
            }

            Location var8 = new Location(var7, var1.D(1), var1.D(2), var1.D(3));
            Iterator var9 = var6.iterator();

            while (var9.hasNext()) {
               kv var10 = (kv)var9.next();
               if (var10.getLocation().equals(var8)) {
                  var9.remove();
               }
            }

            Messaging.b(var2, beK, lp.x(var8));
         }
      }
   }
}
