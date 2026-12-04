/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.minimessage.translation;

import java.util.Locale;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.minimessage.MiniMessage;
import nexus.libs.kyori.adventure.text.minimessage.translation.MiniMessageTranslationStoreImpl;
import nexus.libs.kyori.adventure.text.minimessage.translation.MiniMessageTranslationStoreImpl$1;
import nexus.libs.kyori.adventure.text.minimessage.translation.MiniMessageTranslator;
import nexus.libs.kyori.adventure.util.TriState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class MiniMessageTranslationStoreImpl$Translator
extends MiniMessageTranslator {
    final /* synthetic */ MiniMessageTranslationStoreImpl this$0;

    private MiniMessageTranslationStoreImpl$Translator(@NotNull MiniMessageTranslationStoreImpl miniMessageTranslationStoreImpl, MiniMessage miniMessage) {
        this.this$0 = miniMessageTranslationStoreImpl;
        super(miniMessage);
    }

    @Override
    @Nullable
    protected String getMiniMessageString(@NotNull String string, @NotNull Locale locale) {
        return (String)MiniMessageTranslationStoreImpl.access$100(this.this$0, string, locale);
    }

    @Override
    @NotNull
    public Key name() {
        return this.this$0.name();
    }

    @Override
    @NotNull
    public TriState hasAnyTranslations() {
        return this.this$0.hasAnyTranslations();
    }

    /* synthetic */ MiniMessageTranslationStoreImpl$Translator(MiniMessageTranslationStoreImpl miniMessageTranslationStoreImpl, MiniMessage miniMessage, MiniMessageTranslationStoreImpl$1 miniMessageTranslationStoreImpl$1) {
        this(miniMessageTranslationStoreImpl, miniMessage);
    }
}

