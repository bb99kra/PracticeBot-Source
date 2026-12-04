/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.objective;

import java.util.Collection;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveRenderType;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreFormat;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.PacketAdapterProviderImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.objective.AbstractObjectivePacketAdapter;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.objective.ScoreFormatConverter;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.util.ModernComponentProvider;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.LocalePacketUtil;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SpigotObjectivePacketAdapter
extends AbstractObjectivePacketAdapter {
    public SpigotObjectivePacketAdapter(@NotNull PacketAdapterProviderImpl packetAdapterProviderImpl, @NotNull String string) {
        super(packetAdapterProviderImpl, string);
    }

    @Override
    public void sendScore(@NotNull Collection<Player> collection, @NotNull String string, int n2, @Nullable Component component, @Nullable ScoreFormat scoreFormat) {
        LocalePacketUtil.sendLocalePackets(this.provider.packetSender(), collection, locale -> {
            Object object = component == null ? null : ModernComponentProvider.fromAdventure(component, locale);
            Object object2 = ScoreFormatConverter.convert(locale, scoreFormat);
            return this.createScorePacket(string, n2, object, object2);
        });
    }

    @Override
    public void sendProperties(@NotNull Collection<Player> collection, @NotNull PropertiesPacketType propertiesPacketType, @NotNull Component component, @NotNull ObjectiveRenderType objectiveRenderType, @Nullable ScoreFormat scoreFormat) {
        LocalePacketUtil.sendLocalePackets(this.provider.packetSender(), collection, locale -> {
            Object object = ScoreFormatConverter.convert(locale, scoreFormat);
            return this.createObjectivePacket(propertiesPacketType, ModernComponentProvider.fromAdventure(component, locale), objectiveRenderType, object);
        });
    }
}

