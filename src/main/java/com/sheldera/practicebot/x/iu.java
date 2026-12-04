package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.function.Function;

public enum iu {
   AIR(iA::new),
   GROUND(iw::new),
   GROUND_JUMPLESS(ix::new),
   LOOK_AIR(iy::new);

   public final Function<NPC, iz> factory;

   private iu(Function<NPC, iz> var3) {
      this.factory = var3;
   }
}
