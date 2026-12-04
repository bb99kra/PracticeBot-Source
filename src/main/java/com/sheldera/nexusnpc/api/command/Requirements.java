/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.EntityType
 */
package com.sheldera.nexusnpc.api.command;

import com.sheldera.nexusnpc.api.trait.Trait;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.bukkit.entity.EntityType;

@Retention(value=RetentionPolicy.RUNTIME)
public @interface Requirements {
    public EntityType[] kM() default {EntityType.UNKNOWN};

    public EntityType[] kN() default {EntityType.UNKNOWN};

    public boolean kO() default false;

    public boolean kP() default false;

    public boolean kQ() default false;

    public Class<? extends Trait>[] kR() default {};

    public EntityType[] kS() default {EntityType.UNKNOWN};
}

