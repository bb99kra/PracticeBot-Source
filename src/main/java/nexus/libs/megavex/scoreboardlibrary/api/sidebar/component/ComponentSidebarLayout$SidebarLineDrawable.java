package nexus.libs.megavex.scoreboardlibrary.api.sidebar.component;

import com.google.common.base.Preconditions;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreFormat;
import nexus.libs.megavex.scoreboardlibrary.api.sidebar.Sidebar;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class ComponentSidebarLayout$SidebarLineDrawable implements LineDrawable {
   private final Sidebar sidebar;
   private int index = 0;

   public ComponentSidebarLayout$SidebarLineDrawable(@NotNull Sidebar var1) {
      this.sidebar = var1;
   }

   @Override
   public void drawLine(@NotNull ComponentLike var1, @Nullable ScoreFormat var2) {
      Preconditions.checkNotNull(var1);
      if (this.index < this.sidebar.maxLines()) {
         this.sidebar.line(this.index++, var1, var2);
      }
   }
}
