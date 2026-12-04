/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text;

import java.util.Objects;
import nexus.libs.kyori.adventure.text.AbstractComponentBuilder;
import nexus.libs.kyori.adventure.text.KeybindComponent;
import nexus.libs.kyori.adventure.text.KeybindComponent$Builder;
import nexus.libs.kyori.adventure.text.KeybindComponentImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class KeybindComponentImpl$BuilderImpl
extends AbstractComponentBuilder<KeybindComponent, KeybindComponent$Builder>
implements KeybindComponent$Builder {
    @Nullable
    private String keybind;

    KeybindComponentImpl$BuilderImpl() {
    }

    KeybindComponentImpl$BuilderImpl(@NotNull KeybindComponent keybindComponent) {
        super(keybindComponent);
        this.keybind = keybindComponent.keybind();
    }

    @Override
    @NotNull
    public KeybindComponent$Builder keybind(@NotNull String string) {
        this.keybind = Objects.requireNonNull(string, "keybind");
        return this;
    }

    @Override
    @NotNull
    public KeybindComponent build() {
        if (this.keybind == null) {
            throw new IllegalStateException("keybind must be set");
        }
        return KeybindComponentImpl.create(this.children, this.buildStyle(), this.keybind);
    }
}

