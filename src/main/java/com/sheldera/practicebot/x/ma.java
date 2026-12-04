/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.ai.navigation.NavigationAbstract
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.practicebot.x.hx;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.mb;
import com.sheldera.practicebot.x.nL;
import net.minecraft.world.entity.ai.navigation.NavigationAbstract;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

public class ma
implements hx {
    private final Entity bRs;
    private final NavigationAbstract bRt;
    private final NavigatorParameters bRu;
    private final Entity bRv;
    private static final /* synthetic */ String bRw;

    public ma(Entity entity, NavigationAbstract navigationAbstract, Entity entity2, NavigatorParameters navigatorParameters) {
        this.bRs = entity;
        this.bRt = navigationAbstract;
        this.bRv = entity2;
        this.bRu = navigatorParameters;
    }

    @Override
    public Location getCurrentDestination() {
        return lc.getDestination(this.bRs);
    }

    @Override
    public Iterable<Vector> getPath() {
        return new mb(this.bRt);
    }

    @Override
    public void setPath() {
        Location location = this.bRu.iY().apply(this.bRv);
        if (location == null) {
            throw new IllegalStateException(bRw);
        }
        this.bRt.a(location.getX(), location.getY(), location.getZ(), (double)this.bRu.jh());
    }

    @Override
    public void stop() {
        this.bRt.n();
    }

    @Override
    public void update() {
        this.bRt.d();
    }

    static {
        bRw = nL.h("krFRy/LQHyZmgzGW//c2xYh7XGOCHetu99VwFWI=", -1672110887);
    }
}

