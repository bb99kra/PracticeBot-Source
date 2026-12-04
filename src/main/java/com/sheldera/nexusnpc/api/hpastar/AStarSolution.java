/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.util.Vector
 */
package com.sheldera.nexusnpc.api.hpastar;

import com.sheldera.nexusnpc.api.hpastar.HPAGraphAStarNode;
import com.sheldera.nexusnpc.api.hpastar.HPAGraphNode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.bukkit.util.Vector;

public class AStarSolution {
    final float aCP;
    final List<HPAGraphAStarNode> aCQ;

    public AStarSolution(List<HPAGraphAStarNode> list, float f2) {
        this.aCQ = list;
        this.aCP = f2;
    }

    public Collection<Vector> mI() {
        if (this.aCQ == null || this.aCQ.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList<Vector> arrayList = new ArrayList<Vector>(this.aCQ.size());
        for (HPAGraphAStarNode hPAGraphAStarNode : this.aCQ) {
            HPAGraphNode hPAGraphNode = hPAGraphAStarNode.aEc;
            arrayList.add(new Vector(hPAGraphNode.aEk, hPAGraphNode.aEl, hPAGraphNode.aEm));
        }
        return arrayList;
    }
}

