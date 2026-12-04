package nexus.libs.kyori.adventure.text.serializer.json;

import java.util.function.Supplier;

final class JSONComponentSerializerAccessor$Instances {
   static final JSONComponentSerializer INSTANCE = JSONComponentSerializerAccessor.access$000()
      .map(JSONComponentSerializer$Provider::instance)
      .orElse(DummyJSONComponentSerializer.INSTANCE);
   static final Supplier<JSONComponentSerializer$Builder> BUILDER_SUPPLIER = JSONComponentSerializerAccessor.access$000()
      .map(JSONComponentSerializer$Provider::builder)
      .orElse(DummyJSONComponentSerializer$BuilderImpl::new);
}
