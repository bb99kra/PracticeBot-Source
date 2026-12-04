/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.ai.navigation.PathNavigation
 *  net.minecraft.world.level.pathfinder.Path
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.nms.v26_2_R1.util.NMSImpl;
import com.sheldera.practicebot.x.nE;
import java.util.Iterator;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.pathfinder.Path;
import org.bukkit.util.Vector;

public class nD
implements Iterable<Vector> {
    private final PathNavigation bZV;

    public nD(PathNavigation pathNavigation) {
        this.bZV = pathNavigation;
    }

    @Override
    public Iterator<Vector> iterator() {
        Path path = NMSImpl.a(this.bZV);
        int n2 = path == null ? 0 : path.getNodeCount();
        return new nE(this, n2, path);
    }
}

