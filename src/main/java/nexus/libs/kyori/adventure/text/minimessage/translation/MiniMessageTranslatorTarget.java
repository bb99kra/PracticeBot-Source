/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.minimessage.translation;

import nexus.libs.kyori.adventure.pointer.Pointered;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.VirtualComponentRenderer;
import org.jetbrains.annotations.NotNull;

final class MiniMessageTranslatorTarget
implements VirtualComponentRenderer<Void> {
    private final Pointered pointered;

    MiniMessageTranslatorTarget(@NotNull Pointered pointered) {
        this.pointered = pointered;
    }

    @NotNull
    Pointered pointered() {
        return this.pointered;
    }

    @Override
    public ComponentLike apply(@NotNull Void void_) {
        return null;
    }
}

