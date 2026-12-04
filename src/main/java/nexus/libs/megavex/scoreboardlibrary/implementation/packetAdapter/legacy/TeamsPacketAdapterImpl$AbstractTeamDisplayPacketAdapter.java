package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.legacy;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Locale;
import nexus.libs.kyori.adventure.text.format.NamedTextColor;
import nexus.libs.megavex.scoreboardlibrary.implementation.commons.LegacyFormatUtil;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.ImmutableTeamProperties;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.EntriesPacketType;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamConstants;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamDisplayPacketAdapter;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.LocalePacketUtil;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

abstract class TeamsPacketAdapterImpl$AbstractTeamDisplayPacketAdapter<C> implements TeamDisplayPacketAdapter {
   protected final ImmutableTeamProperties<C> properties;

   public TeamsPacketAdapterImpl$AbstractTeamDisplayPacketAdapter(@NotNull ImmutableTeamProperties<C> var1, ImmutableTeamProperties var2) {
      this.this$0 = var1;
      this.properties = var2;
   }

   @Override
   public void removeTeam(@NotNull Iterable<Player> var1) {
      if (TeamsPacketAdapterImpl.access$000(this.this$0) == null) {
         TeamsPacketAdapterImpl.access$002(this.this$0, PacketAccessors.TEAM_CONSTRUCTOR.invoke());
         PacketAccessors.TEAM_NAME_FIELD.set(TeamsPacketAdapterImpl.access$000(this.this$0), TeamsPacketAdapterImpl.access$100(this.this$0));
         PacketAccessors.TEAM_MODE_FIELD.set(TeamsPacketAdapterImpl.access$000(this.this$0), 1);
      }

      LegacyPacketSender.INSTANCE.sendPacket(var1, TeamsPacketAdapterImpl.access$000(this.this$0));
   }

   @Override
   public void sendEntries(@NotNull EntriesPacketType var1, @NotNull Collection<Player> var2, @NotNull Collection<String> var3) {
      Object var4 = PacketAccessors.TEAM_CONSTRUCTOR.invoke();
      PacketAccessors.TEAM_NAME_FIELD.set(var4, TeamsPacketAdapterImpl.access$100(this.this$0));
      PacketAccessors.TEAM_MODE_FIELD.set(var4, TeamConstants.mode(var1));
      PacketAccessors.TEAM_ENTRIES_FIELD.set(var4, var3);
      LegacyPacketSender.INSTANCE.sendPacket(var2, var4);
   }

   @Override
   public void sendProperties(@NotNull PropertiesPacketType var1, @NotNull Collection<Player> var2) {
      LocalePacketUtil.sendLocalePackets(LegacyPacketSender.INSTANCE, var2, var2x -> {
         String var3 = LegacyFormatUtil.limitLegacyText(this.toLegacy(this.properties.displayName(), var2x), 32);
         String var4 = LegacyFormatUtil.limitLegacyText(this.toLegacy(this.properties.prefix(), var2x), 16);
         String var5 = LegacyFormatUtil.limitLegacyText(this.toLegacy(this.properties.suffix(), var2x), 16);
         Object var6 = PacketAccessors.TEAM_CONSTRUCTOR.invoke();
         PacketAccessors.TEAM_NAME_FIELD.set(var6, TeamsPacketAdapterImpl.access$100(this.this$0));
         PacketAccessors.TEAM_MODE_FIELD.set(var6, TeamConstants.mode(var1));
         PacketAccessors.TEAM_DISPLAY_NAME_FIELD.set(var6, var3);
         PacketAccessors.TEAM_PREFIX_FIELD.set(var6, var4);
         PacketAccessors.TEAM_SUFFIX_FIELD.set(var6, var5);
         PacketAccessors.TEAM_RULES_FIELD.set(var6, this.properties.packOptions());
         if (PacketAccessors.TEAM_NAME_TAG_VISIBILITY_FIELD != null) {
            PacketAccessors.TEAM_NAME_TAG_VISIBILITY_FIELD.set(var6, this.properties.nameTagVisibility().key());
         }

         NamedTextColor var7 = this.properties.playerColor();
         if (PacketAccessors.TEAM_COLOR_FIELD != null && var7 != null) {
            int var8 = ChatColorUtil.getColorIndex(var7);
            PacketAccessors.TEAM_COLOR_FIELD.set(var6, var8);
         }

         if (PacketAccessors.TEAM_COLLISION_RULE_FIELD != null) {
            PacketAccessors.TEAM_COLLISION_RULE_FIELD.set(var6, this.properties.collisionRule().key());
         }

         if (var1 == PropertiesPacketType.CREATE) {
            PacketAccessors.TEAM_ENTRIES_FIELD.set(var6, ImmutableList.copyOf(this.properties.syncedEntries()));
         }

         return var6;
      });
   }

   @NotNull
   protected abstract String toLegacy(@NotNull C var1, @NotNull Locale var2);
}
