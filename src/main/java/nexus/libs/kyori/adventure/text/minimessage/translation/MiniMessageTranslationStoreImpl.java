/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.minimessage.translation;

import java.text.MessageFormat;
import java.util.Locale;
import java.util.Objects;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.TranslatableComponent;
import nexus.libs.kyori.adventure.text.minimessage.MiniMessage;
import nexus.libs.kyori.adventure.text.minimessage.translation.MiniMessageTranslationStore;
import nexus.libs.kyori.adventure.text.minimessage.translation.MiniMessageTranslationStoreImpl$Translator;
import nexus.libs.kyori.adventure.translation.AbstractTranslationStore$StringBased;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class MiniMessageTranslationStoreImpl
extends AbstractTranslationStore$StringBased<String>
implements MiniMessageTranslationStore {
    private final MiniMessageTranslationStoreImpl$Translator translator;

    MiniMessageTranslationStoreImpl(@NotNull Key key, @NotNull MiniMessage miniMessage) {
        super(key);
        this.translator = new MiniMessageTranslationStoreImpl$Translator(this, Objects.requireNonNull(miniMessage, "miniMessage"), null);
    }

    @Override
    @NotNull
    protected String parse(@NotNull String string, @NotNull Locale locale) {
        return string;
    }

    @Override
    @Nullable
    public MessageFormat translate(@NotNull String string, @NotNull Locale locale) {
        return null;
    }

    @Override
    @Nullable
    public Component translate(@NotNull TranslatableComponent translatableComponent, @NotNull Locale locale) {
        return this.translator.translate(translatableComponent, locale);
    }

    static /* synthetic */ Object access$100(MiniMessageTranslationStoreImpl miniMessageTranslationStoreImpl, String string, Locale locale) {
        return miniMessageTranslationStoreImpl.translationValue(string, locale);
    }
}

