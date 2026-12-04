/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.translation;

import java.text.MessageFormat;
import java.util.Locale;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.translation.AbstractTranslationStore$StringBased;
import nexus.libs.kyori.adventure.translation.TranslationRegistry;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class MessageFormatTranslationStore
extends AbstractTranslationStore$StringBased<MessageFormat>
implements TranslationRegistry {
    MessageFormatTranslationStore(Key key) {
        super(key);
    }

    @Override
    @NotNull
    protected MessageFormat parse(@NotNull String string, @NotNull Locale locale) {
        return new MessageFormat(string, locale);
    }

    @Override
    @Nullable
    public MessageFormat translate(@NotNull String string, @NotNull Locale locale) {
        return (MessageFormat)this.translationValue(string, locale);
    }
}

