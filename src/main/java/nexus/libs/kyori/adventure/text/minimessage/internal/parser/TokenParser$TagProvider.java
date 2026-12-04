/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.minimessage.internal.parser;

import java.util.Collections;
import java.util.List;
import java.util.Locale;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.Token;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.node.TagNode;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag$Argument;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.Internal
public interface TokenParser$TagProvider {
    @Nullable
    public Tag resolve(@NotNull String var1, @NotNull List<? extends Tag$Argument> var2, @Nullable Token var3);

    @Nullable
    default public Tag resolve(@NotNull String string) {
        return this.resolve(string, Collections.emptyList(), null);
    }

    @Nullable
    default public Tag resolve(@NotNull TagNode tagNode) {
        return this.resolve(TokenParser$TagProvider.sanitizePlaceholderName(tagNode.name()), tagNode.parts().subList(1, tagNode.parts().size()), tagNode.token());
    }

    @NotNull
    public static String sanitizePlaceholderName(@NotNull String string) {
        return string.toLowerCase(Locale.ROOT);
    }
}

