package com.sheldera.nexusnpc.api.gui;

import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.bukkit.event.inventory.ClickType;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.CONSTRUCTOR, ElementType.METHOD})
@Repeatable(MenuTransitions.class)
public @interface MenuTransition {
   ClickType[] ml() default {};

   char mz() default '0';

   int[] mB() default {0, 0};

   Class<? extends InventoryMenuPage> mC();
}
