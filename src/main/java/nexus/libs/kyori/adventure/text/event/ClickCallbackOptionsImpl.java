package nexus.libs.kyori.adventure.text.event;

import java.time.Duration;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;

final class ClickCallbackOptionsImpl implements ClickCallback$Options {
   static final ClickCallback$Options DEFAULT = new ClickCallbackOptionsImpl$BuilderImpl().build();
   private final int uses;
   private final Duration lifetime;

   ClickCallbackOptionsImpl(int var1, Duration var2) {
      this.uses = var1;
      this.lifetime = var2;
   }

   @Override
   public int uses() {
      return this.uses;
   }

   @NotNull
   @Override
   public Duration lifetime() {
      return this.lifetime;
   }

   @NotNull
   @Override
   public Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("uses", this.uses), ExaminableProperty.of("expiration", this.lifetime));
   }

   @Override
   public String toString() {
      return Internals.toString(this);
   }
}
