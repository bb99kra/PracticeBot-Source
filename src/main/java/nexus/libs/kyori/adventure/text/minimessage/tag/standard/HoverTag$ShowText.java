/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.TokenEmitter;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.standard.HoverTag$ActionHandler;
import org.jetbrains.annotations.NotNull;

final class HoverTag$ShowText
implements HoverTag$ActionHandler<Component> {
    private static final HoverTag$ShowText INSTANCE = new HoverTag$ShowText();

    private HoverTag$ShowText() {
    }

    @Override
    @NotNull
    public Component parse(@NotNull ArgumentQueue argumentQueue, @NotNull Context context) {
        return context.deserialize(argumentQueue.popOr("show_text action requires a message").value());
    }

    @Override
    public void emit(Component component, TokenEmitter tokenEmitter) {
        tokenEmitter.argument(component);
    }

    static /* synthetic */ HoverTag$ShowText access$000() {
        return INSTANCE;
    }
}

