/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$OverrideOnly
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.audience;

import java.util.ArrayList;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Predicate;
import nexus.libs.kyori.adventure.audience.Audience;
import nexus.libs.kyori.adventure.audience.MessageType;
import nexus.libs.kyori.adventure.bossbar.BossBar;
import nexus.libs.kyori.adventure.chat.ChatType$Bound;
import nexus.libs.kyori.adventure.chat.SignedMessage;
import nexus.libs.kyori.adventure.chat.SignedMessage$Signature;
import nexus.libs.kyori.adventure.dialog.DialogLike;
import nexus.libs.kyori.adventure.identity.Identified;
import nexus.libs.kyori.adventure.identity.Identity;
import nexus.libs.kyori.adventure.inventory.Book;
import nexus.libs.kyori.adventure.pointer.Pointers;
import nexus.libs.kyori.adventure.resource.ResourcePackRequest;
import nexus.libs.kyori.adventure.sound.Sound;
import nexus.libs.kyori.adventure.sound.Sound$Emitter;
import nexus.libs.kyori.adventure.sound.SoundStop;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.title.TitlePart;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@FunctionalInterface
public interface ForwardingAudience
extends Audience {
    @ApiStatus.OverrideOnly
    @NotNull
    public Iterable<? extends Audience> audiences();

    @Override
    @NotNull
    default public Pointers pointers() {
        return Pointers.empty();
    }

    @Override
    @NotNull
    default public Audience filterAudience(@NotNull Predicate<? super Audience> predicate) {
        ArrayList<Audience> arrayList = null;
        for (Audience audience : this.audiences()) {
            Audience audience2;
            if (!predicate.test(audience) || (audience2 = audience.filterAudience(predicate)) == Audience.empty()) continue;
            if (arrayList == null) {
                arrayList = new ArrayList<Audience>();
            }
            arrayList.add(audience2);
        }
        return arrayList != null ? Audience.audience(arrayList) : Audience.empty();
    }

    @Override
    default public void forEachAudience(@NotNull Consumer<? super Audience> consumer) {
        for (Audience audience : this.audiences()) {
            audience.forEachAudience(consumer);
        }
    }

    @Override
    default public void sendMessage(@NotNull Component component) {
        for (Audience audience : this.audiences()) {
            audience.sendMessage(component);
        }
    }

    @Override
    default public void sendMessage(@NotNull Component component, ChatType$Bound chatType$Bound) {
        for (Audience audience : this.audiences()) {
            audience.sendMessage(component, chatType$Bound);
        }
    }

    @Override
    default public void sendMessage(@NotNull SignedMessage signedMessage, ChatType$Bound chatType$Bound) {
        for (Audience audience : this.audiences()) {
            audience.sendMessage(signedMessage, chatType$Bound);
        }
    }

    @Override
    default public void deleteMessage(SignedMessage$Signature signedMessage$Signature) {
        for (Audience audience : this.audiences()) {
            audience.deleteMessage(signedMessage$Signature);
        }
    }

    @Override
    @Deprecated
    default public void sendMessage(@NotNull Identified identified, @NotNull Component component, @NotNull MessageType messageType) {
        for (Audience audience : this.audiences()) {
            audience.sendMessage(identified, component, messageType);
        }
    }

    @Override
    @Deprecated
    default public void sendMessage(@NotNull Identity identity, @NotNull Component component, @NotNull MessageType messageType) {
        for (Audience audience : this.audiences()) {
            audience.sendMessage(identity, component, messageType);
        }
    }

    @Override
    default public void sendActionBar(@NotNull Component component) {
        for (Audience audience : this.audiences()) {
            audience.sendActionBar(component);
        }
    }

    @Override
    default public void sendPlayerListHeader(@NotNull Component component) {
        for (Audience audience : this.audiences()) {
            audience.sendPlayerListHeader(component);
        }
    }

    @Override
    default public void sendPlayerListFooter(@NotNull Component component) {
        for (Audience audience : this.audiences()) {
            audience.sendPlayerListFooter(component);
        }
    }

    @Override
    default public void sendPlayerListHeaderAndFooter(@NotNull Component component, @NotNull Component component2) {
        for (Audience audience : this.audiences()) {
            audience.sendPlayerListHeaderAndFooter(component, component2);
        }
    }

    @Override
    default public <T> void sendTitlePart(@NotNull TitlePart<T> titlePart, @NotNull T t2) {
        for (Audience audience : this.audiences()) {
            audience.sendTitlePart(titlePart, t2);
        }
    }

    @Override
    default public void clearTitle() {
        for (Audience audience : this.audiences()) {
            audience.clearTitle();
        }
    }

    @Override
    default public void resetTitle() {
        for (Audience audience : this.audiences()) {
            audience.resetTitle();
        }
    }

    @Override
    default public void showBossBar(@NotNull BossBar bossBar) {
        for (Audience audience : this.audiences()) {
            audience.showBossBar(bossBar);
        }
    }

    @Override
    default public void hideBossBar(@NotNull BossBar bossBar) {
        for (Audience audience : this.audiences()) {
            audience.hideBossBar(bossBar);
        }
    }

    @Override
    default public void playSound(@NotNull Sound sound) {
        for (Audience audience : this.audiences()) {
            audience.playSound(sound);
        }
    }

    @Override
    default public void playSound(@NotNull Sound sound, double d2, double d3, double d4) {
        for (Audience audience : this.audiences()) {
            audience.playSound(sound, d2, d3, d4);
        }
    }

    @Override
    default public void playSound(@NotNull Sound sound, Sound$Emitter sound$Emitter) {
        for (Audience audience : this.audiences()) {
            audience.playSound(sound, sound$Emitter);
        }
    }

    @Override
    default public void stopSound(@NotNull SoundStop soundStop) {
        for (Audience audience : this.audiences()) {
            audience.stopSound(soundStop);
        }
    }

    @Override
    default public void openBook(@NotNull Book book) {
        for (Audience audience : this.audiences()) {
            audience.openBook(book);
        }
    }

    @Override
    default public void sendResourcePacks(@NotNull ResourcePackRequest resourcePackRequest) {
        for (Audience audience : this.audiences()) {
            audience.sendResourcePacks(resourcePackRequest);
        }
    }

    @Override
    default public void removeResourcePacks(@NotNull Iterable<UUID> iterable) {
        for (Audience audience : this.audiences()) {
            audience.removeResourcePacks(iterable);
        }
    }

    @Override
    default public void removeResourcePacks(@NotNull UUID uUID, UUID ... uUIDArray) {
        for (Audience audience : this.audiences()) {
            audience.removeResourcePacks(uUID, uUIDArray);
        }
    }

    @Override
    default public void clearResourcePacks() {
        for (Audience audience : this.audiences()) {
            audience.clearResourcePacks();
        }
    }

    @Override
    default public void showDialog(@NotNull DialogLike dialogLike) {
        for (Audience audience : this.audiences()) {
            audience.showDialog(dialogLike);
        }
    }

    @Override
    default public void closeDialog() {
        for (Audience audience : this.audiences()) {
            audience.closeDialog();
        }
    }
}

