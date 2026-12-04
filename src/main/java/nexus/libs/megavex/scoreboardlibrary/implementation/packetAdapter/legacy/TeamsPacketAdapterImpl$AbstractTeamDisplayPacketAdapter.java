/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.legacy;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Locale;
import nexus.libs.kyori.adventure.text.format.NamedTextColor;
import nexus.libs.megavex.scoreboardlibrary.implementation.commons.LegacyFormatUtil;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.ImmutableTeamProperties;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.legacy.ChatColorUtil;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.legacy.LegacyPacketSender;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.legacy.PacketAccessors;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.legacy.TeamsPacketAdapterImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.EntriesPacketType;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamConstants;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamDisplayPacketAdapter;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.LocalePacketUtil;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

abstract class TeamsPacketAdapterImpl$AbstractTeamDisplayPacketAdapter<C>
implements TeamDisplayPacketAdapter {
    protected final ImmutableTeamProperties<C> properties;
    final /* synthetic */ TeamsPacketAdapterImpl this$0;

    public TeamsPacketAdapterImpl$AbstractTeamDisplayPacketAdapter(@NotNull TeamsPacketAdapterImpl teamsPacketAdapterImpl, ImmutableTeamProperties<C> immutableTeamProperties) {
        this.this$0 = teamsPacketAdapterImpl;
        this.properties = immutableTeamProperties;
    }

    @Override
    public void removeTeam(@NotNull Iterable<Player> iterable) {
        if (TeamsPacketAdapterImpl.access$000(this.this$0) == null) {
            TeamsPacketAdapterImpl.access$002(this.this$0, PacketAccessors.TEAM_CONSTRUCTOR.invoke(new Object[0]));
            PacketAccessors.TEAM_NAME_FIELD.set(TeamsPacketAdapterImpl.access$000(this.this$0), TeamsPacketAdapterImpl.access$100(this.this$0));
            PacketAccessors.TEAM_MODE_FIELD.set(TeamsPacketAdapterImpl.access$000(this.this$0), 1);
        }
        LegacyPacketSender.INSTANCE.sendPacket(iterable, TeamsPacketAdapterImpl.access$000(this.this$0));
    }

    @Override
    public void sendEntries(@NotNull EntriesPacketType entriesPacketType, @NotNull Collection<Player> collection, @NotNull Collection<String> collection2) {
        Object obj = PacketAccessors.TEAM_CONSTRUCTOR.invoke(new Object[0]);
        PacketAccessors.TEAM_NAME_FIELD.set(obj, TeamsPacketAdapterImpl.access$100(this.this$0));
        PacketAccessors.TEAM_MODE_FIELD.set(obj, TeamConstants.mode(entriesPacketType));
        PacketAccessors.TEAM_ENTRIES_FIELD.set(obj, collection2);
        LegacyPacketSender.INSTANCE.sendPacket(collection, obj);
    }

    @Override
    public void sendProperties(@NotNull PropertiesPacketType propertiesPacketType, @NotNull Collection<Player> collection) {
        LocalePacketUtil.sendLocalePackets(LegacyPacketSender.INSTANCE, collection, locale -> {
            String string = LegacyFormatUtil.limitLegacyText(this.toLegacy(this.properties.displayName(), (Locale)locale), 32);
            String string2 = LegacyFormatUtil.limitLegacyText(this.toLegacy(this.properties.prefix(), (Locale)locale), 16);
            String string3 = LegacyFormatUtil.limitLegacyText(this.toLegacy(this.properties.suffix(), (Locale)locale), 16);
            Object obj = PacketAccessors.TEAM_CONSTRUCTOR.invoke(new Object[0]);
            PacketAccessors.TEAM_NAME_FIELD.set(obj, TeamsPacketAdapterImpl.access$100(this.this$0));
            PacketAccessors.TEAM_MODE_FIELD.set(obj, TeamConstants.mode(propertiesPacketType));
            PacketAccessors.TEAM_DISPLAY_NAME_FIELD.set(obj, string);
            PacketAccessors.TEAM_PREFIX_FIELD.set(obj, string2);
            PacketAccessors.TEAM_SUFFIX_FIELD.set(obj, string3);
            PacketAccessors.TEAM_RULES_FIELD.set(obj, this.properties.packOptions());
            if (PacketAccessors.TEAM_NAME_TAG_VISIBILITY_FIELD != null) {
                PacketAccessors.TEAM_NAME_TAG_VISIBILITY_FIELD.set(obj, this.properties.nameTagVisibility().key());
            }
            NamedTextColor namedTextColor = this.properties.playerColor();
            if (PacketAccessors.TEAM_COLOR_FIELD != null && namedTextColor != null) {
                int n2 = ChatColorUtil.getColorIndex(namedTextColor);
                PacketAccessors.TEAM_COLOR_FIELD.set(obj, n2);
            }
            if (PacketAccessors.TEAM_COLLISION_RULE_FIELD != null) {
                PacketAccessors.TEAM_COLLISION_RULE_FIELD.set(obj, this.properties.collisionRule().key());
            }
            if (propertiesPacketType == PropertiesPacketType.CREATE) {
                PacketAccessors.TEAM_ENTRIES_FIELD.set(obj, (Collection)ImmutableList.copyOf(this.properties.syncedEntries()));
            }
            return obj;
        });
    }

    @NotNull
    protected abstract String toLegacy(@NotNull C var1, @NotNull Locale var2);
}

