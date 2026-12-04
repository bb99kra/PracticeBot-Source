/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.minimessage.internal.parser.match;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.Token;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.TokenType;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.match.MatchedTokenConsumer;
import org.jetbrains.annotations.NotNull;

public final class TokenListProducingMatchedTokenConsumer
extends MatchedTokenConsumer<List<Token>> {
    private List<Token> result = null;

    public TokenListProducingMatchedTokenConsumer(@NotNull String string) {
        super(string);
    }

    @Override
    public void accept(int n2, int n3, @NotNull TokenType tokenType) {
        super.accept(n2, n3, tokenType);
        if (this.result == null) {
            this.result = new ArrayList<Token>();
        }
        this.result.add(new Token(n2, n3, tokenType));
    }

    @Override
    @NotNull
    public List<Token> result() {
        return this.result == null ? Collections.emptyList() : this.result;
    }
}

