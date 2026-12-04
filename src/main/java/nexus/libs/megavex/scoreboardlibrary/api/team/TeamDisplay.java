/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.megavex.scoreboardlibrary.api.team;

import java.util.Collection;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.format.NamedTextColor;
import nexus.libs.megavex.scoreboardlibrary.api.team.ScoreboardTeam;
import nexus.libs.megavex.scoreboardlibrary.api.team.enums.CollisionRule;
import nexus.libs.megavex.scoreboardlibrary.api.team.enums.NameTagVisibility;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface TeamDisplay {
    @NotNull
    public ScoreboardTeam team();

    @NotNull
    public Collection<String> entries();

    public boolean addEntry(@NotNull String var1);

    public boolean addEntries(@NotNull Collection<String> var1);

    public boolean removeEntry(@NotNull String var1);

    public boolean removeEntries(@NotNull Collection<String> var1);

    @NotNull
    public Component displayName();

    @NotNull
    public TeamDisplay displayName(@NotNull ComponentLike var1);

    @NotNull
    public Component prefix();

    @NotNull
    public TeamDisplay prefix(@NotNull ComponentLike var1);

    @NotNull
    public Component suffix();

    @NotNull
    public TeamDisplay suffix(@NotNull ComponentLike var1);

    public boolean friendlyFire();

    @NotNull
    public TeamDisplay friendlyFire(boolean var1);

    public boolean canSeeFriendlyInvisibles();

    @NotNull
    public TeamDisplay canSeeFriendlyInvisibles(boolean var1);

    @NotNull
    public NameTagVisibility nameTagVisibility();

    @NotNull
    public TeamDisplay nameTagVisibility(@NotNull NameTagVisibility var1);

    @NotNull
    public CollisionRule collisionRule();

    @NotNull
    public TeamDisplay collisionRule(@NotNull CollisionRule var1);

    @Nullable
    public NamedTextColor playerColor();

    @NotNull
    public TeamDisplay playerColor(@Nullable NamedTextColor var1);

    public void refresh();
}

