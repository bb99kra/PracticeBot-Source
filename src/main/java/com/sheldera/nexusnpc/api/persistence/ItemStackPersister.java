package com.sheldera.nexusnpc.api.persistence;

import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.ItemStorage;
import org.bukkit.inventory.ItemStack;

public class ItemStackPersister implements Persister<ItemStack> {
   public ItemStack j(DataKey var1) {
      return ItemStorage.u(var1);
   }

   public void a(ItemStack var1, DataKey var2) {
      ItemStorage.a(var2, var1);
   }
}
