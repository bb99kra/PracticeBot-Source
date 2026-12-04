package com.sheldera.nexusnpc.api.trait;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.bukkit.event.EventHandler;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.METHOD})
public @interface TraitEventHandler {
   Class<? extends TraitEventHandler$NPCEventExtractor> nN() default TraitEventHandler$NPCEventExtractor.class;

   EventHandler nO() default @EventHandler;
}
