/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.player.PlayerInteractEvent
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.event.NPCRightClickEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.core.trait.Controllable;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.iv;
import com.sheldera.practicebot.x.iz;
import com.sheldera.practicebot.x.lc;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.util.Vector;

public class iA
implements iz {
    private final NPC bou;
    private boolean apl = false;
    private double bol;

    public iA(NPC nPC) {
        this.bou = nPC;
    }

    @Override
    public void a(PlayerInteractEvent playerInteractEvent) {
        this.apl = !this.apl;
    }

    @Override
    public void b(PlayerInteractEvent playerInteractEvent) {
        this.bou.jw().setVelocity(this.bou.jw().getVelocity().setY(-0.25f));
    }

    @Override
    public void a(NPCRightClickEvent nPCRightClickEvent) {
    }

    @Override
    public void a(Player player, iv iv2) {
        if (this.apl) {
            this.bou.jw().setVelocity(this.bou.jw().getVelocity().setY(0.001f));
            return;
        }
        this.bol = Controllable.updateSpeed(this.bou.jw(), lc.getYaw((Entity)player), iv2, this.bol, 1.0f, gw.MAX_CONTROLLABLE_FLIGHT_SPEED.asDouble());
        if (iv2.bog) {
            this.bou.jw().setVelocity(this.bou.jw().getVelocity().setY(0.25f));
        }
        this.bou.jw().setVelocity(this.bou.jw().getVelocity().multiply(new Vector(1.0, 0.98, 1.0)));
        Controllable.setMountedYaw(this.bou.jw());
    }
}

