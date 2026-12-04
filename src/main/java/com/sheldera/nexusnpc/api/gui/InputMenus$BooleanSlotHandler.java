package com.sheldera.nexusnpc.api.gui;

import java.util.function.Consumer;
import java.util.function.Function;
import org.bukkit.Sound;
import org.bukkit.entity.HumanEntity;

public class InputMenus$BooleanSlotHandler implements Consumer<NexusInventoryClickEvent> {
   private final Function<Boolean, String> aBy;
   private boolean aBz;

   public InputMenus$BooleanSlotHandler(Function<Boolean, String> var1) {
      this(var1, false);
   }

   public InputMenus$BooleanSlotHandler(Function<Boolean, String> var1, boolean var2) {
      this.aBy = var1;
      this.aBz = var2;
   }

   public void a(NexusInventoryClickEvent var1) {
      this.aBz = !this.aBz;

      for (HumanEntity var3 : var1.getViewers()) {
         var3.getWorld().playSound(var3, Sound.UI_BUTTON_CLICK, 1.0F, 0.0F);
      }

      var1.r1(this.aBy.apply(this.aBz));
      var1.setCancelled(true);
   }
}
