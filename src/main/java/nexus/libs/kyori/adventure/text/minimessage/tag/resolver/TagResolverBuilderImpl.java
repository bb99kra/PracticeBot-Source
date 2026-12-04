/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.minimessage.tag.resolver;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collector;
import nexus.libs.kyori.adventure.text.minimessage.internal.TagInternals;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.EmptyTagResolver;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.MapTagResolver;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.MappableResolver;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.SequentialTagResolver;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver$Builder;
import org.jetbrains.annotations.NotNull;

final class TagResolverBuilderImpl
implements TagResolver$Builder {
    static final Collector<TagResolver, TagResolver$Builder, TagResolver> COLLECTOR = Collector.of(TagResolver::builder, TagResolver$Builder::resolver, (tagResolver$Builder, tagResolver$Builder2) -> TagResolver.builder().resolvers(tagResolver$Builder.build(), tagResolver$Builder2.build()), TagResolver$Builder::build, new Collector.Characteristics[0]);
    private final Map<String, Tag> replacements = new HashMap<String, Tag>();
    private final List<TagResolver> resolvers = new ArrayList<TagResolver>();

    TagResolverBuilderImpl() {
    }

    @Override
    public TagResolver$Builder tag(@NotNull String string, @NotNull Tag tag) {
        TagInternals.assertValidTagName(Objects.requireNonNull(string, "name"));
        this.replacements.put(string, Objects.requireNonNull(tag, "tag"));
        return this;
    }

    @Override
    public TagResolver$Builder resolver(@NotNull TagResolver tagResolver) {
        if (tagResolver instanceof SequentialTagResolver) {
            this.resolvers(((SequentialTagResolver)tagResolver).resolvers, false);
        } else if (!this.consumePotentialMappable(tagResolver)) {
            this.popMap();
            this.resolvers.add(Objects.requireNonNull(tagResolver, "resolver"));
        }
        return this;
    }

    @Override
    public TagResolver$Builder resolvers(TagResolver ... tagResolverArray) {
        return this.resolvers(tagResolverArray, true);
    }

    private TagResolver$Builder resolvers(@NotNull TagResolver[] tagResolverArray, boolean bl2) {
        boolean bl3 = false;
        Objects.requireNonNull(tagResolverArray, "resolvers");
        if (bl2) {
            for (TagResolver tagResolver : tagResolverArray) {
                bl3 = this.single(tagResolver, bl3);
            }
        } else {
            for (int i2 = tagResolverArray.length - 1; i2 >= 0; --i2) {
                bl3 = this.single(tagResolverArray[i2], bl3);
            }
        }
        return this;
    }

    @Override
    public TagResolver$Builder resolvers(@NotNull Iterable<? extends TagResolver> iterable) {
        boolean bl2 = false;
        for (TagResolver tagResolver : Objects.requireNonNull(iterable, "resolvers")) {
            bl2 = this.single(tagResolver, bl2);
        }
        return this;
    }

    private boolean single(TagResolver tagResolver, boolean bl2) {
        if (tagResolver instanceof SequentialTagResolver) {
            this.resolvers(((SequentialTagResolver)tagResolver).resolvers, false);
        } else if (!this.consumePotentialMappable(tagResolver)) {
            if (!bl2) {
                this.popMap();
            }
            this.resolvers.add(Objects.requireNonNull(tagResolver, "resolvers[?]"));
            return true;
        }
        return false;
    }

    private void popMap() {
        if (!this.replacements.isEmpty()) {
            this.resolvers.add(new MapTagResolver(new HashMap<String, Tag>(this.replacements)));
            this.replacements.clear();
        }
    }

    private boolean consumePotentialMappable(TagResolver tagResolver) {
        if (tagResolver instanceof MappableResolver) {
            return ((MappableResolver)((Object)tagResolver)).contributeToMap(this.replacements);
        }
        return false;
    }

    @Override
    @NotNull
    public TagResolver build() {
        this.popMap();
        if (this.resolvers.size() == 0) {
            return EmptyTagResolver.INSTANCE;
        }
        if (this.resolvers.size() == 1) {
            return this.resolvers.get(0);
        }
        TagResolver[] tagResolverArray = this.resolvers.toArray(new TagResolver[0]);
        Collections.reverse(Arrays.asList(tagResolverArray));
        return new SequentialTagResolver(tagResolverArray);
    }
}

