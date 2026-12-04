package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.Collection;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.joml.Vector3d;

public interface iI {
   default iI qr() {
      try {
         return (iI)this.getClass().getConstructor().newInstance();
      } catch (Exception var2) {
         var2.printStackTrace();
         return null;
      }
   }

   void mV();

   Collection<Entity> qt();

   String c(NPC var1, Player var2);

   default NPC qu() {
      return null;
   }

   default boolean d(NPC var1, Player var2) {
      return lc.isSneaking(var1.jw());
   }

   default void e(NPC var1, Player var2) {
   }

   void b(NPC var1, Vector3d var2);

   void k(NPC var1, String var2);
}
