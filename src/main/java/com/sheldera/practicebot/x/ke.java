package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.SpawnReason;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.npc.NPCRegistry;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;

public class ke<T> {
   private final Map<T, Entity> buF = new HashMap<>();
   private final NPCRegistry buG = NexusCoreAPI.ip();
   private EntityType type;

   public ke() {
      this(lp.b(buH, buI, buJ));
   }

   public ke(EntityType var1) {
      this.type = var1;
   }

   public Entity a(T var1, Location var2) {
      Entity var3 = this.a(var2.getWorld(), var2);
      if (var3 == null) {
         return null;
      } else {
         this.buF.put((T)var1, var3);
         return var3;
      }
   }

   public void rM() {
      for (Entity var2 : this.buF.values()) {
         ((hz)var2).getNPC().mV();
      }

      this.buF.clear();
   }

   public void an(T var1) {
      Entity var2 = this.buF.remove(var1);
      if (var2 != null) {
         ((hz)var2).getNPC().mV();
      }
   }

   public Entity a(World var1, Location var2) {
      NPC var3 = this.buG.a(this.type, "");
      var3.mU().b(NPC$Metadata.NAMEPLATE_VISIBLE, false);
      var3.a(var2.clone().add(0.5, 0.0, 0.5), SpawnReason.CREATE);
      return var3.jw();
   }
}
