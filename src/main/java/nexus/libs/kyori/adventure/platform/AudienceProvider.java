/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform;

import java.util.UUID;
import nexus.libs.kyori.adventure.audience.Audience;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.flattener.ComponentFlattener;
import org.jetbrains.annotations.NotNull;

public interface AudienceProvider
extends AutoCloseable {
    @NotNull
    public Audience all();

    @NotNull
    public Audience console();

    @NotNull
    public Audience players();

    @NotNull
    public Audience player(@NotNull UUID var1);

    @NotNull
    default public Audience permission(@NotNull Key key) {
        return this.permission(key.namespace() + '.' + key.value());
    }

    @NotNull
    public Audience permission(@NotNull String var1);

    @NotNull
    public Audience world(@NotNull Key var1);

    @NotNull
    public Audience server(@NotNull String var1);

    @NotNull
    public ComponentFlattener flattener();

    @Override
    public void close();
}

