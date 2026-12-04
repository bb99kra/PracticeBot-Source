/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import com.sheldera.nexusnpc.api.astar.AStarMachine$AStarState;
import com.sheldera.nexusnpc.api.astar.pathfinder.Path;
import com.sheldera.nexusnpc.api.astar.pathfinder.VectorGoal;
import com.sheldera.nexusnpc.api.astar.pathfinder.VectorNode;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.hl;
import com.sheldera.practicebot.x.hn;
import com.sheldera.practicebot.x.hp;
import com.sheldera.practicebot.x.hy;
import org.bukkit.Location;

public class hm
implements hp {
    int bhZ;
    int bia = gw.NEXUS_PATHFINDER_ASTAR_ITERATIONS_PER_TICK.asInt();
    int auc = gw.NEXUS_PATHFINDER_MAXIMUM_ASTAR_ITERATIONS.asInt();
    NavigatorParameters awi;
    Path bhU;
    AStarMachine$AStarState<VectorNode> bib;

    public hm(NavigatorParameters navigatorParameters, Location location, Location location2) {
        this.awi = navigatorParameters;
        navigatorParameters.a(new hn(this, navigatorParameters));
        VectorGoal vectorGoal = new VectorGoal(location2, (float)navigatorParameters.jd());
        this.bib = hl.bhW.b(vectorGoal, new VectorNode(vectorGoal, location, new hy(location, navigatorParameters.jf()), navigatorParameters));
    }

    @Override
    public Path pJ() {
        return this.bhU;
    }

    @Override
    public CancelReason pK() {
        this.bhU = hl.bhW.a(this.bib, this.bia);
        if (this.bhU != null) {
            return null;
        }
        if (this.bib.isEmpty()) {
            return CancelReason.STUCK;
        }
        if (this.bia > 0 && this.auc > 0) {
            this.bhZ += this.bia;
            if (this.bhZ > this.auc) {
                return CancelReason.STUCK;
            }
        }
        return null;
    }
}

