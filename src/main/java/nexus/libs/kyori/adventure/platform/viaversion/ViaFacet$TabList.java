package nexus.libs.kyori.adventure.platform.viaversion;

import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Type;
import java.util.function.Function;
import nexus.libs.kyori.adventure.platform.facet.Facet$TabList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ViaFacet$TabList<V> extends ViaFacet$ProtocolBased<V> implements Facet$TabList<V, String> {
   public ViaFacet$TabList(@NotNull Class<? extends V> var1, @NotNull Function<V, UserConnection> var2) {
      super("1_16", "1_15_2", 713, "TAB_LIST", var1, var2);
   }

   public void send(V var1, @Nullable String var2, @Nullable String var3) {
      PacketWrapper var4 = this.createPacket((V)var1);
      var4.write(Type.COMPONENT, this.parse(var2));
      var4.write(Type.COMPONENT, this.parse(var3));
      this.sendPacket(var4);
   }
}
