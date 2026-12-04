/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.ud;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public final class uj {
    private static final long doD = 20L;
    private static final Set<String> doE = ConcurrentHashMap.newKeySet();

    private uj() {
    }

    public static void a(PracticeBotPlugin practiceBotPlugin, ud ud2, Location location) {
        uj.a(practiceBotPlugin, ud2, location, null);
    }

    public static void a(PracticeBotPlugin practiceBotPlugin, ud ud2, Location location, UUID uUID) {
        Player player;
        Entity entity;
        if (!(practiceBotPlugin != null && ud2 != null && location != null && practiceBotPlugin.Bi() && practiceBotPlugin.Br() && practiceBotPlugin.BE().e(ud2))) {
            return;
        }
        String string = ud2.NU().id() + ":" + ud2.mY();
        if (!doE.add(string)) {
            return;
        }
        UUID uUID2 = uUID;
        if (uUID2 == null && (entity = ud2.jw()) instanceof Player && (entity = (player = (Player)entity).getKiller()) != null) {
            uUID2 = entity.getUniqueId();
        }
        practiceBotPlugin.BE().b(ud2, uUID2);
        practiceBotPlugin.BD().b(location, () -> {
            try {
                if (practiceBotPlugin.isEnabled() && practiceBotPlugin.Br() && practiceBotPlugin.BE().e(ud2)) {
                    practiceBotPlugin.BE().d(ud2);
                }
            }
            finally {
                doE.remove(string);
            }
        }, 20L);
    }
}

