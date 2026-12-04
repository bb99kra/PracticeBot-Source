package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.util.BoundingBox;
import java.util.function.Supplier;
import net.minecraft.world.phys.AABB;

public class nv {
   private nv() {
   }

   public static AABB convert(BoundingBox var0) {
      return new AABB(var0.aIr, var0.aIs, var0.aIt, var0.aIo, var0.aIp, var0.aIq);
   }

   public static AABB makeBB(NPC var0, AABB var1) {
      return var0 != null && var0.mU().b(NPC$Metadata.BOUNDING_BOX_FUNCTION)
         ? convert(var0.mU().<Supplier<BoundingBox>>a(NPC$Metadata.BOUNDING_BOX_FUNCTION).get())
         : var1;
   }

   public static BoundingBox wrap(AABB var0) {
      return new BoundingBox(var0.minX, var0.minY, var0.minZ, var0.maxX, var0.maxY, var0.maxZ);
   }
}
