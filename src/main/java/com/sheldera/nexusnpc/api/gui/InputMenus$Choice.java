package com.sheldera.nexusnpc.api.gui;

import com.sheldera.nexusnpc.api.util.Messaging;
import java.util.Arrays;
import java.util.Locale;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class InputMenus$Choice<T> {
   private boolean aBA;
   private String description;
   private Material aBB;
   private T value;

   public ItemStack lZ() {
      ItemStack var1 = new ItemStack(this.ma(), 1);
      ItemMeta var2 = var1.getItemMeta();
      if (this.as().contains(aBC)) {
         String[] var3 = this.as().split(aBC, 2);
         var2.setDisplayName(var3[0]);
         var2.setLore(Arrays.asList(var3[1].split(aBC)));
      } else if (this.ag() instanceof Enum) {
         String var4 = ((Enum)this.ag()).name();
         var2.setDisplayName(var4.charAt(0) + var4.substring(1).toLowerCase(Locale.ROOT));
         var2.setLore(Arrays.asList(this.as().split(aBC)));
      }

      var2.setDisplayName((this.isActive() ? ChatColor.GREEN : ChatColor.RED) + var2.getDisplayName());
      var1.setItemMeta(var2);
      return var1;
   }

   public String as() {
      return Messaging.H(this.description);
   }

   public Material ma() {
      return this.aBB;
   }

   public T ag() {
      return this.value;
   }

   public boolean isActive() {
      return this.aBA;
   }

   public void z(boolean var1) {
      this.aBA = var1;
   }

   public static <T> InputMenus$Choice<T> a(T var0, Material var1, String var2, boolean var3) {
      InputMenus$Choice var4 = new InputMenus$Choice();
      var4.aBA = var3;
      var4.aBB = var1;
      var4.value = (T)var0;
      var4.description = var2;
      return var4;
   }
}
