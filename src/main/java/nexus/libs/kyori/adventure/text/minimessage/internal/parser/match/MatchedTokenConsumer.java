/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.MustBeInvokedByOverriders
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.minimessage.internal.parser.match;

import nexus.libs.kyori.adventure.text.minimessage.internal.parser.TokenType;
import org.jetbrains.annotations.MustBeInvokedByOverriders;
import org.jetbrains.annotations.NotNull;

public abstract class MatchedTokenConsumer<T> {
    protected final String input;
    private int lastIndex = -1;

    public MatchedTokenConsumer(@NotNull String string) {
        this.input = string;
    }

    @MustBeInvokedByOverriders
    public void accept(int n2, int n3, @NotNull TokenType tokenType) {
        this.lastIndex = n3;
    }

    public abstract T result();

    public final int lastEndIndex() {
        return this.lastIndex;
    }
}

