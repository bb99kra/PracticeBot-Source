/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import nexus.libs.kyori.adventure.text.AbstractComponentBuilder;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.TranslatableComponent;
import nexus.libs.kyori.adventure.text.TranslatableComponent$Builder;
import nexus.libs.kyori.adventure.text.TranslatableComponentImpl;
import nexus.libs.kyori.adventure.text.TranslationArgument;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class TranslatableComponentImpl$BuilderImpl
extends AbstractComponentBuilder<TranslatableComponent, TranslatableComponent$Builder>
implements TranslatableComponent$Builder {
    @Nullable
    private String key;
    @Nullable
    private String fallback;
    private List<TranslationArgument> args = Collections.emptyList();

    TranslatableComponentImpl$BuilderImpl() {
    }

    TranslatableComponentImpl$BuilderImpl(@NotNull TranslatableComponent translatableComponent) {
        super(translatableComponent);
        this.key = translatableComponent.key();
        this.args = translatableComponent.arguments();
        this.fallback = translatableComponent.fallback();
    }

    @Override
    @NotNull
    public TranslatableComponent$Builder key(@NotNull String string) {
        this.key = string;
        return this;
    }

    @Override
    @NotNull
    public TranslatableComponent$Builder arguments(ComponentLike ... componentLikeArray) {
        Objects.requireNonNull(componentLikeArray, "args");
        if (componentLikeArray.length == 0) {
            return this.arguments(Collections.emptyList());
        }
        return this.arguments(Arrays.asList(componentLikeArray));
    }

    @Override
    @NotNull
    public TranslatableComponent$Builder arguments(@NotNull List<? extends ComponentLike> list) {
        this.args = TranslatableComponentImpl.asArguments(Objects.requireNonNull(list, "args"));
        return this;
    }

    @Override
    @NotNull
    public TranslatableComponent$Builder fallback(@Nullable String string) {
        this.fallback = string;
        return this;
    }

    @Override
    @NotNull
    public TranslatableComponent build() {
        if (this.key == null) {
            throw new IllegalStateException("key must be set");
        }
        return TranslatableComponentImpl.create(this.children, this.buildStyle(), this.key, this.fallback, this.args);
    }
}

