package com.sheldera.nexusnpc.api.util;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.trait.Owner;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.BlockCommandSender;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.server.PluginDisableEvent;

public class Placeholders implements Listener {
   private static final Pattern aLL = Pattern.compile(Placeholders.aMe);
   private static Boolean aLM = null;
   private static final List<Placeholders$PlaceholderProvider> aLN = new ArrayList<>();
   private static final Pattern aLO = Pattern.compile(Placeholders.aMf);
   private static final Collection<String> aLP = ImmutableSet.of(Placeholders.aMg);
   private static final Collection<String> aLQ = ImmutableSet.of(Placeholders.aMh, Placeholders.aMi, Placeholders.aMj);

   private static boolean oD() {
      if (aLM == null) {
         try {
            Class.forName(aLR);
            aLM = true;
         } catch (ClassNotFoundException var1) {
            aLM = false;
         }
      }

      return aLM;
   }

   public static boolean T(String var0) {
      try {
         if (oD() && PlaceholderAPI.containsPlaceholders(var0)) {
            return true;
         }
      } catch (Throwable var2) {
         var2.printStackTrace();
      }

      return aLO.matcher(var0).find();
   }

   private static String a(Location var0, String var1, Entity var2) {
      if (var1.charAt(0) != '<') {
         var1 = '<' + var1 + '>';
      }

      switch (var1) {
         case aLS:
         case aLT:
            Object var5 = var1.equals(aLS) ? Bukkit.getServer().getOnlinePlayers() : var0.getWorld().getPlayers();
            Player var6 = (Player)Iterables.get((Iterable)var5, new Random().nextInt(var5.size()), null);
            if (var6 != null) {
               return var6.getName();
            }
            break;
         case aLU:
         case aLV:
            ArrayList var7 = Lists.newArrayList(NexusCoreAPI.il());
            if (var7.size() > 0) {
               NPC var16 = (NPC)var7.get(new Random().nextInt(var7.size()));
               return var1.equals(aLU) ? var16.mX() : Integer.toString(var16.mY());
            }
            break;
         case aLW:
            Optional var8 = var0.getWorld()
               .getNearbyEntities(var0, 25.0, 25.0, 25.0)
               .stream()
               .map(NexusCoreAPI.il()::e)
               .filter(var1x -> var1x != null && var1x.jw() != var2)
               .min((var1x, var2x) -> Double.compare(var1x.jw().getLocation().distanceSquared(var0), var2x.jw().getLocation().distanceSquared(var0)));
            if (var8.isPresent()) {
               return Integer.toString(((NPC)var8.get()).mY());
            }
            break;
         case aLX:
            double var9 = Double.MAX_VALUE;
            Player var11 = null;

            for (Player var13 : NexusCoreAPI.ii().b(var0, 25.0)) {
               if (var13 != var2 && !NexusCoreAPI.il().f(var13)) {
                  double var14 = var13.getLocation().distanceSquared(var0);
                  if (!(var14 > var9)) {
                     var9 = var14;
                     var11 = var13;
                  }
               }
            }

            if (var11 != null) {
               return var11.getName();
            }
            break;
         case aLY:
            return var0.getWorld().getName();
      }

      return "";
   }

   @EventHandler
   private static void onNexusDisable(PluginDisableEvent var0) {
      if (var0.getPlugin().getName().equals(aLZ)) {
         aLN.clear();
      }
   }

   public static void a(Pattern var0, Placeholders$PlaceholderFunction var1) {
      if (var0.pattern().charAt(0) != '<') {
         var0 = Pattern.compile('<' + var0.pattern() + '>', var0.flags());
      }

      aLN.add(new Placeholders$PlaceholderProvider(var0, var1));
   }

   public static String a(String var0, CommandSender var1, NPC var2) {
      return a(var0, var1, var2, false);
   }

   private static String a(String var0, CommandSender var1, NPC var2, boolean var3) {
      var0 = a(
         var0,
         var1 instanceof OfflinePlayer ? (OfflinePlayer)var1 : (var1 instanceof BlockCommandSender ? NexusCoreAPI.ij().a((BlockCommandSender)var1) : null)
      );
      if (var2 != null && var0 != null) {
         StringBuffer var4 = new StringBuffer();
         Matcher var5 = aLL.matcher(var0);

         while (var5.find()) {
            String var6 = "";
            String var7 = var5.group(1);

            var6 = switch (var7) {
               case aMa -> var2.iE().toString();
               case aMb -> Integer.toString(var2.mY());
               case aMc -> var3 ? var0 : var2.mX();
               case aMd -> var2.l(Owner.class).getOwner();
               default -> a(var2.jw().getLocation(), var7, var2.jw());
            };
            var5.appendReplacement(var4, "");
            var4.append(var6);
         }

         var5.appendTail(var4);

         for (Placeholders$PlaceholderProvider var14 : aLN) {
            var5 = var14.aMl.matcher(var4.toString());
            var4 = new StringBuffer();

            while (var5.find()) {
               String var8 = var5.group().substring(1, var5.group().length() - 1);
               var5.appendReplacement(var4, "");
               var4.append(var14.aMk.c(var2, var1, var8));
            }

            var5.appendTail(var4);
         }

         return var4.toString();
      } else {
         return var0;
      }
   }

   public static String a(String var0, OfflinePlayer var1) {
      if (var1 != null && (var1.isOnline() || var1.hasPlayedBefore())) {
         if (var0 == null) {
            return var0;
         } else {
            StringBuffer var2 = new StringBuffer();
            Matcher var3 = aLO.matcher(var0);

            while (var3.find()) {
               String var4 = "";
               String var5 = var3.group(1);
               if (aLQ.contains(var5)) {
                  var4 = var1.getName();
               } else if (aLP.contains(var5)) {
                  var4 = var1.getUniqueId().toString();
               } else if (var1.getPlayer() != null) {
                  var4 = a(var1.getPlayer().getLocation(), var5, var1.getPlayer());
               } else {
                  var4 = var5;
               }

               var3.appendReplacement(var2, "");
               var2.append(var4);
            }

            var3.appendTail(var2);
            var0 = var2.toString();
            return b(var0, var1);
         }
      } else {
         return b(var0, var1);
      }
   }

   public static String b(String var0, CommandSender var1, NPC var2) {
      return a(var0, var1, var2, true);
   }

   private static String b(String var0, OfflinePlayer var1) {
      if (!oD()) {
         return var0;
      } else {
         try {
            return PlaceholderAPI.setPlaceholders(var1, var0);
         } catch (Throwable var3) {
            var3.printStackTrace();
            return var0;
         }
      }
   }
}
