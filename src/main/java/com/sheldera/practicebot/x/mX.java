package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.trait.Inventory;
import com.sheldera.nexusnpc.nms.v26_2_R1.entity.EntityHumanNPC;
import java.util.List;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.CraftServer;
import org.bukkit.craftbukkit.entity.CraftPlayer;
import org.bukkit.entity.Entity;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;

public class mX extends CraftPlayer implements hz, ia {
   private final he bWu;

   public mX(EntityHumanNPC var1) {
      super((CraftServer)Bukkit.getServer(), var1);
      this.bWu = var1.bWh;
      this.bWu.l(Inventory.class);
   }

   public boolean canSee(Entity var1) {
      return var1 != null && var1.getType().name().contains(bWv) ? false : super.canSee(var1);
   }

   public EntityHumanNPC getHandle() {
      return (EntityHumanNPC)this.entity;
   }

   public List<MetadataValue> getMetadata(String var1) {
      return ((CraftServer)Bukkit.getServer()).getEntityMetadata().getMetadata(this, var1);
   }

   @Override
   public NPC getNPC() {
      return this.bWu;
   }

   @Override
   public hZ getUnderlying() {
      return (hZ)this.entity;
   }

   public boolean hasMetadata(String var1) {
      return ((CraftServer)Bukkit.getServer()).getEntityMetadata().hasMetadata(this, var1);
   }

   public void removeMetadata(String var1, Plugin var2) {
      ((CraftServer)Bukkit.getServer()).getEntityMetadata().removeMetadata(this, var1, var2);
   }

   public void setMetadata(String var1, MetadataValue var2) {
      ((CraftServer)Bukkit.getServer()).getEntityMetadata().setMetadata(this, var1, var2);
   }
}
