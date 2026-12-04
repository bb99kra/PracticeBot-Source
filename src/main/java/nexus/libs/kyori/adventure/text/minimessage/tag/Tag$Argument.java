package nexus.libs.kyori.adventure.text.minimessage.tag;

import java.util.Locale;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface Tag$Argument {
   @NotNull
   String value();

   @NotNull
   default String lowerValue() {
      return this.value().toLowerCase(Locale.ROOT);
   }

   default boolean isTrue() {
      return "true".equals(this.value()) || "on".equals(this.value());
   }

   default boolean isFalse() {
      return "false".equals(this.value()) || "off".equals(this.value());
   }

   @NotNull
   default OptionalInt asInt() {
      try {
         return OptionalInt.of(Integer.parseInt(this.value()));
      } catch (NumberFormatException var2) {
         return OptionalInt.empty();
      }
   }

   @NotNull
   default OptionalDouble asDouble() {
      try {
         return OptionalDouble.of(Double.parseDouble(this.value()));
      } catch (NumberFormatException var2) {
         return OptionalDouble.empty();
      }
   }
}
