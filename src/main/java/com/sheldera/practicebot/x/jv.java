package com.sheldera.practicebot.x;

import javax.annotation.Nullable;
import org.bukkit.Bukkit;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;

public class jv implements jp {
   private static Scoreboard bsn;
   private final Scoreboard bso = rk();

   @Nullable
   @Override
   public jq aV(String var1) {
      Team var2 = this.bso.getTeam(var1);
      return var2 != null ? new jx(var2) : null;
   }

   @Override
   public void aW(String var1) {
      Team var2 = this.bso.getTeam(var1);
      if (var2 != null) {
         var2.unregister();
      }
   }

   @Override
   public jq aX(String var1) {
      return new jx(this.bso.registerNewTeam(var1));
   }

   private static Scoreboard rk() {
      if (bsn == null) {
         bsn = Bukkit.getScoreboardManager().getNewScoreboard();
      }

      return bsn;
   }
}
