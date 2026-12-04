/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text;

import java.util.Objects;
import nexus.libs.kyori.adventure.text.AbstractComponentBuilder;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.SelectorComponent;
import nexus.libs.kyori.adventure.text.SelectorComponent$Builder;
import nexus.libs.kyori.adventure.text.SelectorComponentImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class SelectorComponentImpl$BuilderImpl
extends AbstractComponentBuilder<SelectorComponent, SelectorComponent$Builder>
implements SelectorComponent$Builder {
    @Nullable
    private String pattern;
    @Nullable
    private Component separator;

    SelectorComponentImpl$BuilderImpl() {
    }

    SelectorComponentImpl$BuilderImpl(@NotNull SelectorComponent selectorComponent) {
        super(selectorComponent);
        this.pattern = selectorComponent.pattern();
        this.separator = selectorComponent.separator();
    }

    @Override
    @NotNull
    public SelectorComponent$Builder pattern(@NotNull String string) {
        this.pattern = Objects.requireNonNull(string, "pattern");
        return this;
    }

    @Override
    @NotNull
    public SelectorComponent$Builder separator(@Nullable ComponentLike componentLike) {
        this.separator = ComponentLike.unbox(componentLike);
        return this;
    }

    @Override
    @NotNull
    public SelectorComponent build() {
        if (this.pattern == null) {
            throw new IllegalStateException("pattern must be set");
        }
        return SelectorComponentImpl.create(this.children, this.buildStyle(), this.pattern, this.separator);
    }
}

