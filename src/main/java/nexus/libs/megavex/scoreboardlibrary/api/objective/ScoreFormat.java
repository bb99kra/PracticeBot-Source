package nexus.libs.megavex.scoreboardlibrary.api.objective;

import com.google.common.base.Preconditions;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.text.format.StyleBuilderApplicable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface ScoreFormat {
   @NotNull
   static ScoreFormat$Blank blank() {
      return ScoreFormat$Blank.access$000();
   }

   @NotNull
   static ScoreFormat$Fixed fixed(@NotNull ComponentLike var0) {
      Preconditions.checkNotNull(var0);
      return new ScoreFormat$Fixed(var0.asComponent());
   }

   @NotNull
   static ScoreFormat$Styled styled(@NotNull Style var0) {
      Preconditions.checkNotNull(var0);
      return new ScoreFormat$Styled(var0);
   }

   @NotNull
   static ScoreFormat$Styled styled(@NotNull StyleBuilderApplicable... var0) {
      Preconditions.checkNotNull(var0);
      return new ScoreFormat$Styled(Style.style(var0));
   }
}
