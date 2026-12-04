package com.sheldera.nexusnpc.api.gui;

import com.sheldera.nexusnpc.api.util.Messaging;
import java.util.Arrays;
import org.bukkit.Material;
import org.bukkit.event.Event.Result;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class NexusInventoryClickEvent extends InventoryClickEvent {
   private final InventoryClickEvent aCJ;
   private final ItemStack aCK;

   public NexusInventoryClickEvent(InventoryClickEvent var1, int var2) {
      super(var1.getView(), var1.getSlotType(), var1.getSlot(), var1.getClick(), var1.getAction(), var1.getHotbarButton());
      this.aCJ = var1;
      this.aCK = this.a(var1, var2);
   }

   @Override
   public ItemStack getCurrentItem() {
      return this.aCJ.getCurrentItem() != null && this.aCJ.getCurrentItem().getType() != Material.AIR ? this.aCJ.getCurrentItem() : null;
   }

   public ItemStack mE() {
      return this.aCJ.getCurrentItem() == null ? new ItemStack(Material.AIR, 0) : this.aCJ.getCurrentItem();
   }

   @Override
   public ItemStack getCursor() {
      return this.aCJ.getCursor() != null && this.aCJ.getCursor().getType() != Material.AIR ? this.aCJ.getCursor() : null;
   }

   public ItemStack mF() {
      return this.aCJ.getCursor() == null ? new ItemStack(Material.AIR, 0) : this.aCJ.getCursor();
   }

   @Override
   public Result getResult() {
      return this.aCJ.getResult();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private ItemStack a(InventoryClickEvent var1, int var2) {
      ItemStack var3 = var1.getCurrentItem() != null && var1.getCurrentItem().getType() != Material.AIR
         ? var1.getCurrentItem().clone()
         : var1.getCursor().clone();
      int var4 = var1.getCurrentItem() != null && var1.getCurrentItem().getType() != Material.AIR ? var1.getCurrentItem().getAmount() : 0;
      switch (NexusInventoryClickEvent$1.aCM[var1.getAction().ordinal()]) {
         case 1:
            var3.setAmount(var4 - 1);
            break;
         case 2:
            var3.setAmount(var4 - var2);
            break;
         case 3:
            var3.setAmount((int)Math.floor(var4 / 2.0));
            break;
         case 4:
            var3 = null;
            break;
         case 5:
         case 6:
            var3.setAmount(Math.min(var4 + var1.getCursor().getAmount(), var3.getType().getMaxStackSize()));
            break;
         case 7:
            var3.setAmount(Math.min(var4 + 1, var3.getType().getMaxStackSize()));
            break;
         default:
            var1.setCancelled(true);
            return null;
      }

      return var3;
   }

   public ItemStack mG() {
      return this.aCK;
   }

   public ItemStack mH() {
      return this.aCK == null ? new ItemStack(Material.AIR, 0) : this.aCK;
   }

   @Override
   public boolean isCancelled() {
      return this.aCJ.isCancelled();
   }

   @Override
   public void setCancelled(boolean var1) {
      this.aCJ.setCancelled(var1);
   }

   @Override
   public void setCurrentItem(ItemStack var1) {
      this.aCJ.setCurrentItem(var1);
   }

   public void r1(String var1) {
      ItemMeta var2 = this.getCurrentItem().getItemMeta();
      var2.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
      var2.setLore(Arrays.asList(Messaging.H(var1).split(aCL)));
      this.aCJ.getCurrentItem().setItemMeta(var2);
   }

   @Override
   public void setCursor(ItemStack var1) {
      this.aCJ.setCursor(var1);
   }

   @Override
   public void setResult(Result var1) {
      this.aCJ.setResult(var1);
   }
}
