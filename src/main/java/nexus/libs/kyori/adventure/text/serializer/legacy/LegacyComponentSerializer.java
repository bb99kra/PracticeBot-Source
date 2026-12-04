/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.serializer.legacy;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.TextComponent;
import nexus.libs.kyori.adventure.text.serializer.ComponentSerializer;
import nexus.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer$Builder;
import nexus.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl;
import nexus.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$BuilderImpl;
import nexus.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Instances;
import nexus.libs.kyori.adventure.text.serializer.legacy.LegacyFormat;
import nexus.libs.kyori.adventure.util.Buildable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface LegacyComponentSerializer
extends ComponentSerializer<Component, TextComponent, String>,
Buildable<LegacyComponentSerializer, LegacyComponentSerializer$Builder> {
    public static final char SECTION_CHAR = '\u00a7';
    public static final char AMPERSAND_CHAR = '&';
    public static final char HEX_CHAR = '#';

    @NotNull
    public static LegacyComponentSerializer legacySection() {
        return LegacyComponentSerializerImpl$Instances.SECTION;
    }

    @NotNull
    public static LegacyComponentSerializer legacyAmpersand() {
        return LegacyComponentSerializerImpl$Instances.AMPERSAND;
    }

    @NotNull
    public static LegacyComponentSerializer legacy(char c2) {
        if (c2 == '\u00a7') {
            return LegacyComponentSerializer.legacySection();
        }
        if (c2 == '&') {
            return LegacyComponentSerializer.legacyAmpersand();
        }
        return LegacyComponentSerializer.builder().character(c2).build();
    }

    @Nullable
    public static LegacyFormat parseChar(char c2) {
        return LegacyComponentSerializerImpl.legacyFormat(c2);
    }

    @NotNull
    public static LegacyComponentSerializer$Builder builder() {
        return new LegacyComponentSerializerImpl$BuilderImpl();
    }

    @Override
    @NotNull
    public TextComponent deserialize(@NotNull String var1);

    @Override
    @NotNull
    public String serialize(@NotNull Component var1);
}

