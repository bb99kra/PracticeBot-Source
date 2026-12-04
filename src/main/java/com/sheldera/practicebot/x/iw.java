/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.player.PlayerInteractEvent
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.event.NPCRightClickEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.core.trait.Controllable;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.iv;
import com.sheldera.practicebot.x.iz;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lp;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerInteractEvent;

public class iw
implements iz {
    private int boj = 0;
    private final NPC bok;
    private double bol = 0.07;
    private static final float bom = 0.5f;
    private static final float bon = 0.5f;
    private static final float boo = 0.5f;

    public iw(NPC nPC) {
        this.bok = nPC;
    }

    @Override
    public void a(PlayerInteractEvent playerInteractEvent) {
    }

    @Override
    public void b(PlayerInteractEvent playerInteractEvent) {
    }

    @Override
    public void a(NPCRightClickEvent nPCRightClickEvent) {
    }

    @Override
    public void a(Player player, iv iv2) {
        boolean bl2 = lc.isOnGround(this.bok.jw());
        float f2 = this.bok.jn().iI().d(bl2 ? 0.5f : 0.5f);
        if (!lp.h(this.bok.jw().getType())) {
            this.bol = Controllable.updateSpeed(this.bok.jw(), lc.getYaw((Entity)player), iv2, this.bol, f2, gw.MAX_CONTROLLABLE_GROUND_SPEED.asDouble());
        }
        if (bl2 && this.boj <= 0 && iv2.bog) {
            this.bok.jw().setVelocity(this.bok.jw().getVelocity().setY(0.5f));
            this.boj = 10;
        }
        --this.boj;
        Controllable.setMountedYaw(this.bok.jw());
    }
}

