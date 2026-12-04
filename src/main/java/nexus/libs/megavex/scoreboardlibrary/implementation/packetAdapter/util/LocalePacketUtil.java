/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 */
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

    public static <P> void sendLocalePackets(@NotNull PacketSender<P> packetSender, @NotNull Collection<Player> collection, @NotNull Function<Locale, P> function) {
        if (collection.isEmpty()) {
            return;
        }
        if (collection.size() == 1) {
            Player player = collection.iterator().next();
            P p2 = function.apply(LocaleProvider.locale(player));
            packetSender.sendPacket(player, p2);
            return;
        }
        HashMap<Locale, Object> hashMap = new HashMap<Locale, Object>(1);
        for (Player player : collection) {
            Locale locale = LocaleProvider.locale(player);
            Object object = hashMap.computeIfAbsent(locale, locale2 -> function.apply(locale));
            packetSender.sendPacket(player, object);
        }
    }
}

