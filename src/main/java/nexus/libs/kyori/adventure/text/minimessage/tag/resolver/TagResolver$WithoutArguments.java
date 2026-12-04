/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.minimessage.tag.resolver;

import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.TagPattern;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@FunctionalInterface
public interface TagResolver$WithoutArguments
extends TagResolver {
    @Nullable
    public Tag resolve(@TagPattern @NotNull String var1);

    @Override
    default public boolean has(@NotNull String string) {
        return this.resolve(string) != null;
    }

    @Override
    @Nullable
    default public Tag resolve(@TagPattern @NotNull String string, @NotNull ArgumentQueue argumentQueue, @NotNull Context context) {
        Tag tag = this.resolve(string);
        if (tag != null && argumentQueue.hasNext()) {
            throw context.newException("Tag '<" + string + ">' does not accept any arguments");
        }
        return tag;
    }
}

