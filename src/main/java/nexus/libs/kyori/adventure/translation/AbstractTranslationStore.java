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
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.translation.AbstractTranslationStore$Translation;
import nexus.libs.kyori.adventure.translation.TranslationStore;
import nexus.libs.kyori.adventure.util.TriState;
import nexus.libs.kyori.examination.Examinable;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class AbstractTranslationStore<T>
implements TranslationStore<T>,
Examinable {
    @NotNull
    private final Key name;
    private final Map<String, AbstractTranslationStore$Translation> translations = new ConcurrentHashMap<String, AbstractTranslationStore$Translation>();
    @NotNull
    private volatile Locale defaultLocale = Locale.US;

    protected AbstractTranslationStore(@NotNull Key key) {
        this.name = Objects.requireNonNull(key, "name");
    }

    @Nullable
    public T translationValue(@NotNull String string, @NotNull Locale locale) {
        AbstractTranslationStore$Translation abstractTranslationStore$Translation = this.translations.get(Objects.requireNonNull(string, "key"));
        if (abstractTranslationStore$Translation == null) {
            return null;
        }
        return (T)AbstractTranslationStore$Translation.access$000(abstractTranslationStore$Translation, Objects.requireNonNull(locale, "locale"));
    }

    @Override
    public final boolean contains(@NotNull String string) {
        return this.translations.containsKey(string);
    }

    @Override
    public final boolean contains(@NotNull String string, @NotNull Locale locale) {
        AbstractTranslationStore$Translation abstractTranslationStore$Translation = this.translations.get(Objects.requireNonNull(string, "key"));
        if (abstractTranslationStore$Translation == null) {
            return false;
        }
        return AbstractTranslationStore$Translation.access$100(abstractTranslationStore$Translation).get(Objects.requireNonNull(locale, "locale")) != null;
    }

    @Override
    public final boolean canTranslate(@NotNull String string, @NotNull Locale locale) {
        AbstractTranslationStore$Translation abstractTranslationStore$Translation = this.translations.get(Objects.requireNonNull(string, "key"));
        if (abstractTranslationStore$Translation == null) {
            return false;
        }
        return AbstractTranslationStore$Translation.access$000(abstractTranslationStore$Translation, Objects.requireNonNull(locale, "locale")) != null;
    }

    @Override
    public final void defaultLocale(@NotNull Locale locale) {
        this.defaultLocale = Objects.requireNonNull(locale, "locale");
    }

    @Override
    public final void register(@NotNull String string2, @NotNull Locale locale, @NotNull T t2) {
        AbstractTranslationStore$Translation.access$200(this.translations.computeIfAbsent(string2, string -> new AbstractTranslationStore$Translation(this, (String)string, null)), locale, t2);
    }

    @Override
    public final void registerAll(@NotNull Locale locale, @NotNull Map<String, T> map) {
        this.registerAll(locale, map.keySet(), map::get);
    }

    @Override
    public final void registerAll(@NotNull Locale locale, @NotNull Set<String> set, Function<String, T> function) {
        IllegalArgumentException illegalArgumentException = null;
        int n2 = 0;
        for (String string : set) {
            try {
                this.register(string, locale, function.apply(string));
            }
            catch (IllegalArgumentException illegalArgumentException2) {
                if (illegalArgumentException == null) {
                    illegalArgumentException = illegalArgumentException2;
                }
                ++n2;
            }
        }
        if (illegalArgumentException != null) {
            if (n2 == 1) {
                throw illegalArgumentException;
            }
            if (n2 > 1) {
                throw new IllegalArgumentException(String.format("Invalid key (and %d more)", n2 - 1), illegalArgumentException);
            }
        }
    }

    @Override
    public final void unregister(@NotNull String string) {
        this.translations.remove(string);
    }

    @Override
    @NotNull
    public final Key name() {
        return this.name;
    }

    @Override
    @NotNull
    public final TriState hasAnyTranslations() {
        return TriState.byBoolean(!this.translations.isEmpty());
    }

    @Override
    @NotNull
    public final Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("translations", this.translations));
    }

    public final boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof AbstractTranslationStore)) {
            return false;
        }
        AbstractTranslationStore abstractTranslationStore = (AbstractTranslationStore)object;
        return this.name.equals(abstractTranslationStore.name);
    }

    public final int hashCode() {
        return this.name.hashCode();
    }

    @NotNull
    public final String toString() {
        return Internals.toString(this);
    }

    static /* synthetic */ Locale access$300(AbstractTranslationStore abstractTranslationStore) {
        return abstractTranslationStore.defaultLocale;
    }
}

