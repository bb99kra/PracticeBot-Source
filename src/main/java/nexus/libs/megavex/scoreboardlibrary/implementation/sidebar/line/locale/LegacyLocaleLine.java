package nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.line.locale;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Collections;
import java.util.Set;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.ImmutableTeamProperties;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.objective.ObjectivePacketAdapter;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.EntriesPacketType;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamDisplayPacketAdapter;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.line.GlobalLineInfo;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.line.SidebarLineHandler;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public final class LegacyLocaleLine implements ImmutableTeamProperties<String>, LocaleLine {
   private final GlobalLineInfo info;
   private final SidebarLineHandler handler;
   private final TeamDisplayPacketAdapter packetAdapter;
   private String player;
   private String oldPlayer;
   private String prefix;
   private String suffix;
   private String currentValue;

   public LegacyLocaleLine(GlobalLineInfo var1, SidebarLineHandler var2) {
      this.info = var1;
      this.handler = var2;
      this.player = var1.player();
      this.packetAdapter = var1.packetAdapter().createLegacyTeamDisplayAdapter(this);
      this.packetAdapter.updateTeamPackets();
   }

   @NotNull
   @Override
   public GlobalLineInfo info() {
      return this.info;
   }

   @NotNull
   public String displayName() {
      return "";
   }

   @NotNull
   public String prefix() {
      return this.prefix;
   }

   @NotNull
   public String suffix() {
      return this.suffix;
   }

   @NotNull
   @Override
   public Collection<String> syncedEntries() {
      return ImmutableList.of(this.player);
   }

   @Override
   public void value(@NotNull Component var1) {
      String var2 = LegacyComponentSerializer.legacySection().serialize(var1);
      String var3 = this.player;
      if (var2.length() <= 16) {
         this.prefix = var2;
         this.suffix = "";
         if (this.currentValue != null && this.currentValue.length() > 32) {
            this.player = this.info.player();
         }
      } else {
         boolean var4 = var2.charAt(15) == 167;
         int var5 = var4 ? 15 : 16;
         this.prefix = var2.substring(0, var5);
         String var6 = this.prefix + '§' + (var4 ? var2.charAt(16) : "");
         this.player = this.info.player() + ChatColor.getLastColors(var6);
         int var7 = var5;
         if (var2.length() > 32) {
            int var8 = 16 - this.player.length();

            assert var8 > 0;

            var7 = var5 + var8;
            this.player = this.player + var2.substring(var5, var7);
         }

         this.suffix = ChatColor.getLastColors(this.player) + var2.substring(var7 + (var4 ? 2 : 0));
         if (this.suffix.length() > 16) {
            String var9 = this.suffix.substring(0, 16);
            if (var9.endsWith(String.valueOf('§'))) {
               var9 = var9.substring(0, 15);
            }

            this.suffix = var9;
         }
      }

      this.currentValue = var2;
      if (!this.player.equals(var3)) {
         this.oldPlayer = var3;
      }
   }

   @Override
   public void updateTeam() {
      Set var1 = this.handler.players();
      if (this.oldPlayer != null) {
         ObjectivePacketAdapter var2 = this.handler.localeLineHandler().sidebar().packetAdapter();
         this.packetAdapter.sendEntries(EntriesPacketType.REMOVE, var1, Collections.singleton(this.oldPlayer));
         var2.removeScore(var1, this.oldPlayer);
         this.oldPlayer = null;
         this.packetAdapter.sendEntries(EntriesPacketType.ADD, var1, Collections.singleton(this.player));
         var2.sendScore(var1, this.player, this.info.objectiveScore(), null, null);
      }

      this.packetAdapter.sendProperties(PropertiesPacketType.UPDATE, var1);
   }

   @Override
   public void resetOldPlayer() {
      this.oldPlayer = null;
   }

   @Override
   public void sendScore(@NotNull Collection<Player> var1) {
      ObjectivePacketAdapter var2 = this.handler.localeLineHandler().sidebar().packetAdapter();
      if (this.oldPlayer != null) {
         var2.removeScore(var1, this.oldPlayer);
      }

      var2.sendScore(var1, this.player, this.info.objectiveScore(), null, null);
   }

   @Override
   public void show(@NotNull Collection<Player> var1) {
      this.sendScore(var1);
      this.packetAdapter.sendProperties(PropertiesPacketType.CREATE, var1);
   }

   @Override
   public void hide(@NotNull Collection<Player> var1) {
      ObjectivePacketAdapter var2 = this.handler.localeLineHandler().sidebar().packetAdapter();
      if (this.oldPlayer != null) {
         var2.removeScore(var1, this.oldPlayer);
      }

      var2.removeScore(var1, this.player);
      this.packetAdapter.removeTeam(var1);
   }
}
