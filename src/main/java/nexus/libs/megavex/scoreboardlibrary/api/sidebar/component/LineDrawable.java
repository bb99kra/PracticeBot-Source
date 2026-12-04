package nexus.libs.megavex.scoreboardlibrary.api.sidebar.component;

import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreFormat;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface LineDrawable {
   default void drawLine(@NotNull ComponentLike var1) {
      this.drawLine(var1, null);
   }

   void drawLine(@NotNull ComponentLike var1, @Nullable ScoreFormat var2);
}
