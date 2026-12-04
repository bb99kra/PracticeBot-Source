package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import org.bukkit.Rotation;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.ItemFrame;
import org.bukkit.inventory.ItemStack;

@TraitName("itemframe")
public class ItemFrameTrait extends Trait {
   @Persist
   private BlockFace facing = BlockFace.NORTH;
   @Persist
   private Boolean fixed;
   @Persist
   private ItemStack item;
   @Persist
   private Rotation rotation = Rotation.NONE;
   @Persist
   private boolean visible = true;

   public ItemFrameTrait() {
      super($e$0);
   }

   public BlockFace getFacing() {
      return this.facing;
   }

   public Boolean getFixed() {
      return this.fixed;
   }

   public ItemStack getItem() {
      return this.item;
   }

   public Rotation getRotation() {
      return this.rotation;
   }

   public boolean isVisible() {
      return this.visible;
   }

   @Override
   public void onSpawn() {
      if (this.npc.getCosmeticEntity() instanceof ItemFrame) {
         ItemFrame var1 = (ItemFrame)this.npc.getCosmeticEntity();
         if (this.rotation != null) {
            var1.setRotation(this.rotation);
         }

         if (this.item != null) {
            var1.setItem(this.item);
         }

         if (this.facing != null) {
            var1.setFacingDirection(this.facing);
         }

         if (this.fixed != null) {
            var1.setFixed(this.fixed);
         } else {
            var1.setFixed(this.npc.nt());
         }

         var1.setVisible(this.visible);
      }
   }

   public void setFacing(BlockFace var1) {
      this.facing = var1;
      this.onSpawn();
   }

   public void setFixed(boolean var1) {
      this.fixed = var1;
      this.onSpawn();
   }

   public void setItem(ItemStack var1) {
      this.item = var1;
      this.onSpawn();
   }

   public void setRotation(Rotation var1) {
      this.rotation = var1;
      this.onSpawn();
   }

   public void setVisible(boolean var1) {
      this.visible = var1;
      this.onSpawn();
   }
}
