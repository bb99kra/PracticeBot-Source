package com.sheldera.nexusnpc.api.ai.flocking;

import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.Collection;
import org.bukkit.util.Vector;

public interface FlockBehavior {
   Vector a(NPC var1, Collection<NPC> var2);
}
