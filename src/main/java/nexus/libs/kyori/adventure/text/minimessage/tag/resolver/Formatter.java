package nexus.libs.kyori.adventure.text.minimessage.tag.resolver;

import java.text.ChoiceFormat;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;
import java.util.Arrays;
import java.util.Locale;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.JoinConfiguration;
import nexus.libs.kyori.adventure.text.JoinConfiguration$Builder;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.TagPattern;
import org.jetbrains.annotations.NotNull;

public final class Formatter {
   private Formatter() {
   }

   @NotNull
   public static TagResolver number(@TagPattern @NotNull String var0, @NotNull Number var1) {
      return TagResolver.resolver(var0, (var1x, var2) -> {
         Object var3;
         if (var1x.hasNext()) {
            String var4 = var1x.pop().value();
            if (var1x.hasNext()) {
               String var5 = var1x.pop().value();
               var3 = new DecimalFormat(var5, new DecimalFormatSymbols(Locale.forLanguageTag(var4)));
            } else if (var4.contains(".")) {
               var3 = new DecimalFormat(var4, DecimalFormatSymbols.getInstance());
            } else {
               var3 = DecimalFormat.getInstance(Locale.forLanguageTag(var4));
            }
         } else {
            var3 = DecimalFormat.getInstance();
         }

         return Tag.inserting(var2.deserialize(var3.format(var1)));
      });
   }

   @NotNull
   public static TagResolver date(@TagPattern @NotNull String var0, @NotNull TemporalAccessor var1) {
      return TagResolver.resolver(var0, (var1x, var2) -> {
         String var3 = var1x.popOr("Format expected.").value();
         return Tag.inserting(var2.deserialize(DateTimeFormatter.ofPattern(var3).format(var1)));
      });
   }

   @NotNull
   public static TagResolver choice(@TagPattern @NotNull String var0, Number var1) {
      return TagResolver.resolver(var0, (var1x, var2) -> {
         String var3 = var1x.popOr("Format expected.").value();
         ChoiceFormat var4 = new ChoiceFormat(var3);
         return Tag.inserting(var2.deserialize(var4.format(var1)));
      });
   }

   public static TagResolver booleanChoice(@TagPattern @NotNull String var0, boolean var1) {
      return TagResolver.resolver(var0, (var1x, var2) -> {
         String var3 = var1x.popOr("True format expected.").value();
         String var4 = var1x.popOr("False format expected.").value();
         return Tag.inserting(var2.deserialize(var1 ? var3 : var4));
      });
   }

   public static TagResolver joining(@TagPattern @NotNull String var0, @NotNull Iterable<? extends ComponentLike> var1) {
      return TagResolver.resolver(var0, (var1x, var2) -> {
         if (!var1x.hasNext()) {
            return Tag.inserting(Component.join(JoinConfiguration.noSeparators(), var1));
         } else {
            String var3 = var1x.pop().value();
            JoinConfiguration$Builder var4 = JoinConfiguration.builder().separator(var2.deserialize(var3));
            if (var1x.hasNext()) {
               String var5 = var1x.pop().value();
               var4.lastSeparator(var2.deserialize(var5));
            }

            if (var1x.hasNext()) {
               String var6 = var1x.pop().value();
               var4.lastSeparatorIfSerial(var2.deserialize(var6));
            }

            JoinConfiguration var7 = var4.build();
            return Tag.inserting(Component.join(var7, var1));
         }
      });
   }

   public static TagResolver joining(@TagPattern @NotNull String var0, @NotNull ComponentLike... var1) {
      return joining(var0, Arrays.asList(var1));
   }
}
