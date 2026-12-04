package com.sheldera.practicebot.x;

import io.papermc.paper.datacomponent.DataComponentType;
import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.TooltipDisplay;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;
import org.bukkit.Material;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public final class ti {
   private static final Set<DataComponentType> djI = Arrays.stream(DataComponentTypes.class.getFields())
      .filter(var0 -> Modifier.isStatic(var0.getModifiers()))
      .filter(var0 -> DataComponentType.class.isAssignableFrom(var0.getType()))
      .map(ti::d)
      .filter(var0 -> var0 != DataComponentTypes.CUSTOM_NAME)
      .filter(var0 -> var0 != DataComponentTypes.ITEM_NAME)
      .filter(var0 -> var0 != DataComponentTypes.LORE)
      .filter(var0 -> var0 != DataComponentTypes.TOOLTIP_DISPLAY)
      .collect(Collectors.toUnmodifiableSet());

   private ti() {
   }

   public static void b(ItemMeta var0) {
      if (var0 != null) {
         var0.addItemFlags(ItemFlag.values());
      }
   }

   public static void ad(ItemStack var0) {
      if (var0 != null && !var0.getType().isAir()) {
         ItemMeta var1 = var0.getItemMeta();
         if (var1 != null) {
            b(var1);
            var0.setItemMeta(var1);
         }

         var0.setData(DataComponentTypes.TOOLTIP_DISPLAY, TooltipDisplay.tooltipDisplay().hideTooltip(false).hiddenComponents(djI));
      }
   }

   public static void c(ItemMeta var0) {
      if (var0 != null) {
         b(var0);
         var0.setHideTooltip(true);
      }
   }

   public static ItemStack ae(Material var0) {
      ItemStack var1 = new ItemStack(var0);
      ItemMeta var2 = var1.getItemMeta();
      if (var2 != null) {
         var2.setDisplayName(" ");
         c(var2);
         var1.setItemMeta(var2);
      }

      return var1;
   }

   public static void f(Inventory var0) {
      if (var0 != null) {
         for (int var1 = 0; var1 < var0.getSize(); var1++) {
            ItemStack var2 = var0.getItem(var1);
            if (var2 != null && !var2.getType().isAir()) {
               ItemMeta var3 = var2.getItemMeta();
               if (var3 != null) {
                  if (a(var2, var3)) {
                     c(var3);
                     var2.setItemMeta(var3);
                  } else {
                     ad(var2);
                  }

                  var0.setItem(var1, var2);
               }
            }
         }
      }
   }

   private static DataComponentType d(Field var0) {
      try {
         return (DataComponentType)var0.get(null);
      } catch (IllegalAccessException var2) {
         throw new ExceptionInInitializerError(var2);
      }
   }

   private static boolean a(ItemStack var0, ItemMeta var1) {
      if (!var0.getType().name().endsWith("_STAINED_GLASS_PANE")) {
         return false;
      } else {
         String var2 = var1.hasDisplayName() ? var1.getDisplayName() : "";
         boolean var3 = var2 == null || var2.trim().isEmpty();
         boolean var4 = !var1.hasLore() || var1.getLore() == null || var1.getLore().isEmpty();
         return var3 && var4;
      }
   }
}
