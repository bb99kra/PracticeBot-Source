package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.objective;

import java.util.Collection;
import java.util.Objects;
import java.util.Optional;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveDisplaySlot;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveRenderType;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.PacketAccessors;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.PacketAdapterProviderImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.objective.ObjectiveConstants;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.objective.ObjectivePacketAdapter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class AbstractObjectivePacketAdapter implements ObjectivePacketAdapter {
   protected final PacketAdapterProviderImpl provider;
   protected final String objectiveName;
   private Object removePacket;

   public AbstractObjectivePacketAdapter(@NotNull PacketAdapterProviderImpl var1, @NotNull String var2) {
      this.provider = var1;
      this.objectiveName = var2;
   }

   @NotNull
   @Override
   public String objectiveName() {
      return this.objectiveName;
   }

   @Override
   public void display(@NotNull Collection<Player> var1, @NotNull ObjectiveDisplaySlot var2) {
      this.provider.packetSender().sendPacket(var1, this.createDisplayPacket(var2));
   }

   @Override
   public void remove(@NotNull Collection<Player> var1) {
      if (this.removePacket == null) {
         this.removePacket = PacketAccessors.OBJECTIVE_PACKET_CONSTRUCTOR.invoke();
         PacketAccessors.OBJECTIVE_NAME_FIELD.set(this.removePacket, this.objectiveName);
         PacketAccessors.OBJECTIVE_MODE_FIELD.set(this.removePacket, 1);
      }

      this.provider.packetSender().sendPacket(var1, this.removePacket);
   }

   @Override
   public void removeScore(@NotNull Collection<Player> var1, @NotNull String var2) {
      Object var3;
      if (PacketAccessors.IS_1_20_3_OR_ABOVE) {
         var3 = Objects.requireNonNull(PacketAccessors.RESET_SCORE_CONSTRUCTOR).invoke(var2, this.objectiveName);
      } else {
         var3 = Objects.requireNonNull(PacketAccessors.SCORE_CONSTRUCTOR).invoke(PacketAccessors.SCORE_1_20_2_METHOD_REMOVE, this.objectiveName, var2, 0);
      }

      this.provider.packetSender().sendPacket(var1, var3);
   }

   @NotNull
   protected Object createDisplayPacket(@NotNull ObjectiveDisplaySlot var1) {
      Object var2;
      if (PacketAccessors.IS_1_20_2_OR_ABOVE) {
         var2 = Objects.requireNonNull(PacketAccessors.DISPLAY_CONSTRUCTOR)
            .invoke(PacketAccessors.DISPLAY_SLOT_VALUES.get(ObjectiveConstants.displaySlotIndex(var1)), null);
      } else if (PacketAccessors.IS_1_17_OR_ABOVE) {
         var2 = Objects.requireNonNull(PacketAccessors.DISPLAY_CONSTRUCTOR).invoke(ObjectiveConstants.displaySlotIndex(var1), null);
      } else {
         assert PacketAccessors.DISPLAY_SLOT != null;

         var2 = Objects.requireNonNull(PacketAccessors.DISPLAY_CONSTRUCTOR).invoke();
         PacketAccessors.DISPLAY_SLOT.set(var2, ObjectiveConstants.displaySlotIndex(var1));
      }

      PacketAccessors.DISPLAY_OBJECTIVE_NAME.set(var2, this.objectiveName);
      return var2;
   }

   @NotNull
   protected Object createScorePacket(@NotNull String var1, int var2, @Nullable Object var3, @Nullable Object var4) {
      if (PacketAccessors.IS_1_20_5_OR_ABOVE) {
         return Objects.requireNonNull(PacketAccessors.SCORE_CONSTRUCTOR)
            .invoke(var1, this.objectiveName, var2, Optional.ofNullable(var3), Optional.ofNullable(var4));
      } else {
         return PacketAccessors.IS_1_20_3_OR_ABOVE
            ? Objects.requireNonNull(PacketAccessors.SCORE_CONSTRUCTOR).invoke(var1, this.objectiveName, var2, var3, var4)
            : Objects.requireNonNull(PacketAccessors.SCORE_CONSTRUCTOR).invoke(PacketAccessors.SCORE_1_20_2_METHOD_CHANGE, this.objectiveName, var1, var2);
      }
   }

   @NotNull
   protected Object createObjectivePacket(@NotNull PropertiesPacketType var1, @NotNull Object var2, @NotNull ObjectiveRenderType var3, @Nullable Object var4) {
      Object var5 = PacketAccessors.OBJECTIVE_PACKET_CONSTRUCTOR.invoke();
      PacketAccessors.OBJECTIVE_MODE_FIELD.set(var5, ObjectiveConstants.mode(var1));
      PacketAccessors.OBJECTIVE_NAME_FIELD.set(var5, this.objectiveName);
      PacketAccessors.OBJECTIVE_VALUE_FIELD.set(var5, var2);
      if (PacketAccessors.IS_1_20_3_OR_ABOVE) {
         assert PacketAccessors.OBJECTIVE_NUMBER_FORMAT_FIELD != null;

         Object var6;
         if (PacketAccessors.IS_1_20_5_OR_ABOVE) {
            var6 = Optional.ofNullable(var4);
         } else {
            var6 = var4;
         }

         PacketAccessors.OBJECTIVE_NUMBER_FORMAT_FIELD.set(var5, var6);
      }

      Object var7;
      switch (var3) {
         case INTEGER:
            var7 = PacketAccessors.RENDER_TYPE_INTEGER;
            break;
         case HEARTS:
            var7 = PacketAccessors.RENDER_TYPE_HEARTS;
            break;
         default:
            throw new IllegalStateException("unknown render type " + var3);
      }

      PacketAccessors.OBJECTIVE_RENDER_TYPE_FIELD.set(var5, var7);
      return var5;
   }
}
