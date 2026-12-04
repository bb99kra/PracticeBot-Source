/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.npc.BlockBreaker;
import com.sheldera.nexusnpc.api.npc.BlockBreaker$BlockBreakerConfiguration;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.practicebot.x.hz;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lh;
import com.sheldera.practicebot.x.lp;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public abstract class kQ
extends BlockBreaker {
    protected final BlockBreaker$BlockBreakerConfiguration configuration;
    private int byT;
    private int byU;
    protected final Entity entity;
    private boolean byV = true;
    private final Location byW;
    private boolean byX;
    private int byY;
    protected final int x;
    protected final int y;
    protected final int z;

    public kQ(Entity entity, Block block, BlockBreaker$BlockBreakerConfiguration blockBreaker$BlockBreakerConfiguration) {
        this.entity = entity;
        this.x = block.getX();
        this.y = block.getY();
        this.z = block.getZ();
        this.byW = block.getLocation();
        this.byY = (int)(System.currentTimeMillis() / 50L);
        this.configuration = blockBreaker$BlockBreakerConfiguration;
    }

    private void cancelNavigation() {
        if (this.byX) {
            if (this.entity instanceof hz) {
                NPC nPC = ((hz)this.entity).getNPC();
                if (nPC != null && nPC.jn().isNavigating()) {
                    nPC.jn().cancelNavigation();
                }
            } else {
                lc.cancelMoveDestination(this.entity);
            }
        }
        this.byX = false;
    }

    protected abstract float getDamage(int var1);

    protected ItemStack getItemStack() {
        return this.configuration.nj() != null ? this.configuration.nj() : (this.entity instanceof LivingEntity ? ((LivingEntity)this.entity).getEquipment().getItemInHand() : null);
    }

    private boolean sy() {
        Location location = lp.g(this.byW.getBlock());
        Location location2 = this.entity.getLocation();
        double d2 = Math.sqrt(Math.pow(location.getX() - location2.getX(), 2.0) + Math.pow(location.getZ() - location2.getZ(), 2.0));
        return d2 <= this.configuration.nk() && Math.abs(location.getY() - location2.getY()) <= 3.0;
    }

    @Override
    public void reset() {
        this.cancelNavigation();
        if (this.configuration.ni() != null) {
            this.configuration.ni().run();
        }
        this.byV = false;
        this.byT = -1;
        this.setBlockDamage(-1);
    }

    @Override
    public BehaviorStatus run() {
        if (!this.entity.isValid()) {
            return BehaviorStatus.FAILURE;
        }
        if (!this.byV) {
            return BehaviorStatus.SUCCESS;
        }
        this.byU = (int)(System.currentTimeMillis() / 50L);
        if (this.configuration.nk() > 0.0) {
            if (!this.sy()) {
                this.byY = this.byU;
                if (this.entity instanceof hz) {
                    NPC nPC = ((hz)this.entity).getNPC();
                    if (nPC != null && !nPC.jn().isNavigating()) {
                        nPC.jn().setTarget(this.byW);
                        nPC.jn().iK().k(Math.max(1.0, nPC.jn().iK().jd()));
                        nPC.jn().iK().j(Math.max(this.configuration.nk() - 1.0, 0.75));
                        this.byX = true;
                    }
                } else {
                    lc.setDestination(this.entity, this.x, this.y, this.z, 1.0f);
                    this.byX = true;
                }
                return BehaviorStatus.RUNNING;
            }
            if (this.byX) {
                this.cancelNavigation();
            }
        }
        lp.d(this.entity, this.byW);
        if (this.entity instanceof Player && this.byU % 5 == 0) {
            lh.ARM_SWING.play((Player)this.entity);
        }
        if (this.entity.getWorld().getBlockAt(this.x, this.y, this.z).isEmpty()) {
            return BehaviorStatus.SUCCESS;
        }
        int n2 = this.byU - this.byY;
        float f2 = this.getDamage(n2);
        if (f2 >= 1.0f) {
            this.configuration.ng().accept(this.entity.getWorld().getBlockAt(this.x, this.y, this.z), this.getItemStack());
            return BehaviorStatus.SUCCESS;
        }
        int n3 = (int)(f2 * 10.0f);
        if (n3 != this.byT) {
            this.setBlockDamage(n3);
            this.byT = n3;
        }
        return BehaviorStatus.RUNNING;
    }

    protected abstract void setBlockDamage(int var1);

    @Override
    public boolean shouldExecute() {
        return !this.entity.getWorld().getBlockAt(this.x, this.y, this.z).isEmpty();
    }
}

