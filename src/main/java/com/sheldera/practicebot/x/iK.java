/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.Player
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.practicebot.x.iI;
import com.sheldera.practicebot.x.iN;
import com.sheldera.practicebot.x.lc;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class iK
extends iN {
    private Vector3d boL;

    @Override
    public iI qr() {
        return new iK();
    }

    @Override
    protected NPC a(NPC nPC, String string, Vector3d vector3d) {
        this.boL = new Vector3d((Vector3dc)vector3d);
        return this.qy().a(EntityType.INTERACTION, string);
    }

    @Override
    public void e(NPC nPC, Player player) {
        if (this.boL == null || this.boT == null) {
            return;
        }
        lc.positionInteractionText(player, this.boT.jw(), nPC.jw(), this.boL.y);
    }

    @Override
    public void a(NPC nPC, Vector3d vector3d) {
        this.boL = new Vector3d((Vector3dc)vector3d);
        if (this.boT.jw().getVehicle() == null) {
            lc.mount(nPC.jw(), this.boT.jw());
        }
    }
}

