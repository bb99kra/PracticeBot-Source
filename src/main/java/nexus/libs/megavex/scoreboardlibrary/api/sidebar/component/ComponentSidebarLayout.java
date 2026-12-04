package nexus.libs.megavex.scoreboardlibrary.api.sidebar.component;

import com.google.common.base.Preconditions;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.megavex.scoreboardlibrary.api.sidebar.Sidebar;
import org.jetbrains.annotations.NotNull;

public final class ComponentSidebarLayout {
   private final SidebarComponent titleComponent;
   private final SidebarComponent linesComponent;

   public ComponentSidebarLayout(@NotNull SidebarComponent var1, @NotNull SidebarComponent var2) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      this.titleComponent = var1;
      this.linesComponent = var2;
   }

   @NotNull
   public SidebarComponent titleComponent() {
      return this.titleComponent;
   }

   @NotNull
   public SidebarComponent linesComponent() {
      return this.linesComponent;
   }

   public void apply(@NotNull Sidebar var1) {
      Preconditions.checkNotNull(var1);
      ComponentSidebarLayout$SidebarTitleDrawable var2 = new ComponentSidebarLayout$SidebarTitleDrawable(null);
      this.titleComponent.draw(var2);
      var1.title(
         (ComponentLike)(ComponentSidebarLayout$SidebarTitleDrawable.access$100(var2) == null
            ? Component.empty()
            : ComponentSidebarLayout$SidebarTitleDrawable.access$100(var2))
      );
      ComponentSidebarLayout$SidebarLineDrawable var3 = new ComponentSidebarLayout$SidebarLineDrawable(var1);
      this.linesComponent.draw(var3);

      for (int var4 = ComponentSidebarLayout$SidebarLineDrawable.access$200(var3); var4 < 15; var4++) {
         var1.line(var4, null);
      }
   }
}
