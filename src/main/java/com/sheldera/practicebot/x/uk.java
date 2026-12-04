/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.npc.nexus.NexusNpcBackend;
import com.sheldera.practicebot.x.uh;
import com.sheldera.practicebot.x.ul;
import org.bukkit.entity.Player;

public final class uk {
    private static volatile uh doy;

    private uk() {
    }

    public static uh NU() {
        uh uh2 = doy;
        if (uh2 == null) {
            throw new IllegalStateException("NPC provider has not been initialized");
        }
        return uh2;
    }

    public static ul Oa() {
        return new ul(uk.NU());
    }

    public static boolean ir() {
        uh uh2 = doy;
        return uh2 != null && uh2.isReady();
    }

    public static String Ob() {
        uh uh2 = doy;
        return uh2 == null ? "none" : uh2.pluginName();
    }

    public static void applyPlayerRotation(Player player, float f2, float f3) {
        uh uh2 = doy;
        if (uh2 == null) {
            player.setRotation(f2, f3);
            return;
        }
        uh2.applyPlayerRotation(player, f2, f3);
    }

    public static synchronized boolean b(PracticeBotPlugin practiceBotPlugin) {
        if (doy != null && doy.isReady()) {
            return true;
        }
        NexusNpcBackend nexusNpcBackend = new NexusNpcBackend();
        if (!nexusNpcBackend.isReady()) {
            return false;
        }
        nexusNpcBackend.initialize(practiceBotPlugin);
        doy = nexusNpcBackend;
        return true;
    }

    public static synchronized void reset() {
        doy = null;
    }
}

