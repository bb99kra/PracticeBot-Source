/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.ai.navigation.NavigationAbstract
 *  net.minecraft.world.level.pathfinder.PathEntity
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.nms.v1_21_R7.util.NMSImpl;
import com.sheldera.practicebot.x.mc;
import java.util.Iterator;
import net.minecraft.world.entity.ai.navigation.NavigationAbstract;
import net.minecraft.world.level.pathfinder.PathEntity;
import org.bukkit.util.Vector;

public class mb
implements Iterable<Vector> {
    private final NavigationAbstract bRx;

    public mb(NavigationAbstract navigationAbstract) {
        this.bRx = navigationAbstract;
    }

    @Override
    public Iterator<Vector> iterator() {
        PathEntity pathEntity = NMSImpl.a(this.bRx);
        int n2 = pathEntity == null ? 0 : pathEntity.e();
        return new mc(this, n2, pathEntity);
    }
}

