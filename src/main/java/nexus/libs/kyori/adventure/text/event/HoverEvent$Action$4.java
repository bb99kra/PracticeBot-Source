/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.event;

import nexus.libs.kyori.adventure.text.event.HoverEvent$Action$Renderer;
import nexus.libs.kyori.adventure.text.renderer.ComponentRenderer;
import org.jetbrains.annotations.NotNull;

class HoverEvent$Action$4
implements HoverEvent$Action$Renderer<String> {
    HoverEvent$Action$4() {
    }

    @Override
    @NotNull
    public <C> String render(@NotNull ComponentRenderer<C> componentRenderer, @NotNull C c2, @NotNull String string) {
        return string;
    }
}

