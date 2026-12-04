package nexus.libs.kyori.adventure.text.serializer.json.legacyimpl;

import java.io.IOException;
import java.util.UUID;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.nbt.CompoundBinaryTag;
import nexus.libs.kyori.adventure.nbt.CompoundBinaryTag$Builder;
import nexus.libs.kyori.adventure.nbt.TagStringIO;
import nexus.libs.kyori.adventure.nbt.api.BinaryTagHolder;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.TextComponent;
import nexus.libs.kyori.adventure.text.event.HoverEvent$ShowEntity;
import nexus.libs.kyori.adventure.text.event.HoverEvent$ShowItem;
import nexus.libs.kyori.adventure.text.serializer.json.LegacyHoverEventSerializer;
import nexus.libs.kyori.adventure.util.Codec;
import nexus.libs.kyori.adventure.util.Codec$Decoder;
import nexus.libs.kyori.adventure.util.Codec$Encoder;
import org.jetbrains.annotations.NotNull;

final class NBTLegacyHoverEventSerializerImpl implements LegacyHoverEventSerializer {
   static final NBTLegacyHoverEventSerializerImpl INSTANCE = new NBTLegacyHoverEventSerializerImpl();
   private static final TagStringIO SNBT_IO = TagStringIO.get();
   private static final Codec<CompoundBinaryTag, String, IOException, IOException> SNBT_CODEC = Codec.codec(SNBT_IO::asCompound, SNBT_IO::asString);
   static final String ITEM_TYPE = "id";
   static final String ITEM_COUNT = "Count";
   static final String ITEM_TAG = "tag";
   static final String ENTITY_NAME = "name";
   static final String ENTITY_TYPE = "type";
   static final String ENTITY_ID = "id";

   private NBTLegacyHoverEventSerializerImpl() {
   }

   @Override
   public HoverEvent$ShowItem deserializeShowItem(@NotNull Component var1) {
      assertTextComponent(var1);
      CompoundBinaryTag var2 = SNBT_CODEC.decode(((TextComponent)var1).content());
      CompoundBinaryTag var3 = var2.getCompound("tag");
      return HoverEvent$ShowItem.showItem(
         Key.key(var2.getString("id")), var2.getByte("Count", (byte)1), var3 == CompoundBinaryTag.empty() ? null : BinaryTagHolder.encode(var3, SNBT_CODEC)
      );
   }

   @NotNull
   @Override
   public Component serializeShowItem(HoverEvent$ShowItem var1) {
      CompoundBinaryTag$Builder var2 = CompoundBinaryTag.builder().putString("id", var1.item().asString()).putByte("Count", (byte)var1.count());
      BinaryTagHolder var3 = var1.nbt();
      if (var3 != null) {
         var2.put("tag", var3.get(SNBT_CODEC));
      }

      return Component.text(SNBT_CODEC.encode(var2.build()));
   }

   @Override
   public HoverEvent$ShowEntity deserializeShowEntity(@NotNull Component var1, Codec$Decoder<Component, String, ? extends RuntimeException> var2) {
      assertTextComponent(var1);
      CompoundBinaryTag var3 = SNBT_CODEC.decode(((TextComponent)var1).content());
      return HoverEvent$ShowEntity.showEntity(
         Key.key(var3.getString("type")), UUID.fromString(var3.getString("id")), (Component)var2.decode(var3.getString("name"))
      );
   }

   @NotNull
   @Override
   public Component serializeShowEntity(HoverEvent$ShowEntity var1, Codec$Encoder<Component, String, ? extends RuntimeException> var2) {
      CompoundBinaryTag$Builder var3 = CompoundBinaryTag.builder().putString("id", var1.id().toString()).putString("type", var1.type().asString());
      Component var4 = var1.name();
      if (var4 != null) {
         var3.putString("name", (String)var2.encode(var4));
      }

      return Component.text(SNBT_CODEC.encode(var3.build()));
   }

   private static void assertTextComponent(Component var0) {
      if (!(var0 instanceof TextComponent) || !var0.children().isEmpty()) {
         throw new IllegalArgumentException("Legacy events must be single Component instances");
      }
   }
}
