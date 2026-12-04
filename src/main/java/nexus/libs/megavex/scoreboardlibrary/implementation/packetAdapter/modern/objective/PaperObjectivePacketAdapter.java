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
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.PacketAccessors;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.PacketAdapterProviderImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.objective.AbstractObjectivePacketAdapter;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.objective.ScoreFormatConverter;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.util.ModernComponentProvider;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PaperObjectivePacketAdapter
extends AbstractObjectivePacketAdapter {
    public PaperObjectivePacketAdapter(@NotNull PacketAdapterProviderImpl packetAdapterProviderImpl, @NotNull String string) {
        super(packetAdapterProviderImpl, string);
    }

    @Override
    public void sendScore(@NotNull Collection<Player> collection, @NotNull String string, int n2, @Nullable Component component, @Nullable ScoreFormat scoreFormat) {
        Object object = component == null ? null : ModernComponentProvider.fromAdventure(component, null);
        Object object2 = ScoreFormatConverter.convert(null, scoreFormat);
        Object object3 = this.createScorePacket(string, n2, object, object2);
        this.provider.packetSender().sendPacket(collection, object3);
    }

    @Override
    public void sendProperties(@NotNull Collection<Player> collection, @NotNull PropertiesPacketType propertiesPacketType, @NotNull Component component, @NotNull ObjectiveRenderType objectiveRenderType, @Nullable ScoreFormat scoreFormat) {
        Object object = PacketAccessors.fromAdventureComponent(component);
        Object object2 = ScoreFormatConverter.convert(null, scoreFormat);
        Object object3 = this.createObjectivePacket(propertiesPacketType, object, objectiveRenderType, object2);
        this.provider.packetSender().sendPacket(collection, object3);
    }
}

