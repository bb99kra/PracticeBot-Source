package nexus.libs.kyori.adventure.text.serializer.json;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.serializer.ComponentSerializer;
import org.jetbrains.annotations.NotNull;

public interface JSONComponentSerializer extends ComponentSerializer<Component, Component, String> {
   @NotNull
   static JSONComponentSerializer json() {
      return JSONComponentSerializerAccessor$Instances.INSTANCE;
   }

   static JSONComponentSerializer$Builder builder() {
      return JSONComponentSerializerAccessor$Instances.BUILDER_SUPPLIER.get();
   }
}
