/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.minimessage.translation;

import java.util.List;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class ArgumentTag
implements TagResolver {
    private static final String NAME = "argument";
    private static final String NAME_1 = "arg";
    private final List<Tag> arguments;
    private final TagResolver tagResolver;

    ArgumentTag(@NotNull List<Tag> list, @NotNull TagResolver tagResolver) {
        this.arguments = list;
        this.tagResolver = tagResolver;
    }

    @Override
    @Nullable
    public Tag resolve(@NotNull String string, @NotNull ArgumentQueue argumentQueue, @NotNull Context context) {
        if (string.equals(NAME) || string.equals(NAME_1)) {
            int n2 = argumentQueue.popOr("No argument number provided").asInt().orElseThrow(() -> context.newException("Invalid argument number", argumentQueue));
            if (n2 < 0 || n2 >= this.arguments.size()) {
                throw context.newException("Invalid argument number", argumentQueue);
            }
            return this.arguments.get(n2);
        }
        return this.tagResolver.resolve(string, argumentQueue, context);
    }

    @Override
    public boolean has(@NotNull String string) {
        return string.equals(NAME) || string.equals(NAME_1) || this.tagResolver.has(string);
    }
}

