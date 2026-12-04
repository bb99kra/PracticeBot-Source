/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.minimessage.tag.resolver;

import java.util.Objects;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.format.StyleBuilderApplicable;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.TagPattern;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver$Single;
import org.jetbrains.annotations.NotNull;

public final class Placeholder {
    private Placeholder() {
    }

    public static TagResolver.Single parsed(@TagPattern @NotNull String string, @NotNull String string2) {
        return TagResolver.resolver(string, Tag.preProcessParsed(string2));
    }

    public static TagResolver.Single unparsed(@TagPattern @NotNull String string, @NotNull String string2) {
        Objects.requireNonNull(string2, "value");
        return Placeholder.component(string, Component.text(string2));
    }

    public static TagResolver.Single component(@TagPattern @NotNull String string, @NotNull ComponentLike componentLike) {
        return TagResolver.resolver(string, Tag.selfClosingInserting(componentLike));
    }

    public static TagResolver.Single styling(@TagPattern @NotNull String string, StyleBuilderApplicable ... styleBuilderApplicableArray) {
        return TagResolver.resolver(string, Tag.styling(styleBuilderApplicableArray));
    }
}

