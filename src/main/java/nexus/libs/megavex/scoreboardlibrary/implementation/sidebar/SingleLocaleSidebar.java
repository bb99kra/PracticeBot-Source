/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.sidebar;

import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.function.Consumer;
import nexus.libs.megavex.scoreboardlibrary.implementation.ScoreboardLibraryImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.AbstractSidebar;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.line.LocaleLineHandler;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SingleLocaleSidebar
extends AbstractSidebar {
    private final Locale locale;
    private final LocaleLineHandler sidebar;
    private final Set<Player> internalPlayers = new HashSet<Player>(8);

    public SingleLocaleSidebar(@NotNull ScoreboardLibraryImpl scoreboardLibraryImpl, int n2, @NotNull String string, @NotNull Locale locale) {
        super(scoreboardLibraryImpl, n2, string);
        this.locale = locale;
        this.sidebar = new LocaleLineHandler(this, locale);
    }

    @Override
    @Nullable
    public Locale locale() {
        return this.locale;
    }

    @Override
    @NotNull
    protected Set<Player> internalPlayers() {
        return this.internalPlayers;
    }

    @Override
    @Nullable
    protected LocaleLineHandler addPlayer0(@NotNull Player player) {
        if (!this.internalPlayers.add(player)) {
            return null;
        }
        return this.sidebar;
    }

    @Override
    @Nullable
    protected LocaleLineHandler removePlayer0(@NotNull Player player) {
        if (!this.internalPlayers.remove(player)) {
            return null;
        }
        return this.sidebar;
    }

    @Override
    protected void forEachLineHandler(@NotNull Consumer<LocaleLineHandler> consumer) {
        consumer.accept(this.sidebar);
    }
}

