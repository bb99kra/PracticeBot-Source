/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.text.serializer.legacy;

import nexus.libs.kyori.adventure.text.format.TextFormat;
import nexus.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$1;
import nexus.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$FormatCodeType;

final class LegacyComponentSerializerImpl$DecodedFormat {
    final LegacyComponentSerializerImpl.FormatCodeType encodedFormat;
    final TextFormat format;

    private LegacyComponentSerializerImpl$DecodedFormat(LegacyComponentSerializerImpl.FormatCodeType formatCodeType, TextFormat textFormat) {
        if (textFormat == null) {
            throw new IllegalStateException("No format found");
        }
        this.encodedFormat = formatCodeType;
        this.format = textFormat;
    }

    /* synthetic */ LegacyComponentSerializerImpl$DecodedFormat(LegacyComponentSerializerImpl.FormatCodeType formatCodeType, TextFormat textFormat, LegacyComponentSerializerImpl$1 legacyComponentSerializerImpl$1) {
        this(formatCodeType, textFormat);
    }
}

