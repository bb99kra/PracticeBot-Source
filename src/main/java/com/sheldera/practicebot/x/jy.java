package com.sheldera.practicebot.x;

import nexus.libs.megavex.scoreboardlibrary.api.team.ScoreboardTeam;
import nexus.libs.megavex.scoreboardlibrary.api.team.TeamManager;

public class jy implements jp {
   private final TeamManager bsq;

   public jy(TeamManager var1) {
      this.bsq = var1;
   }

   @Override
   public jq aX(String var1) {
      return new jz(this.bsq.createIfAbsent(var1));
   }

   @Override
   public jq aV(String var1) {
      ScoreboardTeam var2 = this.bsq.team(var1);
      return var2 != null ? new jz(var2) : null;
   }

   @Override
   public void aW(String var1) {
      this.bsq.removeTeam(var1);
   }
}
