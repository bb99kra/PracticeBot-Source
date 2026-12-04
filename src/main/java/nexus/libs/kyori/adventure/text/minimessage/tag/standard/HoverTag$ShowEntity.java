package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import java.util.UUID;
import nexus.libs.kyori.adventure.key.InvalidKeyException;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.event.HoverEvent$ShowEntity;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.TokenEmitter;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import org.jetbrains.annotations.NotNull;

final class HoverTag$ShowEntity implements HoverTag$ActionHandler<HoverEvent$ShowEntity> {
   static final HoverTag$ShowEntity INSTANCE = new HoverTag$ShowEntity();

   private HoverTag$ShowEntity() {
   }

   public HoverEvent$ShowEntity parse(@NotNull ArgumentQueue var1, @NotNull Context var2) {
      try {
         Key var3 = Key.key(var1.popOr("Show entity needs a type argument").value());
         UUID var4 = UUID.fromString(var1.popOr("Show entity needs an entity UUID").value());
         if (var1.hasNext()) {
            Component var5 = var2.deserialize(var1.pop().value());
            return HoverEvent$ShowEntity.showEntity(var3, var4, var5);
         } else {
            return HoverEvent$ShowEntity.showEntity(var3, var4);
         }
      } catch (InvalidKeyException | IllegalArgumentException var6) {
         throw var2.newException("Exception parsing show_entity hover", var6, var1);
      }
   }

   public void emit(HoverEvent$ShowEntity var1, TokenEmitter var2) {
      var2.argument(HoverTag.compactAsString(var1.type())).argument(var1.id().toString());
      if (var1.name() != null) {
         var2.argument(var1.name());
      }
   }
}
