package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.List;
import org.bukkit.block.Block;

public interface PathPoint$PathCallback {
   default void b(NPC var1, Block var2) {
   }

   void a(NPC var1, Block var2, List<Block> var3, int var4);
}
