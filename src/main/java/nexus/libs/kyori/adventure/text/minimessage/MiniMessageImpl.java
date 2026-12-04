/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.minimessage;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.UnaryOperator;
import nexus.libs.kyori.adventure.pointer.Pointered;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.minimessage.ContextImpl;
import nexus.libs.kyori.adventure.text.minimessage.MiniMessage;
import nexus.libs.kyori.adventure.text.minimessage.MiniMessage$Builder;
import nexus.libs.kyori.adventure.text.minimessage.MiniMessage$Provider;
import nexus.libs.kyori.adventure.text.minimessage.MiniMessageParser;
import nexus.libs.kyori.adventure.text.minimessage.MiniMessageSerializer;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import nexus.libs.kyori.adventure.text.minimessage.tree.Node$Root;
import nexus.libs.kyori.adventure.util.Services;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class MiniMessageImpl
implements MiniMessage {
    private static final Optional<MiniMessage$Provider> SERVICE = Services.service(MiniMessage$Provider.class);
    static final Consumer<MiniMessage$Builder> BUILDER = SERVICE.map(MiniMessage$Provider::builder).orElseGet(() -> miniMessage$Builder -> {});
    static final UnaryOperator<String> DEFAULT_NO_OP = UnaryOperator.identity();
    static final UnaryOperator<Component> DEFAULT_COMPACTING_METHOD = Component::compact;
    private final boolean strict;
    private final boolean emitVirtuals;
    @Nullable
    private final Consumer<String> debugOutput;
    private final UnaryOperator<Component> postProcessor;
    private final UnaryOperator<String> preProcessor;
    final MiniMessageParser parser;

    MiniMessageImpl(@NotNull TagResolver tagResolver, boolean bl2, boolean bl3, @Nullable Consumer<String> consumer, @NotNull UnaryOperator<String> unaryOperator, @NotNull UnaryOperator<Component> unaryOperator2) {
        this.parser = new MiniMessageParser(tagResolver);
        this.strict = bl2;
        this.emitVirtuals = bl3;
        this.debugOutput = consumer;
        this.preProcessor = unaryOperator;
        this.postProcessor = unaryOperator2;
    }

    @Override
    @NotNull
    public Component deserialize(@NotNull String string) {
        return this.parser.parseFormat(this.newContext(string, null, null));
    }

    @Override
    @NotNull
    public Component deserialize(@NotNull String string, @NotNull Pointered pointered) {
        return this.parser.parseFormat(this.newContext(string, Objects.requireNonNull(pointered, "target"), null));
    }

    @Override
    @NotNull
    public Component deserialize(@NotNull String string, @NotNull TagResolver tagResolver) {
        return this.parser.parseFormat(this.newContext(string, null, Objects.requireNonNull(tagResolver, "tagResolver")));
    }

    @Override
    @NotNull
    public Component deserialize(@NotNull String string, @NotNull Pointered pointered, @NotNull TagResolver tagResolver) {
        return this.parser.parseFormat(this.newContext(string, Objects.requireNonNull(pointered, "target"), Objects.requireNonNull(tagResolver, "tagResolver")));
    }

    @Override
    public Node$Root deserializeToTree(@NotNull String string) {
        return this.parser.parseToTree(this.newContext(string, null, null));
    }

    @Override
    public Node$Root deserializeToTree(@NotNull String string, @NotNull Pointered pointered) {
        return this.parser.parseToTree(this.newContext(string, Objects.requireNonNull(pointered, "target"), null));
    }

    @Override
    public Node$Root deserializeToTree(@NotNull String string, @NotNull TagResolver tagResolver) {
        return this.parser.parseToTree(this.newContext(string, null, Objects.requireNonNull(tagResolver, "tagResolver")));
    }

    @Override
    public Node$Root deserializeToTree(@NotNull String string, @NotNull Pointered pointered, @NotNull TagResolver tagResolver) {
        return this.parser.parseToTree(this.newContext(string, Objects.requireNonNull(pointered, "target"), Objects.requireNonNull(tagResolver, "tagResolver")));
    }

    @Override
    @NotNull
    public String serialize(@NotNull Component component) {
        return MiniMessageSerializer.serialize(component, this.serialResolver(null), this.strict);
    }

    private SerializableResolver serialResolver(@Nullable TagResolver tagResolver) {
        if (tagResolver == null) {
            if (this.parser.tagResolver instanceof SerializableResolver) {
                return (SerializableResolver)((Object)this.parser.tagResolver);
            }
        } else {
            TagResolver tagResolver2 = TagResolver.resolver(this.parser.tagResolver, tagResolver);
            if (tagResolver2 instanceof SerializableResolver) {
                return (SerializableResolver)((Object)tagResolver2);
            }
        }
        return (SerializableResolver)((Object)TagResolver.empty());
    }

    @Override
    @NotNull
    public String escapeTags(@NotNull String string) {
        return this.parser.escapeTokens(this.newContext(string, null, null));
    }

    @Override
    @NotNull
    public String escapeTags(@NotNull String string, @NotNull TagResolver tagResolver) {
        return this.parser.escapeTokens(this.newContext(string, null, tagResolver));
    }

    @Override
    @NotNull
    public String stripTags(@NotNull String string) {
        return this.parser.stripTokens(this.newContext(string, null, null));
    }

    @Override
    @NotNull
    public String stripTags(@NotNull String string, @NotNull TagResolver tagResolver) {
        return this.parser.stripTokens(this.newContext(string, null, tagResolver));
    }

    @Override
    public boolean strict() {
        return this.strict;
    }

    @Override
    @NotNull
    public TagResolver tags() {
        return this.parser.tagResolver;
    }

    @NotNull
    private ContextImpl newContext(@NotNull String string, @Nullable Pointered pointered, @Nullable TagResolver tagResolver) {
        Objects.requireNonNull(string, "input");
        return new ContextImpl(this.strict, this.emitVirtuals, this.debugOutput, string, this, pointered, tagResolver, this.preProcessor, this.postProcessor);
    }

    static /* synthetic */ Optional access$000() {
        return SERVICE;
    }

    static /* synthetic */ boolean access$100(MiniMessageImpl miniMessageImpl) {
        return miniMessageImpl.strict;
    }

    static /* synthetic */ Consumer access$200(MiniMessageImpl miniMessageImpl) {
        return miniMessageImpl.debugOutput;
    }

    static /* synthetic */ UnaryOperator access$300(MiniMessageImpl miniMessageImpl) {
        return miniMessageImpl.postProcessor;
    }

    static /* synthetic */ UnaryOperator access$400(MiniMessageImpl miniMessageImpl) {
        return miniMessageImpl.preProcessor;
    }
}

