package nexus.libs.kyori.adventure.sound;

import java.util.Objects;
import java.util.OptionalLong;
import java.util.function.Supplier;
import nexus.libs.kyori.adventure.key.Key;
import org.jetbrains.annotations.NotNull;

final class SoundImpl$BuilderImpl implements Sound$Builder {
   private static final float DEFAULT_VOLUME = 1.0F;
   private static final float DEFAULT_PITCH = 1.0F;
   private Key eagerType;
   private Supplier<? extends Sound$Type> lazyType;
   private Sound$Source source = Sound$Source.MASTER;
   private float volume = 1.0F;
   private float pitch = 1.0F;
   private OptionalLong seed = OptionalLong.empty();

   SoundImpl$BuilderImpl() {
   }

   SoundImpl$BuilderImpl(@NotNull Sound var1) {
      if (var1 instanceof SoundImpl$Eager) {
         this.type(((SoundImpl$Eager)var1).name);
      } else {
         if (!(var1 instanceof SoundImpl$Lazy)) {
            throw new IllegalArgumentException("Unknown sound type " + var1 + ", must be Eager or Lazy");
         }

         this.type(((SoundImpl$Lazy)var1).supplier);
      }

      this.source(var1.source()).volume(var1.volume()).pitch(var1.pitch()).seed(var1.seed());
   }

   @NotNull
   @Override
   public Sound$Builder type(@NotNull Key var1) {
      this.eagerType = Objects.requireNonNull(var1, "type");
      this.lazyType = null;
      return this;
   }

   @NotNull
   @Override
   public Sound$Builder type(@NotNull Sound$Type var1) {
      this.eagerType = Objects.requireNonNull(Objects.requireNonNull(var1, "type").key(), "type.key()");
      this.lazyType = null;
      return this;
   }

   @NotNull
   @Override
   public Sound$Builder type(@NotNull Supplier<? extends Sound$Type> var1) {
      this.lazyType = Objects.requireNonNull(var1, "typeSupplier");
      this.eagerType = null;
      return this;
   }

   @NotNull
   @Override
   public Sound$Builder source(@NotNull Sound$Source var1) {
      this.source = Objects.requireNonNull(var1, "source");
      return this;
   }

   @NotNull
   @Override
   public Sound$Builder source(Sound$Source$Provider var1) {
      return this.source(var1.soundSource());
   }

   @NotNull
   @Override
   public Sound$Builder volume(float var1) {
      this.volume = var1;
      return this;
   }

   @NotNull
   @Override
   public Sound$Builder pitch(float var1) {
      this.pitch = var1;
      return this;
   }

   @NotNull
   @Override
   public Sound$Builder seed(long var1) {
      this.seed = OptionalLong.of(var1);
      return this;
   }

   @NotNull
   @Override
   public Sound$Builder seed(@NotNull OptionalLong var1) {
      this.seed = Objects.requireNonNull(var1, "seed");
      return this;
   }

   @NotNull
   public Sound build() {
      if (this.eagerType != null) {
         return new SoundImpl$Eager(this.eagerType, this.source, this.volume, this.pitch, this.seed);
      } else if (this.lazyType != null) {
         return new SoundImpl$Lazy(this.lazyType, this.source, this.volume, this.pitch, this.seed);
      } else {
         throw new IllegalStateException("A sound type must be provided to build a sound");
      }
   }
}
