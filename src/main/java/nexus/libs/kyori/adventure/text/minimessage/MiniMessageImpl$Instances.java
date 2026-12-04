package nexus.libs.kyori.adventure.text.minimessage;

import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;

final class MiniMessageImpl$Instances {
   static final MiniMessage INSTANCE = MiniMessageImpl.access$000()
      .map(MiniMessage$Provider::miniMessage)
      .orElseGet(() -> new MiniMessageImpl(TagResolver.standard(), false, true, null, MiniMessageImpl.DEFAULT_NO_OP, MiniMessageImpl.DEFAULT_COMPACTING_METHOD));
}
