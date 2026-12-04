/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text;

import nexus.libs.kyori.adventure.text.TextComponent;
import nexus.libs.kyori.adventure.text.TextComponentImpl$BuilderImpl;
import nexus.libs.kyori.adventure.text.VirtualComponentImpl;
import nexus.libs.kyori.adventure.text.VirtualComponentRenderer;
import org.jetbrains.annotations.NotNull;

final class VirtualComponentImpl$BuilderImpl<C>
extends TextComponentImpl$BuilderImpl {
    private final Class<C> contextType;
    private final VirtualComponentRenderer<C> renderer;

    VirtualComponentImpl$BuilderImpl(VirtualComponentImpl<C> virtualComponentImpl) {
        super(virtualComponentImpl);
        this.contextType = virtualComponentImpl.contextType();
        this.renderer = virtualComponentImpl.renderer();
    }

    @Override
    @NotNull
    public TextComponent build() {
        return VirtualComponentImpl.createVirtual(this.contextType, this.renderer, this.children, this.buildStyle());
    }
}

