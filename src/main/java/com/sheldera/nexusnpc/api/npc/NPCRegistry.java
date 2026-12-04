package com.sheldera.nexusnpc.api.npc;

import com.sheldera.nexusnpc.api.event.DespawnReason;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.inventory.ItemStack;

public interface NPCRegistry extends Iterable<NPC> {
   NPC a(EntityType var1, String var2);

   NPC a(EntityType var1, String var2, Location var3);

   NPC a(EntityType var1, UUID var2, int var3, String var4);

   NPC a(EntityType var1, String var2, ItemStack var3);

   void aj(NPC var1);

   void nz();

   void b(DespawnReason var1);

   NPC N(int var1);

   NPC h(UUID var1);

   NPC o(UUID var1);

   String jx();

   NPC e(Entity var1);

   boolean f(Entity var1);

   void nA();

   Iterable<NPC> nB();
}
