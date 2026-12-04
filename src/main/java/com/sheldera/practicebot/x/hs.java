package com.sheldera.practicebot.x;

import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.ai.AbstractPathStrategy;
import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.nexusnpc.api.ai.TargetType;
import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.ArrayList;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

public class hs extends AbstractPathStrategy {
   private final Entity bio;
   private final ht navigator;
   private final NavigatorParameters bip;
   private final Location biq;

   hs(NPC var1, Iterable<Vector> var2, NavigatorParameters var3) {
      super(TargetType.LOCATION);
      ArrayList var4 = Lists.newArrayList(var2);
      this.biq = ((Vector)var4.get(var4.size() - 1)).toLocation(var1.nr().getWorld());
      this.bip = var3;
      this.bio = var1.jw();
      this.navigator = lc.getTargetNavigator(var1.jw(), var4, var3);
   }

   hs(NPC var1, Location var2, NavigatorParameters var3) {
      super(TargetType.LOCATION);
      if (!MinecraftBlockExaminer.a(var2.getBlock())) {
         var2 = MinecraftBlockExaminer.b(var2, 2);
      }

      this.biq = var2;
      this.bip = var3;
      this.bio = var1.jw();
      this.navigator = lc.getTargetNavigator(this.bio, this.biq, var3);
   }

   @Override
   public Location getCurrentDestination() {
      Location var1 = lc.getDestination(this.bio);
      return var1 != null ? var1 : this.biq.clone();
   }

   @Override
   public Iterable<Vector> getPath() {
      return this.navigator.getPath();
   }

   @Override
   public Location getTargetAsLocation() {
      return this.biq;
   }

   @Override
   public TargetType getTargetType() {
      return TargetType.LOCATION;
   }

   @Override
   public void stop() {
      this.navigator.stop();
   }

   @Override
   public String toString() {
      return bir + this.biq + bis;
   }

   @Override
   public boolean update() {
      if (this.navigator.getCancelReason() != null) {
         this.setCancelReason(this.navigator.getCancelReason());
      }

      if (this.getCancelReason() != null) {
         return true;
      } else {
         boolean var1 = this.navigator.update();
         if (this.bip.a(this.bio.getLocation(), this.biq)) {
            this.stop();
            return true;
         } else if (this.navigator.getCancelReason() != null) {
            this.setCancelReason(this.navigator.getCancelReason());
            return true;
         } else {
            return var1;
         }
      }
   }
}
