package nexus.libs.kyori.adventure.text.serializer.gson.legacyimpl;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.event.HoverEvent$ShowEntity;
import nexus.libs.kyori.adventure.text.event.HoverEvent$ShowItem;
import nexus.libs.kyori.adventure.text.serializer.gson.LegacyHoverEventSerializer;
import nexus.libs.kyori.adventure.util.Codec$Decoder;
import nexus.libs.kyori.adventure.util.Codec$Encoder;
import org.jetbrains.annotations.NotNull;

@Deprecated
final class NBTLegacyHoverEventSerializerImpl implements LegacyHoverEventSerializer {
   static final NBTLegacyHoverEventSerializerImpl INSTANCE = new NBTLegacyHoverEventSerializerImpl();
   static final nexus.libs.kyori.adventure.text.serializer.json.LegacyHoverEventSerializer NEW_INSTANCE = nexus.libs.kyori.adventure.text.serializer.json.legacyimpl.NBTLegacyHoverEventSerializer.get();

   private NBTLegacyHoverEventSerializerImpl() {
   }

   @Override
   public HoverEvent$ShowItem deserializeShowItem(@NotNull Component var1) {
      return NEW_INSTANCE.deserializeShowItem(var1);
   }

   @Override
   public HoverEvent$ShowEntity deserializeShowEntity(@NotNull Component var1, Codec$Decoder<Component, String, ? extends RuntimeException> var2) {
      return NEW_INSTANCE.deserializeShowEntity(var1, var2);
   }

   @NotNull
   @Override
   public Component serializeShowItem(HoverEvent$ShowItem var1) {
      return NEW_INSTANCE.serializeShowItem(var1);
   }

   @NotNull
   @Override
   public Component serializeShowEntity(HoverEvent$ShowEntity var1, Codec$Encoder<Component, String, ? extends RuntimeException> var2) {
      return NEW_INSTANCE.serializeShowEntity(var1, var2);
   }
}
