/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.function.Consumer;
import org.bukkit.Location;
import org.bukkit.entity.Entity;

public interface hb {
    public void create(Location var1, NPC var2);

    public void die();

    public Entity getBukkitEntity();

    public void remove();

    public void spawn(Location var1, Consumer<Boolean> var2);
}

