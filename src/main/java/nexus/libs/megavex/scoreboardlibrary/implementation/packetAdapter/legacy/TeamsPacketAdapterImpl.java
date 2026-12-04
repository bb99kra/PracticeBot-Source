/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.legacy;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.ImmutableTeamProperties;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.legacy.TeamsPacketAdapterImpl$AdventureTeamDisplayPacketAdapter;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.legacy.TeamsPacketAdapterImpl$LegacyTeamDisplayPacketAdapter;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamDisplayPacketAdapter;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamsPacketAdapter;
import org.jetbrains.annotations.NotNull;

public final class TeamsPacketAdapterImpl
implements TeamsPacketAdapter {
    private final String teamName;
    private Object removePacket;

    public TeamsPacketAdapterImpl(@NotNull String string) {
        this.teamName = string;
    }

    @Override
    @NotNull
    public TeamDisplayPacketAdapter createTeamDisplayAdapter(@NotNull ImmutableTeamProperties<Component> immutableTeamProperties) {
        return new TeamsPacketAdapterImpl$AdventureTeamDisplayPacketAdapter(this, immutableTeamProperties);
    }

    @Override
    @NotNull
    public TeamDisplayPacketAdapter createLegacyTeamDisplayAdapter(@NotNull ImmutableTeamProperties<String> immutableTeamProperties) {
        return new TeamsPacketAdapterImpl$LegacyTeamDisplayPacketAdapter(this, immutableTeamProperties);
    }

    static /* synthetic */ Object access$000(TeamsPacketAdapterImpl teamsPacketAdapterImpl) {
        return teamsPacketAdapterImpl.removePacket;
    }

    static /* synthetic */ Object access$002(TeamsPacketAdapterImpl teamsPacketAdapterImpl, Object object) {
        teamsPacketAdapterImpl.removePacket = object;
        return teamsPacketAdapterImpl.removePacket;
    }

    static /* synthetic */ String access$100(TeamsPacketAdapterImpl teamsPacketAdapterImpl) {
        return teamsPacketAdapterImpl.teamName;
    }
}

