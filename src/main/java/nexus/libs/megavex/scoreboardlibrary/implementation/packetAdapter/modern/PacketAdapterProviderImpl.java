/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.viaversion.viaversion.api.Via
 *  com.viaversion.viaversion.api.ViaAPI
 *  com.viaversion.viaversion.api.protocol.version.ProtocolVersion
 *  org.bukkit.entity.Player
 *  org.bukkit.plugin.Plugin
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern;

import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.ViaAPI;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import java.util.WeakHashMap;
import nexus.libs.megavex.scoreboardlibrary.implementation.commons.LineRenderingStrategy;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PacketAdapterProvider;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.objective.PaperObjectivePacketAdapter;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.objective.SpigotObjectivePacketAdapter;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.team.PaperTeamsPacketAdapterImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.team.SpigotTeamsPacketAdapter;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.util.ModernComponentProvider;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.util.ModernPacketSender;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.objective.ObjectivePacketAdapter;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamsPacketAdapter;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PacketAdapterProviderImpl
implements PacketAdapterProvider {
    private final ViaAPI<Player> via;
    private final ModernPacketSender packetSender;
    private final WeakHashMap<Player, Integer> viaTeamPacketIds = new WeakHashMap();

    public PacketAdapterProviderImpl(Plugin plugin) {
        String string = "ViaVersion";
        boolean bl2 = plugin.getServer().getPluginManager().isPluginEnabled("ViaVersion");
        boolean bl3 = plugin.getDescription().getSoftDepend().contains("ViaVersion") || plugin.getDescription().getDepend().contains("ViaVersion");
        this.via = bl2 && bl3 ? Via.getAPI() : null;
        this.packetSender = new ModernPacketSender(this.via);
    }

    @Override
    @NotNull
    public ObjectivePacketAdapter createObjectiveAdapter(@NotNull String string) {
        return ModernComponentProvider.IS_NATIVE_ADVENTURE ? new PaperObjectivePacketAdapter(this, string) : new SpigotObjectivePacketAdapter(this, string);
    }

    @Override
    @NotNull
    public TeamsPacketAdapter createTeamPacketAdapter(@NotNull String string) {
        return ModernComponentProvider.IS_NATIVE_ADVENTURE ? new PaperTeamsPacketAdapterImpl(this, string) : new SpigotTeamsPacketAdapter(this, string);
    }

    @Override
    @NotNull
    public LineRenderingStrategy lineRenderingStrategy(@NotNull Player player) {
        ProtocolVersion protocolVersion;
        if (this.via != null && (protocolVersion = this.via.getPlayerProtocolVersion((Object)player)).olderThan(ProtocolVersion.v1_13)) {
            return LineRenderingStrategy.LEGACY;
        }
        return LineRenderingStrategy.MODERN;
    }

    @Nullable
    public ViaAPI<Player> via() {
        return this.via;
    }

    @NotNull
    public ModernPacketSender packetSender() {
        return this.packetSender;
    }

    @NotNull
    public WeakHashMap<Player, Integer> viaTeamPacketIds() {
        return this.viaTeamPacketIds;
    }
}

