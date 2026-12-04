package com.sheldera.practicebot.x;

import com.google.common.base.Joiner;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.nms.v26_1_R1.util.NMSImpl;
import org.bukkit.entity.Entity;

public interface mC extends hz, Entity {
   @Override
   default NPC getNPC() {
      net.minecraft.world.entity.Entity var1 = NMSImpl.getHandle(this);
      if (!(var1 instanceof hz)) {
         Messaging.m(() -> Joiner.on(' ').join($e$0, this, new Object[]{var1}));
         return null;
      } else {
         return ((hz)var1).getNPC();
      }
   }
}
