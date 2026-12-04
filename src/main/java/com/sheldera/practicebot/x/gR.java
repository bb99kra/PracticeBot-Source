/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 *  org.bukkit.event.HandlerList
 *  org.bukkit.event.Listener
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.nL;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;

public abstract class gR
implements Listener {
    private static final Map<UUID, gR> bfj;
    private static final /* synthetic */ String bfk;

    public abstract void pw();

    public abstract void px();

    private static void a(Player player, gR gR2) {
        gR2.pw();
        player.getServer().getPluginManager().registerEvents((Listener)gR2, NexusCoreAPI.im());
        bfj.put(player.getUniqueId(), gR2);
    }

    public static void b(Player player, gR gR2) {
        if (gR2 == null) {
            return;
        }
        gR gR3 = bfj.get(player.getUniqueId());
        if (gR3 == null) {
            gR.a(player, gR2);
        } else if (gR3.getClass() == gR2.getClass()) {
            gR.s(player);
        } else {
            Messaging.a((CommandSender)player, bfk, new Object[0]);
        }
    }

    public static boolean r(Player player) {
        return bfj.containsKey(player.getUniqueId());
    }

    public static void s(Player player) {
        if (!gR.r(player)) {
            return;
        }
        gR gR2 = bfj.remove(player.getUniqueId());
        HandlerList.unregisterAll((Listener)gR2);
        gR2.px();
    }

    public static void py() {
        for (Map.Entry<UUID, gR> entry : bfj.entrySet()) {
            entry.getValue().px();
            HandlerList.unregisterAll((Listener)entry.getValue());
        }
        bfj.clear();
    }

    static {
        bfk = nL.h("X5A+Ekqu2QnVqSKpAFeg3FAgj9srQ1GkBQ0z2kBOdf0haQ==", -163745849);
        bfj = new HashMap<UUID, gR>();
    }
}

