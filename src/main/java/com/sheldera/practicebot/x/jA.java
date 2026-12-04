package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.util.SpigotUtil;
import nexus.libs.megavex.scoreboardlibrary.api.ScoreboardLibrary;
import nexus.libs.megavex.scoreboardlibrary.api.exception.NoPacketAdapterAvailableException;
import nexus.libs.megavex.scoreboardlibrary.api.noop.NoopScoreboardLibrary;
import nexus.libs.megavex.scoreboardlibrary.api.team.TeamManager;
import nexus.libs.megavex.scoreboardlibrary.implementation.ScoreboardLibraryImpl;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public class jA implements jB {
   private ScoreboardLibrary bst;
   private final TeamManager bsu;

   public jA(Plugin var1) {
      try {
         this.bst = new ScoreboardLibraryImpl(var1);
      } catch (NoPacketAdapterAvailableException var3) {
         this.bst = new NoopScoreboardLibrary();
      }

      this.bsu = this.bst.createTeamManager();
   }

   @Override
   public void addPlayer(Player var1) {
      this.bsu.addPlayer(var1);
   }

   @Override
   public void close() {
      this.bst.close();
   }

   @Override
   public jp rl() {
      return (jp)(SpigotUtil.oF() ? new jy(this.bsu) : new jv());
   }

   @Override
   public void removePlayer(Player var1) {
      this.bsu.removePlayer(var1);
   }
}
