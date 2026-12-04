package nexus.libs.kyori.adventure.chat;

import java.util.stream.Stream;
import nexus.libs.kyori.examination.Examinable;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface SignedMessage$Signature extends Examinable {
   @Contract(
      pure = true
   )
   byte[] bytes();

   @NotNull
   @Override
   default Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("bytes", this.bytes()));
   }
}
