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

public class ix
implements iz {
    private final NPC bop;
    private double bol = 0.07;
    private static final float boq = 0.5f;
    private static final float bor = 0.5f;

    public ix(NPC nPC) {
        this.bop = nPC;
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
        boolean bl2 = lc.isOnGround(this.bop.jw());
        float f2 = this.bop.jn().iI().d(bl2 ? 0.5f : 0.5f);
        if (!lp.h(this.bop.jw().getType())) {
            this.bol = Controllable.updateSpeed(this.bop.jw(), lc.getYaw((Entity)player), iv2, this.bol, f2, gw.MAX_CONTROLLABLE_GROUND_SPEED.asDouble());
        }
        Controllable.setMountedYaw(this.bop.jw());
    }
}

