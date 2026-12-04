/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.minimessage.translation;

import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.minimessage.MiniMessage;
import nexus.libs.kyori.adventure.text.minimessage.translation.MiniMessageTranslationStoreImpl;
import nexus.libs.kyori.adventure.translation.TranslationStore$StringBased;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface MiniMessageTranslationStore
extends TranslationStore$StringBased<String> {
    @NotNull
    public static MiniMessageTranslationStore create(@NotNull Key key) {
        return MiniMessageTranslationStore.create(key, MiniMessage.miniMessage());
    }

    @NotNull
    public static MiniMessageTranslationStore create(@NotNull Key key, @NotNull MiniMessage miniMessage) {
        return new MiniMessageTranslationStoreImpl(key, miniMessage);
    }
}

