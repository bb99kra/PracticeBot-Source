package nexus.libs.kyori.adventure.title;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.util.Ticks;
import nexus.libs.kyori.examination.Examinable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface Title extends Examinable {
   Title$Times DEFAULT_TIMES = Title$Times.times(Ticks.duration(10L), Ticks.duration(70L), Ticks.duration(20L));

   @NotNull
   static Title title(@NotNull Component var0, @NotNull Component var1) {
      return title(var0, var1, DEFAULT_TIMES);
   }

   @NotNull
   static Title title(@NotNull Component var0, @NotNull Component var1, @Nullable Title$Times var2) {
      return new TitleImpl(var0, var1, var2);
   }

   @NotNull
   static Title title(@NotNull Component var0, @NotNull Component var1, int var2, int var3, int var4) {
      return new TitleImpl(var0, var1, Title$Times.times(Ticks.duration(var2), Ticks.duration(var3), Ticks.duration(var4)));
   }

   @NotNull
   Component title();

   @NotNull
   Component subtitle();

   @Nullable
   Title$Times times();

   <T> T part(@NotNull TitlePart<T> var1);
}
