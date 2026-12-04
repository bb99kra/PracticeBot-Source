package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.persistence.Persist;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class je {
   @Persist("$key")
   int index;
   @Persist(
      nF = Integer.class,
      nG = true
   )
   final Map<Integer, jc> items = new HashMap<>();
   @Persist
   String title;

   private je() {
   }

   public je(int var1) {
      this.index = var1;
   }

   public jc aF(int var1) {
      return this.items.get(var1);
   }

   public Collection<jc> qW() {
      return this.items.values();
   }

   public String getTitle() {
      return this.title == null ? "" : this.title;
   }

   public ItemStack b(Player var1, int var2) {
      return this.items.containsKey(var2) ? this.items.get(var2).ad(var1) : new ItemStack(Material.FEATHER, 1);
   }

   public ItemStack c(Player var1, int var2) {
      return this.items.containsKey(var2) ? this.items.get(var2).ad(var1) : new ItemStack(Material.FEATHER, 1);
   }

   public void aG(int var1) {
      this.items.remove(var1);
   }

   public void a(int var1, jc var2) {
      this.items.put(var1, var2);
   }
}
