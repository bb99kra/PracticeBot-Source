package nexus.libs.kyori.adventure.text.serializer.json;

import java.util.function.Consumer;
import nexus.libs.kyori.option.OptionState;
import nexus.libs.kyori.option.OptionState$Builder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class DummyJSONComponentSerializer$BuilderImpl implements JSONComponentSerializer$Builder {
   @NotNull
   @Override
   public JSONComponentSerializer$Builder options(@NotNull OptionState var1) {
      return this;
   }

   @NotNull
   @Override
   public JSONComponentSerializer$Builder editOptions(@NotNull Consumer<OptionState$Builder> var1) {
      return this;
   }

   @Deprecated
   @NotNull
   @Override
   public JSONComponentSerializer$Builder downsampleColors() {
      return this;
   }

   @NotNull
   @Override
   public JSONComponentSerializer$Builder legacyHoverEventSerializer(@Nullable LegacyHoverEventSerializer var1) {
      return this;
   }

   @Deprecated
   @NotNull
   @Override
   public JSONComponentSerializer$Builder emitLegacyHoverEvent() {
      return this;
   }

   @NotNull
   @Override
   public JSONComponentSerializer build() {
      return DummyJSONComponentSerializer.INSTANCE;
   }
}
