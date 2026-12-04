/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.ai.navigation.PathNavigation
 *  net.minecraft.world.level.pathfinder.Path
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.nms.v26_1_R1.util.NMSImpl;
import com.sheldera.practicebot.x.mQ;
import java.util.Iterator;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.pathfinder.Path;
import org.bukkit.util.Vector;

public class mP
implements Iterable<Vector> {
    private final PathNavigation bVJ;

    public mP(PathNavigation pathNavigation) {
        this.bVJ = pathNavigation;
    }

    @Override
    public Iterator<Vector> iterator() {
        Path path = NMSImpl.a(this.bVJ);
        int n2 = path == null ? 0 : path.getNodeCount();
        return new mQ(this, n2, path);
    }
}

