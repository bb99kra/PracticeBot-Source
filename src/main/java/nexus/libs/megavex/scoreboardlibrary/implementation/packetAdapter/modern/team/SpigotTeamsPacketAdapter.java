/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.team;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.ImmutableTeamProperties;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.PacketAdapterProviderImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.team.AbstractTeamsPacketAdapterImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.team.SpigotTeamsPacketAdapter$TeamDisplayPacketAdapterImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamDisplayPacketAdapter;
import org.jetbrains.annotations.NotNull;

public final class SpigotTeamsPacketAdapter
extends AbstractTeamsPacketAdapterImpl {
    public SpigotTeamsPacketAdapter(PacketAdapterProviderImpl packetAdapterProviderImpl, @NotNull String string) {
        super(packetAdapterProviderImpl, string);
    }

    @Override
    @NotNull
    public TeamDisplayPacketAdapter createTeamDisplayAdapter(@NotNull ImmutableTeamProperties<Component> immutableTeamProperties) {
        return new SpigotTeamsPacketAdapter$TeamDisplayPacketAdapterImpl(this, immutableTeamProperties);
    }
}

