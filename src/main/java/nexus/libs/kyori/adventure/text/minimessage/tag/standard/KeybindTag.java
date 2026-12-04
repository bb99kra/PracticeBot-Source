package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.KeybindComponent;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.Emitable;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.jetbrains.annotations.Nullable;

final class KeybindTag {
   public static final String KEYBIND = "key";
   static final TagResolver RESOLVER = SerializableResolver.claimingComponent("key", KeybindTag::create, KeybindTag::emit);

   private KeybindTag() {
   }

   static Tag create(ArgumentQueue var0, Context var1) {
      return Tag.inserting((Component)Component.keybind(var0.popOr("A keybind id is required").value()));
   }

   @Nullable
   static Emitable emit(Component var0) {
      if (!(var0 instanceof KeybindComponent)) {
         return null;
      } else {
         String var1 = ((KeybindComponent)var0).keybind();
         return var1x -> var1x.tag("key").argument(var1);
      }
   }
}
