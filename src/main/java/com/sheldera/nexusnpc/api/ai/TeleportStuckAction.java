package com.sheldera.nexusnpc.api.ai;

import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;

public class TeleportStuckAction implements StuckAction {
   public static final TeleportStuckAction apo = new TeleportStuckAction();
   private static final int app = 10;

   private TeleportStuckAction() {
   }

   @Override
   public boolean a(NPC var1, Navigator var2) {
      if (!var1.nv()) {
         return false;
      } else {
         Location var3 = var2.getTargetAsLocation();
         if (var3 != null && var3.getWorld() == var1.jw().getWorld()) {
            Block var4 = var3.getBlock().getRelative(BlockFace.DOWN);

            for (int var5 = 0; !MinecraftBlockExaminer.b(var4); var4 = var4.getRelative(BlockFace.UP)) {
               if (var5++ >= 10) {
                  var4 = var3.getBlock().getRelative(BlockFace.DOWN);
                  break;
               }
            }

            var1.a(var4.getRelative(BlockFace.UP).getLocation(), TeleportCause.PLUGIN);
            return false;
         } else {
            return true;
         }
      }
   }

   @Override
   public String toString() {
      return apq;
   }
}
