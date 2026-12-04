package nexus.libs.kyori.adventure.platform.viaversion;

import com.viaversion.viaversion.api.connection.UserConnection;
import java.util.function.Function;
import nexus.libs.kyori.adventure.audience.MessageType;
import nexus.libs.kyori.adventure.identity.Identity;
import nexus.libs.kyori.adventure.platform.facet.Facet$ActionBar;
import org.jetbrains.annotations.NotNull;

public class ViaFacet$ActionBar<V> extends ViaFacet$Chat<V> implements Facet$ActionBar<V, String> {
   public ViaFacet$ActionBar(@NotNull Class<? extends V> var1, @NotNull Function<V, UserConnection> var2) {
      super(var1, var2);
   }

   @Override
   public byte createMessageType(@NotNull MessageType var1) {
      return 2;
   }

   public void sendMessage(@NotNull V var1, @NotNull String var2) {
      this.sendMessage((V)var1, Identity.nil(), var2, MessageType.CHAT);
   }
}
