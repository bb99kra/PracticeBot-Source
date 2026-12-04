package com.sheldera.practicebot.x;

import org.bukkit.scoreboard.Team.OptionStatus;

public interface ju<P> {
   OptionStatus getBukkitValue();

   P getFoliaValue();

   static <E extends ju<?>> E a(E[] var0, OptionStatus var1) {
      for (ju var5 : var0) {
         if (var5.getBukkitValue() == var1) {
            return (E)var5;
         }
      }

      return (E)var0[0];
   }

   static <E extends ju<P>, P> E a(E[] var0, P var1) {
      for (ju var5 : var0) {
         if (var5.getFoliaValue().equals(var1)) {
            return (E)var5;
         }
      }

      return (E)var0[0];
   }
}
