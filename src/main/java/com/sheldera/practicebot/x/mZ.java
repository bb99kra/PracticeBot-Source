/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sheldera.nexusnpc.nms.v26_2_R1.entity.MobEntityController
 *  net.minecraft.world.entity.EntityTypes
 *  org.bukkit.entity.Slime
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.nms.v26_2_R1.entity.MobEntityController;
import com.sheldera.practicebot.x.na;
import net.minecraft.world.entity.EntityTypes;
import org.bukkit.entity.Slime;

public class mZ
extends MobEntityController {
    public mZ() {
        super(na.class, EntityTypes.SLIME);
    }

    public Slime getBukkitEntity() {
        return (Slime)super.getBukkitEntity();
    }
}

