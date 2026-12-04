package nexus.libs.kyori.adventure.sound;

import java.util.Objects;
import java.util.function.Supplier;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.examination.Examinable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface SoundStop extends Examinable {
   @NotNull
   static SoundStop all() {
      return SoundStopImpl.ALL;
   }

   @NotNull
   static SoundStop named(@NotNull Key var0) {
      Objects.requireNonNull(var0, "sound");
      return new SoundStop$1(null, var0);
   }

   @NotNull
   static SoundStop named(Sound$Type var0) {
      Objects.requireNonNull(var0, "sound");
      return new SoundStop$2(null, var0);
   }

   @NotNull
   static SoundStop named(@NotNull Supplier<? extends Sound$Type> var0) {
      Objects.requireNonNull(var0, "sound");
      return new SoundStop$3(null, var0);
   }

   @NotNull
   static SoundStop source(Sound$Source var0) {
      Objects.requireNonNull(var0, "source");
      return new SoundStop$4(var0);
   }

   @NotNull
   static SoundStop namedOnSource(@NotNull Key var0, Sound$Source var1) {
      Objects.requireNonNull(var0, "sound");
      Objects.requireNonNull(var1, "source");
      return new SoundStop$5(var1, var0);
   }

   @NotNull
   static SoundStop namedOnSource(Sound$Type var0, Sound$Source var1) {
      Objects.requireNonNull(var0, "sound");
      return namedOnSource(var0.key(), var1);
   }

   @NotNull
   static SoundStop namedOnSource(@NotNull Supplier<? extends Sound$Type> var0, Sound$Source var1) {
      Objects.requireNonNull(var0, "sound");
      Objects.requireNonNull(var1, "source");
      return new SoundStop$6(var1, var0);
   }

   @Nullable
   Key sound();

   Sound$Source source();
}
