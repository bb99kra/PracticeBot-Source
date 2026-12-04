/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sheldera.nexusnpc.nms.v26_1_R1.entity.MobEntityController
 *  net.minecraft.world.entity.EntityType
 *  org.bukkit.entity.Slime
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.nms.v26_1_R1.entity.MobEntityController;
import com.sheldera.practicebot.x.mm;
import net.minecraft.world.entity.EntityType;
import org.bukkit.entity.Slime;

public class ml
extends MobEntityController {
    public ml() {
        super(mm.class, EntityType.SLIME);
    }

    public Slime getBukkitEntity() {
        return (Slime)super.getBukkitEntity();
    }
}

