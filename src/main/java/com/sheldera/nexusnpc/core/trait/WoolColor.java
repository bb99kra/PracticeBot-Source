package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.DataKey;
import org.bukkit.DyeColor;
import org.bukkit.entity.Sheep;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.SheepDyeWoolEvent;

@TraitName("woolcolor")
public class WoolColor extends Trait {
   private DyeColor color = DyeColor.WHITE;
   boolean sheep = false;

   public WoolColor() {
      super($e$0);
   }

   public DyeColor getColor() {
      return this.color;
   }

   @Override
   public void load(DataKey var1) {
      try {
         this.color = DyeColor.valueOf(var1.getString(""));
      } catch (Exception var3) {
         this.color = DyeColor.WHITE;
      }
   }

   @EventHandler
   private void onSheepDyeWool(SheepDyeWoolEvent var1) {
      var1.setCancelled(true);
   }

   @Override
   public void onSpawn() {
      if (this.npc.jw() instanceof Sheep) {
         ((Sheep)this.npc.jw()).setColor(this.color);
         this.sheep = true;
      } else {
         this.sheep = false;
      }
   }

   @Override
   public void save(DataKey var1) {
      var1.setString("", this.color.name());
   }

   public void setColor(DyeColor var1) {
      this.color = var1;
      if (this.sheep) {
         ((Sheep)this.npc.jw()).setColor(var1);
      }
   }

   @Override
   public String toString() {
      return $e$1 + this.color.name() + $e$2;
   }
}
