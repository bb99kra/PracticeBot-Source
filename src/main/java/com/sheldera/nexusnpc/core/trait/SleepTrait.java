/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.block.Bed
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Player
 *  org.bukkit.entity.Villager
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.core.trait.EntityPoseTrait;
import com.sheldera.practicebot.x.iD;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import org.bukkit.Location;
import org.bukkit.block.Bed;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.entity.Villager;

@TraitName(value="sleeptrait")
public class SleepTrait
extends Trait {
    @Persist
    private Location at;
    private boolean sleeping;
    private static Boolean SUPPORT_BLOCKDATA;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;

    public SleepTrait() {
        super($e$0);
    }

    public boolean isSleeping() {
        return this.sleeping;
    }

    @Override
    public void onDespawn() {
        this.npc.l(EntityPoseTrait.class).setPose(null);
        this.sleeping = false;
    }

    @Override
    public void run() {
        if (!this.npc.nv()) {
            return;
        }
        if (this.at == null) {
            if (this.sleeping) {
                this.wakeup();
            }
            return;
        }
        if (this.sleeping) {
            return;
        }
        if (this.npc.jw() instanceof Player) {
            block12: {
                Player player = (Player)this.npc.jw();
                if (SUPPORT_BLOCKDATA.booleanValue()) {
                    try {
                        if (this.at.getBlock().getBlockData() instanceof Bed || this.at.getBlock().getState() instanceof Bed) {
                            player.sleep(this.at, true);
                            break block12;
                        }
                        lc.sleep(player, true);
                    }
                    catch (Throwable throwable) {
                        SUPPORT_BLOCKDATA = false;
                        lc.sleep(player, true);
                    }
                } else {
                    lc.sleep(player, true);
                }
            }
            this.npc.l(EntityPoseTrait.class).setPose(iD.SLEEPING);
            this.sleeping = true;
        } else if (this.npc.jw() instanceof Villager) {
            this.sleeping = ((Villager)this.npc.jw()).sleep(this.at);
        }
    }

    public void setSleeping(Location location) {
        this.at = location != null ? location.clone() : null;
        this.wakeup();
    }

    private void wakeup() {
        this.npc.l(EntityPoseTrait.class).setPose(null);
        if (this.npc.jw() instanceof Player) {
            lc.sleep((Player)this.npc.jw(), false);
        } else if (this.npc.jw() instanceof Villager) {
            ((Villager)this.npc.jw()).wakeup();
        }
        this.sleeping = false;
    }

    static {
        $e$0 = nL.h("z5rKrvMUATbN/Q==", 1262518142);
        $e$1 = nL.h("JYHtpXFgJk14x1Bo", 636333648);
        SUPPORT_BLOCKDATA = null;
        try {
            Block.class.getMethod($e$1, new Class[0]);
            SUPPORT_BLOCKDATA = true;
        }
        catch (NoSuchMethodException | SecurityException exception) {
            SUPPORT_BLOCKDATA = false;
        }
    }
}

