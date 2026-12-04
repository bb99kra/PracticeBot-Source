/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.ArmorStand
 *  org.bukkit.util.EulerAngle
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.core.trait.ClickRedirectTrait;
import com.sheldera.practicebot.x.nL;
import org.bukkit.entity.ArmorStand;
import org.bukkit.util.EulerAngle;

@TraitName(value="armorstandtrait")
public class ArmorStandTrait
extends Trait {
    @Persist
    private EulerAngle body;
    @Persist
    private boolean gravity = true;
    @Persist
    private boolean hasarms = true;
    @Persist
    private boolean hasbaseplate = true;
    @Persist
    private EulerAngle head;
    @Persist
    private EulerAngle leftArm;
    @Persist
    private EulerAngle leftLeg;
    @Persist
    private boolean marker;
    @Persist
    private EulerAngle rightArm;
    @Persist
    private EulerAngle rightLeg;
    @Persist
    private boolean small;
    @Persist
    private boolean visible = true;
    private static final /* synthetic */ String $e$0;

    public ArmorStandTrait() {
        super($e$0);
    }

    public boolean getGravity() {
        return this.gravity;
    }

    public boolean getHasArms() {
        return this.hasarms;
    }

    public boolean getHasBaseplate() {
        return this.hasbaseplate;
    }

    public boolean isMarker() {
        return this.marker;
    }

    public boolean isSmall() {
        return this.small;
    }

    public boolean isVisible() {
        return this.visible;
    }

    @Override
    public void onPreSpawn() {
        this.onSpawn();
    }

    @Override
    public void onSpawn() {
        if (!(this.npc.jw() instanceof ArmorStand)) {
            return;
        }
        ArmorStand armorStand = (ArmorStand)this.npc.jw();
        if (this.leftArm != null) {
            armorStand.setLeftArmPose(this.leftArm);
        }
        if (this.leftLeg != null) {
            armorStand.setLeftLegPose(this.leftLeg);
        }
        if (this.rightArm != null) {
            armorStand.setRightArmPose(this.rightArm);
        }
        if (this.rightLeg != null) {
            armorStand.setRightLegPose(this.rightLeg);
        }
        if (this.body != null) {
            armorStand.setBodyPose(this.body);
        }
        if (this.head != null) {
            armorStand.setHeadPose(this.head);
        }
        armorStand.setVisible(this.visible);
        armorStand.setGravity(this.gravity);
        armorStand.setArms(this.hasarms);
        armorStand.setBasePlate(this.hasbaseplate);
        armorStand.setSmall(this.small);
        armorStand.setMarker(this.marker);
    }

    @Override
    public void run() {
        if (!(this.npc.jw() instanceof ArmorStand)) {
            return;
        }
        ArmorStand armorStand = (ArmorStand)this.npc.jw();
        this.body = armorStand.getBodyPose();
        this.leftArm = armorStand.getLeftArmPose();
        this.leftLeg = armorStand.getLeftLegPose();
        this.rightArm = armorStand.getRightArmPose();
        this.rightLeg = armorStand.getRightLegPose();
        this.head = armorStand.getHeadPose();
        armorStand.setVisible(this.visible);
        armorStand.setGravity(this.gravity);
        armorStand.setArms(this.hasarms);
        armorStand.setBasePlate(this.hasbaseplate);
        armorStand.setSmall(this.small);
        armorStand.setMarker(this.marker);
    }

    public void setAsHelperEntity(NPC nPC) {
        this.npc.a(new ClickRedirectTrait(nPC));
        this.setAsPointEntity();
    }

    public void setAsHelperEntityWithName(NPC nPC) {
        this.npc.a(new ClickRedirectTrait(nPC));
        this.setAsPointEntityWithName();
    }

    public void setAsPointEntity() {
        this.setGravity(false);
        this.setHasArms(false);
        this.setHasBaseplate(false);
        this.setSmall(true);
        this.setMarker(true);
        this.setVisible(false);
        this.npc.ac(true);
        this.npc.mU().b(NPC$Metadata.NAMEPLATE_VISIBLE, (Object)false);
    }

    public void setAsPointEntityWithName() {
        this.setAsPointEntity();
        this.npc.mU().b(NPC$Metadata.NAMEPLATE_VISIBLE, (Object)true);
    }

    public void setGravity(boolean bl2) {
        this.gravity = bl2;
    }

    public void setHasArms(boolean bl2) {
        this.hasarms = bl2;
    }

    public void setHasBaseplate(boolean bl2) {
        this.hasbaseplate = bl2;
    }

    public void setMarker(boolean bl2) {
        this.marker = bl2;
    }

    public void setSmall(boolean bl2) {
        this.small = bl2;
    }

    public void setVisible(boolean bl2) {
        this.visible = bl2;
    }

    static {
        $e$0 = nL.h("o0/kS7knkP/c2rfQ+ZT9", -2116691914);
    }
}

