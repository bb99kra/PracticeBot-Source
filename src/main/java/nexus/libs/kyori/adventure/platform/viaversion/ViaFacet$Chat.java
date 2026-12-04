package nexus.libs.kyori.adventure.platform.viaversion;

import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Type;
import java.util.function.Function;
import nexus.libs.kyori.adventure.audience.MessageType;
import nexus.libs.kyori.adventure.identity.Identity;
import nexus.libs.kyori.adventure.platform.facet.Facet$ChatPacket;
import org.jetbrains.annotations.NotNull;

public class ViaFacet$Chat<V> extends ViaFacet$ProtocolBased<V> implements Facet$ChatPacket<V, String> {
   public ViaFacet$Chat(@NotNull Class<? extends V> var1, @NotNull Function<V, UserConnection> var2) {
      super("1_16", "1_15_2", 713, "CHAT_MESSAGE", var1, var2);
   }

   public void sendMessage(@NotNull V var1, @NotNull Identity var2, @NotNull String var3, @NotNull Object var4) {
      PacketWrapper var5 = this.createPacket((V)var1);
      var5.write(Type.COMPONENT, this.parse(var3));
      var5.write(Type.BYTE, this.createMessageType(var4 instanceof MessageType ? (MessageType)var4 : MessageType.SYSTEM));
      var5.write(Type.UUID, var2.uuid());
      this.sendPacket(var5);
   }
}
