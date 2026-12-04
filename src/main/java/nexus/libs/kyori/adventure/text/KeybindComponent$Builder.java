/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text;

import java.util.Objects;
import nexus.libs.kyori.adventure.text.ComponentBuilder;
import nexus.libs.kyori.adventure.text.KeybindComponent;
import nexus.libs.kyori.adventure.text.KeybindComponent$KeybindLike;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public interface KeybindComponent$Builder
extends ComponentBuilder<KeybindComponent, KeybindComponent$Builder> {
    @Contract(value="_ -> this")
    @NotNull
    public KeybindComponent$Builder keybind(@NotNull String var1);

    @Contract(pure=true)
    @NotNull
    default public KeybindComponent$Builder keybind(@NotNull KeybindComponent$KeybindLike keybindComponent$KeybindLike) {
        return this.keybind(Objects.requireNonNull(keybindComponent$KeybindLike, "keybind").asKeybind());
    }
}

