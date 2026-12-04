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
import com.sheldera.nexusnpc.core.trait.Saddle;
import org.bukkit.Material;
import org.bukkit.event.Event.Result;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.ItemStack;

@Menu(
   mm = "NPC Equipment",
   mn = InventoryType.HOPPER,
   mk = {0, 5}
)
@MenuSlot(
   lX = {0, 0},
   my = Material.SADDLE,
   mv = 1,
   mx = "Place a saddle here ->"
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
public class gY extends InventoryMenuPage {
   @InjectContext
   private NPC npc;
   @MenuSlot(
      lX = {0, 1}
   )
   private InventoryMenuSlot bfG;

   @Override
   public void a(MenuContext var1) {
      Saddle var2 = this.npc.l(Saddle.class);
      if (var2.useSaddle()) {
         this.bfG.c(new ItemStack(Material.SADDLE, 1));
      }
   }

   @ClickHandler(
      lX = {0, 1},
      lW = {InventoryAction.PICKUP_ALL, InventoryAction.PLACE_ALL}
   )
   public void d(InventoryMenuSlot var1, NexusInventoryClickEvent var2) {
      if (var2.getAction() == InventoryAction.PICKUP_ALL && var2.getCursor() != null) {
         var2.setResult(Result.DENY);
      } else if (var2.getAction() != InventoryAction.PLACE_ALL || var2.getCurrentItem() == null && var2.getCursor().getType() == Material.SADDLE) {
         this.npc.l(Saddle.class).toggle();
      } else {
         var2.setResult(Result.DENY);
      }
   }
}
