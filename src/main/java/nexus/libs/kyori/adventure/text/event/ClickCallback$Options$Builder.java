package nexus.libs.kyori.adventure.text.event;

import java.time.temporal.TemporalAmount;
import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface ClickCallback$Options$Builder extends AbstractBuilder<ClickCallback$Options> {
   @NotNull
   ClickCallback$Options$Builder uses(int var1);

   @NotNull
   ClickCallback$Options$Builder lifetime(@NotNull TemporalAmount var1);
}
