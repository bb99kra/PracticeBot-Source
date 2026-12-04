package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter;

import org.bukkit.entity.Player;

public interface PacketSender<T> {
   void sendPacket(Player var1, T var2);

   default void sendPacket(Iterable<Player> var1, T var2) {
      for (Player var4 : var1) {
         this.sendPacket(var4, (T)var2);
      }
   }
}
