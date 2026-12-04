/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.EntityType
 *  org.bukkit.event.player.PlayerTeleportEvent$TeleportCause
 *  org.joml.Vector3d
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.core.trait.ArmorStandTrait;
import com.sheldera.practicebot.x.iI;
import com.sheldera.practicebot.x.iN;
import com.sheldera.practicebot.x.lc;
import org.bukkit.entity.EntityType;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.joml.Vector3d;

public class iF
extends iN {
    @Override
    public iI qr() {
        return new iF();
    }

    @Override
    protected NPC a(NPC nPC, String string, Vector3d vector3d) {
        NPC nPC2 = this.qy().a(EntityType.ARMOR_STAND, string);
        nPC2.l(ArmorStandTrait.class).setAsHelperEntityWithName(nPC);
        return nPC2;
    }

    @Override
    protected void a(NPC nPC, Vector3d vector3d) {
        SpigotUtil.b(this.boT.jw(), nPC.jw().getLocation().clone().add(vector3d.x, vector3d.y + lc.p(nPC.jw()), vector3d.z), PlayerTeleportEvent.TeleportCause.PLUGIN);
    }
}

