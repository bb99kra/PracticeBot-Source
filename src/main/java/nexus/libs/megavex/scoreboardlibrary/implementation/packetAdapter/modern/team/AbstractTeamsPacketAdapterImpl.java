/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.team;

import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.ImmutableTeamProperties;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.PacketAdapterProviderImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.team.LegacyTeamDisplayPacketAdapter;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamDisplayPacketAdapter;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamsPacketAdapter;
import org.jetbrains.annotations.NotNull;

public abstract class AbstractTeamsPacketAdapterImpl
implements TeamsPacketAdapter {
    protected final PacketAdapterProviderImpl provider;
    protected final String teamName;
    private Object removePacket;

    public AbstractTeamsPacketAdapterImpl(@NotNull PacketAdapterProviderImpl packetAdapterProviderImpl, @NotNull String string) {
        this.provider = packetAdapterProviderImpl;
        this.teamName = string;
    }

    @Override
    @NotNull
    public TeamDisplayPacketAdapter createLegacyTeamDisplayAdapter(@NotNull ImmutableTeamProperties<String> immutableTeamProperties) {
        return new LegacyTeamDisplayPacketAdapter(this.provider, this.teamName, immutableTeamProperties);
    }

    static /* synthetic */ Object access$000(AbstractTeamsPacketAdapterImpl abstractTeamsPacketAdapterImpl) {
        return abstractTeamsPacketAdapterImpl.removePacket;
    }

    static /* synthetic */ Object access$002(AbstractTeamsPacketAdapterImpl abstractTeamsPacketAdapterImpl, Object object) {
        abstractTeamsPacketAdapterImpl.removePacket = object;
        return abstractTeamsPacketAdapterImpl.removePacket;
    }
}

