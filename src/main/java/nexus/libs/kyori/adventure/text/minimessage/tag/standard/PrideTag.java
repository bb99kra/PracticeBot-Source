package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.text.format.TextColor;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class PrideTag extends GradientTag {
   private static final String PRIDE = "pride";
   static final TagResolver RESOLVER = TagResolver.resolver("pride", PrideTag::create);
   private static final Map<String, List<TextColor>> FLAGS;
   private final String flag;

   static Tag create(ArgumentQueue var0, Context var1) {
      double var2 = 0.0;
      String var4 = "pride";
      if (var0.hasNext()) {
         String var5 = var0.pop().value().toLowerCase(Locale.ROOT);
         if (FLAGS.containsKey(var5)) {
            var4 = var5;
         } else if (!var5.isEmpty()) {
            try {
               var2 = Double.parseDouble(var5);
            } catch (NumberFormatException var7) {
               throw var1.newException("Expected phase, got " + var5);
            }

            if (var2 < -1.0 || var2 > 1.0) {
               throw var1.newException(String.format("Gradient phase is out of range (%s). Must be in the range [-1.0, 1.0] (inclusive).", var2), var0);
            }
         }
      }

      return new PrideTag(var2, FLAGS.get(var4), var4, var1);
   }

   PrideTag(double var1, @NotNull List<TextColor> var3, @NotNull String var4, Context var5) {
      super(var1, var3, var5);
      this.flag = var4;
   }

   @NotNull
   @Override
   public Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("flag", this.flag), ExaminableProperty.of("phase", this.phase));
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.flag, this.phase);
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         PrideTag var2 = (PrideTag)var1;
         return this.phase == var2.phase && this.flag.equals(var2.flag);
      } else {
         return false;
      }
   }

   @NotNull
   private static List<TextColor> colors(int... var0) {
      return Arrays.stream(var0).mapToObj(TextColor::color).collect(Collectors.toList());
   }

   static {
      HashMap var0 = new HashMap();
      var0.put("pride", colors(15007744, 16747776, 16772608, 164129, 19711, 7798920));
      var0.put("progress", colors(16777215, 16756679, 7591918, 6371605, 0, 15007744, 16747776, 16772608, 164129, 19711, 7798920));
      var0.put("trans", colors(6017019, 16100281, 16777215, 16100281, 6017019));
      var0.put("bi", colors(14025328, 10178454, 14504));
      var0.put("pan", colors(16718989, 16766720, 1750015));
      var0.put("nb", colors(16577585, 16579836, 10312146, 2631720));
      var0.put("lesbian", colors(14034944, 16751446, 16777215, 13918886, 10748002));
      var0.put("ace", colors(0, 10790052, 16777215, 8454273));
      var0.put("agender", colors(0, 12237498, 16777215, 12252292, 16777215, 12237498, 0));
      var0.put("demisexual", colors(0, 16777215, 7209073, 13882323));
      var0.put("genderqueer", colors(11894749, 16777215, 4817438));
      var0.put("genderfluid", colors(16676514, 16777215, 12522199, 0, 3161278));
      var0.put("intersex", colors(16766976, 7930538, 16766976));
      var0.put("aro", colors(3909440, 11064442, 16777215, 11250603, 0));
      var0.put("baker", colors(13461247, 16737689, 16646144, 16685312, 16776961, 39168, 39371, 3473561, 10027161));
      var0.put("philly", colors(0, 7884567, 16646144, 16616448, 16770304, 1154827, 410803, 12725980));
      var0.put("queer", colors(0, 10148330, 41960, 11920669, 16777215, 16763149, 16541287, 16690889, 0));
      var0.put("gay", colors(495216, 2543274, 10021057, 16777215, 8105442, 5261771, 4004472));
      var0.put("bigender", colors(12876192, 15509195, 14010344, 16777215, 14010344, 10143720, 7111631));
      var0.put("demigender", colors(8355711, 12829635, 16514932, 16777215, 16514932, 12829635, 8355711));
      FLAGS = Collections.unmodifiableMap(var0);
   }
}
