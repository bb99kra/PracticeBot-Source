/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.legacy;

import java.util.Locale;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.megavex.scoreboardlibrary.implementation.commons.LegacyFormatUtil;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.ImmutableTeamProperties;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.legacy.TeamsPacketAdapterImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.legacy.TeamsPacketAdapterImpl$AbstractTeamDisplayPacketAdapter;
import org.jetbrains.annotations.NotNull;

class TeamsPacketAdapterImpl$AdventureTeamDisplayPacketAdapter
extends TeamsPacketAdapterImpl$AbstractTeamDisplayPacketAdapter<Component> {
    final /* synthetic */ TeamsPacketAdapterImpl this$0;

    public TeamsPacketAdapterImpl$AdventureTeamDisplayPacketAdapter(@NotNull TeamsPacketAdapterImpl teamsPacketAdapterImpl, ImmutableTeamProperties<Component> immutableTeamProperties) {
        this.this$0 = teamsPacketAdapterImpl;
        super(teamsPacketAdapterImpl, immutableTeamProperties);
    }

    @Override
    @NotNull
    protected String toLegacy(@NotNull Component component, @NotNull Locale locale) {
        return LegacyFormatUtil.serialize(component, locale);
    }
}

