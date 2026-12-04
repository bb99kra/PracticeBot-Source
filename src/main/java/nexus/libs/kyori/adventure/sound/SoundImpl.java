package nexus.libs.kyori.adventure.sound;

import java.util.OptionalLong;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.adventure.util.ShadyPines;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

abstract class SoundImpl implements Sound {
   static final Sound$Emitter EMITTER_SELF = new SoundImpl$1();
   private final Sound$Source source;
   private final float volume;
   private final float pitch;
   private final OptionalLong seed;
   private SoundStop stop;

   SoundImpl(@NotNull Sound$Source var1, float var2, float var3, OptionalLong var4) {
      this.source = var1;
      this.volume = var2;
      this.pitch = var3;
      this.seed = var4;
   }

   @NotNull
   @Override
   public Sound$Source source() {
      return this.source;
   }

   @Override
   public float volume() {
      return this.volume;
   }

   @Override
   public float pitch() {
      return this.pitch;
   }

   @NotNull
   @Override
   public OptionalLong seed() {
      return this.seed;
   }

   @NotNull
   @Override
   public SoundStop asStop() {
      if (this.stop == null) {
         this.stop = SoundStop.namedOnSource(this.name(), this.source());
      }

      return this.stop;
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof SoundImpl)) {
         return false;
      } else {
         SoundImpl var2 = (SoundImpl)var1;
         return this.name().equals(var2.name())
            && this.source == var2.source
            && ShadyPines.equals(this.volume, var2.volume)
            && ShadyPines.equals(this.pitch, var2.pitch)
            && this.seed.equals(var2.seed);
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.name().hashCode();
      var1 = 31 * var1 + this.source.hashCode();
      var1 = 31 * var1 + Float.hashCode(this.volume);
      var1 = 31 * var1 + Float.hashCode(this.pitch);
      return 31 * var1 + this.seed.hashCode();
   }

   @NotNull
   @Override
   public Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(
         ExaminableProperty.of("name", this.name()),
         ExaminableProperty.of("source", this.source),
         ExaminableProperty.of("volume", this.volume),
         ExaminableProperty.of("pitch", this.pitch),
         ExaminableProperty.of("seed", this.seed)
      );
   }

   @Override
   public String toString() {
      return Internals.toString(this);
   }
}
