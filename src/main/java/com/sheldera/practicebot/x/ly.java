/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sheldera.nexusnpc.nms.v1_21_R7.entity.MobEntityController
 *  net.minecraft.world.entity.EntityTypes
 *  org.bukkit.entity.Slime
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.nms.v1_21_R7.entity.MobEntityController;
import com.sheldera.practicebot.x.lz;
import net.minecraft.world.entity.EntityTypes;
import org.bukkit.entity.Slime;

public class ly
extends MobEntityController {
    public ly() {
        super(lz.class, EntityTypes.bp);
    }

    public Slime getBukkitEntity() {
        return (Slime)super.getBukkitEntity();
    }
}

