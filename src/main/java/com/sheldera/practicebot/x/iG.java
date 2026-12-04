/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.EntityType
 *  org.joml.Vector3d
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.core.trait.ArmorStandTrait;
import com.sheldera.practicebot.x.iI;
import com.sheldera.practicebot.x.iN;
import com.sheldera.practicebot.x.lc;
import org.bukkit.entity.EntityType;
import org.joml.Vector3d;

public class iG
extends iN {
    @Override
    public iI qr() {
        return new iG();
    }

    @Override
    protected NPC a(NPC nPC, String string, Vector3d vector3d) {
        NPC nPC2 = this.qy().a(EntityType.ARMOR_STAND, string);
        nPC2.l(ArmorStandTrait.class).setAsHelperEntityWithName(nPC);
        return nPC2;
    }

    @Override
    protected void a(NPC nPC, Vector3d vector3d) {
        if (this.boT.jw().getVehicle() == null) {
            lc.mount(nPC.jw(), this.boT.jw());
        }
    }
}

