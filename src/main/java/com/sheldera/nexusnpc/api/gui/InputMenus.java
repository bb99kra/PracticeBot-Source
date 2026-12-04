package com.sheldera.nexusnpc.api.gui;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.util.Messaging;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.inventory.InventoryClickEvent;

public class InputMenus {
   public static InputMenus$BooleanSlotHandler a(Function<Boolean, String> var0, boolean var1) {
      return new InputMenus$BooleanSlotHandler(var0, var1);
   }

   public static InventoryMenuPage a(String var0, Supplier<String> var1, Function<String, Boolean> var2) {
      return new InputMenus$StringInputMenu(var0, var1, var2);
   }

   public static InventoryMenuPage a(Supplier<String> var0, Function<String, Boolean> var1) {
      return a("", var0, var1);
   }

   public static <T> InventoryMenuPage a(String var0, Consumer<InputMenus$Choice<T>> var1, InputMenus$Choice<T>... var2) {
      return new InputMenus$ChoiceInputMenu(var0, InputMenus$Choice$Type.PICKER, var1x -> var1.accept(var1x.size() > 0 ? var1x.get(0) : null), var2);
   }

   public static void a(InventoryMenu var0, InventoryClickEvent var1, String var2, Consumer<String> var3) {
      var1.setCancelled(true);
      HumanEntity var4 = var1.getWhoClicked();
      var0.b(var4);
      Messaging.a(var4, var2);
      Bukkit.getPluginManager().registerEvents(new InputMenus$1(var4, var3, var0), NexusCoreAPI.im());
   }

   public static InventoryMenuPage a(String var0, Supplier<String> var1, Consumer<String> var2) {
      return new InputMenus$StringInputMenu(var0, var1, var1x -> {
         var2.accept(var1x);
         return true;
      });
   }

   public static InventoryMenuPage a(Supplier<String> var0, Consumer<String> var1) {
      return a("", var0, var1);
   }

   public static <T> InventoryMenuPage b(String var0, Consumer<List<InputMenus$Choice<T>>> var1, InputMenus$Choice<T>... var2) {
      return new InputMenus$ChoiceInputMenu(var0, InputMenus$Choice$Type.TOGGLE, var1, var2);
   }

   public static InputMenus$BooleanSlotHandler a(Consumer<Boolean> var0, boolean var1) {
      return new InputMenus$BooleanSlotHandler(var1x -> {
         var0.accept(var1x);
         return var1x ? ChatColor.GREEN + aBq : ChatColor.RED + aBr;
      }, var1);
   }
}
