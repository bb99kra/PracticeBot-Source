/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team;

import java.util.Collection;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.EntriesPacketType;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public interface TeamDisplayPacketAdapter {
    public void removeTeam(@NotNull Iterable<Player> var1);

    default public void updateTeamPackets() {
    }

    public void sendEntries(@NotNull EntriesPacketType var1, @NotNull Collection<Player> var2, @NotNull Collection<String> var3);

    public void sendProperties(@NotNull PropertiesPacketType var1, @NotNull Collection<Player> var2);
}

