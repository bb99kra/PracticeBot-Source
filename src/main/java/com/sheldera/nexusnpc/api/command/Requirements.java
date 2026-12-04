package com.sheldera.nexusnpc.api.command;

import com.sheldera.nexusnpc.api.trait.Trait;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.bukkit.entity.EntityType;

@Retention(RetentionPolicy.RUNTIME)
public @interface Requirements {
   EntityType[] kM() default {EntityType.UNKNOWN};

   EntityType[] kN() default {EntityType.UNKNOWN};

   boolean kO() default false;

   boolean kP() default false;

   boolean kQ() default false;

   Class<? extends Trait>[] kR() default {};

   EntityType[] kS() default {EntityType.UNKNOWN};
}
