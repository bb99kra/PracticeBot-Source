/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.minimessage.translation;

import java.util.Objects;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.VirtualComponentRenderer;
import nexus.libs.kyori.adventure.text.minimessage.internal.TagInternals;
import nexus.libs.kyori.adventure.text.minimessage.tag.TagPattern;
import org.jetbrains.annotations.NotNull;

final class MiniMessageTranslatorArgument<T>
implements VirtualComponentRenderer<Void> {
    @NotNull
    private final String name;
    @NotNull
    private final T data;

    MiniMessageTranslatorArgument(@TagPattern @NotNull String string, @NotNull T t2) {
        Objects.requireNonNull(string, "name");
        Objects.requireNonNull(t2, "data");
        TagInternals.assertValidTagName(string);
        this.name = string;
        this.data = t2;
    }

    @NotNull
    public String name() {
        return this.name;
    }

    @NotNull
    public T data() {
        return this.data;
    }

    @Override
    public ComponentLike apply(@NotNull Void void_) {
        if (this.data instanceof ComponentLike) {
            return (ComponentLike)this.data;
        }
        return null;
    }
}

