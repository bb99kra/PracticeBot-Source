/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Color
 *  org.bukkit.Particle
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.AreaEffectCloud
 *  org.bukkit.entity.EntityType
 *  org.bukkit.potion.PotionType
 */
package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Flag;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.nL;
import org.bukkit.Color;
import org.bukkit.Particle;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.AreaEffectCloud;
import org.bukkit.entity.EntityType;
import org.bukkit.potion.PotionType;

@TraitName(value="areaeffectcloudtrait")
public class AreaEffectCloudTrait
extends Trait {
    @Persist
    private Color color;
    @Persist
    private Integer duration;
    @Persist
    private Particle particle;
    @Persist
    private Float radius;
    @Persist
    private Float radiusPerTick;
    @Persist
    private PotionType type;
    private static final /* synthetic */ String $e$0;

    public AreaEffectCloudTrait() {
        super($e$0);
    }

    public AreaEffectCloudTrait clone() {
        AreaEffectCloudTrait areaEffectCloudTrait = new AreaEffectCloudTrait();
        areaEffectCloudTrait.color = this.color;
        areaEffectCloudTrait.duration = this.duration;
        areaEffectCloudTrait.particle = this.particle;
        areaEffectCloudTrait.radius = this.radius;
        areaEffectCloudTrait.type = this.type;
        return areaEffectCloudTrait;
    }

    @Override
    public void onSpawn() {
        if (!(this.npc.getCosmeticEntity() instanceof AreaEffectCloud)) {
            return;
        }
        AreaEffectCloud areaEffectCloud = (AreaEffectCloud)this.npc.getCosmeticEntity();
        if (this.color != null) {
            areaEffectCloud.setColor(this.color);
        }
        if (this.radius != null) {
            areaEffectCloud.setRadius(this.radius.floatValue());
        }
        if (this.radiusPerTick != null) {
            areaEffectCloud.setRadius(this.radiusPerTick.floatValue());
        }
        if (this.duration != null) {
            areaEffectCloud.setDuration(this.duration.intValue());
        }
        if (this.particle != null) {
            areaEffectCloud.setParticle(this.particle);
        }
        if (this.type != null) {
            areaEffectCloud.setBasePotionType(this.type);
        }
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public void setDuration(Integer n2) {
        this.duration = n2;
    }

    public void setParticle(Particle particle) {
        this.particle = particle;
    }

    public void setPotionType(PotionType potionType) {
        this.type = potionType;
    }

    public void setRadius(Float f2) {
        this.radius = f2;
    }

    public void setRadiusPerTick(Float f2) {
        this.radiusPerTick = f2;
    }

    @Command(km={"npc"}, kv="areaeffectcloud --color [color] --duration [duration] --radius [radius] --radius_per_tick [radius] --particle [particle]", kn="", ks={"areaeffectcloud"}, kr=1, kq=1, fO="nexusnpc.npc.areaeffectcloud")
    @Requirements(kQ=true, kP=true, kM={EntityType.AREA_EFFECT_CLOUD})
    public static void areaeffectcloud(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"duration"}) Integer n2, @Flag(kL={"radius"}) Float f2, @Flag(kL={"radius_per_tick"}) Float f3, @Flag(kL={"color"}) Color color, @Flag(kL={"potiontype"}) PotionType potionType, @Flag(kL={"particle"}) Particle particle) {
        AreaEffectCloudTrait areaEffectCloudTrait = nPC.l(AreaEffectCloudTrait.class);
        String string = "";
        if (f2 != null) {
            areaEffectCloudTrait.setRadius(f2);
        }
        if (f3 != null) {
            areaEffectCloudTrait.setRadiusPerTick(f3);
        }
        if (n2 != null) {
            areaEffectCloudTrait.setDuration(n2);
        }
        if (color != null) {
            areaEffectCloudTrait.setColor(color);
        }
        if (potionType != null) {
            areaEffectCloudTrait.setPotionType(potionType);
        }
        if (particle != null) {
            areaEffectCloudTrait.setParticle(particle);
        }
        areaEffectCloudTrait.onSpawn();
        if (!string.isEmpty()) {
            Messaging.a(commandSender, string.trim());
        }
    }

    static {
        $e$0 = nL.h("hXW92IFAJHVNheeu98k1DSGoQpY=", 1923807894);
    }
}

