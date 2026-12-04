package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.OptionalDouble;
import java.util.function.Consumer;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.text.format.NamedTextColor;
import nexus.libs.kyori.adventure.text.format.TextColor;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.TokenEmitter;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag$Argument;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class GradientTag extends AbstractColorChangingTag {
   private static final String GRADIENT = "gradient";
   private static final TextColor DEFAULT_WHITE = TextColor.color(16777215);
   private static final TextColor DEFAULT_BLACK = TextColor.color(0);
   static final TagResolver RESOLVER = SerializableResolver.claimingComponent("gradient", GradientTag::create, AbstractColorChangingTag::claimComponent);
   private int index = 0;
   private double multiplier = 1.0;
   private final TextColor[] colors;
   double phase;
   private final boolean negativePhase;

   static Tag create(ArgumentQueue var0, Context var1) {
      double var2 = 0.0;
      Object var4;
      if (!var0.hasNext()) {
         var4 = Collections.emptyList();
      } else {
         var4 = new ArrayList();

         while (true) {
            if (var0.hasNext()) {
               Tag$Argument var5 = var0.pop();
               String var6 = var5.value();
               TextColor var7 = ColorTagResolver.resolveColorOrNull(var6);
               if (var7 != null) {
                  var4.add(var7);
                  continue;
               }

               if (var0.hasNext()) {
                  throw var1.newException(String.format("Unable to parse a color from '%s'. Please use named colors or hex (#RRGGBB) colors.", var6), var0);
               }

               OptionalDouble var8 = var5.asDouble();
               if (!var8.isPresent()) {
                  throw var1.newException(String.format("Unable to parse a color from '%s'. Please use named colors or hex (#RRGGBB) colors.", var6), var0);
               }

               var2 = var8.getAsDouble();
               if (var2 < -1.0 || var2 > 1.0) {
                  throw var1.newException(String.format("Gradient phase is out of range (%s). Must be in the range [-1.0, 1.0] (inclusive).", var2), var0);
               }
            }

            if (var4.size() == 1) {
               throw var1.newException("Invalid gradient, not enough colors. Gradients must have at least two colors.", var0);
            }
            break;
         }
      }

      return new GradientTag(var2, (List<TextColor>)var4, var1);
   }

   GradientTag(double var1, List<TextColor> var3, Context var4) {
      super(var4);
      if (var3.isEmpty()) {
         this.colors = new TextColor[]{DEFAULT_WHITE, DEFAULT_BLACK};
      } else {
         this.colors = var3.toArray(new TextColor[0]);
      }

      if (var1 < 0.0) {
         this.negativePhase = true;
         this.phase = 1.0 + var1;
         Collections.reverse(Arrays.asList(this.colors));
      } else {
         this.negativePhase = false;
         this.phase = var1;
      }
   }

   @Override
   protected void init() {
      this.multiplier = this.size() == 1 ? 0.0 : (double)(this.colors.length - 1) / (this.size() - 1);
      this.phase = this.phase * (this.colors.length - 1);
      this.index = 0;
   }

   @Override
   protected void advanceColor() {
      this.index++;
   }

   @Override
   protected TextColor color() {
      double var1 = this.index * this.multiplier + this.phase;
      int var3 = (int)Math.floor(var1);
      int var4 = (int)Math.ceil(var1) % this.colors.length;
      int var5 = var3 % this.colors.length;
      return TextColor.lerp((float)var1 - var3, this.colors[var5], this.colors[var4]);
   }

   @NotNull
   @Override
   protected Consumer<TokenEmitter> preserveData() {
      TextColor[] var1;
      double var2;
      if (this.negativePhase) {
         var1 = Arrays.copyOf(this.colors, this.colors.length);
         Collections.reverse(Arrays.asList(var1));
         var2 = this.phase - 1.0;
      } else {
         var1 = this.colors;
         var2 = this.phase;
      }

      return var3 -> {
         var3.tag("gradient");
         if (var1.length != 2 || !var1[0].equals(DEFAULT_WHITE) || !var1[1].equals(DEFAULT_BLACK)) {
            for (TextColor var7 : var1) {
               if (var7 instanceof NamedTextColor) {
                  var3.argument(NamedTextColor.NAMES.keyOrThrow((NamedTextColor)var7));
               } else {
                  var3.argument(var7.asHexString());
               }
            }
         }

         if (var2 != 0.0) {
            var3.argument(Double.toString(var2));
         }
      };
   }

   @NotNull
   @Override
   public Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("phase", this.phase), ExaminableProperty.of("colors", this.colors));
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         GradientTag var2 = (GradientTag)var1;
         return this.index == var2.index && this.phase == var2.phase && Arrays.equals((Object[])this.colors, (Object[])var2.colors);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      int var1 = Objects.hash(this.index, this.phase);
      return 31 * var1 + Arrays.hashCode((Object[])this.colors);
   }
}
