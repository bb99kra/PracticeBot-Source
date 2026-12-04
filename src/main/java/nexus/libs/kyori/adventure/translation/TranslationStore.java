/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.translation;

import java.text.MessageFormat;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.translation.ComponentTranslationStore;
import nexus.libs.kyori.adventure.translation.MessageFormatTranslationStore;
import nexus.libs.kyori.adventure.translation.TranslationStore$StringBased;
import nexus.libs.kyori.adventure.translation.Translator;
import org.jetbrains.annotations.NotNull;

public interface TranslationStore<T>
extends Translator {
    @NotNull
    public static TranslationStore<Component> component(@NotNull Key key) {
        return new ComponentTranslationStore(Objects.requireNonNull(key, "name"));
    }

    public static TranslationStore$StringBased<MessageFormat> messageFormat(@NotNull Key key) {
        return new MessageFormatTranslationStore(Objects.requireNonNull(key, "name"));
    }

    public boolean contains(@NotNull String var1);

    public boolean contains(@NotNull String var1, @NotNull Locale var2);

    @Override
    default public boolean canTranslate(@NotNull String string, @NotNull Locale locale) {
        return Translator.super.canTranslate(string, locale);
    }

    public void defaultLocale(@NotNull Locale var1);

    public void register(@NotNull String var1, @NotNull Locale var2, T var3);

    public void registerAll(@NotNull Locale var1, @NotNull Map<String, T> var2);

    public void registerAll(@NotNull Locale var1, @NotNull Set<String> var2, Function<String, T> var3);

    public void unregister(@NotNull String var1);
}

