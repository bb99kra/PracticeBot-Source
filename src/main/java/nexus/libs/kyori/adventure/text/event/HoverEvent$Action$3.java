/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.event;

import nexus.libs.kyori.adventure.text.event.HoverEvent$Action$Renderer;
import nexus.libs.kyori.adventure.text.event.HoverEvent$ShowEntity;
import nexus.libs.kyori.adventure.text.renderer.ComponentRenderer;
import org.jetbrains.annotations.NotNull;

class HoverEvent$Action$3
implements HoverEvent$Action$Renderer<HoverEvent$ShowEntity> {
    HoverEvent$Action$3() {
    }

    @Override
    @NotNull
    public <C> HoverEvent$ShowEntity render(@NotNull ComponentRenderer<C> componentRenderer, @NotNull C c2, @NotNull HoverEvent$ShowEntity hoverEvent$ShowEntity) {
        if (HoverEvent$ShowEntity.access$100(hoverEvent$ShowEntity) == null) {
            return hoverEvent$ShowEntity;
        }
        return hoverEvent$ShowEntity.name(componentRenderer.render(HoverEvent$ShowEntity.access$100(hoverEvent$ShowEntity), c2));
    }
}

