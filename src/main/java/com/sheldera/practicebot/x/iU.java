/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.iZ;
import com.sheldera.practicebot.x.lc;
import java.util.function.Function;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class iU
extends iZ {
    protected Entity entity;

    public iU(Entity entity) {
        super(lc.getYaw(entity), lc.getHeadYaw(entity), entity.getLocation().getPitch());
        this.entity = entity;
    }

    @Override
    public void j(Function<Player, Boolean> function) {
        lc.setBodyYaw(this.entity, this.bodyYaw);
        lc.setHeadYaw(this.entity, this.bpE);
        lc.setPitch(this.entity, this.pitch);
    }
}

