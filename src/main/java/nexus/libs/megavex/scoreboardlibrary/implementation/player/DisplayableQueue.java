/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.player;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import nexus.libs.megavex.scoreboardlibrary.implementation.player.PlayerDisplayable;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class DisplayableQueue<T extends PlayerDisplayable> {
    private final UUID playerUuid;
    private final List<T> queue = new ArrayList<T>(1);

    public DisplayableQueue(@NotNull UUID uUID) {
        this.playerUuid = uUID;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Nullable
    public T current() {
        DisplayableQueue displayableQueue = this;
        synchronized (displayableQueue) {
            if (this.queue.isEmpty()) {
                return null;
            }
            return (T)((PlayerDisplayable)this.queue.get(0));
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void add(@NotNull T t2) {
        DisplayableQueue displayableQueue = this;
        synchronized (displayableQueue) {
            Player player;
            if (this.queue.contains(t2)) {
                throw new IllegalStateException("displayable already registered");
            }
            this.queue.add(t2);
            if (this.current() == t2 && (player = Bukkit.getPlayer((UUID)this.playerUuid)) != null) {
                t2.display(player);
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void remove(@NotNull T t2) {
        DisplayableQueue displayableQueue = this;
        synchronized (displayableQueue) {
            Player player;
            boolean bl2;
            boolean bl3 = bl2 = t2 == this.current();
            if (!this.queue.remove(t2)) {
                throw new IllegalStateException("displayable not registered");
            }
            if (!bl2) {
                return;
            }
            T t3 = this.current();
            if (t3 != null && (player = Bukkit.getPlayer((UUID)this.playerUuid)) != null) {
                t3.display(player);
            }
        }
    }
}

