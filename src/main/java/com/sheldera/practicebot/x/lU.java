package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.util.BoundingBox;
import java.util.function.Supplier;
import net.minecraft.world.phys.AxisAlignedBB;

public class lU {
   private lU() {
   }

   public static AxisAlignedBB convert(BoundingBox var0) {
      return new AxisAlignedBB(var0.aIr, var0.aIs, var0.aIt, var0.aIo, var0.aIp, var0.aIq);
   }

   public static AxisAlignedBB makeBB(NPC var0, AxisAlignedBB var1) {
      return var0 != null && var0.mU().b(NPC$Metadata.BOUNDING_BOX_FUNCTION)
         ? convert(var0.mU().<Supplier<BoundingBox>>a(NPC$Metadata.BOUNDING_BOX_FUNCTION).get())
         : var1;
   }

   public static BoundingBox wrap(AxisAlignedBB var0) {
      return new BoundingBox(var0.a, var0.b, var0.c, var0.d, var0.e, var0.f);
   }
}
