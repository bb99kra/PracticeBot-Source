/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.minimessage.internal.serializer;

import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.Emitable;
import org.jetbrains.annotations.NotNull;

public interface ClaimConsumer {
    public void style(@NotNull String var1, @NotNull Emitable var2);

    public boolean component(@NotNull Emitable var1);

    public boolean styleClaimed(@NotNull String var1);

    public boolean componentClaimed();
}

