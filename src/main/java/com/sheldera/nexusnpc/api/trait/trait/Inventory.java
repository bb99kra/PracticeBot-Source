package com.sheldera.nexusnpc.api.trait.trait;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.ItemStorage;
import com.sheldera.nexusnpc.api.util.SpigotUtil$InventoryViewAPI;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.bukkit.Bukkit;
import org.bukkit.entity.AbstractHorse;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Horse;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.minecart.StorageMinecart;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;

@TraitName("inventory")
public class Inventory extends Trait {
   ItemStack[] contents;
   private boolean registeredListener;
   private org.bukkit.inventory.Inventory view;
   final Set<SpigotUtil$InventoryViewAPI> viewers = new HashSet<>();
   private static boolean SUPPORT_ABSTRACT_HORSE = false;
   static boolean SUPPORT_GET_STORAGE_CONTENTS = false;

   public Inventory() {
      super($e$0);
      this.contents = new ItemStack[72];
   }

   public ItemStack[] getContents() {
      if (this.view != null && !this.viewers.isEmpty()) {
         return this.view.getContents();
      } else {
         this.saveContents(this.npc.jw());
         return this.contents;
      }
   }

   public org.bukkit.inventory.Inventory getInventoryView() {
      return this.view;
   }

   @Override
   public void load(DataKey var1) {
      this.contents = this.parseContents(var1);
   }

   @Override
   public void onDespawn() {
      this.saveContents(this.npc.jw());
   }

   @Override
   public void onSpawn() {
      this.setContents(this.contents);
      int var1 = this.npc.jw() instanceof Player
         ? 36
         : (this.npc.jw() instanceof InventoryHolder ? ((InventoryHolder)this.npc.jw()).getInventory().getSize() : this.contents.length);
      int var2 = var1 % 9;
      if (var2 != 0) {
         var1 += 9 - var2;
      }

      if (var1 > 54) {
         var1 = 54;
      }

      if (var1 < 9) {
         var1 = 9;
      }

      String var3 = this.npc.jx().length() >= 19 ? this.npc.jx().substring(0, 19) + $e$1 : this.npc.jx();
      this.view = Bukkit.createInventory(this.npc.jw() instanceof InventoryHolder ? (InventoryHolder)this.npc.jw() : null, var1, var3 + $e$2);

      for (int var4 = 0; var4 < this.view.getSize(); var4++) {
         this.view.setItem(var4, this.contents[var4]);
      }
   }

   public void openInventory(Player var1) {
      this.saveContents(this.npc.jw());
      if (!this.registeredListener) {
         this.registeredListener = true;
         Bukkit.getPluginManager().registerEvents(new Inventory$1(this), NexusCoreAPI.im());
      }

      for (int var2 = 0; var2 < this.view.getSize() && var2 < this.contents.length; var2++) {
         this.view.setItem(var2, this.contents[var2]);
      }

      this.viewers.add(new SpigotUtil$InventoryViewAPI(var1.openInventory(this.view)));
   }

   private ItemStack[] parseContents(DataKey var1) {
      ItemStack[] var2 = new ItemStack[72];

      for (DataKey var4 : var1.ok()) {
         var2[Integer.parseInt(var4.name())] = ItemStorage.u(var4);
      }

      return var2;
   }

   @Override
   public void run() {
      if (!this.viewers.isEmpty()) {
         Iterator var1 = this.viewers.iterator();

         while (var1.hasNext()) {
            SpigotUtil$InventoryViewAPI var2 = (SpigotUtil$InventoryViewAPI)var1.next();
            if (!var2.le().isValid()) {
               var2.close();
               var1.remove();
            }
         }
      }
   }

   @Override
   public void save(DataKey var1) {
      if (this.npc.nv()) {
         this.saveContents(this.npc.jw());
      }

      int var2 = 0;

      for (ItemStack var6 : this.contents) {
         var1.B(String.valueOf(var2));
         if (var6 != null) {
            ItemStorage.a(var1.z1(String.valueOf(var2)), var6);
         }

         var2++;
      }
   }

   private void saveContents(Entity var1) {
      if (var1 != null) {
         if (this.view != null && !this.viewers.isEmpty()) {
            this.contents = this.view.getContents();
         } else if (var1 instanceof InventoryHolder) {
            if (SUPPORT_GET_STORAGE_CONTENTS) {
               this.contents = ((InventoryHolder)var1).getInventory().getStorageContents();
            } else {
               this.contents = ((InventoryHolder)var1).getInventory().getContents();
            }
         }
      }
   }

   public void setContents(ItemStack[] var1) {
      this.contents = Arrays.copyOf(var1, 72);
      Object var2 = null;
      int var3 = -1;
      if (this.npc.jw() instanceof Player) {
         var2 = ((Player)this.npc.jw()).getInventory();
         var3 = 36;
      } else if (this.npc.jw() instanceof StorageMinecart) {
         var2 = ((StorageMinecart)this.npc.jw()).getInventory();
      }

      if (SUPPORT_ABSTRACT_HORSE && this.npc.jw() instanceof AbstractHorse) {
         var2 = ((AbstractHorse)this.npc.jw()).getInventory();
      } else if (!SUPPORT_ABSTRACT_HORSE && this.npc.jw() instanceof Horse) {
         var2 = ((Horse)this.npc.jw()).getInventory();
      }

      if (var2 != null) {
         if (var3 == -1) {
            var3 = var2.getSize();
         }

         for (int var4 = 0; var4 < var3; var4++) {
            if (var4 < var1.length) {
               var2.setItem(var4, var1[var4]);
            }
         }

         if (this.view != null) {
            for (int var5 = 0; var5 < var3; var5++) {
               if (var5 < var1.length && var5 < this.view.getSize()) {
                  this.view.setItem(var5, var1[var5]);
               }
            }
         }
      }
   }

   public void setItem(int var1, ItemStack var2) {
      if (var2 != null) {
         var2 = var2.clone();
      }

      if (this.view != null && this.view.getSize() > var1) {
         this.view.setItem(var1, var2);
      } else {
         if (this.contents.length <= var1) {
            throw new IndexOutOfBoundsException();
         }

         this.contents[var1] = var2;
      }

      if (this.npc.jw() instanceof InventoryHolder) {
         ((InventoryHolder)this.npc.jw()).getInventory().setItem(var1, var2);
      }

      if (var1 == 0 && this.npc.jw() instanceof LivingEntity) {
         this.npc.l(Equipment.class).set(Equipment$EquipmentSlot.HAND, var2);
      }
   }

   void setItemInHand(ItemStack var1) {
      if (var1 != null) {
         var1 = var1.clone();
      }

      if (this.view != null && this.view.getSize() > 0) {
         this.view.setItem(0, var1);
      } else if (this.contents.length > 0) {
         this.contents[0] = var1;
      }
   }

   @Override
   public String toString() {
      return $e$3 + Arrays.toString((Object[])this.contents) + $e$4;
   }

   static {
      try {
         SUPPORT_ABSTRACT_HORSE = Class.forName($e$5) != null;
      } catch (Throwable var2) {
      }

      try {
         SUPPORT_GET_STORAGE_CONTENTS = org.bukkit.inventory.Inventory.class.getMethod($e$6) != null;
      } catch (Throwable var1) {
      }
   }
}
