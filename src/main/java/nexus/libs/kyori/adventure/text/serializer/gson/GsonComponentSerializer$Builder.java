package nexus.libs.kyori.adventure.text.serializer.gson;

import java.util.function.Consumer;
import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import nexus.libs.kyori.adventure.text.serializer.json.JSONComponentSerializer$Builder;
import nexus.libs.kyori.adventure.text.serializer.json.JSONOptions;
import nexus.libs.kyori.adventure.text.serializer.json.JSONOptions$HoverEventValueMode;
import nexus.libs.kyori.adventure.util.Buildable$Builder;
import nexus.libs.kyori.option.OptionState;
import nexus.libs.kyori.option.OptionState$Builder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface GsonComponentSerializer$Builder
   extends AbstractBuilder<GsonComponentSerializer>,
   JSONComponentSerializer$Builder,
   Buildable$Builder<GsonComponentSerializer> {
   @NotNull
   GsonComponentSerializer$Builder options(@NotNull OptionState var1);

   @NotNull
   GsonComponentSerializer$Builder editOptions(@NotNull Consumer<OptionState$Builder> var1);

   @Deprecated
   @NotNull
   default GsonComponentSerializer$Builder downsampleColors() {
      return this.editOptions(var0 -> var0.value(JSONOptions.EMIT_RGB, false));
   }

   @Deprecated
   @NotNull
   default GsonComponentSerializer$Builder legacyHoverEventSerializer(@Nullable LegacyHoverEventSerializer var1) {
      return this.legacyHoverEventSerializer((nexus.libs.kyori.adventure.text.serializer.json.LegacyHoverEventSerializer)var1);
   }

   @NotNull
   GsonComponentSerializer$Builder legacyHoverEventSerializer(nexus.libs.kyori.adventure.text.serializer.json.LegacyHoverEventSerializer var1);

   @Deprecated
   @NotNull
   default GsonComponentSerializer$Builder emitLegacyHoverEvent() {
      return this.editOptions(var0 -> var0.value(JSONOptions.EMIT_HOVER_EVENT_TYPE, JSONOptions$HoverEventValueMode.ALL));
   }

   @NotNull
   GsonComponentSerializer build();
}
