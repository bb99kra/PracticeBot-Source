/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.legacy;

import java.util.Locale;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.ImmutableTeamProperties;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.legacy.TeamsPacketAdapterImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.legacy.TeamsPacketAdapterImpl$AbstractTeamDisplayPacketAdapter;
import org.jetbrains.annotations.NotNull;

class TeamsPacketAdapterImpl$LegacyTeamDisplayPacketAdapter
extends TeamsPacketAdapterImpl$AbstractTeamDisplayPacketAdapter<String> {
    final /* synthetic */ TeamsPacketAdapterImpl this$0;

    public TeamsPacketAdapterImpl$LegacyTeamDisplayPacketAdapter(@NotNull TeamsPacketAdapterImpl teamsPacketAdapterImpl, ImmutableTeamProperties<String> immutableTeamProperties) {
        this.this$0 = teamsPacketAdapterImpl;
        super(teamsPacketAdapterImpl, immutableTeamProperties);
    }

    @Override
    @NotNull
    protected String toLegacy(@NotNull String string, @NotNull Locale locale) {
        return string;
    }
}

