package nexus.libs.kyori.adventure.platform.viaversion;

import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.libs.gson.JsonParser;
import java.text.MessageFormat;
import java.util.function.Function;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import org.jetbrains.annotations.NotNull;

public class ViaFacet$ProtocolBased<V> extends ViaFacet<V> {
   private final Class<? extends Protocol<?, ?, ?, ?>> protocolClass;
   private final Class<? extends ClientboundPacketType> packetClass;
   private final int packetId;

   protected ViaFacet$ProtocolBased(
      @NotNull String var1, @NotNull String var2, int var3, @NotNull String var4, @NotNull Class<? extends V> var5, @NotNull Function<V, UserConnection> var6
   ) {
      super(var5, var6, var3);
      String var7 = MessageFormat.format("{0}.protocols.protocol{1}to{2}.Protocol{1}To{2}", "com.viaversion.viaversion", var1, var2);
      String var8 = MessageFormat.format("{0}.protocols.protocol{1}to{2}.ClientboundPackets{1}", "com.viaversion.viaversion", var1, var2);
      Class var9 = null;
      Class var10 = null;
      int var11 = -1;

      try {
         var9 = Class.forName(var7);
         var10 = Class.forName(var8);

         for (ClientboundPacketType var15 : (ClientboundPacketType[])var10.getEnumConstants()) {
            if (var15.getName().equals(var4)) {
               var11 = var15.getId();
               break;
            }
         }
      } catch (Throwable var16) {
      }

      this.protocolClass = var9;
      this.packetClass = var10;
      this.packetId = var11;
   }

   @Override
   public boolean isSupported() {
      return super.isSupported() && this.protocolClass != null && this.packetClass != null && this.packetId >= 0;
   }

   public PacketWrapper createPacket(@NotNull V var1) {
      return PacketWrapper.create(this.packetId, null, this.findConnection((V)var1));
   }

   public void sendPacket(@NotNull PacketWrapper var1) {
      if (var1.user() != null) {
         try {
            var1.scheduleSend(this.protocolClass);
         } catch (Throwable var3) {
            Knob.logError(var3, "Failed to send ViaVersion packet: %s %s", var1.user(), var1);
         }
      }
   }

   @NotNull
   public JsonElement parse(@NotNull String var1) {
      return JsonParser.parseString(var1);
   }
}
