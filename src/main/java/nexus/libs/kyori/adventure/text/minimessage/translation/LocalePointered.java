/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.minimessage.translation;

import java.util.Locale;
import nexus.libs.kyori.adventure.identity.Identity;
import nexus.libs.kyori.adventure.pointer.Pointered;
import nexus.libs.kyori.adventure.pointer.Pointers;
import org.jetbrains.annotations.NotNull;

final class LocalePointered
implements Pointered {
    private final Pointers pointers;

    LocalePointered(@NotNull Locale locale) {
        this.pointers = (Pointers)Pointers.builder().withStatic(Identity.LOCALE, locale).build();
    }

    @Override
    @NotNull
    public Pointers pointers() {
        return this.pointers;
    }
}

