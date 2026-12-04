package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import java.util.Objects;
import java.util.function.Consumer;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.text.format.TextColor;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.TokenEmitter;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import nexus.libs.kyori.adventure.util.HSVLike;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class RainbowTag extends AbstractColorChangingTag {
   private static final String REVERSE = "!";
   private static final String RAINBOW = "rainbow";
   static final TagResolver RESOLVER = SerializableResolver.claimingComponent("rainbow", RainbowTag::create, AbstractColorChangingTag::claimComponent);
   private final boolean reversed;
   private final double dividedPhase;
   private int colorIndex = 0;

   static Tag create(ArgumentQueue var0, Context var1) {
      boolean var2 = false;
      int var3 = 0;
      if (var0.hasNext()) {
         String var4 = var0.pop().value();
         if (var4.startsWith("!")) {
            var2 = true;
            var4 = var4.substring("!".length());
         }

         if (var4.length() > 0) {
            try {
               var3 = Integer.parseInt(var4);
            } catch (NumberFormatException var6) {
               throw var1.newException("Expected phase, got " + var4);
            }
         }
      }

      return new RainbowTag(var2, var3, var1);
   }

   private RainbowTag(boolean var1, int var2, Context var3) {
      super(var3);
      this.reversed = var1;
      this.dividedPhase = var2 / 10.0;
   }

   @Override
   protected void init() {
      if (this.reversed) {
         this.colorIndex = this.size() - 1;
      }
   }

   @Override
   protected void advanceColor() {
      if (this.reversed) {
         if (this.colorIndex == 0) {
            this.colorIndex = this.size() - 1;
         } else {
            this.colorIndex--;
         }
      } else {
         this.colorIndex++;
      }
   }

   @Override
   protected TextColor color() {
      float var1 = this.colorIndex;
      float var2 = (float)((var1 / this.size() + this.dividedPhase) % 1.0);
      return TextColor.color(HSVLike.hsvLike(var2, 1.0F, 1.0F));
   }

   @NotNull
   @Override
   protected Consumer<TokenEmitter> preserveData() {
      boolean var1 = this.reversed;
      int var2 = (int)Math.round(this.dividedPhase * 10.0);
      return var2x -> {
         var2x.tag("rainbow");
         if (var1 && var2 != 0) {
            var2x.argument("!" + var2);
         } else if (var1) {
            var2x.argument("!");
         } else if (var2 != 0) {
            var2x.argument(Integer.toString(var2));
         }
      };
   }

   @NotNull
   @Override
   public Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("phase", this.dividedPhase));
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         RainbowTag var2 = (RainbowTag)var1;
         return this.colorIndex == var2.colorIndex && this.dividedPhase == var2.dividedPhase;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.colorIndex, this.dividedPhase);
   }
}
