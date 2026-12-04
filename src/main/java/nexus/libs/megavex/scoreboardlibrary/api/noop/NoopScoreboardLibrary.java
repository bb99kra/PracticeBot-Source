package nexus.libs.megavex.scoreboardlibrary.api.noop;

import java.util.Locale;
import nexus.libs.megavex.scoreboardlibrary.api.ScoreboardLibrary;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveManager;
import nexus.libs.megavex.scoreboardlibrary.api.sidebar.Sidebar;
import nexus.libs.megavex.scoreboardlibrary.api.team.TeamManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class NoopScoreboardLibrary implements ScoreboardLibrary {
   private boolean closed = false;

   @NotNull
   @Override
   public Sidebar createSidebar(int var1, @Nullable Locale var2, @NotNull String var3) {
      this.checkClosed();
      return new NoopSidebar(var1, var3, var2);
   }

   @NotNull
   @Override
   public TeamManager createTeamManager() {
      this.checkClosed();
      return new NoopTeamManager();
   }

   @NotNull
   @Override
   public ObjectiveManager createObjectiveManager() {
      this.checkClosed();
      return new NoopObjectiveManager();
   }

   @Override
   public void close() {
      this.closed = true;
   }

   @Override
   public boolean closed() {
      return this.closed;
   }

   private void checkClosed() {
      if (this.closed) {
         throw new IllegalStateException("NoopScoreboardLibrary is closed");
      }
   }
}
