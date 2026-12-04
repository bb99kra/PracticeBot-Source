/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.audience;

import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
import nexus.libs.kyori.adventure.audience.Audience;
import nexus.libs.kyori.adventure.audience.MessageType;
import nexus.libs.kyori.adventure.chat.ChatType$Bound;
import nexus.libs.kyori.adventure.chat.SignedMessage;
import nexus.libs.kyori.adventure.chat.SignedMessage$Signature;
import nexus.libs.kyori.adventure.identity.Identified;
import nexus.libs.kyori.adventure.identity.Identity;
import nexus.libs.kyori.adventure.inventory.Book$Builder;
import nexus.libs.kyori.adventure.pointer.Pointer;
import nexus.libs.kyori.adventure.resource.ResourcePackInfoLike;
import nexus.libs.kyori.adventure.resource.ResourcePackRequest;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class EmptyAudience
implements Audience {
    static final EmptyAudience INSTANCE = new EmptyAudience();

    EmptyAudience() {
    }

    @Override
    @NotNull
    public <T> Optional<T> get(@NotNull Pointer<T> pointer) {
        return Optional.empty();
    }

    @Override
    @Contract(value="_, null -> null; _, !null -> !null")
    @Nullable
    public <T> T getOrDefault(@NotNull Pointer<T> pointer, @Nullable T t2) {
        return t2;
    }

    @Override
    public <T> T getOrDefaultFrom(@NotNull Pointer<T> pointer, @NotNull Supplier<? extends T> supplier) {
        return supplier.get();
    }

    @Override
    @NotNull
    public Audience filterAudience(@NotNull Predicate<? super Audience> predicate) {
        return this;
    }

    @Override
    public void forEachAudience(@NotNull Consumer<? super Audience> consumer) {
    }

    @Override
    public void sendMessage(@NotNull ComponentLike componentLike) {
    }

    @Override
    public void sendMessage(@NotNull Component component) {
    }

    @Override
    @Deprecated
    public void sendMessage(@NotNull Identified identified, @NotNull Component component, @NotNull MessageType messageType) {
    }

    @Override
    @Deprecated
    public void sendMessage(@NotNull Identity identity, @NotNull Component component, @NotNull MessageType messageType) {
    }

    @Override
    public void sendMessage(@NotNull Component component, ChatType$Bound chatType$Bound) {
    }

    @Override
    public void sendMessage(@NotNull SignedMessage signedMessage, ChatType$Bound chatType$Bound) {
    }

    @Override
    public void deleteMessage(SignedMessage$Signature signedMessage$Signature) {
    }

    @Override
    public void sendActionBar(@NotNull ComponentLike componentLike) {
    }

    @Override
    public void sendPlayerListHeader(@NotNull ComponentLike componentLike) {
    }

    @Override
    public void sendPlayerListFooter(@NotNull ComponentLike componentLike) {
    }

    @Override
    public void sendPlayerListHeaderAndFooter(@NotNull ComponentLike componentLike, @NotNull ComponentLike componentLike2) {
    }

    @Override
    public void openBook(Book$Builder book$Builder) {
    }

    @Override
    public void sendResourcePacks(@NotNull ResourcePackInfoLike resourcePackInfoLike, ResourcePackInfoLike ... resourcePackInfoLikeArray) {
    }

    @Override
    public void removeResourcePacks(@NotNull ResourcePackRequest resourcePackRequest) {
    }

    @Override
    public void removeResourcePacks(@NotNull ResourcePackInfoLike resourcePackInfoLike, ResourcePackInfoLike ... resourcePackInfoLikeArray) {
    }

    public boolean equals(Object object) {
        return this == object;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        return "EmptyAudience";
    }
}

