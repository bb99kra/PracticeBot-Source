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
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.team.SpigotTeamsPacketAdapter;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.util.ModernComponentProvider;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamConstants;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.LocalePacketUtil;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

class SpigotTeamsPacketAdapter$TeamDisplayPacketAdapterImpl
extends AbstractTeamsPacketAdapterImpl$TeamDisplayPacketAdapterImpl {
    static final /* synthetic */ boolean $assertionsDisabled;
    final /* synthetic */ SpigotTeamsPacketAdapter this$0;

    public SpigotTeamsPacketAdapter$TeamDisplayPacketAdapterImpl(SpigotTeamsPacketAdapter spigotTeamsPacketAdapter, ImmutableTeamProperties<Component> immutableTeamProperties) {
        this.this$0 = spigotTeamsPacketAdapter;
        super(spigotTeamsPacketAdapter, immutableTeamProperties);
    }

    @Override
    public void sendProperties(@NotNull PropertiesPacketType propertiesPacketType, @NotNull Collection<Player> collection) {
        ImmutableList immutableList = ImmutableList.copyOf(this.properties.syncedEntries());
        LocalePacketUtil.sendLocalePackets(this.this$0.provider.packetSender(), collection, arg_0 -> this.lambda$sendProperties$0(propertiesPacketType, (Collection)immutableList, arg_0));
    }

    @Override
    protected void fillParameters(@NotNull Object object, Locale locale) {
        super.fillParameters(object, locale);
        PacketAccessors.DISPLAY_NAME_FIELD.set(object, ModernComponentProvider.fromAdventure((Component)this.properties.displayName(), locale));
        PacketAccessors.PREFIX_FIELD.set(object, ModernComponentProvider.fromAdventure((Component)this.properties.prefix(), locale));
        PacketAccessors.SUFFIX_FIELD.set(object, ModernComponentProvider.fromAdventure((Component)this.properties.suffix(), locale));
    }

    private /* synthetic */ Object lambda$sendProperties$0(PropertiesPacketType propertiesPacketType, Collection collection, Locale locale) {
        if (PacketAccessors.IS_1_17_OR_ABOVE) {
            if (!$assertionsDisabled && PacketAccessors.PARAMETERS_CONSTRUCTOR == null) {
                throw new AssertionError();
            }
            Object obj = PacketAccessors.PARAMETERS_CONSTRUCTOR.invoke();
            this.fillParameters(obj, locale);
            return PacketAccessors.TEAM_PACKET_CONSTRUCTOR.invoke(this.this$0.teamName, TeamConstants.mode(propertiesPacketType), Optional.of(obj), collection);
        }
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
        PacketAccessors.TEAM_MODE_FIELD.set(obj, TeamConstants.mode(propertiesPacketType));
        PacketAccessors.TEAM_ENTRIES_FIELD.set(obj, collection);
        this.fillParameters(obj, locale);
        return obj;
    }

    static {
        $assertionsDisabled = !SpigotTeamsPacketAdapter.class.desiredAssertionStatus();
    }
}

