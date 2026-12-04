package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPCSelector;
import com.sheldera.nexusnpc.api.trait.trait.MobType;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.MemoryDataKey;
import java.util.UUID;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;

public class gP implements gN {
   private final int beY;
   private final DataKey beZ = new MemoryDataKey();
   private final EntityType bfa;
   private final UUID bfb;

   public gP(NPC var1) {
      var1.save(this.beZ);
      this.bfa = var1.l(MobType.class).getType();
      this.bfb = var1.iE();
      this.beY = var1.mY();
   }

   @Override
   public void a(CommandSender var1, NPCSelector var2) {
      NPC var3 = NexusCoreAPI.il().a(this.bfa, this.bfb, this.beY, this.beZ.getString(bfc));
      var3.load(this.beZ);
      var2.d(var1, var3);
   }
}
