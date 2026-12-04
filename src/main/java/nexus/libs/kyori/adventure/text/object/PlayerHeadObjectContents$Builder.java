/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.object;

import java.util.Collection;
import java.util.UUID;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContents;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContents$ProfileProperty;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContents$SkinSource;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface PlayerHeadObjectContents$Builder {
    @Contract(value="_ -> this")
    @NotNull
    public PlayerHeadObjectContents$Builder name(@Nullable String var1);

    @Contract(value="_ -> this")
    @NotNull
    public PlayerHeadObjectContents$Builder id(@Nullable UUID var1);

    @Contract(value="_ -> this")
    @NotNull
    public PlayerHeadObjectContents$Builder profileProperty(@NotNull PlayerHeadObjectContents.ProfileProperty var1);

    @Contract(value="_ -> this")
    @NotNull
    public PlayerHeadObjectContents$Builder profileProperties(@NotNull Collection<PlayerHeadObjectContents.ProfileProperty> var1);

    @Contract(value="_ -> this")
    @NotNull
    public PlayerHeadObjectContents$Builder skin(@NotNull PlayerHeadObjectContents$SkinSource var1);

    @Contract(value="_ -> this")
    @NotNull
    public PlayerHeadObjectContents$Builder hat(boolean var1);

    @Contract(value="_ -> this")
    @NotNull
    public PlayerHeadObjectContents$Builder texture(@Nullable Key var1);

    @Contract(value="-> new", pure=true)
    @NotNull
    public PlayerHeadObjectContents build();
}

