/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.minimessage;

import nexus.libs.kyori.adventure.pointer.Pointered;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.minimessage.MiniMessage$Builder;
import nexus.libs.kyori.adventure.text.minimessage.MiniMessageImpl$BuilderImpl;
import nexus.libs.kyori.adventure.text.minimessage.MiniMessageImpl$Instances;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import nexus.libs.kyori.adventure.text.minimessage.tree.Node$Root;
import nexus.libs.kyori.adventure.text.serializer.ComponentSerializer;
import org.jetbrains.annotations.NotNull;

public interface MiniMessage
extends ComponentSerializer<Component, Component, String> {
    @NotNull
    public static MiniMessage miniMessage() {
        return MiniMessageImpl$Instances.INSTANCE;
    }

    @NotNull
    public String escapeTags(@NotNull String var1);

    @NotNull
    public String escapeTags(@NotNull String var1, @NotNull TagResolver var2);

    @NotNull
    default public String escapeTags(@NotNull String string, TagResolver ... tagResolverArray) {
        return this.escapeTags(string, TagResolver.resolver(tagResolverArray));
    }

    @NotNull
    public String stripTags(@NotNull String var1);

    @NotNull
    public String stripTags(@NotNull String var1, @NotNull TagResolver var2);

    @NotNull
    default public String stripTags(@NotNull String string, TagResolver ... tagResolverArray) {
        return this.stripTags(string, TagResolver.resolver(tagResolverArray));
    }

    @NotNull
    public Component deserialize(@NotNull String var1, @NotNull Pointered var2);

    @NotNull
    public Component deserialize(@NotNull String var1, @NotNull TagResolver var2);

    @NotNull
    public Component deserialize(@NotNull String var1, @NotNull Pointered var2, @NotNull TagResolver var3);

    @NotNull
    default public Component deserialize(@NotNull String string, TagResolver ... tagResolverArray) {
        return this.deserialize(string, TagResolver.resolver(tagResolverArray));
    }

    @NotNull
    default public Component deserialize(@NotNull String string, @NotNull Pointered pointered, TagResolver ... tagResolverArray) {
        return this.deserialize(string, pointered, TagResolver.resolver(tagResolverArray));
    }

    public Node.Root deserializeToTree(@NotNull String var1);

    public Node.Root deserializeToTree(@NotNull String var1, @NotNull Pointered var2);

    public Node.Root deserializeToTree(@NotNull String var1, @NotNull TagResolver var2);

    public Node.Root deserializeToTree(@NotNull String var1, @NotNull Pointered var2, @NotNull TagResolver var3);

    default public Node.Root deserializeToTree(@NotNull String string, TagResolver ... tagResolverArray) {
        return this.deserializeToTree(string, TagResolver.resolver(tagResolverArray));
    }

    default public Node.Root deserializeToTree(@NotNull String string, @NotNull Pointered pointered, TagResolver ... tagResolverArray) {
        return this.deserializeToTree(string, pointered, TagResolver.resolver(tagResolverArray));
    }

    public boolean strict();

    @NotNull
    public TagResolver tags();

    public static MiniMessage$Builder builder() {
        return new MiniMessageImpl$BuilderImpl();
    }
}

