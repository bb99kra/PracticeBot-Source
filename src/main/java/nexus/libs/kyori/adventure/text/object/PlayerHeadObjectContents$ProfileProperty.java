package nexus.libs.kyori.adventure.text.object;

import java.util.stream.Stream;
import nexus.libs.kyori.examination.Examinable;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface PlayerHeadObjectContents$ProfileProperty extends Examinable {
   @NotNull
   String name();

   @NotNull
   String value();

   @Nullable
   String signature();

   @NotNull
   @Override
   default Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(
         ExaminableProperty.of("name", this.name()), ExaminableProperty.of("value", this.value()), ExaminableProperty.of("signature", this.signature())
      );
   }
}
