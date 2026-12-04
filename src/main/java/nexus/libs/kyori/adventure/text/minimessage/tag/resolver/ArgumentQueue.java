/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.minimessage.tag.resolver;

import java.util.function.Supplier;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag$Argument;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface ArgumentQueue {
    public Tag$Argument pop();

    public Tag$Argument popOr(@NotNull String var1);

    public Tag$Argument popOr(@NotNull Supplier<String> var1);

    public Tag$Argument peek();

    public boolean hasNext();

    public void reset();
}

