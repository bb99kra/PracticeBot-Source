/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$OverrideOnly
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.audience;

import java.util.Collections;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
import nexus.libs.kyori.adventure.audience.Audience;
import nexus.libs.kyori.adventure.audience.Audiences;
import nexus.libs.kyori.adventure.audience.ForwardingAudience;
import nexus.libs.kyori.adventure.audience.MessageType;
import nexus.libs.kyori.adventure.bossbar.BossBar;
import nexus.libs.kyori.adventure.chat.ChatType$Bound;
import nexus.libs.kyori.adventure.chat.SignedMessage;
import nexus.libs.kyori.adventure.chat.SignedMessage$Signature;
import nexus.libs.kyori.adventure.dialog.DialogLike;
import nexus.libs.kyori.adventure.identity.Identified;
import nexus.libs.kyori.adventure.identity.Identity;
import nexus.libs.kyori.adventure.inventory.Book;
import nexus.libs.kyori.adventure.pointer.Pointer;
import nexus.libs.kyori.adventure.pointer.Pointers;
import nexus.libs.kyori.adventure.resource.ResourcePackRequest;
import nexus.libs.kyori.adventure.sound.Sound;
import nexus.libs.kyori.adventure.sound.Sound$Emitter;
import nexus.libs.kyori.adventure.sound.SoundStop;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.title.TitlePart;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface ForwardingAudience$Single
extends ForwardingAudience {
    @ApiStatus.OverrideOnly
    @NotNull
    public Audience audience();

    @Override
    @Deprecated
    @NotNull
    default public Iterable<? extends Audience> audiences() {
        return Collections.singleton(this.audience());
    }

    @Override
    @NotNull
    default public <T> Optional<T> get(@NotNull Pointer<T> pointer) {
        return this.audience().get(pointer);
    }

    @Override
    @Contract(value="_, null -> null; _, !null -> !null")
    @Nullable
    default public <T> T getOrDefault(@NotNull Pointer<T> pointer, @Nullable T t2) {
        return this.audience().getOrDefault(pointer, t2);
    }

    @Override
    default public <T> T getOrDefaultFrom(@NotNull Pointer<T> pointer, @NotNull Supplier<? extends T> supplier) {
        return this.audience().getOrDefaultFrom(pointer, supplier);
    }

    @Override
    @NotNull
    default public Audience filterAudience(@NotNull Predicate<? super Audience> predicate) {
        Audience audience = this.audience();
        return predicate.test(audience) ? this : Audience.empty();
    }

    @Override
    default public void forEachAudience(@NotNull Consumer<? super Audience> consumer) {
        this.audience().forEachAudience(consumer);
    }

    @Override
    @NotNull
    default public Pointers pointers() {
        return this.audience().pointers();
    }

    @Override
    default public void sendMessage(@NotNull Component component) {
        this.audience().sendMessage(component);
    }

    @Override
    default public void sendMessage(@NotNull Component component, ChatType$Bound chatType$Bound) {
        this.audience().sendMessage(component, chatType$Bound);
    }

    @Override
    default public void sendMessage(@NotNull SignedMessage signedMessage, ChatType$Bound chatType$Bound) {
        this.audience().sendMessage(signedMessage, chatType$Bound);
    }

    @Override
    default public void deleteMessage(SignedMessage$Signature signedMessage$Signature) {
        this.audience().deleteMessage(signedMessage$Signature);
    }

    @Override
    @Deprecated
    default public void sendMessage(@NotNull Identified identified, @NotNull Component component, @NotNull MessageType messageType) {
        this.audience().sendMessage(identified, component, messageType);
    }

    @Override
    @Deprecated
    default public void sendMessage(@NotNull Identity identity, @NotNull Component component, @NotNull MessageType messageType) {
        this.audience().sendMessage(identity, component, messageType);
    }

    @Override
    default public void sendActionBar(@NotNull Component component) {
        this.audience().sendActionBar(component);
    }

    @Override
    default public void sendPlayerListHeader(@NotNull Component component) {
        this.audience().sendPlayerListHeader(component);
    }

    @Override
    default public void sendPlayerListFooter(@NotNull Component component) {
        this.audience().sendPlayerListFooter(component);
    }

    @Override
    default public void sendPlayerListHeaderAndFooter(@NotNull Component component, @NotNull Component component2) {
        this.audience().sendPlayerListHeaderAndFooter(component, component2);
    }

    @Override
    default public <T> void sendTitlePart(@NotNull TitlePart<T> titlePart, @NotNull T t2) {
        this.audience().sendTitlePart(titlePart, t2);
    }

    @Override
    default public void clearTitle() {
        this.audience().clearTitle();
    }

    @Override
    default public void resetTitle() {
        this.audience().resetTitle();
    }

    @Override
    default public void showBossBar(@NotNull BossBar bossBar) {
        this.audience().showBossBar(bossBar);
    }

    @Override
    default public void hideBossBar(@NotNull BossBar bossBar) {
        this.audience().hideBossBar(bossBar);
    }

    @Override
    default public void playSound(@NotNull Sound sound) {
        this.audience().playSound(sound);
    }

    @Override
    default public void playSound(@NotNull Sound sound, double d2, double d3, double d4) {
        this.audience().playSound(sound, d2, d3, d4);
    }

    @Override
    default public void playSound(@NotNull Sound sound, Sound$Emitter sound$Emitter) {
        this.audience().playSound(sound, sound$Emitter);
    }

    @Override
    default public void stopSound(@NotNull SoundStop soundStop) {
        this.audience().stopSound(soundStop);
    }

    @Override
    default public void openBook(@NotNull Book book) {
        this.audience().openBook(book);
    }

    @Override
    default public void sendResourcePacks(@NotNull ResourcePackRequest resourcePackRequest) {
        this.audience().sendResourcePacks(resourcePackRequest.callback(Audiences.unwrapCallback(this, this.audience(), resourcePackRequest.callback())));
    }

    @Override
    default public void removeResourcePacks(@NotNull Iterable<UUID> iterable) {
        this.audience().removeResourcePacks(iterable);
    }

    @Override
    default public void removeResourcePacks(@NotNull UUID uUID, UUID ... uUIDArray) {
        this.audience().removeResourcePacks(uUID, uUIDArray);
    }

    @Override
    default public void clearResourcePacks() {
        this.audience().clearResourcePacks();
    }

    @Override
    default public void showDialog(@NotNull DialogLike dialogLike) {
        this.audience().showDialog(dialogLike);
    }

    @Override
    default public void closeDialog() {
        this.audience().closeDialog();
    }
}

