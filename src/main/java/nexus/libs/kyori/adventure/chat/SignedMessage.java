/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.chat;

import java.time.Instant;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.chat.SignedMessage$Signature;
import nexus.libs.kyori.adventure.chat.SignedMessageImpl;
import nexus.libs.kyori.adventure.chat.SignedMessageImpl$SignatureImpl;
import nexus.libs.kyori.adventure.identity.Identified;
import nexus.libs.kyori.adventure.identity.Identity;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.examination.Examinable;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface SignedMessage
extends Identified,
Examinable {
    @Contract(value="_ -> new", pure=true)
    @NotNull
    public static SignedMessage$Signature signature(byte[] byArray) {
        return new SignedMessageImpl$SignatureImpl(byArray);
    }

    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static SignedMessage system(@NotNull String string, @Nullable ComponentLike componentLike) {
        return new SignedMessageImpl(string, ComponentLike.unbox(componentLike));
    }

    @Contract(pure=true)
    @NotNull
    public Instant timestamp();

    @Contract(pure=true)
    public long salt();

    @Contract(pure=true)
    @Nullable
    public SignedMessage$Signature signature();

    @Contract(pure=true)
    @Nullable
    public Component unsignedContent();

    @Contract(pure=true)
    @NotNull
    public String message();

    @Contract(pure=true)
    default public boolean isSystem() {
        return this.identity() == Identity.nil();
    }

    @Contract(pure=true)
    default public boolean canDelete() {
        return this.signature() != null;
    }

    @Override
    @NotNull
    default public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("timestamp", this.timestamp()), ExaminableProperty.of("salt", this.salt()), ExaminableProperty.of("signature", this.signature()), ExaminableProperty.of("unsignedContent", this.unsignedContent()), ExaminableProperty.of("message", this.message()));
    }
}

