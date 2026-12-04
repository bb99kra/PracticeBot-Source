/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import java.util.function.BiConsumer;
import org.bukkit.entity.Player;

public final class lr {
    private static volatile BiConsumer<String, Player> bNQ;

    private lr() {
    }

    public static void b(BiConsumer<String, Player> biConsumer) {
        bNQ = biConsumer;
    }

    public static void d(String string, Player player) {
        BiConsumer<String, Player> biConsumer = bNQ;
        if (biConsumer != null) {
            biConsumer.accept(string, player);
        }
    }
}

