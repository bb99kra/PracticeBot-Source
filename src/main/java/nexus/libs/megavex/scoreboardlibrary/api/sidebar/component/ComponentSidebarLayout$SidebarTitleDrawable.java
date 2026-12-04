package nexus.libs.megavex.scoreboardlibrary.api.sidebar.component;

import com.google.common.base.Preconditions;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreFormat;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class ComponentSidebarLayout$SidebarTitleDrawable implements LineDrawable {
   private Component title;

   private ComponentSidebarLayout$SidebarTitleDrawable() {
   }

   @Override
   public void drawLine(@NotNull ComponentLike var1, @Nullable ScoreFormat var2) {
      Preconditions.checkNotNull(var1);
      if (this.title == null) {
         this.title = var1.asComponent();
      }
   }
}
