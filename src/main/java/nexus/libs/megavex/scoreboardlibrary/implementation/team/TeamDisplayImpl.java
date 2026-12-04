/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.team;

import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.format.NamedTextColor;
import nexus.libs.megavex.scoreboardlibrary.api.team.ScoreboardTeam;
import nexus.libs.megavex.scoreboardlibrary.api.team.TeamDisplay;
import nexus.libs.megavex.scoreboardlibrary.api.team.enums.CollisionRule;
import nexus.libs.megavex.scoreboardlibrary.api.team.enums.NameTagVisibility;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.ImmutableTeamProperties;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.EntriesPacketType;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamDisplayPacketAdapter;
import nexus.libs.megavex.scoreboardlibrary.implementation.team.ScoreboardTeamImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.team.TeamManagerTask;
import nexus.libs.megavex.scoreboardlibrary.implementation.team.TeamManagerTask$AddEntries;
import nexus.libs.megavex.scoreboardlibrary.implementation.team.TeamManagerTask$RemoveEntries;
import nexus.libs.megavex.scoreboardlibrary.implementation.team.TeamManagerTask$UpdateTeamDisplay;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TeamDisplayImpl
implements TeamDisplay,
ImmutableTeamProperties<Component> {
    private final ScoreboardTeamImpl team;
    private final TeamDisplayPacketAdapter packetAdapter;
    private final Set<Player> players = new HashSet<Player>(4);
    private final List<String> entries = new ArrayList<String>(4);
    private final List<String> syncedEntries = new ArrayList<String>(4);
    private Component displayName = Component.empty();
    private Component prefix = Component.empty();
    private Component suffix = Component.empty();
    private boolean friendlyFire;
    private boolean canSeeFriendlyInvisibles;
    private NameTagVisibility nameTagVisibility = NameTagVisibility.ALWAYS;
    private CollisionRule collisionRule = CollisionRule.ALWAYS;
    private NamedTextColor playerColor = null;

    public TeamDisplayImpl(@NotNull ScoreboardTeamImpl scoreboardTeamImpl) {
        this.team = scoreboardTeamImpl;
        this.packetAdapter = scoreboardTeamImpl.packetAdapter().createTeamDisplayAdapter(this);
        this.packetAdapter.updateTeamPackets();
    }

    @Override
    @NotNull
    public ScoreboardTeam team() {
        return this.team;
    }

    @Override
    @NotNull
    public Collection<String> entries() {
        return Collections.unmodifiableCollection(this.entries);
    }

    @Override
    @NotNull
    public Collection<String> syncedEntries() {
        return this.syncedEntries;
    }

    @Override
    public boolean addEntry(@NotNull String string) {
        if (!this.entries.contains(string)) {
            this.entries.add(string);
            this.team.teamManager().taskQueue().add(new TeamManagerTask$AddEntries(this, Collections.singleton(string)));
            return true;
        }
        return false;
    }

    @Override
    public boolean addEntries(@NotNull Collection<String> collection) {
        HashSet<String> hashSet = new HashSet<String>(this.entries);
        ArrayList<String> arrayList = new ArrayList<String>(collection);
        arrayList.removeIf(hashSet::contains);
        if (!arrayList.isEmpty()) {
            this.entries.addAll(arrayList);
            this.team.teamManager().taskQueue().add(new TeamManagerTask$AddEntries(this, arrayList));
            return true;
        }
        return false;
    }

    @Override
    public boolean removeEntry(@NotNull String string) {
        if (this.entries.remove(string)) {
            this.team.teamManager().taskQueue().add(new TeamManagerTask$RemoveEntries(this, Collections.singleton(string)));
            return true;
        }
        return false;
    }

    @Override
    public boolean removeEntries(@NotNull Collection<String> collection) {
        ArrayList<String> arrayList = new ArrayList<String>(collection);
        arrayList.retainAll(this.entries);
        if (!arrayList.isEmpty()) {
            this.entries.removeAll(arrayList);
            this.team.teamManager().taskQueue().add(new TeamManagerTask$RemoveEntries(this, arrayList));
            return true;
        }
        return false;
    }

    @Override
    @NotNull
    public Component displayName() {
        return this.displayName;
    }

    @Override
    @NotNull
    public TeamDisplay displayName(@NotNull ComponentLike componentLike) {
        Preconditions.checkNotNull((Object)componentLike);
        Component component = componentLike.asComponent();
        if (!Objects.equals(this.displayName, component)) {
            this.displayName = component;
            this.scheduleUpdate();
        }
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
        Preconditions.checkNotNull((Object)componentLike);
        Component component = componentLike.asComponent();
        if (!Objects.equals(this.prefix, component)) {
            this.prefix = component;
            this.scheduleUpdate();
        }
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
        Preconditions.checkNotNull((Object)componentLike);
        Component component = componentLike.asComponent();
        if (!Objects.equals(this.suffix, component)) {
            this.suffix = component;
            this.scheduleUpdate();
        }
        return this;
    }

    @Override
    public boolean friendlyFire() {
        return this.friendlyFire;
    }

    @Override
    @NotNull
    public TeamDisplay friendlyFire(boolean bl2) {
        if (this.friendlyFire != bl2) {
            this.friendlyFire = bl2;
            this.scheduleUpdate();
        }
        return this;
    }

    @Override
    public boolean canSeeFriendlyInvisibles() {
        return this.canSeeFriendlyInvisibles;
    }

    @Override
    @NotNull
    public TeamDisplay canSeeFriendlyInvisibles(boolean bl2) {
        if (this.canSeeFriendlyInvisibles != bl2) {
            this.canSeeFriendlyInvisibles = bl2;
            this.scheduleUpdate();
        }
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
        Preconditions.checkNotNull((Object)((Object)nameTagVisibility));
        if (!Objects.equals((Object)this.nameTagVisibility, (Object)nameTagVisibility)) {
            this.nameTagVisibility = nameTagVisibility;
            this.scheduleUpdate();
        }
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
        Preconditions.checkNotNull((Object)((Object)collisionRule));
        if (!Objects.equals((Object)this.collisionRule, (Object)collisionRule)) {
            this.collisionRule = collisionRule;
            this.scheduleUpdate();
        }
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
        if (!Objects.equals(this.playerColor, namedTextColor)) {
            this.playerColor = namedTextColor;
            this.scheduleUpdate();
        }
        return this;
    }

    @Override
    public void refresh() {
        this.scheduleUpdate();
    }

    @NotNull
    public TeamDisplayPacketAdapter packetAdapter() {
        return this.packetAdapter;
    }

    @NotNull
    public Set<Player> players() {
        return this.players;
    }

    public void handleUpdateDisplay() {
        this.packetAdapter.updateTeamPackets();
        this.packetAdapter().sendProperties(PropertiesPacketType.UPDATE, this.players());
    }

    public void handleAddEntries(@NotNull Collection<String> collection) {
        this.packetAdapter.sendEntries(EntriesPacketType.ADD, this.players(), collection);
        this.syncedEntries.addAll(collection);
        this.packetAdapter.updateTeamPackets();
    }

    public void handleRemoveEntries(@NotNull Collection<String> collection) {
        this.packetAdapter.sendEntries(EntriesPacketType.REMOVE, this.players(), collection);
        this.syncedEntries.removeAll(collection);
        this.packetAdapter.updateTeamPackets();
    }

    private void scheduleUpdate() {
        Queue<TeamManagerTask> queue = this.team.teamManager().taskQueue();
        TeamManagerTask teamManagerTask = queue.peek();
        if (teamManagerTask instanceof TeamManagerTask$UpdateTeamDisplay && ((TeamManagerTask$UpdateTeamDisplay)teamManagerTask).teamDisplay() == this) {
            return;
        }
        queue.add(new TeamManagerTask$UpdateTeamDisplay(this));
    }
}

