package com.sheldera.nexusnpc.api.gui;

import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.bukkit.Material;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.CONSTRUCTOR, ElementType.METHOD})
@Repeatable(MenuSlots.class)
public @interface MenuSlot {
   int mv() default 1;

   String[] mw() default {};

   String mx() default "EMPTY";

   Material my() default Material.AIR;

   char mz() default '0';

   int[] lX() default {0, 0};

   String mm() default "EMPTY";
}
