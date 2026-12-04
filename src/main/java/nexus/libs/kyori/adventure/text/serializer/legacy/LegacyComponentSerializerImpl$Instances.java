package nexus.libs.kyori.adventure.text.serializer.legacy;

import nexus.libs.kyori.adventure.text.flattener.ComponentFlattener;

final class LegacyComponentSerializerImpl$Instances {
   static final LegacyComponentSerializer SECTION = LegacyComponentSerializerImpl.access$000()
      .map(LegacyComponentSerializer$Provider::legacySection)
      .orElseGet(() -> new LegacyComponentSerializerImpl('§', '#', null, false, false, ComponentFlattener.basic(), CharacterAndFormatSet.DEFAULT));
   static final LegacyComponentSerializer AMPERSAND = LegacyComponentSerializerImpl.access$000()
      .map(LegacyComponentSerializer$Provider::legacyAmpersand)
      .orElseGet(() -> new LegacyComponentSerializerImpl('&', '#', null, false, false, ComponentFlattener.basic(), CharacterAndFormatSet.DEFAULT));
}
