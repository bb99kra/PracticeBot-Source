package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import org.bukkit.entity.ChestedHorse;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Horse;
import org.bukkit.entity.Horse.Color;
import org.bukkit.entity.Horse.Style;
import org.bukkit.inventory.ItemStack;

@TraitName("horsemodifiers")
public class HorseModifiers extends Trait {
   @Persist("armor")
   private ItemStack armor = null;
   @Persist("carryingChest")
   private boolean carryingChest;
   @Persist("color")
   private Color color = Color.CREAMY;
   @Persist("saddle")
   private ItemStack saddle = null;
   @Persist("style")
   private Style style = Style.NONE;
   @Persist("tamed")
   private boolean tamed;
   private static boolean SUPPORTS_CARRYING_CHEST;

   public HorseModifiers() {
      super($e$0);
   }

   public ItemStack getArmor() {
      return this.armor;
   }

   public Color getColor() {
      return this.color;
   }

   public ItemStack getSaddle() {
      return this.saddle;
   }

   public Style getStyle() {
      return this.style;
   }

   public boolean isTamed() {
      return this.tamed;
   }

   @Override
   public void onSpawn() {
      this.updateModifiers();
   }

   @Override
   public void run() {
      if (this.npc.getCosmeticEntity() instanceof Horse) {
         Horse var1 = (Horse)this.npc.getCosmeticEntity();
         this.saddle = var1.getInventory().getSaddle();
         this.armor = var1.getInventory().getArmor();
      }
   }

   public void setArmor(ItemStack var1) {
      this.armor = var1;
   }

   public void setCarryingChest(boolean var1) {
      this.carryingChest = var1;
      this.updateModifiers();
   }

   public void setColor(Color var1) {
      this.color = var1;
      this.updateModifiers();
   }

   public void setSaddle(ItemStack var1) {
      this.saddle = var1;
   }

   public void setStyle(Style var1) {
      this.style = var1;
      this.updateModifiers();
   }

   public void setTamed(boolean var1) {
      this.tamed = var1;
      this.updateModifiers();
   }

   private void updateModifiers() {
      Entity var1 = this.npc.getCosmeticEntity();
      if (var1 instanceof Horse var2) {
         var2.setColor(this.color);
         var2.setStyle(this.style);
         var2.getInventory().setArmor(this.armor);
         var2.getInventory().setSaddle(this.saddle);
      }

      if (SUPPORTS_CARRYING_CHEST && var1 instanceof ChestedHorse) {
         ((ChestedHorse)var1).setCarryingChest(this.carryingChest);
      }
   }

   static {
      try {
         Class.forName($e$1).getMethod($e$2, boolean.class);
         SUPPORTS_CARRYING_CHEST = true;
      } catch (Throwable var1) {
      }
   }
}
