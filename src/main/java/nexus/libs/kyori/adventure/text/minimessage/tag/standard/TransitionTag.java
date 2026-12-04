package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.OptionalDouble;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.format.TextColor;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.tag.Inserting;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag$Argument;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import nexus.libs.kyori.examination.Examinable;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;

public final class TransitionTag implements Inserting, Examinable {
   public static final String TRANSITION = "transition";
   private final TextColor[] colors;
   private final float phase;
   private final boolean negativePhase;
   static final TagResolver RESOLVER = TagResolver.resolver("transition", TransitionTag::create);

   static Tag create(ArgumentQueue var0, Context var1) {
      float var2 = 0.0F;
      Object var3;
      if (!var0.hasNext()) {
         var3 = Collections.emptyList();
      } else {
         var3 = new ArrayList();

         while (true) {
            if (var0.hasNext()) {
               Tag$Argument var4 = var0.pop();
               String var5 = var4.value();
               TextColor var6 = ColorTagResolver.resolveColorOrNull(var5);
               if (var6 != null) {
                  var3.add(var6);
                  continue;
               }

               if (var0.hasNext()) {
                  throw var1.newException(String.format("Unable to parse a color from '%s'. Please use named colors or hex (#RRGGBB) colors.", var5), var0);
               }

               OptionalDouble var7 = var4.asDouble();
               if (!var7.isPresent()) {
                  throw var1.newException(String.format("Unable to parse a color from '%s'. Please use named colors or hex (#RRGGBB) colors.", var5), var0);
               }

               var2 = (float)var7.getAsDouble();
               if (var2 < -1.0F || var2 > 1.0F) {
                  throw var1.newException(String.format("Gradient phase is out of range (%s). Must be in the range [-1.0f, 1.0f] (inclusive).", var2), var0);
               }
            }

            if (var3.size() < 2) {
               throw var1.newException("Invalid transition, not enough colors. Transitions must have at least two colors.", var0);
            }
            break;
         }
      }

      return new TransitionTag(var2, (List<TextColor>)var3);
   }

   private TransitionTag(float var1, List<TextColor> var2) {
      if (var1 < 0.0F) {
         this.negativePhase = true;
         this.phase = 1.0F + var1;
         Collections.reverse(var2);
      } else {
         this.negativePhase = false;
         this.phase = var1;
      }

      if (var2.isEmpty()) {
         this.colors = new TextColor[]{TextColor.color(16777215), TextColor.color(0)};
      } else {
         this.colors = var2.toArray(new TextColor[0]);
      }
   }

   @NotNull
   @Override
   public Component value() {
      return Component.text("", this.color());
   }

   private TextColor color() {
      float var1 = 1.0F / (this.colors.length - 1);

      for (int var2 = 1; var2 < this.colors.length; var2++) {
         float var3 = var2 * var1;
         if (var3 >= this.phase) {
            float var4 = 1.0F + (this.phase - var3) * (this.colors.length - 1);
            if (this.negativePhase) {
               return TextColor.lerp(1.0F - var4, this.colors[var2], this.colors[var2 - 1]);
            }

            return TextColor.lerp(var4, this.colors[var2 - 1], this.colors[var2]);
         }
      }

      return this.colors[0];
   }

   @NotNull
   @Override
   public Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("phase", this.phase), ExaminableProperty.of("colors", this.colors));
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         TransitionTag var2 = (TransitionTag)var1;
         return this.phase == var2.phase && Arrays.equals((Object[])this.colors, (Object[])var2.colors);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      int var1 = Objects.hash(this.phase);
      return 31 * var1 + Arrays.hashCode((Object[])this.colors);
   }
}
