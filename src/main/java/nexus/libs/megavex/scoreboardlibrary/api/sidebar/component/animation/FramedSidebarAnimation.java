package nexus.libs.megavex.scoreboardlibrary.api.sidebar.component.animation;

import java.util.List;
import org.jetbrains.annotations.NotNull;

public interface FramedSidebarAnimation<T> extends SidebarAnimation<T> {
   @NotNull
   List<T> frames();

   int currentFrameIndex();

   void switchFrame(int var1);
}
