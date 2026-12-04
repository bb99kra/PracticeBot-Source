/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.megavex.scoreboardlibrary.api.noop;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.format.NamedTextColor;
import nexus.libs.megavex.scoreboardlibrary.api.noop.NoopScoreboardTeam;
import nexus.libs.megavex.scoreboardlibrary.api.team.ScoreboardTeam;
import nexus.libs.megavex.scoreboardlibrary.api.team.TeamDisplay;
import nexus.libs.megavex.scoreboardlibrary.api.team.enums.CollisionRule;
import nexus.libs.megavex.scoreboardlibrary.api.team.enums.NameTagVisibility;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class NoopTeamDisplay
implements TeamDisplay {
    private final NoopScoreboardTeam team;
    private final Set<String> entries = new HashSet<String>();
    private Component displayName = Component.empty();
    private Component prefix = Component.empty();
    private Component suffix = Component.empty();
    private boolean friendlyFire;
    private boolean canSeeFriendlyInvisibles;
    private NameTagVisibility nameTagVisibility = NameTagVisibility.ALWAYS;
    private CollisionRule collisionRule = CollisionRule.ALWAYS;
    private NamedTextColor playerColor = null;

    NoopTeamDisplay(@NotNull NoopScoreboardTeam noopScoreboardTeam) {
        this.team = noopScoreboardTeam;
    }

    @Override
    @NotNull
    public ScoreboardTeam team() {
        return this.team;
    }

    @Override
    @NotNull
    public Collection<String> entries() {
        return Collections.unmodifiableSet(this.entries);
    }

    @Override
    public boolean addEntry(@NotNull String string) {
        return this.entries.add(string);
    }

    @Override
    public boolean addEntries(@NotNull Collection<String> collection) {
        return this.entries.addAll(collection);
    }

    @Override
    public boolean removeEntry(@NotNull String string) {
        return this.entries.remove(string);
    }

    @Override
    public boolean removeEntries(@NotNull Collection<String> collection) {
        return this.entries.removeAll(collection);
    }

    @Override
    @NotNull
    public Component displayName() {
        return this.displayName;
    }

    @Override
    @NotNull
    public TeamDisplay displayName(@NotNull ComponentLike componentLike) {
        this.displayName = componentLike.asComponent();
        return this;
    }

    @Override
    @NotNull
    public Component prefix() {
        return this.prefix;
    }

    @Override
    @NotNull
    public TeamDisplay prefix(@NotNull ComponentLike componentLike) {
        this.prefix = componentLike.asComponent();
        return this;
    }

    @Override
    @NotNull
    public Component suffix() {
        return this.suffix;
    }

    @Override
    @NotNull
    public TeamDisplay suffix(@NotNull ComponentLike componentLike) {
        this.suffix = componentLike.asComponent();
        return this;
    }

    @Override
    public boolean friendlyFire() {
        return this.friendlyFire;
    }

    @Override
    @NotNull
    public TeamDisplay friendlyFire(boolean bl2) {
        this.friendlyFire = bl2;
        return this;
    }

    @Override
    public boolean canSeeFriendlyInvisibles() {
        return this.canSeeFriendlyInvisibles;
    }

    @Override
    @NotNull
    public TeamDisplay canSeeFriendlyInvisibles(boolean bl2) {
        this.canSeeFriendlyInvisibles = bl2;
        return this;
    }

    @Override
    @NotNull
    public NameTagVisibility nameTagVisibility() {
        return this.nameTagVisibility;
    }

    @Override
    @NotNull
    public TeamDisplay nameTagVisibility(@NotNull NameTagVisibility nameTagVisibility) {
        this.nameTagVisibility = nameTagVisibility;
        return this;
    }

    @Override
    @NotNull
    public CollisionRule collisionRule() {
        return this.collisionRule;
    }

    @Override
    @NotNull
    public TeamDisplay collisionRule(@NotNull CollisionRule collisionRule) {
        this.collisionRule = collisionRule;
        return this;
    }

    @Override
    @Nullable
    public NamedTextColor playerColor() {
        return this.playerColor;
    }

    @Override
    @NotNull
    public TeamDisplay playerColor(@Nullable NamedTextColor namedTextColor) {
        this.playerColor = namedTextColor;
        return this;
    }

    @Override
    public void refresh() {
    }
}

