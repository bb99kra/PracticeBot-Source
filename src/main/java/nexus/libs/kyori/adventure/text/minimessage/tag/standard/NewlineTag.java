package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.Emitable;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.jetbrains.annotations.Nullable;

final class NewlineTag {
   private static final String BR = "br";
   private static final String NEWLINE = "newline";
   static final TagResolver RESOLVER = SerializableResolver.claimingComponent(
      StandardTags.names("newline", "br"), NewlineTag::create, NewlineTag::claimComponent
   );

   private NewlineTag() {
   }

   static Tag create(ArgumentQueue var0, Context var1) {
      return Tag.selfClosingInserting((Component)Component.newline());
   }

   @Nullable
   static Emitable claimComponent(Component var0) {
      return Component.newline().equals(var0) ? var0x -> var0x.selfClosingTag("br") : null;
   }
}
