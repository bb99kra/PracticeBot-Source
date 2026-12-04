package com.sheldera.nexusnpc.api.gui;

import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.bukkit.event.inventory.InventoryAction;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.METHOD})
@Repeatable(ClickHandlers.class)
public @interface ClickHandler {
   InventoryAction[] lW() default {};

   int[] lX();
}
