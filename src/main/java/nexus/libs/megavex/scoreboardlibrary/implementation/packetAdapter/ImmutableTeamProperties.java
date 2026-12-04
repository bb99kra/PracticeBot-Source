/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import nexus.libs.kyori.adventure.text.format.NamedTextColor;
import nexus.libs.megavex.scoreboardlibrary.api.team.enums.CollisionRule;
import nexus.libs.megavex.scoreboardlibrary.api.team.enums.NameTagVisibility;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface ImmutableTeamProperties<T> {
    @NotNull
    default public Collection<String> syncedEntries() {
        return ImmutableList.of();
    }

    @NotNull
    public T displayName();

    @NotNull
    public T prefix();

    @NotNull
    public T suffix();

    default public boolean friendlyFire() {
        return false;
    }

    default public boolean canSeeFriendlyInvisibles() {
        return false;
    }

    @NotNull
    default public NameTagVisibility nameTagVisibility() {
        return NameTagVisibility.ALWAYS;
    }

    @NotNull
    default public CollisionRule collisionRule() {
        return CollisionRule.ALWAYS;
    }

    @Nullable
    default public NamedTextColor playerColor() {
        return null;
    }

    default public int packOptions() {
        int n2 = 0;
        if (this.friendlyFire()) {
            n2 |= 1;
        }
        if (this.canSeeFriendlyInvisibles()) {
            n2 |= 2;
        }
        return n2;
    }
}

