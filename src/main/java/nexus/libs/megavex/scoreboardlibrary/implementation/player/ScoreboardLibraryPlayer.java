package nexus.libs.megavex.scoreboardlibrary.implementation.player;

import java.util.UUID;
import nexus.libs.megavex.scoreboardlibrary.implementation.objective.ObjectiveManagerImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.AbstractSidebar;
import nexus.libs.megavex.scoreboardlibrary.implementation.team.TeamManagerImpl;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public final class ScoreboardLibraryPlayer {
   private final DisplayableQueue<TeamManagerImpl> teamManagerQueue;
   private final DisplayableQueue<ObjectiveManagerImpl> objectiveManagerQueue;
   private final DisplayableQueue<AbstractSidebar> sidebarQueue;

   public ScoreboardLibraryPlayer(@NotNull Player var1) {
      UUID var2 = var1.getUniqueId();
      this.teamManagerQueue = new DisplayableQueue<>(var2);
      this.objectiveManagerQueue = new DisplayableQueue<>(var2);
      this.sidebarQueue = new DisplayableQueue<>(var2);
   }

   @NotNull
   public DisplayableQueue<TeamManagerImpl> teamManagerQueue() {
      return this.teamManagerQueue;
   }

   @NotNull
   public DisplayableQueue<ObjectiveManagerImpl> objectiveManagerQueue() {
      return this.objectiveManagerQueue;
   }

   @NotNull
   public DisplayableQueue<AbstractSidebar> sidebarQueue() {
      return this.sidebarQueue;
   }
}
