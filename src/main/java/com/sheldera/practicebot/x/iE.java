/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Material
 *  org.bukkit.Particle
 *  org.bukkit.entity.AreaEffectCloud
 *  org.bukkit.entity.EntityType
 *  org.bukkit.event.player.PlayerTeleportEvent$TeleportCause
 *  org.joml.Vector3d
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.core.trait.versioned.AreaEffectCloudTrait;
import com.sheldera.practicebot.x.iI;
import com.sheldera.practicebot.x.iN;
import com.sheldera.practicebot.x.lc;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.entity.AreaEffectCloud;
import org.bukkit.entity.EntityType;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.joml.Vector3d;

public class iE
extends iN {
    private boolean boD;
    @Persist(value="", nG=true)
    AreaEffectCloudTrait trait = new AreaEffectCloudTrait();

    @Override
    public iI qr() {
        iE iE2 = new iE();
        iE2.trait = this.trait.clone();
        return iE2;
    }

    @Override
    protected NPC a(NPC nPC, String string, Vector3d vector3d) {
        NPC nPC2 = this.qy().a(EntityType.AREA_EFFECT_CLOUD, string);
        nPC2.a(this.trait.clone());
        this.boD = false;
        return nPC2;
    }

    @Override
    protected void a(NPC nPC, Vector3d vector3d) {
        AreaEffectCloud areaEffectCloud = (AreaEffectCloud)this.boT.jw();
        if (!this.boD) {
            areaEffectCloud.setRadius(0.0f);
            areaEffectCloud.setParticle(Particle.BLOCK_MARKER, (Object)Bukkit.createBlockData((Material)Material.AIR));
            this.boD = true;
        }
        SpigotUtil.b(this.boT.jw(), nPC.jw().getLocation().clone().add(vector3d.x, vector3d.y + lc.p(nPC.jw()) - 0.5, vector3d.z), PlayerTeleportEvent.TeleportCause.PLUGIN);
    }
}

