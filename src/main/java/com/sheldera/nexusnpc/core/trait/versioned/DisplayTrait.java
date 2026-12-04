/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Display
 *  org.bukkit.entity.Display$Billboard
 *  org.bukkit.entity.Display$Brightness
 *  org.bukkit.entity.EntityType
 *  org.bukkit.util.Transformation
 *  org.joml.Quaternionf
 *  org.joml.Quaternionfc
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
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
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Display;
import org.bukkit.entity.EntityType;
import org.bukkit.util.Transformation;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3f;
import org.joml.Vector3fc;

@TraitName(value="displaytrait")
public class DisplayTrait
extends Trait
implements Cloneable {
    @Persist
    private Display.Billboard billboard;
    @Persist
    private Integer blockLight;
    @Persist
    private Float height;
    @Persist
    private Integer interpolationDelay;
    @Persist
    private Integer interpolationDuration;
    @Persist
    private Quaternionf leftRotation;
    @Persist
    private Vector3f offset;
    @Persist
    private Quaternionf rightRotation;
    @Persist
    private Vector3f scale;
    @Persist
    private Float shadowRadius;
    @Persist
    private Float shadowStrength;
    @Persist
    private Integer skyLight;
    @Persist
    private Float viewRange;
    @Persist
    private Float width;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;

    public DisplayTrait() {
        super($e$0);
    }

    public DisplayTrait clone() {
        DisplayTrait displayTrait = new DisplayTrait();
        displayTrait.billboard = this.billboard;
        displayTrait.blockLight = this.blockLight;
        displayTrait.height = this.height;
        displayTrait.interpolationDelay = this.interpolationDelay;
        displayTrait.interpolationDuration = this.interpolationDuration;
        displayTrait.leftRotation = this.leftRotation == null ? null : new Quaternionf((Quaternionfc)this.leftRotation);
        displayTrait.rightRotation = this.rightRotation == null ? null : new Quaternionf((Quaternionfc)this.rightRotation);
        displayTrait.offset = this.offset == null ? null : new Vector3f((Vector3fc)this.offset);
        displayTrait.scale = this.scale == null ? null : new Vector3f((Vector3fc)this.scale);
        displayTrait.shadowRadius = this.shadowRadius;
        displayTrait.shadowStrength = this.shadowStrength;
        displayTrait.skyLight = this.skyLight;
        displayTrait.viewRange = this.viewRange;
        displayTrait.width = this.width;
        return displayTrait;
    }

    public Display.Billboard getBillboard() {
        return this.billboard;
    }

    @Override
    public void onSpawn() {
        if (!(this.npc.getCosmeticEntity() instanceof Display)) {
            return;
        }
        Display display = (Display)this.npc.getCosmeticEntity();
        if (this.billboard != null) {
            display.setBillboard(this.billboard);
        }
        if (this.blockLight != null && this.skyLight != null) {
            display.setBrightness(new Display.Brightness(this.blockLight.intValue(), this.skyLight.intValue()));
        }
        if (this.interpolationDelay != null) {
            display.setInterpolationDelay(this.interpolationDelay.intValue());
        }
        if (this.interpolationDuration != null) {
            display.setInterpolationDuration(this.interpolationDuration.intValue());
        }
        if (this.height != null) {
            display.setDisplayHeight(this.height.floatValue());
        }
        if (this.width != null) {
            display.setDisplayWidth(this.width.floatValue());
        }
        Transformation transformation = display.getTransformation();
        if (this.scale != null) {
            transformation.getScale().set((Vector3fc)this.scale);
        }
        if (this.offset != null) {
            transformation.getTranslation().set((Vector3fc)this.offset);
        }
        if (this.leftRotation != null) {
            transformation.getLeftRotation().set((Quaternionfc)this.leftRotation);
        }
        if (this.rightRotation != null) {
            transformation.getRightRotation().set((Quaternionfc)this.rightRotation);
        }
        display.setTransformation(transformation);
        if (this.viewRange != null) {
            display.setViewRange(this.viewRange.floatValue());
        }
        if (this.shadowRadius != null) {
            display.setShadowRadius(this.shadowRadius.floatValue());
        }
        if (this.shadowStrength != null) {
            display.setShadowStrength(this.shadowStrength.floatValue());
        }
    }

    public void setBillboard(Display.Billboard billboard) {
        this.billboard = billboard;
    }

    public void setBrightness(Display.Brightness brightness) {
        this.blockLight = brightness.getBlockLight();
        this.skyLight = brightness.getSkyLight();
    }

    public void setHeight(Float f2) {
        this.height = f2;
    }

    public void setInterpolationDelay(Integer n2) {
        this.interpolationDelay = n2;
    }

    public void setInterpolationDuration(Integer n2) {
        this.interpolationDuration = n2;
    }

    public void setOffset(Vector3f vector3f) {
        this.offset = vector3f;
    }

    public void setScale(Vector3f vector3f) {
        this.scale = vector3f;
    }

    public void setShadowRadius(Float f2) {
        this.shadowRadius = f2;
    }

    public void setShadowStrength(Float f2) {
        this.shadowStrength = f2;
    }

    public void setViewRange(Float f2) {
        this.viewRange = f2;
    }

    public void setWidth(Float f2) {
        this.width = f2;
    }

    @Command(km={"npc"}, kv="display --billboard [billboard] --brightness [blockLight,skyLight] --interpolationdelay [delay] --interpolationduration [duration] --height [height] --width [width] --scale [x,y,z] --viewrange [range] --leftrotation [x,y,z,w] --rightrotation [x,y,z,w] --offset [x,y,z]", kn="", ks={"display"}, kr=1, kq=1, fO="nexusnpc.npc.display")
    @Requirements(kQ=true, kP=true, kM={EntityType.ITEM_DISPLAY, EntityType.TEXT_DISPLAY, EntityType.BLOCK_DISPLAY})
    public static void display(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"billboard"}) Display.Billboard billboard, @Flag(kL={"left_rotation"}) Quaternionf quaternionf, @Flag(kL={"right_rotation"}) Quaternionf quaternionf2, @Flag(kL={"scale"}) Vector3f vector3f, @Flag(kL={"offset"}) Vector3f vector3f2, @Flag(kL={"view_range"}) Float f2, @Flag(kL={"brightness"}) String string, @Flag(kL={"interpolation_delay"}) Integer n2, @Flag(kL={"interpolation_duration"}) Integer n3, @Flag(kL={"height"}) Float f3, @Flag(kL={"shadow_radius"}) Float f4, @Flag(kL={"shadow_strength"}) Float f5, @Flag(kL={"width"}) Float f6) {
        DisplayTrait displayTrait = nPC.l(DisplayTrait.class);
        String string2 = "";
        if (billboard != null) {
            displayTrait.setBillboard(billboard);
        }
        if (string != null) {
            displayTrait.setBrightness(new Display.Brightness(Integer.parseInt(string.split($e$1)[0]), Integer.parseInt(string.split($e$1)[1])));
        }
        if (vector3f2 != null) {
            displayTrait.setOffset(vector3f2);
        }
        if (n2 != null) {
            displayTrait.setInterpolationDelay(n2);
        }
        if (n3 != null) {
            displayTrait.setInterpolationDuration(n3);
        }
        if (f5 != null) {
            displayTrait.setShadowStrength(f5);
        }
        if (f4 != null) {
            displayTrait.setShadowRadius(f4);
        }
        if (f6 != null) {
            displayTrait.setWidth(f6);
        }
        if (f3 != null) {
            displayTrait.setHeight(f3);
        }
        if (f2 != null) {
            displayTrait.setViewRange(f2);
        }
        if (vector3f != null) {
            displayTrait.setScale(vector3f);
        }
        if (nPC.nv()) {
            displayTrait.onSpawn();
        }
        if (!string2.isEmpty()) {
            Messaging.a(commandSender, string2.trim());
        }
    }

    static {
        $e$0 = nL.h("yMeweHF1ENlGK8RV", -1796875187);
        $e$1 = nL.h("wQ==", 1431639681);
    }
}

