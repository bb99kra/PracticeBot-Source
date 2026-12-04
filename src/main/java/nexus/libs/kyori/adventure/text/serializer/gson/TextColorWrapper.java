/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.serializer.gson;

import nexus.libs.kyori.adventure.text.format.TextColor;
import nexus.libs.kyori.adventure.text.format.TextDecoration;
import org.jetbrains.annotations.Nullable;

final class TextColorWrapper {
    @Nullable
    final TextColor color;
    @Nullable
    final TextDecoration decoration;
    final boolean reset;

    TextColorWrapper(@Nullable TextColor textColor, @Nullable TextDecoration textDecoration, boolean bl2) {
        this.color = textColor;
        this.decoration = textDecoration;
        this.reset = bl2;
    }
}

