package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.InputMenus;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.gui.InventoryMenuSlot;
import com.sheldera.nexusnpc.api.gui.Menu;
import com.sheldera.nexusnpc.api.gui.MenuContext;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.ItemStack;

@Menu(
   mm = "Configure NPC",
   mn = InventoryType.CHEST,
   mk = {5, 9}
)
public class gJ extends InventoryMenuPage {
   private NPC npc;
   private static final Map<Integer, gL> beL = new HashMap<>();

   private gJ() {
      throw new UnsupportedOperationException();
   }

   public gJ(NPC var1) {
      this.npc = var1;
   }

   @Override
   public void a(MenuContext var1) {
      for (Entry var3 : beL.entrySet()) {
         gL var4 = (gL)var3.getValue();
         InventoryMenuSlot var5 = var1.K((Integer)var3.getKey());
         var5.c(new ItemStack(var4.beU, 1));
         var5.b(var4x -> var4.beT.accept(new gK(var1, this.npc, var5, var4x)));
         var4.beT.accept(new gK(var1, this.npc, var5, null));
      }
   }

   static {
      beL.put(0, new gL(lp.c(beN, beO), var0 -> {
         var0.beS.setDescription(beM + var0.beR.jx());
         if (var0.beQ != null) {
            var0.beP.mq().a(InputMenus.a(() -> var0.beR.jx(), var1 -> var0.beR.s0(var1)));
         }
      }));
   }
}
