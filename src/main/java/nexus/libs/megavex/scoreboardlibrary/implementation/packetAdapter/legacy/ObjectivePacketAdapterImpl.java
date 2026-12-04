package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.legacy;

import java.util.Collection;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import nexus.libs.kyori.adventure.translation.GlobalTranslator;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveDisplaySlot;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveRenderType;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreFormat;
import nexus.libs.megavex.scoreboardlibrary.implementation.commons.LegacyFormatUtil;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.objective.ObjectiveConstants;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.objective.ObjectivePacketAdapter;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.LocalePacketUtil;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ObjectivePacketAdapterImpl implements ObjectivePacketAdapter {
   private final String objectiveName;
   private Object removePacket;

   public ObjectivePacketAdapterImpl(@NotNull String var1) {
      this.objectiveName = var1;
   }

   @NotNull
   @Override
   public String objectiveName() {
      return this.objectiveName;
   }

   @Override
   public void display(@NotNull Collection<Player> var1, @NotNull ObjectiveDisplaySlot var2) {
      Object var3 = PacketAccessors.DISPLAY_OBJECTIVE_CONSTRUCTOR.invoke();
      PacketAccessors.DISPLAY_OBJECTIVE_POSITION.set(var3, ObjectiveConstants.displaySlotIndex(var2, false));
      PacketAccessors.DISPLAY_OBJECTIVE_NAME.set(var3, this.objectiveName);
      LegacyPacketSender.INSTANCE.sendPacket(var1, var3);
   }

   @Override
   public void sendProperties(
      @NotNull Collection<Player> var1,
      @NotNull PropertiesPacketType var2,
      @NotNull Component var3,
      @NotNull ObjectiveRenderType var4,
      @Nullable ScoreFormat var5
   ) {
      LocalePacketUtil.sendLocalePackets(
         LegacyPacketSender.INSTANCE, var1, var4x -> this.createPropertiesPacket(var2, GlobalTranslator.render(var3, var4x), var4)
      );
   }

   @Override
   public void remove(@NotNull Collection<Player> var1) {
      if (this.removePacket == null) {
         this.removePacket = PacketAccessors.OBJECTIVE_CONSTRUCTOR.invoke();
         PacketAccessors.OBJECTIVE_NAME_FIELD.set(this.removePacket, this.objectiveName);
         PacketAccessors.OBJECTIVE_DISPLAY_NAME_FIELD.set(this.removePacket, "");
         PacketAccessors.OBJECTIVE_MODE_FIELD.set(this.removePacket, 1);
      }

      LegacyPacketSender.INSTANCE.sendPacket(var1, this.removePacket);
   }

   @Override
   public void sendScore(@NotNull Collection<Player> var1, @NotNull String var2, int var3, @Nullable Component var4, @Nullable ScoreFormat var5) {
      Object var6 = PacketAccessors.SCORE_CONSTRUCTOR.invoke(var2);
      PacketAccessors.SCORE_OBJECTIVE_NAME_FIELD.set(var6, this.objectiveName);
      PacketAccessors.SCORE_VALUE_FIELD.set(var6, var3);
      if (PacketAccessors.SCORE_ACTION_FIELD_1_8 != null) {
         PacketAccessors.SCORE_ACTION_FIELD_1_8.set(var6, PacketAccessors.SCORE_ACTION_CHANGE_1_8);
      } else {
         PacketAccessors.SCORE_ACTION_FIELD_1_7.set(var6, 0);
      }

      LegacyPacketSender.INSTANCE.sendPacket(var1, var6);
   }

   @Override
   public void removeScore(@NotNull Collection<Player> var1, @NotNull String var2) {
      Object var3 = PacketAccessors.SCORE_CONSTRUCTOR.invoke(var2);
      PacketAccessors.SCORE_OBJECTIVE_NAME_FIELD.set(var3, this.objectiveName);
      LegacyPacketSender.INSTANCE.sendPacket(var1, var3);
   }

   @NotNull
   private Object createPropertiesPacket(@NotNull PropertiesPacketType var1, @NotNull Component var2, @NotNull ObjectiveRenderType var3) {
      Object var4 = PacketAccessors.OBJECTIVE_CONSTRUCTOR.invoke();
      PacketAccessors.OBJECTIVE_NAME_FIELD.set(var4, this.objectiveName);
      PacketAccessors.OBJECTIVE_MODE_FIELD.set(var4, ObjectiveConstants.mode(var1));
      String var5 = LegacyFormatUtil.limitLegacyText(LegacyComponentSerializer.legacySection().serialize(var2), 32);
      PacketAccessors.OBJECTIVE_DISPLAY_NAME_FIELD.set(var4, var5);
      if (PacketAccessors.OBJECTIVE_HEALTH_DISPLAY_FIELD != null) {
         Object var6;
         switch (var3) {
            case INTEGER:
               var6 = PacketAccessors.HEALTH_DISPLAY_INTEGER;
               break;
            case HEARTS:
               var6 = PacketAccessors.HEALTH_DISPLAY_HEARTS;
               break;
            default:
               throw new IllegalStateException();
         }

         PacketAccessors.OBJECTIVE_HEALTH_DISPLAY_FIELD.set(var4, var6);
      }

      return var4;
   }
}
