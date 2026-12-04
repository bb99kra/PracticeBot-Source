package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.List;
import org.bukkit.event.HandlerList;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.inventory.ItemStack;

public class NPCDeathEvent extends NPCEvent {
   private final EntityDeathEvent azc;
   private static final HandlerList azd = new HandlerList();

   public NPCDeathEvent(NPC var1, EntityDeathEvent var2) {
      super(var1);
      this.azc = var2;
   }

   public int ll() {
      return this.azc.getDroppedExp();
   }

   public List<ItemStack> lm() {
      return this.azc.getDrops();
   }

   public EntityDeathEvent ln() {
      return this.azc;
   }

   @Override
   public HandlerList getHandlers() {
      return azd;
   }

   public void J(int var1) {
      this.azc.setDroppedExp(var1);
   }

   public static HandlerList getHandlerList() {
      return azd;
   }
}
