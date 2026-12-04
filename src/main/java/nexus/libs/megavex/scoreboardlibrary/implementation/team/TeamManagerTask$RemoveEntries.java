package nexus.libs.megavex.scoreboardlibrary.implementation.team;

import java.util.Collection;
import org.jetbrains.annotations.NotNull;

public final class TeamManagerTask$RemoveEntries extends TeamManagerTask {
   private final TeamDisplayImpl teamDisplay;
   private final Collection<String> entry;

   public TeamManagerTask$RemoveEntries(@NotNull TeamDisplayImpl var1, @NotNull Collection<String> var2) {
      this.teamDisplay = var1;
      this.entry = var2;
   }

   @NotNull
   public TeamDisplayImpl teamDisplay() {
      return this.teamDisplay;
   }

   @NotNull
   public Collection<String> entries() {
      return this.entry;
   }
}
