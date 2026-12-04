/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.ai.navigation.PathNavigation
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.practicebot.x.hx;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.mP;
import com.sheldera.practicebot.x.nL;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

public class mO
implements hx {
    private final Entity bVE;
    private final PathNavigation bVF;
    private final NavigatorParameters bVG;
    private final Entity bVH;
    private static final /* synthetic */ String bVI;

    public mO(Entity entity, PathNavigation pathNavigation, Entity entity2, NavigatorParameters navigatorParameters) {
        this.bVE = entity;
        this.bVF = pathNavigation;
        this.bVH = entity2;
        this.bVG = navigatorParameters;
    }

    @Override
    public Location getCurrentDestination() {
        return lc.getDestination(this.bVE);
    }

    @Override
    public Iterable<Vector> getPath() {
        return new mP(this.bVF);
    }

    @Override
    public void setPath() {
        Location location = this.bVG.iY().apply(this.bVH);
        if (location == null) {
            throw new IllegalStateException(bVI);
        }
        this.bVF.moveTo(location.getX(), location.getY(), location.getZ(), (double)this.bVG.jh());
    }

    @Override
    public void stop() {
        this.bVF.stop();
    }

    @Override
    public void update() {
        this.bVF.tick();
    }

    static {
        bVI = nL.h("A6J76/EbzGv5gnHWO4mxSEXBnY/7JhWAi27XB38=", -1112601346);
    }
}

