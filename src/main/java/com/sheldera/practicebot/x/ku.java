package com.sheldera.practicebot.x;

import com.google.common.collect.ForwardingList;
import java.util.List;
import org.bukkit.Location;

class ku extends ForwardingList<Location> {
   ku(ks var1) {
      this.bwQ = var1;
   }

   public void a(int var1, Location var2) {
      super.add(var1, var2);
      this.bwQ.sq();
   }

   public boolean v(Location var1) {
      boolean var2 = super.add(var1);
      this.bwQ.sq();
      return var2;
   }

   protected List<Location> st() {
      return this.bwQ.regionCentres;
   }

   public Location aN(int var1) {
      Location var2 = (Location)super.remove(var1);
      this.bwQ.sq();
      return var2;
   }

   public Location b(int var1, Location var2) {
      Location var3 = (Location)super.set(var1, var2);
      this.bwQ.sq();
      return var3;
   }
}
