package com.sheldera.nexusnpc.api.gui;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryType;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE})
public @interface Menu {
   int[] mk() default {3, 3};

   ClickType[] ml() default {};

   String mm() default "";

   InventoryType mn() default InventoryType.CHEST;
}
