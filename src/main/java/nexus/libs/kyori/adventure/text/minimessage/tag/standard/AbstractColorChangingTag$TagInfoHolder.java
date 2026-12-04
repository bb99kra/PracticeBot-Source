/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import java.util.function.Consumer;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.VirtualComponentRenderer;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.Emitable;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.TokenEmitter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class AbstractColorChangingTag$TagInfoHolder
implements VirtualComponentRenderer<Void>,
Emitable {
    private final Consumer<TokenEmitter> output;
    private final Component originalComp;

    AbstractColorChangingTag$TagInfoHolder(Consumer<TokenEmitter> consumer, Component component) {
        this.output = consumer;
        this.originalComp = component;
    }

    @Override
    public ComponentLike apply(@NotNull Void void_) {
        return this.originalComp;
    }

    @Override
    @NotNull
    public String fallbackString() {
        return "";
    }

    @Override
    public void emit(@NotNull TokenEmitter tokenEmitter) {
        this.output.accept(tokenEmitter);
    }

    @Override
    @Nullable
    public Component substitute() {
        return this.originalComp;
    }
}

