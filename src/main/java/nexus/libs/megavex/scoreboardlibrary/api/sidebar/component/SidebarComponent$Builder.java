package nexus.libs.megavex.scoreboardlibrary.api.sidebar.component;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreFormat;
import nexus.libs.megavex.scoreboardlibrary.api.sidebar.component.animation.SidebarAnimation;
import org.jetbrains.annotations.NotNull;

public final class SidebarComponent$Builder {
   private final List<SidebarComponent> children = new ArrayList<>(4);

   private SidebarComponent$Builder() {
   }

   @NotNull
   public SidebarComponent$Builder addComponent(@NotNull SidebarComponent var1) {
      Preconditions.checkNotNull(var1);
      this.children.add(var1);
      return this;
   }

   @NotNull
   public SidebarComponent$Builder addStaticLine(@NotNull ComponentLike var1) {
      return this.addComponent(SidebarComponent.staticLine(var1));
   }

   @NotNull
   public SidebarComponent$Builder addStaticLine(@NotNull ComponentLike var1, @NotNull ScoreFormat var2) {
      return this.addComponent(SidebarComponent.staticLine(var1, var2));
   }

   @NotNull
   public SidebarComponent$Builder addBlankLine() {
      return this.addComponent(SidebarComponent.blankLine());
   }

   @NotNull
   public <T extends ComponentLike> SidebarComponent$Builder addDynamicLine(@NotNull Supplier<T> var1) {
      return this.addComponent(SidebarComponent.dynamicLine(var1));
   }

   @NotNull
   public <T extends ComponentLike> SidebarComponent$Builder addAnimatedLine(@NotNull SidebarAnimation<T> var1) {
      return this.addComponent(SidebarComponent.animatedLine(var1));
   }

   @NotNull
   public <T extends SidebarComponent> SidebarComponent$Builder addAnimatedComponent(@NotNull SidebarAnimation<T> var1) {
      return this.addComponent(SidebarComponent.animatedComponent(var1));
   }

   @NotNull
   public SidebarComponent build() {
      ImmutableList var1 = ImmutableList.copyOf(this.children);
      return var1x -> {
         UnmodifiableIterator var2 = var1.iterator();

         while (var2.hasNext()) {
            SidebarComponent var3 = (SidebarComponent)var2.next();
            var3.draw(var1x);
         }
      };
   }
}
