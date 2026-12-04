package nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.line.locale;

import java.util.Collection;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.line.GlobalLineInfo;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public interface LocaleLine {
   @NotNull
   GlobalLineInfo info();

   void value(@NotNull Component var1);

   void updateTeam();

   default void resetOldPlayer() {
   }

   void sendScore(@NotNull Collection<Player> var1);

   void show(@NotNull Collection<Player> var1);

   void hide(@NotNull Collection<Player> var1);
}
