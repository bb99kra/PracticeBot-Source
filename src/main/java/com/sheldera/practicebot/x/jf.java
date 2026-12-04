package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.InputMenus;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.gui.InventoryMenuSlot;
import com.sheldera.nexusnpc.api.gui.Menu;
import com.sheldera.nexusnpc.api.gui.MenuContext;
import com.sheldera.nexusnpc.api.gui.MenuSlot;
import com.sheldera.nexusnpc.api.gui.NexusInventoryClickEvent;
import org.bukkit.Material;
import org.bukkit.event.inventory.InventoryType;

@Menu(
   mm = "NPC Shop Page Editor",
   mn = InventoryType.CHEST,
   mk = {5, 9}
)
public class jf extends InventoryMenuPage {
   private MenuContext aBH;
   private final je brf;

   public jf(je var1) {
      this.brf = var1;
   }

   @MenuSlot(
      lX = {0, 4},
      my = Material.FEATHER,
      mv = 1
   )
   public void k(InventoryMenuSlot var1, NexusInventoryClickEvent var2) {
      this.aBH.mq().a(InputMenus.a(() -> this.brf.title, var1x -> this.brf.title = var1x.isEmpty() ? null : var1x));
   }

   @Override
   public void a(MenuContext var1) {
      this.aBH = var1;
      var1.K(4).setDescription(brg + this.brf.title);
   }

   @MenuSlot(
      lX = {4, 4},
      my = Material.TNT,
      mv = 1,
      mm = "<c>Remove page"
   )
   public void l(InventoryMenuSlot var1, NexusInventoryClickEvent var2) {
      this.aBH.mp().put(brh, this.brf.index);
      this.aBH.mq().mb();
   }
}
