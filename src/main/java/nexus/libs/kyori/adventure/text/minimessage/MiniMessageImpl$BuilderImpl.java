/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.minimessage;

import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.UnaryOperator;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.minimessage.MiniMessage;
import nexus.libs.kyori.adventure.text.minimessage.MiniMessage$Builder;
import nexus.libs.kyori.adventure.text.minimessage.MiniMessageImpl;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver$Builder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class MiniMessageImpl$BuilderImpl
implements MiniMessage$Builder {
    private TagResolver tagResolver = TagResolver.standard();
    private boolean strict = false;
    private boolean emitVirtuals = true;
    private Consumer<String> debug = null;
    private UnaryOperator<Component> postProcessor = MiniMessageImpl.DEFAULT_COMPACTING_METHOD;
    private UnaryOperator<String> preProcessor = MiniMessageImpl.DEFAULT_NO_OP;

    MiniMessageImpl$BuilderImpl() {
        MiniMessageImpl.BUILDER.accept(this);
    }

    MiniMessageImpl$BuilderImpl(MiniMessageImpl miniMessageImpl) {
        this();
        this.tagResolver = miniMessageImpl.parser.tagResolver;
        this.strict = MiniMessageImpl.access$100(miniMessageImpl);
        this.debug = MiniMessageImpl.access$200(miniMessageImpl);
        this.postProcessor = MiniMessageImpl.access$300(miniMessageImpl);
        this.preProcessor = MiniMessageImpl.access$400(miniMessageImpl);
    }

    @Override
    @NotNull
    public MiniMessage$Builder tags(@NotNull TagResolver tagResolver) {
        this.tagResolver = Objects.requireNonNull(tagResolver, "tags");
        return this;
    }

    @Override
    @NotNull
    public MiniMessage$Builder editTags(@NotNull Consumer<TagResolver$Builder> consumer) {
        Objects.requireNonNull(consumer, "adder");
        TagResolver$Builder tagResolver$Builder = TagResolver.builder().resolver(this.tagResolver);
        consumer.accept(tagResolver$Builder);
        this.tagResolver = tagResolver$Builder.build();
        return this;
    }

    @Override
    @NotNull
    public MiniMessage$Builder strict(boolean bl2) {
        this.strict = bl2;
        return this;
    }

    @Override
    @NotNull
    public MiniMessage$Builder emitVirtuals(boolean bl2) {
        this.emitVirtuals = bl2;
        return this;
    }

    @Override
    @NotNull
    public MiniMessage$Builder debug(@Nullable Consumer<String> consumer) {
        this.debug = consumer;
        return this;
    }

    @Override
    @NotNull
    public MiniMessage$Builder postProcessor(@NotNull UnaryOperator<Component> unaryOperator) {
        this.postProcessor = Objects.requireNonNull(unaryOperator, "postProcessor");
        return this;
    }

    @Override
    @NotNull
    public MiniMessage$Builder preProcessor(@NotNull UnaryOperator<String> unaryOperator) {
        this.preProcessor = Objects.requireNonNull(unaryOperator, "preProcessor");
        return this;
    }

    @Override
    @NotNull
    public MiniMessage build() {
        return new MiniMessageImpl(this.tagResolver, this.strict, this.emitVirtuals, this.debug, this.preProcessor, this.postProcessor);
    }
}

