/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Registry
 *  org.bukkit.attribute.Attribute
 *  org.bukkit.attribute.AttributeInstance
 *  org.bukkit.entity.Display$Billboard
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.TextDisplay
 *  org.bukkit.event.player.PlayerTeleportEvent$TeleportCause
 *  org.bukkit.util.Transformation
 *  org.joml.Vector3d
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.Placeholders;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.core.trait.versioned.DisplayTrait;
import com.sheldera.nexusnpc.core.trait.versioned.TextDisplayTrait;
import com.sheldera.practicebot.x.iI;
import com.sheldera.practicebot.x.iN;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import org.bukkit.Registry;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.Display;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.TextDisplay;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.util.Transformation;
import org.joml.Vector3d;

public class iP
extends iN {
    @Persist(value="", nG=true)
    DisplayTrait dt = new DisplayTrait();
    @Persist(value="", nG=true)
    TextDisplayTrait tdt = new TextDisplayTrait();
    private static final /* synthetic */ String bpa;
    private static final /* synthetic */ String bpb;

    public iP() {
        this.dt.setBillboard(Display.Billboard.CENTER);
        this.dt.setInterpolationDelay(0);
        this.dt.setInterpolationDuration(0);
        this.tdt.setSeeThrough(true);
    }

    @Override
    public iI qr() {
        iP iP2 = new iP();
        iP2.dt = this.dt.clone();
        iP2.tdt = this.tdt.clone();
        return iP2;
    }

    @Override
    protected NPC a(NPC nPC, String string, Vector3d vector3d) {
        NPC nPC2 = this.qy().a(EntityType.TEXT_DISPLAY, "");
        nPC2.mU().b(NPC$Metadata.NAMEPLATE_VISIBLE, (Object)false);
        nPC2.mU().b(NPC$Metadata.TEXT_DISPLAY_COMPONENT, Messaging.G(string));
        nPC2.a(this.dt.clone());
        nPC2.a(this.tdt.clone());
        return nPC2;
    }

    @Override
    protected void bv(NPC nPC) {
        this.dt = nPC.l(DisplayTrait.class).clone();
        this.tdt = nPC.l(TextDisplayTrait.class).clone();
    }

    @Override
    public void a(NPC nPC, Vector3d vector3d) {
        TextDisplay textDisplay = (TextDisplay)this.boT.jw();
        if (SpigotUtil.oE()[1] >= 21 && nPC.jw() instanceof LivingEntity) {
            Float f2;
            AttributeInstance attributeInstance = ((LivingEntity)nPC.jw()).getAttribute((Attribute)SpigotUtil.a(Registry.ATTRIBUTE, bpa, bpb));
            Float f3 = f2 = attributeInstance == null ? null : Float.valueOf((float)attributeInstance.getValue());
            if (attributeInstance != null && (double)textDisplay.getTransformation().getScale().distance(f2.floatValue(), f2.floatValue(), f2.floatValue()) > 0.01) {
                Transformation transformation = textDisplay.getTransformation();
                transformation.getScale().set(attributeInstance.getValue());
                textDisplay.setTransformation(transformation);
            }
        }
        SpigotUtil.b(this.boT.jw(), nPC.jw().getLocation().clone().add(vector3d.x, vector3d.y + lc.p(nPC.jw()) + (double)0.2f, vector3d.z), PlayerTeleportEvent.TeleportCause.PLUGIN);
    }

    @Override
    public void k(NPC nPC, String string) {
        this.text = string;
        if (this.boT == null) {
            return;
        }
        this.boT.mU().b(NPC$Metadata.TEXT_DISPLAY_COMPONENT, Messaging.G(Placeholders.a(this.text, null, nPC)));
    }

    static {
        bpa = nL.h("6iC72pM0NzscxzLvqg==", -932443245);
        bpb = nL.h("69BBB4g=", -2091453588);
    }
}

