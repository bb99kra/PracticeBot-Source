package com.sheldera.nexusnpc.api.gui;

import com.sheldera.nexusnpc.api.util.Messaging;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.inventory.Inventory;

public class MenuContext {
   private final Map<String, Object> aCF = new HashMap<>();
   private final Inventory aCG;
   private final InventoryMenu aCH;
   private final InventoryMenuSlot[] aCI;
   private String title;

   public MenuContext(InventoryMenu var1, InventoryMenuSlot[] var2, Inventory var3, String var4) {
      this(var1, var2, var3, var4, Collections.emptyMap());
   }

   public MenuContext(InventoryMenu var1, InventoryMenuSlot[] var2, Inventory var3, String var4, Map<String, Object> var5) {
      this.aCG = var3;
      this.title = var4;
      this.aCI = var2;
      this.aCH = var1;
      this.aCF.putAll(var5);
   }

   public void mo() {
      for (int var1 = 0; var1 < this.aCI.length; var1++) {
         InventoryMenuSlot var2 = this.aCI[var1];
         if (var2 != null) {
            var2.clear();
         }

         this.aCI[var1] = null;
      }
   }

   public Map<String, Object> mp() {
      return this.aCF;
   }

   public Inventory getInventory() {
      return this.aCG;
   }

   public InventoryMenu mq() {
      return this.aCH;
   }

   public InventoryMenuSlot K(int var1) {
      return this.aCI[var1] == null ? (this.aCI[var1] = new InventoryMenuSlot(this, var1)) : this.aCI[var1];
   }

   public String getTitle() {
      return this.title;
   }

   public void setTitle(String var1) {
      this.title = Messaging.H(var1);
      this.aCH.r0(var1);
   }
}
