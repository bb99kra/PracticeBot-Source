package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.objective;

import java.util.Collection;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveRenderType;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreFormat;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.PacketAdapterProviderImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.util.ModernComponentProvider;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.LocalePacketUtil;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SpigotObjectivePacketAdapter extends AbstractObjectivePacketAdapter {
   public SpigotObjectivePacketAdapter(@NotNull PacketAdapterProviderImpl var1, @NotNull String var2) {
      super(var1, var2);
   }

   @Override
   public void sendScore(@NotNull Collection<Player> var1, @NotNull String var2, int var3, @Nullable Component var4, @Nullable ScoreFormat var5) {
      LocalePacketUtil.sendLocalePackets(this.provider.packetSender(), var1, var5x -> {
         Object var6 = var4 == null ? null : ModernComponentProvider.fromAdventure(var4, var5x);
         Object var7 = ScoreFormatConverter.convert(var5x, var5);
         return this.createScorePacket(var2, var3, var6, var7);
      });
   }

   @Override
   public void sendProperties(
      @NotNull Collection<Player> var1,
      @NotNull PropertiesPacketType var2,
      @NotNull Component var3,
      @NotNull ObjectiveRenderType var4,
      @Nullable ScoreFormat var5
   ) {
      LocalePacketUtil.sendLocalePackets(this.provider.packetSender(), var1, var5x -> {
         Object var6 = ScoreFormatConverter.convert(var5x, var5);
         return this.createObjectivePacket(var2, ModernComponentProvider.fromAdventure(var3, var5x), var4, var6);
      });
   }
}
