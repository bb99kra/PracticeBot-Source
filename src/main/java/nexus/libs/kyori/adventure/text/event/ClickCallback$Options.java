package nexus.libs.kyori.adventure.text.event;

import java.time.Duration;
import nexus.libs.kyori.examination.Examinable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface ClickCallback$Options extends Examinable {
   @NotNull
   static ClickCallback$Options$Builder builder() {
      return new ClickCallbackOptionsImpl$BuilderImpl();
   }

   @NotNull
   static ClickCallback$Options$Builder builder(@NotNull ClickCallback$Options var0) {
      return new ClickCallbackOptionsImpl$BuilderImpl(var0);
   }

   int uses();

   @NotNull
   Duration lifetime();
}
