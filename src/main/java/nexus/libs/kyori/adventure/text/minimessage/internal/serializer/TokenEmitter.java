/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.minimessage.internal.serializer;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.QuotingOverride;
import org.jetbrains.annotations.NotNull;

public interface TokenEmitter {
    @NotNull
    public TokenEmitter tag(@NotNull String var1);

    @NotNull
    public TokenEmitter selfClosingTag(@NotNull String var1);

    @NotNull
    default public TokenEmitter arguments(String ... stringArray) {
        for (String string : stringArray) {
            this.argument(string);
        }
        return this;
    }

    @NotNull
    public TokenEmitter argument(@NotNull String var1);

    @NotNull
    public TokenEmitter argument(@NotNull String var1, @NotNull QuotingOverride var2);

    @NotNull
    public TokenEmitter argument(@NotNull Component var1);

    @NotNull
    public TokenEmitter text(@NotNull String var1);

    @NotNull
    public TokenEmitter pop();
}

