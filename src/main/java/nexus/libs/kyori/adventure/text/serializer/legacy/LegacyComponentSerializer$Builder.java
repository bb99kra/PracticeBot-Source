/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.serializer.legacy;

import java.util.List;
import java.util.regex.Pattern;
import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import nexus.libs.kyori.adventure.text.flattener.ComponentFlattener;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.text.serializer.legacy.CharacterAndFormat;
import nexus.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import nexus.libs.kyori.adventure.util.Buildable$Builder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface LegacyComponentSerializer$Builder
extends AbstractBuilder<LegacyComponentSerializer>,
Buildable$Builder<LegacyComponentSerializer> {
    @NotNull
    public LegacyComponentSerializer$Builder character(char var1);

    @NotNull
    public LegacyComponentSerializer$Builder hexCharacter(char var1);

    @NotNull
    public LegacyComponentSerializer$Builder extractUrls();

    @NotNull
    public LegacyComponentSerializer$Builder extractUrls(@NotNull Pattern var1);

    @NotNull
    public LegacyComponentSerializer$Builder extractUrls(@Nullable Style var1);

    @NotNull
    public LegacyComponentSerializer$Builder extractUrls(@NotNull Pattern var1, @Nullable Style var2);

    @NotNull
    public LegacyComponentSerializer$Builder hexColors();

    @NotNull
    public LegacyComponentSerializer$Builder useUnusualXRepeatedCharacterHexFormat();

    @NotNull
    public LegacyComponentSerializer$Builder flattener(@NotNull ComponentFlattener var1);

    @NotNull
    public LegacyComponentSerializer$Builder formats(@NotNull List<CharacterAndFormat> var1);

    @Override
    @NotNull
    public LegacyComponentSerializer build();
}

