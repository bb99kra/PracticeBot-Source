package nexus.libs.megavex.scoreboardlibrary.implementation.sidebar;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import nexus.libs.megavex.scoreboardlibrary.implementation.ScoreboardLibraryImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.commons.LocaleProvider;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.line.LocaleLineHandler;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PlayerDependantLocaleSidebar extends AbstractSidebar {
   private final Map<Player, LocaleLineHandler> playerMap = new HashMap<>();
   private final Map<Locale, LocaleLineHandler> localeMap = new HashMap<>();

   public PlayerDependantLocaleSidebar(@NotNull ScoreboardLibraryImpl var1, int var2, @NotNull String var3) {
      super(var1, var2, var3);
   }

   @Nullable
   @Override
   public Locale locale() {
      return null;
   }

   @NotNull
   @Override
   protected Set<Player> internalPlayers() {
      return this.playerMap.keySet();
   }

   @Override
   protected void forEachLineHandler(@NotNull Consumer<LocaleLineHandler> var1) {
      if (this.localeMap != null) {
         for (LocaleLineHandler var3 : this.localeMap.values()) {
            var1.accept(var3);
         }
      }
   }

   @Nullable
   @Override
   protected LocaleLineHandler addPlayer0(@NotNull Player var1) {
      LocaleLineHandler var2 = this.playerMap.get(var1);
      if (var2 != null) {
         return null;
      } else {
         Locale var3 = LocaleProvider.locale(var1);
         var2 = this.localeMap.get(var3);
         if (var2 != null) {
            this.playerMap.put(var1, var2);
            return var2;
         } else {
            var2 = new LocaleLineHandler(this, var3);
            this.localeMap.put(var3, var2);
            this.playerMap.put(var1, var2);
            return var2;
         }
      }
   }

   @Nullable
   @Override
   protected LocaleLineHandler removePlayer0(@NotNull Player var1) {
      if (this.playerMap == null) {
         return null;
      } else {
         LocaleLineHandler var2 = this.playerMap.remove(var1);
         if (var2 == null) {
            return null;
         } else {
            if (!var2.hasPlayers() && this.localeMap != null) {
               this.localeMap.remove(var2.locale());
            }

            return var2;
         }
      }
   }
}
