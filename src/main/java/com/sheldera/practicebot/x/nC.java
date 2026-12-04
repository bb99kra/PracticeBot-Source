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
import com.sheldera.practicebot.x.nD;
import com.sheldera.practicebot.x.nL;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

public class nC
implements hx {
    private final Entity bZQ;
    private final PathNavigation bZR;
    private final NavigatorParameters bZS;
    private final Entity bZT;
    private static final /* synthetic */ String bZU;

    public nC(Entity entity, PathNavigation pathNavigation, Entity entity2, NavigatorParameters navigatorParameters) {
        this.bZQ = entity;
        this.bZR = pathNavigation;
        this.bZT = entity2;
        this.bZS = navigatorParameters;
    }

    @Override
    public Location getCurrentDestination() {
        return lc.getDestination(this.bZQ);
    }

    @Override
    public Iterable<Vector> getPath() {
        return new nD(this.bZR);
    }

    @Override
    public void setPath() {
        Location location = this.bZS.iY().apply(this.bZT);
        if (location == null) {
            throw new IllegalStateException(bZU);
        }
        this.bZR.moveTo(location.getX(), location.getY(), location.getZ(), (double)this.bZS.jh());
    }

    @Override
    public void stop() {
        this.bZR.stop();
    }

    @Override
    public void update() {
        this.bZR.tick();
    }

    static {
        bZU = nL.h("fiisJRw7MqvNx/cqLPWXq9hOol6q0hyG3AeIiDc=", -2023069566);
    }
}

