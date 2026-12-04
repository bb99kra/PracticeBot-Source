/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.megavex.scoreboardlibrary.api.sidebar;

import java.util.Collection;
import java.util.Locale;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreFormat;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Sidebar {
    public static final int MAX_LINES = 15;

    public int maxLines();

    @NotNull
    public String objectiveName();

    @Nullable
    public Locale locale();

    @Nullable
    public Component line(int var1);

    default public void line(int n2, @Nullable ComponentLike componentLike) {
        this.line(n2, componentLike, null);
    }

    public void line(int var1, @Nullable ComponentLike var2, @Nullable ScoreFormat var3);

    default public void clearLines() {
        for (int i2 = 0; i2 < this.maxLines(); ++i2) {
            this.line(i2, null);
        }
    }

    public void refreshLine(int var1);

    default public void refreshLines() {
        for (int i2 = 0; i2 < this.maxLines(); ++i2) {
            this.refreshLine(i2);
        }
    }

    @NotNull
    public Component title();

    public void title(@NotNull ComponentLike var1);

    public void refreshTitle();

    @NotNull
    public Collection<Player> players();

    public boolean addPlayer(@NotNull Player var1);

    default public void addPlayers(@NotNull Collection<Player> collection) {
        for (Player player : collection) {
            this.addPlayer(player);
        }
    }

    public boolean removePlayer(@NotNull Player var1);

    default public void removePlayers(@NotNull Collection<Player> collection) {
        for (Player player : collection) {
            this.removePlayer(player);
        }
    }

    public void close();

    public boolean closed();
}

