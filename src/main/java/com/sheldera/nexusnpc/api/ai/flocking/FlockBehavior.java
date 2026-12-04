/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.util.Vector
 */
package com.sheldera.nexusnpc.api.ai.flocking;

import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.Collection;
import org.bukkit.util.Vector;

public interface FlockBehavior {
    public Vector a(NPC var1, Collection<NPC> var2);
}

