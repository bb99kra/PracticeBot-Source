/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Registry
 *  org.bukkit.attribute.Attribute
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.TextDisplay
 *  org.bukkit.util.Transformation
 *  org.joml.Vector3d
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.iI;
import com.sheldera.practicebot.x.iP;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import org.bukkit.Registry;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.TextDisplay;
import org.bukkit.util.Transformation;
import org.joml.Vector3d;

public class iQ
extends iP {
    private static final /* synthetic */ String bpc;
    private static final /* synthetic */ String bpd;

    @Override
    public iI qr() {
        iQ iQ2 = new iQ();
        iQ2.dt = this.dt.clone();
        iQ2.tdt = this.tdt.clone();
        return iQ2;
    }

    @Override
    public void a(NPC nPC, Vector3d vector3d) {
        Transformation transformation;
        TextDisplay textDisplay = (TextDisplay)this.boT.jw();
        if (SpigotUtil.oE()[1] >= 21 && nPC.jw() instanceof LivingEntity) {
            Float f2;
            transformation = ((LivingEntity)nPC.jw()).getAttribute((Attribute)SpigotUtil.a(Registry.ATTRIBUTE, bpc, bpd));
            Float f3 = f2 = transformation == null ? null : Float.valueOf((float)transformation.getValue());
            if (transformation != null && (double)textDisplay.getTransformation().getScale().distance(f2.floatValue(), f2.floatValue(), f2.floatValue()) > 0.01) {
                Transformation transformation2 = textDisplay.getTransformation();
                transformation2.getScale().set(transformation.getValue());
                textDisplay.setTransformation(transformation2);
            }
        }
        transformation = textDisplay.getTransformation();
        transformation.getTranslation().y = (float)vector3d.y + 0.2f;
        textDisplay.setTransformation(transformation);
        if (this.boT.jw().getVehicle() == null) {
            lc.mount(nPC.jw(), this.boT.jw());
        }
    }

    static {
        bpc = nL.h("5TNbSBJq+WBcc4t6hA==", 1291195830);
        bpd = nL.h("V9j8SuM=", -463004534);
    }
}

