package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util;

import java.util.Collection;
import java.util.HashMap;
import java.util.Locale;
import java.util.function.Function;
import nexus.libs.megavex.scoreboardlibrary.implementation.commons.LocaleProvider;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PacketSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public final class LocalePacketUtil {
   private LocalePacketUtil() {
   }

   public static <P> void sendLocalePackets(@NotNull PacketSender<P> var0, @NotNull Collection<Player> var1, @NotNull Function<Locale, P> var2) {
      if (!var1.isEmpty()) {
         if (var1.size() == 1) {
            Player var8 = (Player)var1.iterator().next();
            Object var9 = var2.apply(LocaleProvider.locale(var8));
            var0.sendPacket(var8, var9);
         } else {
            HashMap var3 = new HashMap(1);

            for (Player var5 : var1) {
               Locale var6 = LocaleProvider.locale(var5);
               Object var7 = var3.computeIfAbsent(var6, var2x -> var2.apply(var6));
               var0.sendPacket(var5, var7);
            }
         }
      }
   }
}
