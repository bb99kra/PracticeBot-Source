package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.trait.Inventory;
import org.bukkit.entity.Player;
import org.bukkit.inventory.InventoryHolder;

public class gX implements gU {
   @Override
   public void k(Player var1, NPC var2) {
      var2.l(Inventory.class);
      var1.openInventory(((InventoryHolder)var2.jw()).getInventory());
   }
}
