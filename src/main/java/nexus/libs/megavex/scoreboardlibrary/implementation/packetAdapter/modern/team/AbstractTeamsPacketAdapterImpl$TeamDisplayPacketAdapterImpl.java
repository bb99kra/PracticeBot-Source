/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.team;

import java.util.Collection;
import java.util.Collections;
import java.util.Locale;
import java.util.Optional;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.format.NamedTextColor;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.ImmutableTeamProperties;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.PacketAccessors;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.team.AbstractTeamsPacketAdapterImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.EntriesPacketType;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamConstants;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamDisplayPacketAdapter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public abstract class AbstractTeamsPacketAdapterImpl$TeamDisplayPacketAdapterImpl
implements TeamDisplayPacketAdapter {
    protected final ImmutableTeamProperties<Component> properties;
    static final /* synthetic */ boolean $assertionsDisabled;
    final /* synthetic */ AbstractTeamsPacketAdapterImpl this$0;

    public AbstractTeamsPacketAdapterImpl$TeamDisplayPacketAdapterImpl(AbstractTeamsPacketAdapterImpl abstractTeamsPacketAdapterImpl, ImmutableTeamProperties<Component> immutableTeamProperties) {
        this.this$0 = abstractTeamsPacketAdapterImpl;
        this.properties = immutableTeamProperties;
    }

    @Override
    public void removeTeam(@NotNull Iterable<Player> iterable) {
        if (AbstractTeamsPacketAdapterImpl.access$000(this.this$0) == null) {
            if (PacketAccessors.IS_1_17_OR_ABOVE) {
                AbstractTeamsPacketAdapterImpl.access$002(this.this$0, PacketAccessors.TEAM_PACKET_CONSTRUCTOR.invoke(this.this$0.teamName, 1, null, Collections.emptyList()));
            } else {
                if (!$assertionsDisabled && PacketAccessors.TEAM_NAME_FIELD == null) {
                    throw new AssertionError();
                }
                if (!$assertionsDisabled && PacketAccessors.TEAM_MODE_FIELD == null) {
                    throw new AssertionError();
                }
                AbstractTeamsPacketAdapterImpl.access$002(this.this$0, PacketAccessors.TEAM_PACKET_CONSTRUCTOR.invoke(new Object[0]));
                PacketAccessors.TEAM_NAME_FIELD.set(AbstractTeamsPacketAdapterImpl.access$000(this.this$0), this.this$0.teamName);
                PacketAccessors.TEAM_MODE_FIELD.set(AbstractTeamsPacketAdapterImpl.access$000(this.this$0), 1);
            }
        }
        this.this$0.provider.packetSender().sendPacket(iterable, AbstractTeamsPacketAdapterImpl.access$000(this.this$0));
    }

    @Override
    public void sendEntries(@NotNull EntriesPacketType entriesPacketType, @NotNull Collection<Player> collection, @NotNull Collection<String> collection2) {
        if (PacketAccessors.IS_1_17_OR_ABOVE) {
            Object obj = PacketAccessors.TEAM_PACKET_CONSTRUCTOR.invoke(this.this$0.teamName, TeamConstants.mode(entriesPacketType), Optional.empty(), collection2);
            this.this$0.provider.packetSender().sendPacket(collection, obj);
        } else {
            if (!$assertionsDisabled && PacketAccessors.TEAM_NAME_FIELD == null) {
                throw new AssertionError();
            }
            if (!$assertionsDisabled && PacketAccessors.TEAM_MODE_FIELD == null) {
                throw new AssertionError();
            }
            if (!$assertionsDisabled && PacketAccessors.TEAM_ENTRIES_FIELD == null) {
                throw new AssertionError();
            }
            Object obj = PacketAccessors.TEAM_PACKET_CONSTRUCTOR.invoke(new Object[0]);
            PacketAccessors.TEAM_NAME_FIELD.set(obj, this.this$0.teamName);
            PacketAccessors.TEAM_MODE_FIELD.set(obj, TeamConstants.mode(entriesPacketType));
            PacketAccessors.TEAM_ENTRIES_FIELD.set(obj, collection2);
            this.this$0.provider.packetSender().sendPacket(collection, obj);
        }
    }

    protected void fillParameters(@NotNull Object object, Locale locale) {
        if (PacketAccessors.IS_1_21_5_OR_ABOVE) {
            PacketAccessors.NAME_TAG_VISIBILITY_FIELD.set(object, PacketAccessors.nameTagVisibility(this.properties.nameTagVisibility()));
            PacketAccessors.COLLISION_RULE_FIELD.set(object, PacketAccessors.collisionRule(this.properties.collisionRule()));
        } else {
            PacketAccessors.NAME_TAG_VISIBILITY_FIELD.set(object, this.properties.nameTagVisibility().key());
            PacketAccessors.COLLISION_RULE_FIELD.set(object, this.properties.collisionRule().key());
        }
        Object object2 = PacketAccessors.NMS_CHAT_FORMATTING_MAP.get(this.properties.playerColor() != null ? this.properties.playerColor() : NamedTextColor.WHITE);
        PacketAccessors.COLOR_FIELD.set(object, object2);
        PacketAccessors.OPTIONS_FIELD.set(object, this.properties.packOptions());
    }

    static {
        $assertionsDisabled = !AbstractTeamsPacketAdapterImpl.class.desiredAssertionStatus();
    }
}

