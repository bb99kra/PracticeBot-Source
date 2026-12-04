package nexus.libs.kyori.adventure.text.serializer.json;

import java.util.function.Consumer;
import nexus.libs.kyori.option.OptionState;
import nexus.libs.kyori.option.OptionState$Builder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface JSONComponentSerializer$Builder {
   @NotNull
   JSONComponentSerializer$Builder options(@NotNull OptionState var1);

   @NotNull
   JSONComponentSerializer$Builder editOptions(@NotNull Consumer<OptionState$Builder> var1);

   @Deprecated
   @NotNull
   JSONComponentSerializer$Builder downsampleColors();

   @NotNull
   JSONComponentSerializer$Builder legacyHoverEventSerializer(@Nullable LegacyHoverEventSerializer var1);

   @Deprecated
   @NotNull
   JSONComponentSerializer$Builder emitLegacyHoverEvent();

   @NotNull
   JSONComponentSerializer build();
}
