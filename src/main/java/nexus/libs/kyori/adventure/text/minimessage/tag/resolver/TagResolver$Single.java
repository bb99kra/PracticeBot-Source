/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.minimessage.tag.resolver;

import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.TagPattern;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver$WithoutArguments;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface TagResolver$Single
extends TagResolver$WithoutArguments {
    @NotNull
    public String key();

    @NotNull
    public Tag tag();

    @Override
    @Nullable
    default public Tag resolve(@TagPattern @NotNull String string) {
        if (this.has(string)) {
            return this.tag();
        }
        return null;
    }

    @Override
    default public boolean has(@NotNull String string) {
        return string.equalsIgnoreCase(this.key());
    }
}

