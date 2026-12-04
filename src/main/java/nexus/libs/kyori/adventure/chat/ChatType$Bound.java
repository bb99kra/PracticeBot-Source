package nexus.libs.kyori.adventure.chat;

import java.util.stream.Stream;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.examination.Examinable;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface ChatType$Bound extends Examinable {
   @Contract(
      pure = true
   )
   @NotNull
   ChatType type();

   @Contract(
      pure = true
   )
   @NotNull
   Component name();

   @Contract(
      pure = true
   )
   @Nullable
   Component target();

   @NotNull
   @Override
   default Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("type", this.type()), ExaminableProperty.of("name", this.name()), ExaminableProperty.of("target", this.target()));
   }
}
