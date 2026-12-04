/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.event;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.event.HoverEvent$Action$Renderer;
import nexus.libs.kyori.adventure.text.renderer.ComponentRenderer;
import org.jetbrains.annotations.NotNull;

class HoverEvent$Action$1
implements HoverEvent$Action$Renderer<Component> {
    HoverEvent$Action$1() {
    }

    @Override
    @NotNull
    public <C> Component render(@NotNull ComponentRenderer<C> componentRenderer, @NotNull C c2, @NotNull Component component) {
        return componentRenderer.render(component, c2);
    }
}

