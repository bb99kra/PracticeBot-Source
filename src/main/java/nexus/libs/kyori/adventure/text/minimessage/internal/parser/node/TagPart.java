/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.minimessage.internal.parser.node;

import nexus.libs.kyori.adventure.text.minimessage.internal.parser.Token;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.TokenParser;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.TokenParser$TagProvider;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag$Argument;
import org.jetbrains.annotations.NotNull;

public final class TagPart
implements Tag$Argument {
    private final String value;
    private final Token token;

    public TagPart(@NotNull String string, @NotNull Token token, TokenParser$TagProvider tokenParser$TagProvider) {
        String string2 = TagPart.unquoteAndEscape(string, token.startIndex(), token.endIndex());
        this.value = string2 = TokenParser.resolvePreProcessTags(string2, tokenParser$TagProvider);
        this.token = token;
    }

    @Override
    @NotNull
    public String value() {
        return this.value;
    }

    @NotNull
    public Token token() {
        return this.token;
    }

    @NotNull
    public static String unquoteAndEscape(@NotNull String string, int n3, int n4) {
        if (n3 == n4) {
            return "";
        }
        int n5 = n3;
        int n6 = n4;
        char c2 = string.charAt(n5);
        char c3 = string.charAt(n6 - 1);
        if (c2 == '\'' || c2 == '\"') {
            ++n5;
        } else {
            return string.substring(n5, n6);
        }
        if (c3 == '\'' || c3 == '\"') {
            --n6;
        }
        if (n5 > n6) {
            return string.substring(n3, n4);
        }
        return TokenParser.unescape(string, n5, n6, n2 -> n2 == c2 || n2 == 92);
    }

    public String toString() {
        return this.value;
    }
}

