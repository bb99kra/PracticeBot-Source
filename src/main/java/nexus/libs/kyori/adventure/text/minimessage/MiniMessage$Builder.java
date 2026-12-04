/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.minimessage;

import java.util.function.Consumer;
import java.util.function.UnaryOperator;
import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.minimessage.MiniMessage;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver$Builder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface MiniMessage$Builder
extends AbstractBuilder<MiniMessage> {
    @NotNull
    public MiniMessage$Builder tags(@NotNull TagResolver var1);

    @NotNull
    public MiniMessage$Builder editTags(@NotNull Consumer<TagResolver$Builder> var1);

    @NotNull
    public MiniMessage$Builder strict(boolean var1);

    @NotNull
    public MiniMessage$Builder emitVirtuals(boolean var1);

    @NotNull
    public MiniMessage$Builder debug(@Nullable Consumer<String> var1);

    @NotNull
    public MiniMessage$Builder postProcessor(@NotNull UnaryOperator<Component> var1);

    @NotNull
    public MiniMessage$Builder preProcessor(@NotNull UnaryOperator<String> var1);

    @Override
    @NotNull
    public MiniMessage build();
}

