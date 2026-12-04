/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sk89q.worldedit.bukkit.BukkitAdapter
 *  com.sk89q.worldguard.WorldGuard
 *  com.sk89q.worldguard.protection.managers.RegionManager
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.command.CommandSender
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.goals.WanderGoal;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.practicebot.x.bg;
import com.sheldera.practicebot.x.kt;
import com.sheldera.practicebot.x.ku;
import com.sheldera.practicebot.x.kw;
import com.sheldera.practicebot.x.kx;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.protection.managers.RegionManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.CommandSender;

public class ks
implements kx {
    WanderGoal bwp;
    @Persist
    int delay = -1;
    NPC npc;
    @Persist
    boolean pathfind = true;
    private boolean apl;
    @Persist
    final List<Location> regionCentres = new ArrayList<Location>();
    private bg<Boolean> bwq = bg.n(3);
    @Persist
    private String worldguardRegion;
    private Object bwr;
    @Persist
    int xrange = 25;
    @Persist
    int yrange = 3;

    public void s(Location location) {
        this.regionCentres.add(location);
        this.sq();
    }

    public void m(Collection<Location> collection) {
        this.regionCentres.addAll(collection);
        this.sq();
    }

    @Override
    public kw a(CommandSender commandSender, CommandContext commandContext) {
        return new kt(this, commandSender);
    }

    public int sk() {
        return this.delay;
    }

    public List<Location> sl() {
        return new ku(this);
    }

    public Object sm() {
        if (this.worldguardRegion == null) {
            return null;
        }
        if (this.bwr != null) {
            return this.bwr;
        }
        try {
            RegionManager regionManager = WorldGuard.getInstance().getPlatform().getRegionContainer().get(BukkitAdapter.adapt((World)this.npc.nr().getWorld()));
            this.bwr = regionManager.getRegion(this.worldguardRegion);
            return this.bwr;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return null;
        }
    }

    public int sn() {
        return this.xrange;
    }

    public int so() {
        return this.yrange;
    }

    public boolean sp() {
        return this.pathfind;
    }

    @Override
    public boolean iH() {
        return this.apl;
    }

    @Override
    public void load(DataKey dataKey) {
        this.sq();
    }

    @Override
    public void onRemove() {
        this.bwr = null;
        if (this.bwp == null) {
            return;
        }
        this.bwp.pause();
        this.npc.mW().b(this.bwp);
        this.bwp = null;
    }

    @Override
    public void bx(NPC nPC) {
        this.npc = nPC;
        if (this.bwp == null) {
            this.bwp = WanderGoal.ab(nPC).z1(this.xrange).A(this.yrange).w(this.pathfind).e(() -> this.regionCentres.isEmpty() ? null : this.bwq).z0(this.delay).f(this::sm).jt();
            if (this.apl) {
                this.bwp.pause();
            }
        } else {
            nPC.mW().b(this.bwp);
        }
        nPC.mW().a(this.bwp);
    }

    void sq() {
        this.bwq = bg.n(3);
        for (Location location : this.regionCentres) {
            long[] lArray = new long[]{location.getBlockX() - this.xrange, location.getBlockY() - this.yrange, location.getBlockZ() - this.xrange};
            long[] lArray2 = new long[]{location.getBlockX() + this.xrange, location.getBlockY() + this.yrange, location.getBlockZ() + this.xrange};
            this.bwq.b(lArray, lArray2, true);
        }
    }

    public void t(Location location) {
        this.regionCentres.remove(location);
        this.sq();
    }

    public void n(Collection<Location> collection) {
        this.regionCentres.removeAll(collection);
        this.sq();
    }

    @Override
    public void save(DataKey dataKey) {
    }

    public void setDelay(int n2) {
        this.delay = n2;
        if (this.bwp != null) {
            this.bwp.setDelay(n2);
        }
    }

    public void v(boolean bl2) {
        this.pathfind = bl2;
        if (this.bwp != null) {
            this.bwp.v(bl2);
        }
    }

    @Override
    public void q(boolean bl2) {
        this.apl = bl2;
        if (this.bwp != null) {
            if (bl2) {
                this.bwp.pause();
            } else {
                this.bwp.js();
            }
        }
    }

    public void bG(String string) {
        this.worldguardRegion = string;
        this.bwr = null;
    }

    public void s(int n2, int n3) {
        this.xrange = n2;
        this.yrange = n3;
        if (this.bwp != null) {
            this.bwp.s(n2, n3);
        }
    }
}

