/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.EventHandler
 */
package com.sheldera.nexusnpc.api.trait;

import com.sheldera.nexusnpc.api.trait.TraitEventHandler$NPCEventExtractor;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.bukkit.event.EventHandler;

@Retention(value=RetentionPolicy.RUNTIME)
@Target(value={ElementType.METHOD})
public @interface TraitEventHandler {
    public Class<? extends TraitEventHandler$NPCEventExtractor> nN() default TraitEventHandler$NPCEventExtractor.class;

    public EventHandler nO() default @EventHandler;
}

