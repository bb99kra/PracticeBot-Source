/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.text.serializer.legacy;

import nexus.libs.kyori.adventure.text.flattener.ComponentFlattener;
import nexus.libs.kyori.adventure.text.serializer.legacy.CharacterAndFormatSet;
import nexus.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import nexus.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer$Provider;
import nexus.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl;

final class LegacyComponentSerializerImpl$Instances {
    static final LegacyComponentSerializer SECTION = LegacyComponentSerializerImpl.access$000().map(LegacyComponentSerializer$Provider::legacySection).orElseGet(() -> new LegacyComponentSerializerImpl('\u00a7', '#', null, false, false, ComponentFlattener.basic(), CharacterAndFormatSet.DEFAULT));
    static final LegacyComponentSerializer AMPERSAND = LegacyComponentSerializerImpl.access$000().map(LegacyComponentSerializer$Provider::legacyAmpersand).orElseGet(() -> new LegacyComponentSerializerImpl('&', '#', null, false, false, ComponentFlattener.basic(), CharacterAndFormatSet.DEFAULT));

    LegacyComponentSerializerImpl$Instances() {
    }
}

