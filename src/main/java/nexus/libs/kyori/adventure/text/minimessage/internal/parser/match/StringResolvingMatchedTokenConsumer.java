/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.minimessage.internal.parser.match;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import nexus.libs.kyori.adventure.text.minimessage.internal.TagInternals;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.Token;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.TokenParser;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.TokenParser$TagProvider;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.TokenType;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.match.MatchedTokenConsumer;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.node.TagPart;
import nexus.libs.kyori.adventure.text.minimessage.tag.PreProcess;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import org.jetbrains.annotations.NotNull;

public final class StringResolvingMatchedTokenConsumer
extends MatchedTokenConsumer<String> {
    private final StringBuilder builder;
    private final TokenParser$TagProvider tagProvider;

    public StringResolvingMatchedTokenConsumer(@NotNull String string, @NotNull TokenParser$TagProvider tokenParser$TagProvider) {
        super(string);
        this.builder = new StringBuilder(string.length());
        this.tagProvider = tokenParser$TagProvider;
    }

    @Override
    public void accept(int n2, int n3, @NotNull TokenType tokenType) {
        super.accept(n2, n3, tokenType);
        if (tokenType != TokenType.OPEN_TAG) {
            this.builder.append(this.input, n2, n3);
        } else {
            String string;
            String string2 = this.input.substring(n2, n3);
            String string3 = this.input.substring(n2 + 1, n3 - 1);
            int n4 = string3.indexOf(58);
            String string4 = string = n4 == -1 ? string3 : string3.substring(0, n4);
            if (TagInternals.sanitizeAndCheckValidTagName(string)) {
                Tag tag;
                List<Token> list;
                List<Token> list2 = TokenParser.tokenize(string2, false);
                ArrayList<TagPart> arrayList = new ArrayList<TagPart>();
                List<Token> list3 = list = list2.isEmpty() ? null : list2.get(0).childTokens();
                if (list != null) {
                    for (int i2 = 1; i2 < list.size(); ++i2) {
                        arrayList.add(new TagPart(string2, list.get(i2), this.tagProvider));
                    }
                }
                if ((tag = this.tagProvider.resolve(TokenParser$TagProvider.sanitizePlaceholderName(string), arrayList, list2.get(0))) instanceof PreProcess) {
                    this.builder.append(Objects.requireNonNull(((PreProcess)tag).value(), "PreProcess replacements cannot return null"));
                    return;
                }
            }
            this.builder.append(string2);
        }
    }

    @Override
    @NotNull
    public String result() {
        return this.builder.toString();
    }
}

