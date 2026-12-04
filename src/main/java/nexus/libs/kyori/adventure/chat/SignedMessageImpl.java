/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.chat;

import java.security.SecureRandom;
import java.time.Instant;
import nexus.libs.kyori.adventure.chat.SignedMessage;
import nexus.libs.kyori.adventure.chat.SignedMessage$Signature;
import nexus.libs.kyori.adventure.identity.Identity;
import nexus.libs.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class SignedMessageImpl
implements SignedMessage {
    static final SecureRandom RANDOM = new SecureRandom();
    private final Instant instant = Instant.now();
    private final long salt = RANDOM.nextLong();
    private final String message;
    private final Component unsignedContent;

    SignedMessageImpl(String string, Component component) {
        this.message = string;
        this.unsignedContent = component;
    }

    @Override
    @NotNull
    public Instant timestamp() {
        return this.instant;
    }

    @Override
    public long salt() {
        return this.salt;
    }

    @Override
    public SignedMessage$Signature signature() {
        return null;
    }

    @Override
    @Nullable
    public Component unsignedContent() {
        return this.unsignedContent;
    }

    @Override
    @NotNull
    public String message() {
        return this.message;
    }

    @Override
    @NotNull
    public Identity identity() {
        return Identity.nil();
    }
}

