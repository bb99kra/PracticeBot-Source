package nexus.libs.kyori.adventure.platform.facet;

import nexus.libs.kyori.adventure.audience.MessageType;
import org.jetbrains.annotations.NotNull;

public interface Facet$ChatPacket<V, M> extends Facet$Chat<V, M> {
   byte TYPE_CHAT = 0;
   byte TYPE_SYSTEM = 1;
   byte TYPE_ACTION_BAR = 2;

   default byte createMessageType(@NotNull MessageType var1) {
      if (var1 == MessageType.CHAT) {
         return 0;
      } else if (var1 == MessageType.SYSTEM) {
         return 1;
      } else {
         Knob.logUnsupported(this, var1);
         return 0;
      }
   }
}
