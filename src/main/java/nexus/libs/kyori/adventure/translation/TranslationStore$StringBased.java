/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.translation;

import java.nio.file.Path;
import java.util.Locale;
import java.util.ResourceBundle;
import nexus.libs.kyori.adventure.translation.TranslationStore;
import org.jetbrains.annotations.NotNull;

public interface TranslationStore$StringBased<T>
extends TranslationStore<T> {
    public void registerAll(@NotNull Locale var1, @NotNull Path var2, boolean var3);

    public void registerAll(@NotNull Locale var1, @NotNull ResourceBundle var2, boolean var3);
}

