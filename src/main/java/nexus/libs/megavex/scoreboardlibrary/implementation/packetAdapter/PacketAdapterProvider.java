/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter;

import nexus.libs.megavex.scoreboardlibrary.implementation.commons.LineRenderingStrategy;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.objective.ObjectivePacketAdapter;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamsPacketAdapter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public interface PacketAdapterProvider {
    @NotNull
    public ObjectivePacketAdapter createObjectiveAdapter(@NotNull String var1);

    @NotNull
    public TeamsPacketAdapter createTeamPacketAdapter(@NotNull String var1);

    @NotNull
    public LineRenderingStrategy lineRenderingStrategy(@NotNull Player var1);
}

