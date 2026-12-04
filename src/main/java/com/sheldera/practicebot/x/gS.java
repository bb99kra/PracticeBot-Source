package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.ClickHandler;
import com.sheldera.nexusnpc.api.gui.InjectContext;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.gui.InventoryMenuSlot;
import com.sheldera.nexusnpc.api.gui.Menu;
import com.sheldera.nexusnpc.api.gui.MenuContext;
import com.sheldera.nexusnpc.api.gui.MenuPattern;
import com.sheldera.nexusnpc.api.gui.MenuSlot;
import com.sheldera.nexusnpc.api.gui.NexusInventoryClickEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import org.bukkit.Material;
import org.bukkit.block.data.BlockData;
import org.bukkit.entity.Enderman;
import org.bukkit.event.Event.Result;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.ItemStack;
import org.bukkit.material.MaterialData;

@Menu(
   mm = "NPC Equipment",
   mn = InventoryType.HOPPER,
   mk = {0, 5}
)
@MenuSlot(
   lX = {0, 0},
   my = Material.ENDER_PEARL,
   mv = 1,
   mx = "Place a block to hold here ->"
)
@MenuPattern(
   mr = {0, 2},
   ms = {@MenuSlot(
      mz = 'x',
      mw = {"BARRIER", "FIRE"},
      mm = "<4>Unused"
   )},
   value = "xxx"
)
public class gS extends InventoryMenuPage {
   @MenuSlot(
      lX = {0, 1}
   )
   private InventoryMenuSlot bfl;
   @InjectContext
   private NPC npc;

   private Material pz() {
      if (SpigotUtil.oG()) {
         BlockData var2 = ((Enderman)this.npc.jw()).getCarriedBlock();
         return var2 == null ? null : var2.getMaterial();
      } else {
         MaterialData var1 = ((Enderman)this.npc.jw()).getCarriedMaterial();
         return var1 == null ? null : var1.getItemType();
      }
   }

   @Override
   public void a(MenuContext var1) {
      Material var2 = this.pz();
      if (var2 != null) {
         this.bfl.c(new ItemStack(var2, 1));
      }
   }

   @ClickHandler(
      lX = {0, 1},
      lW = {InventoryAction.PICKUP_ALL, InventoryAction.PLACE_ALL}
   )
   public void c(InventoryMenuSlot var1, NexusInventoryClickEvent var2) {
      if (var2.getAction() == InventoryAction.PICKUP_ALL && var2.getCursor() != null) {
         var2.setResult(Result.DENY);
      } else if (var2.getAction() != InventoryAction.PLACE_ALL
         || var2.getCurrentItem() == null && var2.getCursor().getType().isBlock() && var2.mF().getAmount() <= 1) {
         if (SpigotUtil.oG()) {
            ((Enderman)this.npc.jw()).setCarriedBlock(var2.getAction() == InventoryAction.PLACE_ALL ? var2.mG().getType().createBlockData() : null);
         } else {
            ((Enderman)this.npc.jw()).setCarriedMaterial(var2.getAction() == InventoryAction.PLACE_ALL ? var2.mG().getData() : null);
         }
      } else {
         var2.setResult(Result.DENY);
      }
   }
}
