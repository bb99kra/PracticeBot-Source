/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.event;

import nexus.libs.kyori.adventure.text.event.HoverEvent$Action$Renderer;
import nexus.libs.kyori.adventure.text.event.HoverEvent$ShowItem;
import nexus.libs.kyori.adventure.text.renderer.ComponentRenderer;
import org.jetbrains.annotations.NotNull;

class HoverEvent$Action$2
implements HoverEvent$Action$Renderer<HoverEvent$ShowItem> {
    HoverEvent$Action$2() {
    }

    @Override
    @NotNull
    public <C> HoverEvent$ShowItem render(@NotNull ComponentRenderer<C> componentRenderer, @NotNull C c2, @NotNull HoverEvent$ShowItem hoverEvent$ShowItem) {
        return hoverEvent$ShowItem;
    }
}

