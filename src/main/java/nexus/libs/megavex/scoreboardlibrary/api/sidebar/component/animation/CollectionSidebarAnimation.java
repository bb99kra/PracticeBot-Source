package nexus.libs.megavex.scoreboardlibrary.api.sidebar.component.animation;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public final class CollectionSidebarAnimation<T> implements FramedSidebarAnimation<T> {
   private final List<T> frames;
   private int currentFrameIndex;

   public CollectionSidebarAnimation(@NotNull Collection<T> var1) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkArgument(!var1.isEmpty());
      this.frames = ImmutableList.copyOf(var1);
   }

   @NotNull
   @Override
   public List<T> frames() {
      return this.frames;
   }

   @Override
   public int currentFrameIndex() {
      return this.currentFrameIndex;
   }

   @Override
   public void switchFrame(int var1) {
      if (var1 >= 0 && var1 < this.frames.size()) {
         this.currentFrameIndex = var1;
      } else {
         throw new ArrayIndexOutOfBoundsException();
      }
   }

   @NotNull
   @Override
   public T currentFrame() {
      return this.frames.get(this.currentFrameIndex);
   }

   @Override
   public void nextFrame() {
      if (++this.currentFrameIndex == this.frames.size()) {
         this.currentFrameIndex = 0;
      }
   }
}
