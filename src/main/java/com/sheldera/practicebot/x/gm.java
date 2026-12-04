package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.Optional;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.OfflinePlayer;

public class gm extends PlaceholderExpansion {
   private final hd aTq;

   public gm(hd var1) {
      this.aTq = var1;
   }

   @Override
   public String getAuthor() {
      return aTr;
   }

   @Override
   public String getIdentifier() {
      return aTs;
   }

   @Override
   public String getVersion() {
      return aTt;
   }

   @Override
   public String onRequest(OfflinePlayer var1, String var2) {
      NPC var3 = var1 != null && var1.isOnline() ? this.aTq.l(var1.getPlayer()) : this.aTq.l(Bukkit.getConsoleSender());
      if (var3 == null && !var2.equals(aTu)) {
         return null;
      } else {
         switch (var2) {
            case aTv:
               return var3 == null ? "" : var3.mX();
            case aTw:
               return var3 == null ? "" : Integer.toString(var3.mY());
            case aTx:
               return var3 == null ? "" : var3.iE().toString();
            case aTu:
               if (var1 != null && var1.isOnline()) {
                  Location var6 = var1.getPlayer().getLocation();
                  Optional var7 = var1.getPlayer()
                     .getNearbyEntities(25.0, 25.0, 25.0)
                     .stream()
                     .map(NexusCoreAPI.il()::e)
                     .filter(var1x -> var1x != null && var1x.jw() != var1)
                     .min((var1x, var2x) -> Double.compare(var1x.jw().getLocation().distanceSquared(var6), var2x.jw().getLocation().distanceSquared(var6)));
                  return var7.isPresent() ? Integer.toString(((NPC)var7.get()).mY()) : "";
               }

               return null;
            default:
               return null;
         }
      }
   }

   @Override
   public boolean persist() {
      return true;
   }
}
