package nexus.libs.kyori.adventure.text.format;

import java.util.Set;
import nexus.libs.kyori.adventure.util.MonkeyBars;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;

public enum Style$Merge {
   COLOR,
   SHADOW_COLOR,
   DECORATIONS,
   EVENTS,
   INSERTION,
   FONT;

   static final Set<Style$Merge> ALL = merges(values());
   static final Set<Style$Merge> COLOR_AND_DECORATIONS = merges(COLOR, DECORATIONS);

   @NotNull
   public static Set<Style$Merge> all() {
      return ALL;
   }

   @NotNull
   public static Set<Style$Merge> colorAndDecorations() {
      return COLOR_AND_DECORATIONS;
   }

   @NotNull
   public static Set<Style$Merge> merges(Style$Merge... var0) {
      return MonkeyBars.enumSet(Style$Merge.class, var0);
   }

   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   @NotNull
   public static Set<Style$Merge> of(Style$Merge... var0) {
      return MonkeyBars.enumSet(Style$Merge.class, var0);
   }

   static boolean hasAll(@NotNull Set<Style$Merge> var0) {
      return var0.size() == ALL.size();
   }
}
