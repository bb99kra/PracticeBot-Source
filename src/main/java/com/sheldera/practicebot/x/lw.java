package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.trait.Inventory;
import com.sheldera.nexusnpc.nms.v1_21_R7.entity.EntityHumanNPC;
import java.util.List;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_21_R7.CraftServer;
import org.bukkit.craftbukkit.v1_21_R7.entity.CraftPlayer;
import org.bukkit.entity.Entity;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;

public class lw extends CraftPlayer implements hz, ia {
   private final he bOq;

   public lw(EntityHumanNPC var1) {
      super((CraftServer)Bukkit.getServer(), var1);
      this.bOq = var1.bOd;
      this.bOq.l(Inventory.class);
   }

   public boolean canSee(Entity var1) {
      return var1 != null && var1.getType().name().contains(bOr) ? false : super.canSee(var1);
   }

   public EntityHumanNPC getHandle() {
      return (EntityHumanNPC)this.entity;
   }

   public List<MetadataValue> getMetadata(String var1) {
      return ((CraftServer)Bukkit.getServer()).getEntityMetadata().getMetadata(this, var1);
   }

   @Override
   public NPC getNPC() {
      return this.bOq;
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
