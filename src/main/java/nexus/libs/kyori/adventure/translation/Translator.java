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
import java.util.Objects;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.TranslatableComponent;
import nexus.libs.kyori.adventure.util.TriState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface Translator {
    @Nullable
    public static Locale parseLocale(@NotNull String string) {
        String[] stringArray = string.split("_", 3);
        int n2 = stringArray.length;
        if (n2 == 1) {
            return new Locale(string);
        }
        if (n2 == 2) {
            return new Locale(stringArray[0], stringArray[1]);
        }
        if (n2 == 3) {
            return new Locale(stringArray[0], stringArray[1], stringArray[2]);
        }
        return null;
    }

    @NotNull
    public Key name();

    @NotNull
    default public TriState hasAnyTranslations() {
        return TriState.NOT_SET;
    }

    default public boolean canTranslate(@NotNull String string, @NotNull Locale locale) {
        Component component = this.translate(Component.translatable(Objects.requireNonNull(string, "key")), Objects.requireNonNull(locale, "locale"));
        if (component != null) {
            return true;
        }
        return this.translate(string, locale) != null;
    }

    @Nullable
    public MessageFormat translate(@NotNull String var1, @NotNull Locale var2);

    @Nullable
    default public Component translate(@NotNull TranslatableComponent translatableComponent, @NotNull Locale locale) {
        return null;
    }
}

