/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ja;
import com.sheldera.practicebot.x.jj;
import com.sheldera.practicebot.x.lv;
import org.bukkit.entity.Player;

public final class lu {
    private static volatile lv bOa;

    private lu() {
    }

    public static void a(lv lv2) {
        bOa = lv2;
    }

    public static boolean open(ja ja2, jj jj2, Player player) {
        lv lv2 = bOa;
        return lv2 != null && lv2.open(ja2, jj2, player);
    }
}

