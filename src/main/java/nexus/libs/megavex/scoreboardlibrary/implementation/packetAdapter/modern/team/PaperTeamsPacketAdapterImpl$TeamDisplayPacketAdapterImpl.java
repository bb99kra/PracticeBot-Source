/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.team;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Locale;
import java.util.Optional;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.ImmutableTeamProperties;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.PacketAccessors;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.team.AbstractTeamsPacketAdapterImpl$TeamDisplayPacketAdapterImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.team.PaperTeamsPacketAdapterImpl;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

class PaperTeamsPacketAdapterImpl$TeamDisplayPacketAdapterImpl
extends AbstractTeamsPacketAdapterImpl$TeamDisplayPacketAdapterImpl {
    private final Object parameters;
    private Object createPacket;
    private Object updatePacket;
    static final /* synthetic */ boolean $assertionsDisabled;
    final /* synthetic */ PaperTeamsPacketAdapterImpl this$0;

    public PaperTeamsPacketAdapterImpl$TeamDisplayPacketAdapterImpl(@NotNull PaperTeamsPacketAdapterImpl paperTeamsPacketAdapterImpl, ImmutableTeamProperties<Component> immutableTeamProperties) {
        this.this$0 = paperTeamsPacketAdapterImpl;
        super(paperTeamsPacketAdapterImpl, immutableTeamProperties);
        this.createPacket = null;
        this.updatePacket = null;
        this.parameters = PacketAccessors.IS_1_17_OR_ABOVE ? PacketAccessors.PARAMETERS_CONSTRUCTOR.invoke() : null;
    }

    @Override
    public void updateTeamPackets() {
        if (this.parameters != null) {
            this.fillParameters(this.parameters, null);
        }
        this.createPacket = null;
        this.updatePacket = null;
    }

    @Override
    public void sendProperties(@NotNull PropertiesPacketType propertiesPacketType, @NotNull Collection<Player> collection) {
        if (this.createPacket == null || this.updatePacket == null) {
            ImmutableList immutableList = ImmutableList.copyOf(this.properties.syncedEntries());
            if (this.parameters != null) {
                this.createPacket = PacketAccessors.TEAM_PACKET_CONSTRUCTOR.invoke(this.this$0.teamName, 0, Optional.of(this.parameters), immutableList);
                this.updatePacket = PacketAccessors.TEAM_PACKET_CONSTRUCTOR.invoke(this.this$0.teamName, 2, Optional.of(this.parameters), immutableList);
            } else {
                if (!$assertionsDisabled && PacketAccessors.TEAM_NAME_FIELD == null) {
                    throw new AssertionError();
                }
                if (!$assertionsDisabled && PacketAccessors.TEAM_MODE_FIELD == null) {
                    throw new AssertionError();
                }
                this.createPacket = PacketAccessors.TEAM_PACKET_CONSTRUCTOR.invoke(new Object[0]);
                PacketAccessors.TEAM_NAME_FIELD.set(this.createPacket, this.this$0.teamName);
                PacketAccessors.TEAM_MODE_FIELD.set(this.createPacket, 0);
                PacketAccessors.TEAM_ENTRIES_FIELD.set(this.createPacket, (Collection<String>)immutableList);
                this.fillParameters(this.createPacket, null);
                this.updatePacket = PacketAccessors.TEAM_PACKET_CONSTRUCTOR.invoke(new Object[0]);
                PacketAccessors.TEAM_NAME_FIELD.set(this.updatePacket, this.this$0.teamName);
                PacketAccessors.TEAM_MODE_FIELD.set(this.updatePacket, 2);
                PacketAccessors.TEAM_ENTRIES_FIELD.set(this.updatePacket, (Collection<String>)immutableList);
                this.fillParameters(this.updatePacket, null);
            }
        }
        switch (propertiesPacketType) {
            case CREATE: {
                this.this$0.provider.packetSender().sendPacket(collection, this.createPacket);
                break;
            }
            case UPDATE: {
                this.this$0.provider.packetSender().sendPacket(collection, this.updatePacket);
            }
        }
    }

    @Override
    protected void fillParameters(@NotNull Object object, Locale locale) {
        super.fillParameters(object, locale);
        PacketAccessors.DISPLAY_NAME_FIELD.set(object, PacketAccessors.fromAdventureComponent((Component)this.properties.displayName()));
        PacketAccessors.PREFIX_FIELD.set(object, PacketAccessors.fromAdventureComponent((Component)this.properties.prefix()));
        PacketAccessors.SUFFIX_FIELD.set(object, PacketAccessors.fromAdventureComponent((Component)this.properties.suffix()));
    }

    static {
        $assertionsDisabled = !PaperTeamsPacketAdapterImpl.class.desiredAssertionStatus();
    }
}

