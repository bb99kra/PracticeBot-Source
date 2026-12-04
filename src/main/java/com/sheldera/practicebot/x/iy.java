/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.bukkit.event.player.PlayerInteractEvent
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.event.NPCRightClickEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.core.trait.Controllable;
import com.sheldera.practicebot.x.iv;
import com.sheldera.practicebot.x.iz;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.util.Vector;

public class iy
implements iz {
    private final NPC bos;
    private boolean apl = false;

    public iy(NPC nPC) {
        this.bos = nPC;
    }

    @Override
    public void a(PlayerInteractEvent playerInteractEvent) {
        this.apl = !this.apl;
    }

    @Override
    public void b(PlayerInteractEvent playerInteractEvent) {
        this.apl = !this.apl;
    }

    @Override
    public void a(NPCRightClickEvent nPCRightClickEvent) {
    }

    @Override
    public void a(Player player, iv iv2) {
        if (this.apl) {
            this.bos.jw().setVelocity(this.bos.jw().getVelocity().setY(0.001));
            return;
        }
        Vector vector = player.getEyeLocation().getDirection();
        vector.multiply(this.bos.jn().iI().jh());
        this.bos.jw().setVelocity(vector);
        Controllable.setMountedYaw(this.bos.jw());
    }
}

