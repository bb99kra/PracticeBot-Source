/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter;

import org.bukkit.entity.Player;

public interface PacketSender<T> {
    public void sendPacket(Player var1, T var2);

    default public void sendPacket(Iterable<Player> iterable, T t2) {
        for (Player player : iterable) {
            this.sendPacket(player, t2);
        }
    }
}

