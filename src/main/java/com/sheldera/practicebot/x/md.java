package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.nms.v1_21_R7.util.NMSImpl;
import net.minecraft.world.IInventory;
import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.world.entity.player.PlayerInventory;
import net.minecraft.world.inventory.ContainerAccess;
import net.minecraft.world.inventory.ContainerAnvil;
import org.bukkit.craftbukkit.v1_21_R7.inventory.view.CraftAnvilView;
import org.bukkit.inventory.Inventory;

public final class md extends ContainerAnvil {
   private final Inventory bRB;
   private CraftAnvilView bRC;

   public md(NMSImpl var1, int var2, PlayerInventory var3, ContainerAccess var4, Inventory var5) {
      super(var2, var3, var4);
      this.bRB = var5;
   }

   protected void a(EntityHuman var1, IInventory var2) {
   }

   public void l() {
      super.l();
      this.y.a(0);
   }

   public CraftAnvilView getBukkitView() {
      if (this.bRC == null) {
         this.bRC = new CraftAnvilView(this.r.getBukkitEntity(), new me(this.q.getLocation(), this.s, this.t, this, this.bRB), this);
      }

      return this.bRC;
   }
}
