/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.sidebar;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import nexus.libs.megavex.scoreboardlibrary.implementation.ScoreboardLibraryImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.commons.LocaleProvider;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.AbstractSidebar;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.line.LocaleLineHandler;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PlayerDependantLocaleSidebar
extends AbstractSidebar {
    private final Map<Player, LocaleLineHandler> playerMap = new HashMap<Player, LocaleLineHandler>();
    private final Map<Locale, LocaleLineHandler> localeMap = new HashMap<Locale, LocaleLineHandler>();

    public PlayerDependantLocaleSidebar(@NotNull ScoreboardLibraryImpl scoreboardLibraryImpl, int n2, @NotNull String string) {
        super(scoreboardLibraryImpl, n2, string);
    }

    @Override
    @Nullable
    public Locale locale() {
        return null;
    }

    @Override
    @NotNull
    protected Set<Player> internalPlayers() {
        return this.playerMap.keySet();
    }

    @Override
    protected void forEachLineHandler(@NotNull Consumer<LocaleLineHandler> consumer) {
        if (this.localeMap != null) {
            for (LocaleLineHandler localeLineHandler : this.localeMap.values()) {
                consumer.accept(localeLineHandler);
            }
        }
    }

    @Override
    @Nullable
    protected LocaleLineHandler addPlayer0(@NotNull Player player) {
        LocaleLineHandler localeLineHandler = this.playerMap.get(player);
        if (localeLineHandler != null) {
            return null;
        }
        Locale locale = LocaleProvider.locale(player);
        localeLineHandler = this.localeMap.get(locale);
        if (localeLineHandler != null) {
            this.playerMap.put(player, localeLineHandler);
            return localeLineHandler;
        }
        localeLineHandler = new LocaleLineHandler(this, locale);
        this.localeMap.put(locale, localeLineHandler);
        this.playerMap.put(player, localeLineHandler);
        return localeLineHandler;
    }

    @Override
    @Nullable
    protected LocaleLineHandler removePlayer0(@NotNull Player player) {
        if (this.playerMap == null) {
            return null;
        }
        LocaleLineHandler localeLineHandler = this.playerMap.remove(player);
        if (localeLineHandler == null) {
            return null;
        }
        if (!localeLineHandler.hasPlayers() && this.localeMap != null) {
            this.localeMap.remove(localeLineHandler.locale());
        }
        return localeLineHandler;
    }
}

