/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.sidebar;

import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Consumer;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.translation.GlobalTranslator;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveDisplaySlot;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveRenderType;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreFormat;
import nexus.libs.megavex.scoreboardlibrary.api.sidebar.Sidebar;
import nexus.libs.megavex.scoreboardlibrary.implementation.ScoreboardLibraryImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.objective.ObjectivePacketAdapter;
import nexus.libs.megavex.scoreboardlibrary.implementation.player.PlayerDisplayable;
import nexus.libs.megavex.scoreboardlibrary.implementation.player.ScoreboardLibraryPlayer;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.SidebarTask;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.SidebarTask$AddPlayer;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.SidebarTask$Close;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.SidebarTask$ReloadPlayer;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.SidebarTask$RemovePlayer;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.SidebarTask$UpdateLine;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.SidebarTask$UpdateScores;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.SidebarTask$UpdateTitle;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.line.GlobalLineInfo;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.line.LocaleLineHandler;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class AbstractSidebar
implements Sidebar,
PlayerDisplayable {
    private final ScoreboardLibraryImpl scoreboardLibrary;
    private final ObjectivePacketAdapter packetAdapter;
    private final GlobalLineInfo[] lines;
    private Component title = Component.empty();
    private final Set<Player> players = new HashSet<Player>(8);
    private boolean closed;
    private final Queue<SidebarTask> taskQueue = new ConcurrentLinkedQueue<SidebarTask>();

    public AbstractSidebar(@NotNull ScoreboardLibraryImpl scoreboardLibraryImpl, int n2, @NotNull String string) {
        this.scoreboardLibrary = scoreboardLibraryImpl;
        this.packetAdapter = scoreboardLibraryImpl.packetAdapter().createObjectiveAdapter(string);
        this.lines = new GlobalLineInfo[n2];
    }

    @NotNull
    protected abstract Set<Player> internalPlayers();

    protected abstract void forEachLineHandler(@NotNull Consumer<LocaleLineHandler> var1);

    @Nullable
    protected abstract LocaleLineHandler addPlayer0(@NotNull Player var1);

    @Nullable
    protected abstract LocaleLineHandler removePlayer0(@NotNull Player var1);

    @Override
    public final void close() {
        if (!this.closed) {
            this.closed = true;
            this.taskQueue.add(SidebarTask$Close.INSTANCE);
        }
    }

    @Override
    public final boolean closed() {
        return this.closed;
    }

    @Override
    @NotNull
    public final Collection<Player> players() {
        return this.closed ? Collections.emptySet() : Collections.unmodifiableSet(this.players);
    }

    @Override
    public final boolean addPlayer(@NotNull Player player) {
        Preconditions.checkNotNull((Object)player);
        this.checkClosed();
        if (this.players.add(player)) {
            this.taskQueue.add(new SidebarTask$AddPlayer(player));
            return true;
        }
        return false;
    }

    @Override
    public final boolean removePlayer(@NotNull Player player) {
        Preconditions.checkNotNull((Object)player);
        this.checkClosed();
        if (this.players.remove(player)) {
            this.taskQueue.add(new SidebarTask$RemovePlayer(player));
            return true;
        }
        return false;
    }

    @Override
    public final int maxLines() {
        return this.lines.length;
    }

    @Override
    @NotNull
    public String objectiveName() {
        return this.packetAdapter.objectiveName();
    }

    @Override
    public final void line(int n2, @Nullable ComponentLike componentLike, @Nullable ScoreFormat scoreFormat) {
        boolean bl2;
        this.checkClosed();
        Component component = componentLike == null ? null : componentLike.asComponent();
        GlobalLineInfo globalLineInfo = this.getLineInfo(n2);
        boolean bl3 = !Objects.equals(globalLineInfo.value(), component);
        boolean bl4 = bl2 = !Objects.equals(globalLineInfo.scoreFormat(), scoreFormat);
        if (bl3 || bl2) {
            globalLineInfo.value(component);
            globalLineInfo.scoreFormat(scoreFormat);
            this.taskQueue.add(new SidebarTask$UpdateLine(n2, bl3, bl2));
            this.updateScores();
        }
    }

    @Override
    public void refreshLine(int n2) {
        this.checkClosed();
        GlobalLineInfo globalLineInfo = this.lines[n2];
        if (globalLineInfo != null) {
            boolean bl2 = globalLineInfo.value() != null;
            boolean bl3 = globalLineInfo.scoreFormat() != null;
            this.taskQueue.add(new SidebarTask$UpdateLine(n2, bl2, bl3));
        }
    }

    @Override
    @Nullable
    public final Component line(int n2) {
        this.checkClosed();
        GlobalLineInfo globalLineInfo = this.lines[n2];
        return globalLineInfo == null ? null : globalLineInfo.value();
    }

    @Override
    @NotNull
    public final Component title() {
        return this.title;
    }

    @Override
    public final void title(@NotNull ComponentLike componentLike) {
        Preconditions.checkNotNull((Object)componentLike);
        this.checkClosed();
        Component component = componentLike.asComponent();
        if (!Objects.equals(this.title, component)) {
            this.title = component;
            this.taskQueue.add(SidebarTask$UpdateTitle.INSTANCE);
        }
    }

    @Override
    public void refreshTitle() {
        this.checkClosed();
        this.taskQueue.add(SidebarTask$UpdateTitle.INSTANCE);
    }

    @NotNull
    public final ScoreboardLibraryImpl scoreboardLibrary() {
        return this.scoreboardLibrary;
    }

    public final ObjectivePacketAdapter packetAdapter() {
        return this.packetAdapter;
    }

    @Nullable
    public final GlobalLineInfo[] lines() {
        return this.lines;
    }

    @NotNull
    public final Queue<SidebarTask> taskQueue() {
        return this.taskQueue;
    }

    @Override
    public final void display(@NotNull Player player) {
        Set<Player> set = Collections.singleton(player);
        this.packetAdapter.sendProperties(set, PropertiesPacketType.CREATE, this.title, ObjectiveRenderType.INTEGER, ScoreFormat.blank());
        LocaleLineHandler localeLineHandler = Objects.requireNonNull(this.addPlayer0(player));
        localeLineHandler.addPlayer(player);
        localeLineHandler.show(player);
        this.packetAdapter.display(set, ObjectiveDisplaySlot.sidebar());
    }

    public final boolean tick() {
        SidebarTask sidebarTask;
        while ((sidebarTask = this.taskQueue.poll()) != null) {
            if (sidebarTask instanceof SidebarTask$Close) {
                this.forEachLineHandler(LocaleLineHandler::hide);
                this.packetAdapter.remove(this.internalPlayers());
                for (Player player : this.internalPlayers()) {
                    Objects.requireNonNull(this.scoreboardLibrary.getPlayer(player)).sidebarQueue().remove(this);
                }
                return false;
            }
            if (sidebarTask instanceof SidebarTask$AddPlayer) {
                SidebarTask$AddPlayer sidebarTask$AddPlayer = (SidebarTask$AddPlayer)sidebarTask;
                ScoreboardLibraryPlayer scoreboardLibraryPlayer = this.scoreboardLibrary.getOrCreatePlayer(sidebarTask$AddPlayer.player());
                scoreboardLibraryPlayer.sidebarQueue().add(this);
                continue;
            }
            if (sidebarTask instanceof SidebarTask$RemovePlayer) {
                SidebarTask$RemovePlayer sidebarTask$RemovePlayer = (SidebarTask$RemovePlayer)sidebarTask;
                LocaleLineHandler localeLineHandler2 = this.removePlayer0(sidebarTask$RemovePlayer.player());
                if (localeLineHandler2 != null) {
                    localeLineHandler2.hide(sidebarTask$RemovePlayer.player());
                    localeLineHandler2.removePlayer(sidebarTask$RemovePlayer.player());
                    this.packetAdapter.remove(Collections.singleton(sidebarTask$RemovePlayer.player()));
                }
                Objects.requireNonNull(this.scoreboardLibrary.getPlayer(sidebarTask$RemovePlayer.player())).sidebarQueue().remove(this);
                continue;
            }
            if (sidebarTask instanceof SidebarTask$ReloadPlayer) {
                SidebarTask$ReloadPlayer sidebarTask$ReloadPlayer = (SidebarTask$ReloadPlayer)sidebarTask;
                LocaleLineHandler localeLineHandler3 = this.removePlayer0(sidebarTask$ReloadPlayer.player());
                if (localeLineHandler3 == null) continue;
                this.packetAdapter.remove(Collections.singleton(sidebarTask$ReloadPlayer.player()));
                localeLineHandler3.hide(sidebarTask$ReloadPlayer.player());
                localeLineHandler3.removePlayer(sidebarTask$ReloadPlayer.player());
                this.display(sidebarTask$ReloadPlayer.player());
                continue;
            }
            if (sidebarTask instanceof SidebarTask$UpdateLine) {
                SidebarTask$UpdateLine sidebarTask$UpdateLine = (SidebarTask$UpdateLine)sidebarTask;
                this.forEachLineHandler(localeLineHandler -> {
                    if (sidebarTask$UpdateLine.updateValue()) {
                        Component component = this.lines[sidebarTask$UpdateLine.line()].value();
                        Component component2 = component == null ? null : GlobalTranslator.render(component, localeLineHandler.locale());
                        localeLineHandler.updateLine(sidebarTask$UpdateLine.line(), component2);
                    }
                    if (sidebarTask$UpdateLine.updateScore()) {
                        localeLineHandler.updateScoreFormat(sidebarTask$UpdateLine.line());
                    }
                });
                continue;
            }
            if (sidebarTask instanceof SidebarTask$UpdateScores) {
                this.forEachLineHandler(LocaleLineHandler::updateScores);
                for (GlobalLineInfo globalLineInfo : this.lines) {
                    if (globalLineInfo == null) continue;
                    globalLineInfo.updateScore(false);
                }
                continue;
            }
            if (!(sidebarTask instanceof SidebarTask$UpdateTitle)) continue;
            this.packetAdapter.sendProperties(this.internalPlayers(), PropertiesPacketType.UPDATE, this.title, ObjectiveRenderType.INTEGER, ScoreFormat.blank());
        }
        return true;
    }

    private void updateScores() {
        int n2 = 0;
        for (GlobalLineInfo globalLineInfo : this.lines) {
            if (globalLineInfo == null || globalLineInfo.value() == null) continue;
            ++n2;
        }
        boolean bl2 = false;
        int n3 = 0;
        for (GlobalLineInfo globalLineInfo : this.lines) {
            if (globalLineInfo == null || globalLineInfo.value() == null) continue;
            int n4 = n2 - n3 - 1;
            if (globalLineInfo.objectiveScore() != n4) {
                bl2 = true;
                globalLineInfo.updateScore(true);
                globalLineInfo.objectiveScore(n4);
            }
            ++n3;
        }
        if (bl2) {
            this.taskQueue.add(SidebarTask$UpdateScores.INSTANCE);
        }
    }

    @NotNull
    private GlobalLineInfo getLineInfo(int n2) {
        GlobalLineInfo globalLineInfo = this.lines[n2];
        if (globalLineInfo == null) {
            char c2 = Character.toChars(128 + n2)[0];
            String string = "\u00a7" + c2;
            globalLineInfo = this.lines[n2] = new GlobalLineInfo(this, string, n2);
            this.updateScores();
        }
        return globalLineInfo;
    }

    private void checkClosed() {
        if (this.closed) {
            throw new IllegalStateException("Sidebar is closed");
        }
    }
}

