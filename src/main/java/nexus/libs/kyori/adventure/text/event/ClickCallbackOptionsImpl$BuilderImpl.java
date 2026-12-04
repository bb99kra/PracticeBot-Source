package nexus.libs.kyori.adventure.text.event;

import java.time.Duration;
import java.time.temporal.TemporalAmount;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;

final class ClickCallbackOptionsImpl$BuilderImpl implements ClickCallback$Options$Builder {
   private static final int DEFAULT_USES = 1;
   private int uses;
   private Duration lifetime;

   ClickCallbackOptionsImpl$BuilderImpl() {
      this.uses = 1;
      this.lifetime = ClickCallback.DEFAULT_LIFETIME;
   }

   ClickCallbackOptionsImpl$BuilderImpl(ClickCallback$Options var1) {
      this.uses = var1.uses();
      this.lifetime = var1.lifetime();
   }

   public ClickCallback$Options build() {
      return new ClickCallbackOptionsImpl(this.uses, this.lifetime);
   }

   @NotNull
   @Override
   public ClickCallback$Options$Builder uses(int var1) {
      this.uses = var1;
      return this;
   }

   @NotNull
   @Override
   public ClickCallback$Options$Builder lifetime(@NotNull TemporalAmount var1) {
      this.lifetime = var1 instanceof Duration ? (Duration)var1 : Duration.from(Objects.requireNonNull(var1, "lifetime"));
      return this;
   }
}
