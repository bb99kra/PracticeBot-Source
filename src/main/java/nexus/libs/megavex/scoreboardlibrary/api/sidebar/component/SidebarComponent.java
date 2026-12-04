package nexus.libs.megavex.scoreboardlibrary.api.sidebar.component;

import com.google.common.base.Preconditions;
import java.util.function.Supplier;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreFormat;
import nexus.libs.megavex.scoreboardlibrary.api.sidebar.component.animation.SidebarAnimation;
import org.jetbrains.annotations.NotNull;

public interface SidebarComponent {
   @NotNull
   static SidebarComponent staticLine(@NotNull ComponentLike var0) {
      Preconditions.checkNotNull(var0);
      return var1 -> var1.drawLine(var0);
   }

   @NotNull
   static SidebarComponent staticLine(@NotNull ComponentLike var0, @NotNull ScoreFormat var1) {
      Preconditions.checkNotNull(var0);
      return var2 -> var2.drawLine(var0, var1);
   }

   @NotNull
   static SidebarComponent blankLine() {
      return var0 -> var0.drawLine(Component.empty());
   }

   @NotNull
   static <T extends ComponentLike> SidebarComponent dynamicLine(@NotNull Supplier<T> var0) {
      return var1 -> var1.drawLine((ComponentLike)var0.get());
   }

   @NotNull
   static <T extends ComponentLike> SidebarComponent animatedLine(@NotNull SidebarAnimation<T> var0) {
      Preconditions.checkNotNull(var0);
      return var1 -> var1.drawLine((ComponentLike)var0.currentFrame());
   }

   @NotNull
   static <T extends SidebarComponent> SidebarComponent animatedComponent(@NotNull SidebarAnimation<T> var0) {
      Preconditions.checkNotNull(var0);
      return var1 -> ((SidebarComponent)var0.currentFrame()).draw(var1);
   }

   @NotNull
   static SidebarComponent$Builder builder() {
      return new SidebarComponent$Builder(null);
   }

   void draw(@NotNull LineDrawable var1);
}
