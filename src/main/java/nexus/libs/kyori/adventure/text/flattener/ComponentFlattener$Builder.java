/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.flattener;

import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.flattener.ComponentFlattener;
import nexus.libs.kyori.adventure.util.Buildable$Builder;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface ComponentFlattener$Builder
extends AbstractBuilder<ComponentFlattener>,
Buildable$Builder<ComponentFlattener> {
    @NotNull
    public <T extends Component> ComponentFlattener$Builder mapper(@NotNull Class<T> var1, @NotNull Function<T, String> var2);

    @NotNull
    public <T extends Component> ComponentFlattener$Builder complexMapper(@NotNull Class<T> var1, @NotNull BiConsumer<T, Consumer<Component>> var2);

    @NotNull
    public ComponentFlattener$Builder unknownMapper(@Nullable Function<Component, String> var1);

    @NotNull
    public ComponentFlattener$Builder nestingLimit(int var1);
}

