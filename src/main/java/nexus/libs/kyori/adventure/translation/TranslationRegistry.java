/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.translation;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.MessageFormat;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.PropertyResourceBundle;
import java.util.ResourceBundle;
import java.util.Set;
import java.util.function.Function;
import java.util.regex.Pattern;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.translation.MessageFormatTranslationStore;
import nexus.libs.kyori.adventure.translation.TranslationStore$StringBased;
import nexus.libs.kyori.adventure.translation.Translator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Deprecated
public interface TranslationRegistry
extends TranslationStore$StringBased<MessageFormat>,
Translator {
    @Deprecated
    public static final Pattern SINGLE_QUOTE_PATTERN = Pattern.compile("'");

    @Deprecated
    @NotNull
    public static TranslationRegistry create(Key key) {
        return new MessageFormatTranslationStore(Objects.requireNonNull(key, "name"));
    }

    @Override
    @Deprecated
    public boolean contains(@NotNull String var1);

    @Override
    @Deprecated
    @Nullable
    public MessageFormat translate(@NotNull String var1, @NotNull Locale var2);

    @Override
    @Deprecated
    public void defaultLocale(@NotNull Locale var1);

    @Override
    @Deprecated
    public void register(@NotNull String var1, @NotNull Locale var2, @NotNull MessageFormat var3);

    @Override
    @Deprecated
    default public void registerAll(@NotNull Locale locale, @NotNull Map<String, MessageFormat> map) {
        this.registerAll(locale, map.keySet(), map::get);
    }

    @Override
    @Deprecated
    default public void registerAll(@NotNull Locale locale, @NotNull Path path, boolean bl2) {
        try (BufferedReader bufferedReader = Files.newBufferedReader(path, StandardCharsets.UTF_8);){
            this.registerAll(locale, new PropertyResourceBundle(bufferedReader), bl2);
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    @Override
    @Deprecated
    default public void registerAll(@NotNull Locale locale, @NotNull ResourceBundle resourceBundle, boolean bl2) {
        this.registerAll(locale, resourceBundle.keySet(), (String string) -> {
            String string2 = resourceBundle.getString((String)string);
            return new MessageFormat(bl2 ? SINGLE_QUOTE_PATTERN.matcher(string2).replaceAll("''") : string2, locale);
        });
    }

    @Override
    @Deprecated
    default public void registerAll(@NotNull Locale locale, @NotNull Set<String> set, Function<String, MessageFormat> function) {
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
    @Deprecated
    public void unregister(@NotNull String var1);
}

