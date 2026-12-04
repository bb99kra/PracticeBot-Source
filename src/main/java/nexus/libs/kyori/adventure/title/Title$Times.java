package nexus.libs.kyori.adventure.title;

import java.time.Duration;
import nexus.libs.kyori.examination.Examinable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.NonExtendable;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;

@NonExtendable
public interface Title$Times extends Examinable {
   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   @NotNull
   static Title$Times of(@NotNull Duration var0, @NotNull Duration var1, @NotNull Duration var2) {
      return times(var0, var1, var2);
   }

   @NotNull
   static Title$Times times(@NotNull Duration var0, @NotNull Duration var1, @NotNull Duration var2) {
      return new TitleImpl$TimesImpl(var0, var1, var2);
   }

   @NotNull
   Duration fadeIn();

   @NotNull
   Duration stay();

   @NotNull
   Duration fadeOut();
}
