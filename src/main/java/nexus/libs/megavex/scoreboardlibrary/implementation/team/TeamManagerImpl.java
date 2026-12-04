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
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.BiFunction;
import java.util.function.Function;
import nexus.libs.megavex.scoreboardlibrary.api.team.ScoreboardTeam;
import nexus.libs.megavex.scoreboardlibrary.api.team.TeamDisplay;
import nexus.libs.megavex.scoreboardlibrary.api.team.TeamManager;
import nexus.libs.megavex.scoreboardlibrary.implementation.ScoreboardLibraryImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;
import nexus.libs.megavex.scoreboardlibrary.implementation.player.PlayerDisplayable;
import nexus.libs.megavex.scoreboardlibrary.implementation.player.ScoreboardLibraryPlayer;
import nexus.libs.megavex.scoreboardlibrary.implementation.team.ScoreboardTeamImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.team.TeamDisplayImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.team.TeamManagerTask;
import nexus.libs.megavex.scoreboardlibrary.implementation.team.TeamManagerTask$AddEntries;
import nexus.libs.megavex.scoreboardlibrary.implementation.team.TeamManagerTask$AddPlayer;
import nexus.libs.megavex.scoreboardlibrary.implementation.team.TeamManagerTask$AddTeam;
import nexus.libs.megavex.scoreboardlibrary.implementation.team.TeamManagerTask$ChangeTeamDisplay;
import nexus.libs.megavex.scoreboardlibrary.implementation.team.TeamManagerTask$Close;
import nexus.libs.megavex.scoreboardlibrary.implementation.team.TeamManagerTask$ReloadPlayer;
import nexus.libs.megavex.scoreboardlibrary.implementation.team.TeamManagerTask$RemoveEntries;
import nexus.libs.megavex.scoreboardlibrary.implementation.team.TeamManagerTask$RemovePlayer;
import nexus.libs.megavex.scoreboardlibrary.implementation.team.TeamManagerTask$RemoveTeam;
import nexus.libs.megavex.scoreboardlibrary.implementation.team.TeamManagerTask$UpdateTeamDisplay;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TeamManagerImpl
implements TeamManager,
PlayerDisplayable {
    private final ScoreboardLibraryImpl scoreboardLibrary;
    private final Set<Player> players = new HashSet<Player>(8);
    private final List<Player> internalPlayers = new ArrayList<Player>(8);
    private final Map<String, ScoreboardTeamImpl> teams = new ConcurrentHashMap<String, ScoreboardTeamImpl>();
    private final Queue<TeamManagerTask> taskQueue = new ConcurrentLinkedQueue<TeamManagerTask>();
    private boolean closed;

    public TeamManagerImpl(@NotNull ScoreboardLibraryImpl scoreboardLibraryImpl) {
        this.scoreboardLibrary = scoreboardLibraryImpl;
    }

    @Override
    public void close() {
        if (!this.closed) {
            this.closed = true;
            this.taskQueue.add(TeamManagerTask$Close.INSTANCE);
        }
    }

    @Override
    public boolean closed() {
        return this.closed;
    }

    @Override
    @NotNull
    public Collection<Player> players() {
        return this.closed ? Collections.emptySet() : Collections.unmodifiableSet(this.players);
    }

    @Override
    @NotNull
    public Collection<ScoreboardTeam> teams() {
        return this.closed ? Collections.emptySet() : Collections.unmodifiableCollection(this.teams.values());
    }

    @Override
    @Nullable
    public ScoreboardTeam team(@NotNull String string) {
        return this.teams.get(string.toLowerCase());
    }

    @Override
    public boolean teamExists(@NotNull String string) {
        return this.teams.containsKey(string.toLowerCase());
    }

    @Override
    @NotNull
    public ScoreboardTeam createIfAbsent(@NotNull String string, @Nullable BiFunction<Player, ScoreboardTeam, TeamDisplay> biFunction) {
        Preconditions.checkNotNull((Object)string);
        this.checkClosed();
        string = string.toLowerCase();
        ScoreboardTeamImpl scoreboardTeamImpl = this.teams.get(string);
        if (scoreboardTeamImpl != null) {
            return scoreboardTeamImpl;
        }
        scoreboardTeamImpl = new ScoreboardTeamImpl(this, string);
        this.teams.put(string, scoreboardTeamImpl);
        for (Player player : this.players) {
            TeamDisplayImpl teamDisplayImpl = biFunction == null ? scoreboardTeamImpl.defaultDisplay() : biFunction.apply(player, scoreboardTeamImpl);
            this.validateTeamDisplay(scoreboardTeamImpl, teamDisplayImpl);
            scoreboardTeamImpl.displayMap().put(player, teamDisplayImpl);
        }
        TeamManagerTask$AddTeam teamManagerTask$AddTeam = new TeamManagerTask$AddTeam(scoreboardTeamImpl);
        this.taskQueue.add(teamManagerTask$AddTeam);
        return scoreboardTeamImpl;
    }

    @Override
    public boolean removeTeam(@NotNull String string) {
        Preconditions.checkNotNull((Object)string);
        this.checkClosed();
        ScoreboardTeamImpl scoreboardTeamImpl = this.teams.remove(string.toLowerCase());
        if (scoreboardTeamImpl != null) {
            this.taskQueue.add(new TeamManagerTask$RemoveTeam(scoreboardTeamImpl));
            return true;
        }
        return false;
    }

    @Override
    public void removeTeam(@NotNull ScoreboardTeam scoreboardTeam) {
        Preconditions.checkNotNull((Object)scoreboardTeam);
        Preconditions.checkArgument((scoreboardTeam.teamManager() == this ? 1 : 0) != 0);
        this.checkClosed();
        if (this.teams.remove(scoreboardTeam.name(), (ScoreboardTeamImpl)scoreboardTeam)) {
            this.taskQueue.add(new TeamManagerTask$RemoveTeam((ScoreboardTeamImpl)scoreboardTeam));
        }
    }

    @Override
    public boolean addPlayer(@NotNull Player player, @Nullable Function<ScoreboardTeam, TeamDisplay> function) {
        Preconditions.checkNotNull((Object)player);
        this.checkClosed();
        if (!this.players.add(player)) {
            return false;
        }
        for (ScoreboardTeamImpl scoreboardTeamImpl : this.teams.values()) {
            TeamDisplayImpl teamDisplayImpl = function == null ? scoreboardTeamImpl.defaultDisplay() : function.apply(scoreboardTeamImpl);
            this.validateTeamDisplay(scoreboardTeamImpl, teamDisplayImpl);
            scoreboardTeamImpl.displayMap().put(player, teamDisplayImpl);
        }
        this.taskQueue.add(new TeamManagerTask$AddPlayer(player));
        return true;
    }

    @Override
    public boolean removePlayer(@NotNull Player player) {
        Preconditions.checkNotNull((Object)player);
        this.checkClosed();
        if (!this.players.remove(player)) {
            return false;
        }
        TeamManagerTask$RemovePlayer teamManagerTask$RemovePlayer = new TeamManagerTask$RemovePlayer(player, null);
        this.taskQueue.add(teamManagerTask$RemovePlayer);
        return true;
    }

    @Override
    public CompletableFuture<Void> removePlayerFuture(@NotNull Player player) {
        Preconditions.checkNotNull((Object)player);
        this.checkClosed();
        if (!this.players.remove(player)) {
            return CompletableFuture.completedFuture(null);
        }
        CompletableFuture<Void> completableFuture = new CompletableFuture<Void>();
        TeamManagerTask$RemovePlayer teamManagerTask$RemovePlayer = new TeamManagerTask$RemovePlayer(player, completableFuture);
        this.taskQueue.add(teamManagerTask$RemovePlayer);
        return completableFuture;
    }

    @NotNull
    public ScoreboardLibraryImpl scoreboardLibrary() {
        return this.scoreboardLibrary;
    }

    @NotNull
    public Queue<TeamManagerTask> taskQueue() {
        return this.taskQueue;
    }

    @Override
    public void display(@NotNull Player player) {
        for (ScoreboardTeamImpl scoreboardTeamImpl : this.teams.values()) {
            scoreboardTeamImpl.addPlayer(player);
        }
    }

    public boolean tick() {
        TeamManagerTask teamManagerTask;
        while ((teamManagerTask = this.taskQueue.poll()) != null) {
            Object object2;
            if (teamManagerTask instanceof TeamManagerTask$Close) {
                for (ScoreboardTeamImpl scoreboardTeamImpl : this.teams.values()) {
                    for (TeamDisplayImpl teamDisplayImpl : scoreboardTeamImpl.displayMap().values()) {
                        teamDisplayImpl.packetAdapter().removeTeam(teamDisplayImpl.players());
                    }
                }
                for (Player player : this.internalPlayers) {
                    Objects.requireNonNull(this.scoreboardLibrary.getPlayer(player)).teamManagerQueue().remove(this);
                }
                return false;
            }
            if (teamManagerTask instanceof TeamManagerTask$AddPlayer) {
                object2 = (TeamManagerTask$AddPlayer)teamManagerTask;
                ScoreboardLibraryPlayer scoreboardLibraryPlayer = this.scoreboardLibrary.getOrCreatePlayer(((TeamManagerTask$AddPlayer)object2).player());
                scoreboardLibraryPlayer.teamManagerQueue().add(this);
                this.internalPlayers.add(((TeamManagerTask$AddPlayer)object2).player());
                continue;
            }
            if (teamManagerTask instanceof TeamManagerTask$RemovePlayer) {
                object2 = (TeamManagerTask$RemovePlayer)teamManagerTask;
                for (Object object : this.teams.values()) {
                    ((ScoreboardTeamImpl)object).removePlayer(((TeamManagerTask$RemovePlayer)object2).player());
                }
                this.internalPlayers.remove(((TeamManagerTask$RemovePlayer)object2).player());
                Objects.requireNonNull(this.scoreboardLibrary.getPlayer(((TeamManagerTask$RemovePlayer)object2).player())).teamManagerQueue().remove(this);
                if (((TeamManagerTask$RemovePlayer)object2).future() == null) continue;
                ((TeamManagerTask$RemovePlayer)object2).future().complete(null);
                continue;
            }
            if (teamManagerTask instanceof TeamManagerTask$ReloadPlayer) {
                object2 = (TeamManagerTask$ReloadPlayer)teamManagerTask;
                for (Object object : this.teams.values()) {
                    TeamDisplayImpl teamDisplayImpl = ((ScoreboardTeamImpl)object).displayMap().get(((TeamManagerTask$ReloadPlayer)object2).player());
                    if (teamDisplayImpl == null) continue;
                    teamDisplayImpl.packetAdapter().sendProperties(PropertiesPacketType.UPDATE, Collections.singleton(((TeamManagerTask$ReloadPlayer)object2).player()));
                }
                continue;
            }
            if (teamManagerTask instanceof TeamManagerTask$AddTeam) {
                Object object;
                object2 = (TeamManagerTask$AddTeam)teamManagerTask;
                ScoreboardTeamImpl scoreboardTeamImpl = ((TeamManagerTask$AddTeam)object2).team();
                object = scoreboardTeamImpl.displayMap().keySet().iterator();
                while (object.hasNext()) {
                    Player player = (Player)object.next();
                    ScoreboardLibraryPlayer scoreboardLibraryPlayer = this.scoreboardLibrary.getPlayer(player);
                    if (scoreboardLibraryPlayer == null || scoreboardLibraryPlayer.teamManagerQueue().current() != this) continue;
                    scoreboardTeamImpl.addPlayer(player);
                }
                continue;
            }
            if (teamManagerTask instanceof TeamManagerTask$RemoveTeam) {
                object2 = (TeamManagerTask$RemoveTeam)teamManagerTask;
                for (Object object : ((TeamManagerTask$RemoveTeam)object2).team().displayMap().values()) {
                    ((TeamDisplayImpl)object).packetAdapter().removeTeam(((TeamDisplayImpl)object).players());
                }
                continue;
            }
            if (teamManagerTask instanceof TeamManagerTask$UpdateTeamDisplay) {
                object2 = (TeamManagerTask$UpdateTeamDisplay)teamManagerTask;
                TeamDisplayImpl teamDisplayImpl = ((TeamManagerTask$UpdateTeamDisplay)object2).teamDisplay();
                teamDisplayImpl.handleUpdateDisplay();
                continue;
            }
            if (teamManagerTask instanceof TeamManagerTask$AddEntries) {
                object2 = (TeamManagerTask$AddEntries)teamManagerTask;
                TeamDisplayImpl teamDisplayImpl = ((TeamManagerTask$AddEntries)object2).teamDisplay();
                teamDisplayImpl.handleAddEntries(((TeamManagerTask$AddEntries)object2).entries());
                continue;
            }
            if (teamManagerTask instanceof TeamManagerTask$RemoveEntries) {
                object2 = (TeamManagerTask$RemoveEntries)teamManagerTask;
                TeamDisplayImpl teamDisplayImpl = ((TeamManagerTask$RemoveEntries)object2).teamDisplay();
                teamDisplayImpl.handleRemoveEntries(((TeamManagerTask$RemoveEntries)object2).entries());
                continue;
            }
            if (!(teamManagerTask instanceof TeamManagerTask$ChangeTeamDisplay)) continue;
            object2 = (TeamManagerTask$ChangeTeamDisplay)teamManagerTask;
            ((TeamManagerTask$ChangeTeamDisplay)object2).team().changeTeamDisplay(((TeamManagerTask$ChangeTeamDisplay)object2).player(), ((TeamManagerTask$ChangeTeamDisplay)object2).oldTeamDisplay(), ((TeamManagerTask$ChangeTeamDisplay)object2).newTeamDisplay());
        }
        return true;
    }

    private void checkClosed() {
        if (this.closed) {
            throw new IllegalStateException("TeamManager is closed");
        }
    }

    private void validateTeamDisplay(@NotNull ScoreboardTeam scoreboardTeam, @Nullable TeamDisplay teamDisplay) {
        if (teamDisplay == null || teamDisplay.team() != scoreboardTeam) {
            throw new IllegalArgumentException("invalid TeamDisplay");
        }
        if (!(teamDisplay instanceof TeamDisplayImpl)) {
            throw new IllegalArgumentException("must be TeamDisplayImpl");
        }
    }
}

