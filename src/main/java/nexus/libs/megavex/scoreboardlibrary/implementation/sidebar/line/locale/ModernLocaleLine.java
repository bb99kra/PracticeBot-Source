package nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.line.locale;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.ImmutableTeamProperties;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamDisplayPacketAdapter;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.line.GlobalLineInfo;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.line.SidebarLineHandler;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public final class ModernLocaleLine implements ImmutableTeamProperties<Component>, LocaleLine {
   private final GlobalLineInfo info;
   private final SidebarLineHandler handler;
   private final Collection<String> entries;
   private final TeamDisplayPacketAdapter packetAdapter;

   public ModernLocaleLine(GlobalLineInfo var1, SidebarLineHandler var2) {
      this.info = var1;
      this.handler = var2;
      this.entries = ImmutableList.of(var1.player());
      this.packetAdapter = var1.packetAdapter().createTeamDisplayAdapter(this);
      this.packetAdapter.updateTeamPackets();
   }

   @NotNull
   @Override
   public GlobalLineInfo info() {
      return this.info;
   }

   @Override
   public void value(@NotNull Component var1) {
   }

   @Override
   public void updateTeam() {
      this.packetAdapter.updateTeamPackets();
      this.packetAdapter.sendProperties(PropertiesPacketType.UPDATE, this.handler.players());
   }

   @Override
   public void sendScore(@NotNull Collection<Player> var1) {
      this.handler.localeLineHandler().sidebar().packetAdapter().sendScore(var1, this.info.player(), this.info.objectiveScore(), null, this.info.scoreFormat());
   }

   @Override
   public void show(@NotNull Collection<Player> var1) {
      this.sendScore(var1);
      this.packetAdapter.sendProperties(PropertiesPacketType.CREATE, var1);
   }

   @Override
   public void hide(@NotNull Collection<Player> var1) {
      this.handler.localeLineHandler().sidebar().packetAdapter().removeScore(var1, this.info.player());
      this.packetAdapter.removeTeam(var1);
   }

   @NotNull
   @Override
   public Collection<String> syncedEntries() {
      return this.entries;
   }

   @NotNull
   public Component displayName() {
      return Component.empty();
   }

   @NotNull
   public Component prefix() {
      Component var1 = this.info.value();
      return (Component)(var1 == null ? Component.empty() : var1);
   }

   @NotNull
   public Component suffix() {
      return Component.empty();
   }
}
