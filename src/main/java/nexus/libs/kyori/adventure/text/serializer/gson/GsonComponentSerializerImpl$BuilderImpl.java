package nexus.libs.kyori.adventure.text.serializer.gson;

import java.util.Objects;
import java.util.function.Consumer;
import nexus.libs.kyori.adventure.text.serializer.json.JSONOptions;
import nexus.libs.kyori.option.OptionState;
import nexus.libs.kyori.option.OptionState$Builder;
import org.jetbrains.annotations.NotNull;

final class GsonComponentSerializerImpl$BuilderImpl implements GsonComponentSerializer$Builder {
   private OptionState flags = JSONOptions.byDataVersion();
   private nexus.libs.kyori.adventure.text.serializer.json.LegacyHoverEventSerializer legacyHoverSerializer;

   GsonComponentSerializerImpl$BuilderImpl() {
      GsonComponentSerializerImpl.BUILDER.accept(this);
   }

   GsonComponentSerializerImpl$BuilderImpl(GsonComponentSerializerImpl var1) {
      this();
      this.flags = GsonComponentSerializerImpl.access$100(var1);
      this.legacyHoverSerializer = GsonComponentSerializerImpl.access$200(var1);
   }

   @NotNull
   @Override
   public GsonComponentSerializer$Builder options(@NotNull OptionState var1) {
      this.flags = Objects.requireNonNull(var1, "flags");
      return this;
   }

   @NotNull
   @Override
   public GsonComponentSerializer$Builder editOptions(@NotNull Consumer<OptionState$Builder> var1) {
      OptionState$Builder var2 = JSONOptions.schema().stateBuilder().values(this.flags);
      Objects.requireNonNull(var1, "flagEditor").accept(var2);
      this.flags = var2.build();
      return this;
   }

   @NotNull
   @Override
   public GsonComponentSerializer$Builder legacyHoverEventSerializer(nexus.libs.kyori.adventure.text.serializer.json.LegacyHoverEventSerializer var1) {
      this.legacyHoverSerializer = var1;
      return this;
   }

   @NotNull
   @Override
   public GsonComponentSerializer build() {
      return new GsonComponentSerializerImpl(this.flags, this.legacyHoverSerializer);
   }
}
