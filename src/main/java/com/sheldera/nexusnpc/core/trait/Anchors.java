package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.kR;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.event.EventHandler;
import org.bukkit.event.world.WorldLoadEvent;

@TraitName("anchors")
public class Anchors extends Trait {
   private final List<kR> anchors = new ArrayList<>();

   public Anchors() {
      super($e$0);
   }

   public boolean addAnchor(String var1, Location var2) {
      kR var3 = new kR(var1, var2);
      if (this.anchors.contains(var3)) {
         return false;
      } else {
         this.anchors.add(var3);
         return true;
      }
   }

   @EventHandler
   private void checkWorld(WorldLoadEvent var1) {
      for (kR var3 : this.anchors) {
         if (!var3.sA()) {
            var3.oJ();
         }
      }
   }

   public kR getAnchor(String var1) {
      for (kR var3 : this.anchors) {
         if (var3.jx().equalsIgnoreCase(var1)) {
            return var3;
         }
      }

      return null;
   }

   public List<kR> getAnchors() {
      return this.anchors;
   }

   @Override
   public void load(DataKey var1) {
      for (DataKey var3 : var1.z1($e$1).ok()) {
         String[] var4 = var3.getString("").split($e$2);

         try {
            Location var5 = new Location(
               Bukkit.getServer().getWorld(var4[1]), Double.parseDouble(var4[2]), Double.parseDouble(var4[3]), Double.parseDouble(var4[4])
            );
            this.anchors.add(new kR(var4[0], var5));
         } catch (NumberFormatException var7) {
            Messaging.a($e$3, var3.name(), var7.getMessage());
         } catch (NullPointerException var8) {
            this.anchors.add(new kR(var4[0], var3.getString("").split($e$2, 2)[1]));
         }
      }
   }

   public boolean removeAnchor(kR var1) {
      return this.anchors.remove(var1);
   }

   @Override
   public void save(DataKey var1) {
      var1.B($e$1);
      var1 = var1.z1($e$1);

      for (int var2 = 0; var2 < this.anchors.size(); var2++) {
         var1.setString(String.valueOf(var2), this.anchors.get(var2).sB());
      }
   }
}
