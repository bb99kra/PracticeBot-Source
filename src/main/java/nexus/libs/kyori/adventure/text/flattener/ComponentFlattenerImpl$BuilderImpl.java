/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.flattener;

import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import nexus.libs.kyori.adventure.internal.properties.AdventureProperties;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.flattener.ComponentFlattener;
import nexus.libs.kyori.adventure.text.flattener.ComponentFlattener$Builder;
import nexus.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl;
import nexus.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl$Handler;
import nexus.libs.kyori.adventure.util.InheritanceAwareMap;
import nexus.libs.kyori.adventure.util.InheritanceAwareMap$Builder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class ComponentFlattenerImpl$BuilderImpl
implements ComponentFlattener$Builder {
    private final InheritanceAwareMap$Builder<Component, ComponentFlattenerImpl$Handler> flatteners;
    @Nullable
    private Function<Component, String> unknownHandler;
    private int maxNestedDepth = AdventureProperties.DEFAULT_FLATTENER_NESTING_LIMIT.valueOr(-1);

    ComponentFlattenerImpl$BuilderImpl() {
        this.flatteners = InheritanceAwareMap.builder().strict(true);
    }

    ComponentFlattenerImpl$BuilderImpl(InheritanceAwareMap<Component, ComponentFlattenerImpl$Handler> inheritanceAwareMap, @Nullable Function<Component, String> function, int n2) {
        this.flatteners = InheritanceAwareMap.builder(inheritanceAwareMap).strict(true);
        this.unknownHandler = function;
        this.maxNestedDepth = n2;
    }

    @Override
    @NotNull
    public ComponentFlattener build() {
        return new ComponentFlattenerImpl((InheritanceAwareMap)this.flatteners.build(), this.unknownHandler, this.maxNestedDepth);
    }

    @Override
    public <T extends Component> ComponentFlattener$Builder mapper(@NotNull Class<T> clazz, @NotNull Function<T, String> function) {
        this.flatteners.put(clazz, (componentFlattenerImpl, component, flattenerListener, n2, n3) -> flattenerListener.component((String)function.apply(component)));
        return this;
    }

    @Override
    public <T extends Component> ComponentFlattener$Builder complexMapper(@NotNull Class<T> clazz, @NotNull BiConsumer<T, Consumer<Component>> biConsumer) {
        this.flatteners.put(clazz, (componentFlattenerImpl, component2, flattenerListener, n2, n3) -> biConsumer.accept(component2, component -> ComponentFlattenerImpl.access$000(componentFlattenerImpl, component, flattenerListener, n2, n3 + 1)));
        return this;
    }

    @Override
    public ComponentFlattener$Builder unknownMapper(@Nullable Function<Component, String> function) {
        this.unknownHandler = function;
        return this;
    }

    @Override
    @NotNull
    public ComponentFlattener$Builder nestingLimit(int n2) {
        if (n2 != -1 && n2 < 1) {
            throw new IllegalArgumentException("limit must be positive or ComponentFlattener.NO_NESTING_LIMIT");
        }
        this.maxNestedDepth = n2;
        return this;
    }
}

