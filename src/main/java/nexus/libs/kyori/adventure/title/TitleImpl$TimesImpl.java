package nexus.libs.kyori.adventure.title;

import java.time.Duration;
import java.util.Objects;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class TitleImpl$TimesImpl implements Title$Times {
   private final Duration fadeIn;
   private final Duration stay;
   private final Duration fadeOut;

   TitleImpl$TimesImpl(@NotNull Duration var1, @NotNull Duration var2, @NotNull Duration var3) {
      this.fadeIn = Objects.requireNonNull(var1, "fadeIn");
      this.stay = Objects.requireNonNull(var2, "stay");
      this.fadeOut = Objects.requireNonNull(var3, "fadeOut");
   }

   @NotNull
   @Override
   public Duration fadeIn() {
      return this.fadeIn;
   }

   @NotNull
   @Override
   public Duration stay() {
      return this.stay;
   }

   @NotNull
   @Override
   public Duration fadeOut() {
      return this.fadeOut;
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof TitleImpl$TimesImpl)) {
         return false;
      } else {
         TitleImpl$TimesImpl var2 = (TitleImpl$TimesImpl)var1;
         return this.fadeIn.equals(var2.fadeIn) && this.stay.equals(var2.stay) && this.fadeOut.equals(var2.fadeOut);
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.fadeIn.hashCode();
      var1 = 31 * var1 + this.stay.hashCode();
      return 31 * var1 + this.fadeOut.hashCode();
   }

   @NotNull
   @Override
   public Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("fadeIn", this.fadeIn), ExaminableProperty.of("stay", this.stay), ExaminableProperty.of("fadeOut", this.fadeOut));
   }

   @Override
   public String toString() {
      return Internals.toString(this);
   }
}
