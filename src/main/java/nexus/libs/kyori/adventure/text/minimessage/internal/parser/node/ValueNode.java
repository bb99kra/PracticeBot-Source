/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.minimessage.internal.parser.node;

import java.util.Objects;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.Token;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.node.ElementNode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class ValueNode
extends ElementNode {
    private final String value;

    ValueNode(@Nullable ElementNode elementNode, @Nullable Token token, @NotNull String string, @NotNull String string2) {
        super(elementNode, token, string);
        this.value = string2;
    }

    abstract String valueName();

    @NotNull
    public String value() {
        return this.value;
    }

    @Override
    @NotNull
    public Token token() {
        return Objects.requireNonNull(super.token(), "token is not set");
    }

    @Override
    @NotNull
    public StringBuilder buildToString(@NotNull StringBuilder stringBuilder, int n2) {
        char[] cArray = this.ident(n2);
        stringBuilder.append(cArray).append(this.valueName()).append("('").append(this.value).append("')\n");
        return stringBuilder;
    }
}

