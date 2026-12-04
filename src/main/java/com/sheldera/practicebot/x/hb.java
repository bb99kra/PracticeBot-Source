package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.function.Consumer;
import org.bukkit.Location;
import org.bukkit.entity.Entity;

public interface hb {
   void create(Location var1, NPC var2);

   void die();

   Entity getBukkitEntity();

   void remove();

   void spawn(Location var1, Consumer<Boolean> var2);
}
