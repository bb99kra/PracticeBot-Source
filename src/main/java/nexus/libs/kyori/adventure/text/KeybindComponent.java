/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text;

import java.util.Objects;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.text.BuildableComponent;
import nexus.libs.kyori.adventure.text.KeybindComponent$Builder;
import nexus.libs.kyori.adventure.text.KeybindComponent$KeybindLike;
import nexus.libs.kyori.adventure.text.ScopedComponent;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public interface KeybindComponent
extends BuildableComponent<KeybindComponent, KeybindComponent$Builder>,
ScopedComponent<KeybindComponent> {
    @NotNull
    public String keybind();

    @Override
    @Contract(pure=true)
    @NotNull
    public KeybindComponent keybind(@NotNull String var1);

    @Override
    @Contract(pure=true)
    @NotNull
    default public KeybindComponent keybind(@NotNull KeybindComponent$KeybindLike keybindComponent$KeybindLike) {
        return this.keybind(Objects.requireNonNull(keybindComponent$KeybindLike, "keybind").asKeybind());
    }

    @Override
    @NotNull
    default public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.concat(Stream.of(ExaminableProperty.of("keybind", this.keybind())), BuildableComponent.super.examinableProperties());
    }
}

