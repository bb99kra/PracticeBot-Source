/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import java.util.function.Consumer;
import org.bukkit.entity.Player;

public interface kV
extends Runnable {
    public void link(Player var1);

    public void unlink(Player var1);

    public void unlinkAll(Consumer<Player> var1);
}

