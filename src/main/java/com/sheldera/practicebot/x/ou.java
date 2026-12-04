package com.sheldera.practicebot.x;

import java.util.IdentityHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;

final class ou {
   final os cwH;
   final boolean cwI;
   final String cwJ;
   final Map<Scoreboard, Team> cwK = new IdentityHashMap<>();
   final Map<UUID, Integer> cwL = new ConcurrentHashMap<>();
   int cwM;

   ou(os var1, boolean var2, int var3) {
      this.cwH = var1;
      this.cwI = var2;
      this.cwJ = oq.de(var1.CX());
      this.cwM = var3;
   }
}
