/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.translation;

import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.adventure.translation.AbstractTranslationStore;
import nexus.libs.kyori.adventure.translation.AbstractTranslationStore$1;
import nexus.libs.kyori.adventure.translation.TranslationLocales;
import nexus.libs.kyori.examination.Examinable;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class AbstractTranslationStore$Translation
implements Examinable {
    private final String key;
    private final Map<Locale, T> translations;
    final /* synthetic */ AbstractTranslationStore this$0;

    private AbstractTranslationStore$Translation(@NotNull AbstractTranslationStore abstractTranslationStore, String string) {
        this.this$0 = abstractTranslationStore;
        this.key = Objects.requireNonNull(string, "key");
        this.translations = new ConcurrentHashMap();
    }

    @Nullable
    private T translate(@NotNull Locale locale) {
        Object t2 = this.translations.get(Objects.requireNonNull(locale, "locale"));
        if (t2 == null && (t2 = this.translations.get(new Locale(locale.getLanguage()))) == null && (t2 = this.translations.get(AbstractTranslationStore.access$300(this.this$0))) == null) {
            t2 = this.translations.get(TranslationLocales.global());
        }
        return t2;
    }

    private void register(@NotNull Locale locale, @NotNull T t2) {
        if (this.translations.putIfAbsent(Objects.requireNonNull(locale, "locale"), Objects.requireNonNull(t2, "translation")) != null) {
            throw new IllegalArgumentException(String.format("Translation already exists: %s for %s", this.key, locale));
        }
    }

    @Override
    @NotNull
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("key", this.key), ExaminableProperty.of("translations", this.translations));
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof AbstractTranslationStore$Translation)) {
            return false;
        }
        AbstractTranslationStore$Translation abstractTranslationStore$Translation = (AbstractTranslationStore$Translation)object;
        return this.key.equals(abstractTranslationStore$Translation.key) && this.translations.equals(abstractTranslationStore$Translation.translations);
    }

    public int hashCode() {
        return Objects.hash(this.key, this.translations);
    }

    public String toString() {
        return Internals.toString(this);
    }

    static /* synthetic */ Object access$000(AbstractTranslationStore$Translation abstractTranslationStore$Translation, Locale locale) {
        return abstractTranslationStore$Translation.translate(locale);
    }

    static /* synthetic */ Map access$100(AbstractTranslationStore$Translation abstractTranslationStore$Translation) {
        return abstractTranslationStore$Translation.translations;
    }

    static /* synthetic */ void access$200(AbstractTranslationStore$Translation abstractTranslationStore$Translation, Locale locale, Object object) {
        abstractTranslationStore$Translation.register(locale, object);
    }

    /* synthetic */ AbstractTranslationStore$Translation(AbstractTranslationStore abstractTranslationStore, String string, AbstractTranslationStore$1 abstractTranslationStore$1) {
        this(abstractTranslationStore, string);
    }
}

