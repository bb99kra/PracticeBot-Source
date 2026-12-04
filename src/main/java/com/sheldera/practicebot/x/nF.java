package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.nms.v26_2_R1.util.NMSImpl;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import org.bukkit.craftbukkit.inventory.view.CraftAnvilView;
import org.bukkit.inventory.Inventory;

public final class nF extends AnvilMenu {
   private final Inventory bZY;
   private CraftAnvilView bVO;

   public nF(NMSImpl var1, int var2, net.minecraft.world.entity.player.Inventory var3, ContainerLevelAccess var4, Inventory var5) {
      super(var2, var3, var4);
      this.bZY = var5;
   }

   protected void clearContainer(Player var1, Container var2) {
   }

   public void createResult() {
      super.createResult();
      this.cost.set(0);
   }

   public CraftAnvilView getBukkitView() {
      if (this.bVO == null) {
         this.bVO = new CraftAnvilView(
            this.player.getBukkitEntity(), new nG(this.access.getLocation(), this.inputSlots, this.resultSlots, this, this.bZY), this
         );
      }

      return this.bVO;
   }
}
