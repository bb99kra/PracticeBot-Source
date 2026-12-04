/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.minimessage.tag.resolver;

import java.util.Set;
import java.util.function.BiFunction;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class TagResolver$1
implements TagResolver {
    final /* synthetic */ Set val$names;
    final /* synthetic */ BiFunction val$handler;

    TagResolver$1() {
        this.val$names = var1_1;
        this.val$handler = var2_2;
    }

    @Override
    @Nullable
    public Tag resolve(@NotNull String string, @NotNull ArgumentQueue argumentQueue, @NotNull Context context) {
        if (!this.val$names.contains(string)) {
            return null;
        }
        return (Tag)this.val$handler.apply(argumentQueue, context);
    }

    @Override
    public boolean has(@NotNull String string) {
        return this.val$names.contains(string);
    }
}

