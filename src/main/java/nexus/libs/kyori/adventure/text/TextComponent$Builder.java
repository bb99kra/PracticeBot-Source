/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text;

import nexus.libs.kyori.adventure.text.ComponentBuilder;
import nexus.libs.kyori.adventure.text.TextComponent;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public interface TextComponent$Builder
extends ComponentBuilder<TextComponent, TextComponent$Builder> {
    @NotNull
    public String content();

    @Contract(value="_ -> this")
    @NotNull
    public TextComponent$Builder content(@NotNull String var1);
}

