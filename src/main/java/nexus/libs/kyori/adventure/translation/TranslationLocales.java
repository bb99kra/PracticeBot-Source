/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.translation;

import java.util.Locale;
import java.util.function.Supplier;
import nexus.libs.kyori.adventure.internal.properties.AdventureProperties;
import nexus.libs.kyori.adventure.translation.Translator;

final class TranslationLocales {
    private static final Supplier<Locale> GLOBAL;

    private TranslationLocales() {
    }

    static Locale global() {
        return GLOBAL.get();
    }

    static {
        String string = AdventureProperties.DEFAULT_TRANSLATION_LOCALE.value();
        if (string == null || string.isEmpty()) {
            GLOBAL = () -> Locale.US;
        } else if (string.equals("system")) {
            GLOBAL = Locale::getDefault;
        } else {
            Locale locale = Translator.parseLocale(string);
            GLOBAL = () -> locale;
        }
    }
}

