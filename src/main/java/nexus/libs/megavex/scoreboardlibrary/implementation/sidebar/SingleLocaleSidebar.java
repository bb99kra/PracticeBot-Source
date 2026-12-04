package nexus.libs.megavex.scoreboardlibrary.implementation.sidebar;

import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.function.Consumer;
import nexus.libs.megavex.scoreboardlibrary.implementation.ScoreboardLibraryImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.line.LocaleLineHandler;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SingleLocaleSidebar extends AbstractSidebar {
   private final Locale locale;
   private final LocaleLineHandler sidebar;
   private final Set<Player> internalPlayers = new HashSet<>(8);

   public SingleLocaleSidebar(@NotNull ScoreboardLibraryImpl var1, int var2, @NotNull String var3, @NotNull Locale var4) {
      super(var1, var2, var3);
      this.locale = var4;
      this.sidebar = new LocaleLineHandler(this, var4);
   }

   @Nullable
   @Override
   public Locale locale() {
      return this.locale;
   }

   @NotNull
   @Override
   protected Set<Player> internalPlayers() {
      return this.internalPlayers;
   }

   @Nullable
   @Override
   protected LocaleLineHandler addPlayer0(@NotNull Player var1) {
      return !this.internalPlayers.add(var1) ? null : this.sidebar;
   }

   @Nullable
   @Override
   protected LocaleLineHandler removePlayer0(@NotNull Player var1) {
      return !this.internalPlayers.remove(var1) ? null : this.sidebar;
   }

   @Override
   protected void forEachLineHandler(@NotNull Consumer<LocaleLineHandler> var1) {
      var1.accept(this.sidebar);
   }
}
