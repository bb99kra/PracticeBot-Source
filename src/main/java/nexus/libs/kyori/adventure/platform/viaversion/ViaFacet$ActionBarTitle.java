package nexus.libs.kyori.adventure.platform.viaversion;

import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Type;
import java.util.function.Function;
import nexus.libs.kyori.adventure.platform.facet.Facet$ActionBar;
import org.jetbrains.annotations.NotNull;

public class ViaFacet$ActionBarTitle<V> extends ViaFacet$ProtocolBased<V> implements Facet$ActionBar<V, String> {
   public ViaFacet$ActionBarTitle(@NotNull Class<? extends V> var1, @NotNull Function<V, UserConnection> var2) {
      super("1_11", "1_10", 310, "TITLE", var1, var2);
   }

   public void sendMessage(@NotNull V var1, @NotNull String var2) {
      PacketWrapper var3 = this.createPacket((V)var1);
      var3.write(Type.VAR_INT, 2);
      var3.write(Type.COMPONENT, this.parse(var2));
      this.sendPacket(var3);
   }
}
