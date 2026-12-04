/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.translation;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.PropertyResourceBundle;
import java.util.ResourceBundle;
import java.util.regex.Pattern;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.translation.AbstractTranslationStore;
import nexus.libs.kyori.adventure.translation.TranslationStore$StringBased;
import org.jetbrains.annotations.NotNull;

public abstract class AbstractTranslationStore$StringBased<T>
extends AbstractTranslationStore<T>
implements TranslationStore$StringBased<T> {
    private static final Pattern SINGLE_QUOTE_PATTERN = Pattern.compile("'");

    public AbstractTranslationStore$StringBased(@NotNull Key key) {
        super(key);
    }

    @NotNull
    protected abstract T parse(@NotNull String var1, @NotNull Locale var2);

    @Override
    public final void registerAll(@NotNull Locale locale, @NotNull Path path, boolean bl2) {
        try (BufferedReader bufferedReader = Files.newBufferedReader(path, StandardCharsets.UTF_8);){
            this.registerAll(locale, new PropertyResourceBundle(bufferedReader), bl2);
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    @Override
    public final void registerAll(@NotNull Locale locale, @NotNull ResourceBundle resourceBundle, boolean bl2) {
        this.registerAll(locale, resourceBundle.keySet(), string -> {
            String string2 = resourceBundle.getString((String)string);
            return this.parse(bl2 ? SINGLE_QUOTE_PATTERN.matcher(string2).replaceAll("''") : string2, locale);
        });
    }
}

