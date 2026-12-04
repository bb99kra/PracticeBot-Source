/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.chat;

import nexus.libs.kyori.adventure.chat.ChatType;
import nexus.libs.kyori.adventure.chat.ChatType$Bound;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class ChatTypeImpl$BoundImpl
implements ChatType$Bound {
    private final ChatType chatType;
    private final Component name;
    @Nullable
    private final Component target;

    ChatTypeImpl$BoundImpl(ChatType chatType, Component component, @Nullable Component component2) {
        this.chatType = chatType;
        this.name = component;
        this.target = component2;
    }

    @Override
    @NotNull
    public ChatType type() {
        return this.chatType;
    }

    @Override
    @NotNull
    public Component name() {
        return this.name;
    }

    @Override
    @Nullable
    public Component target() {
        return this.target;
    }

    public String toString() {
        return Internals.toString(this);
    }
}

