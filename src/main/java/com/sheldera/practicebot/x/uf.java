/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ug;
import org.bukkit.Location;
import org.bukkit.entity.Player;

public interface uf {
    public void cancelNavigation();

    public ug getDefaultParameters();

    public ug getLocalParameters();

    public boolean isNavigating();

    public void setTarget(Location var1);

    public void setMaceGroundTarget(Player var1);

    public boolean isMaceGroundTarget(Player var1);
}

