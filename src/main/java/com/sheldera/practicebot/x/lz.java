/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPosition
 *  net.minecraft.server.level.EntityPlayer
 *  net.minecraft.sounds.SoundEffect
 *  net.minecraft.tags.TagKey
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityInsentient
 *  net.minecraft.world.entity.EntityLiving
 *  net.minecraft.world.entity.EntityTypes
 *  net.minecraft.world.entity.ai.control.ControllerMove
 *  net.minecraft.world.entity.monster.EntitySlime
 *  net.minecraft.world.entity.player.EntityHuman
 *  net.minecraft.world.entity.vehicle.boat.AbstractBoat
 *  net.minecraft.world.entity.vehicle.minecart.EntityMinecartAbstract
 *  net.minecraft.world.level.World
 *  net.minecraft.world.level.block.state.IBlockData
 *  net.minecraft.world.level.material.EnumPistonReaction
 *  net.minecraft.world.level.material.FluidType
 *  net.minecraft.world.level.portal.TeleportTransition
 *  net.minecraft.world.level.storage.ValueOutput
 *  net.minecraft.world.phys.AxisAlignedBB
 *  net.minecraft.world.phys.Vec3D
 *  org.bukkit.craftbukkit.v1_21_R7.entity.CraftEntity
 *  org.bukkit.entity.Entity
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.nms.v1_21_R7.util.NMSImpl;
import com.sheldera.practicebot.x.he;
import com.sheldera.practicebot.x.hz;
import com.sheldera.practicebot.x.lA;
import com.sheldera.practicebot.x.lI;
import com.sheldera.practicebot.x.lU;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lp;
import net.minecraft.core.BlockPosition;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.sounds.SoundEffect;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.ai.control.ControllerMove;
import net.minecraft.world.entity.monster.EntitySlime;
import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.entity.vehicle.minecart.EntityMinecartAbstract;
import net.minecraft.world.level.World;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.level.material.EnumPistonReaction;
import net.minecraft.world.level.material.FluidType;
import net.minecraft.world.level.portal.TeleportTransition;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AxisAlignedBB;
import net.minecraft.world.phys.Vec3D;
import org.bukkit.craftbukkit.v1_21_R7.entity.CraftEntity;
import org.bukkit.entity.Entity;

public class lz
extends EntitySlime
implements hz {
    private final he bOs;
    private ControllerMove bOt;

    public lz(EntityTypes<? extends EntitySlime> entityTypes, World world) {
        this(entityTypes, world, null);
    }

    public lz(EntityTypes<? extends EntitySlime> entityTypes, World world, NPC nPC) {
        super(entityTypes, world);
        this.bOs = (he)nPC;
        if (nPC != null) {
            this.a(3, true);
            this.bOt = this.cp;
            this.cp = new lI((EntityLiving)this);
        }
    }

    public boolean a(EntityPlayer entityPlayer) {
        return lc.a((NPC)this.bOs, () -> super.a(entityPlayer));
    }

    protected boolean p(net.minecraft.world.entity.Entity entity) {
        if (this.bOs != null && (entity instanceof AbstractBoat || entity instanceof EntityMinecartAbstract)) {
            return !this.bOs.nt();
        }
        return super.p(entity);
    }

    public boolean a(double d2, float f2, DamageSource damageSource) {
        if (this.bOs == null || !this.bOs.ns()) {
            return super.a(d2, f2, damageSource);
        }
        return false;
    }

    public void dW() {
        if (this.bOs == null) {
            super.dW();
        }
    }

    protected void a(double d2, boolean bl2, IBlockData iBlockData, BlockPosition blockPosition) {
        if (this.bOs == null || !this.bOs.ns()) {
            super.a(d2, bl2, iBlockData, blockPosition);
        }
    }

    protected SoundEffect W() {
        return NMSImpl.getSoundEffect(this.bOs, super.W(), NPC$Metadata.AMBIENT_SOUND);
    }

    public CraftEntity getBukkitEntity() {
        if (this.bOs != null && !(super.getBukkitEntity() instanceof hz)) {
            NMSImpl.setBukkitEntity((net.minecraft.world.entity.Entity)this, (CraftEntity)new lA(this));
        }
        return super.getBukkitEntity();
    }

    protected SoundEffect fd() {
        return NMSImpl.getSoundEffect(this.bOs, super.fd(), NPC$Metadata.DEATH_SOUND);
    }

    protected SoundEffect h(DamageSource damageSource) {
        return NMSImpl.getSoundEffect(this.bOs, super.h(damageSource), NPC$Metadata.HURT_SOUND);
    }

    public float fF() {
        return lc.a((NPC)this.bOs, super.fF());
    }

    public int cW() {
        return lc.c(this.bOs, super.cW());
    }

    @Override
    public NPC getNPC() {
        return this.bOs;
    }

    public EnumPistonReaction n_() {
        return lp.c0(this.bOs) ? EnumPistonReaction.d : super.n_();
    }

    public boolean S_() {
        return NMSImpl.isLeashed(this.bOs, () -> super.S_(), (EntityInsentient)this);
    }

    public boolean bY() {
        return this.bOs == null ? super.bY() : this.bOs.mU().a(NPC$Metadata.COLLIDABLE, !this.bOs.nt()).booleanValue();
    }

    public void o(double d2, double d3, double d4) {
        lc.a(this.bOs, (float)d2, d3, d4, nPCKnockbackEvent -> super.o((double)((float)nPCKnockbackEvent.getStrength()), nPCKnockbackEvent.lp().getX(), nPCKnockbackEvent.lp().getZ()));
    }

    protected AxisAlignedBB c(Vec3D vec3D) {
        return lU.makeBB(this.bOs, super.c(vec3D));
    }

    public boolean fl() {
        if (this.bOs == null || !this.bOs.ns()) {
            return super.fl();
        }
        return false;
    }

    public void a_(EntityHuman entityHuman) {
        if (this.bOs == null) {
            super.a_(entityHuman);
        }
    }

    public void h(net.minecraft.world.entity.Entity entity) {
        super.h(entity);
        if (this.bOs != null) {
            lp.d(this.bOs, (Entity)entity.getBukkitEntity());
        }
    }

    public void j_() {
        if (this.bOs == null) {
            super.j_();
        } else {
            NMSImpl.setSize((net.minecraft.world.entity.Entity)this, this.ay);
        }
    }

    public boolean c(ValueOutput valueOutput) {
        return this.bOs == null ? super.c(valueOutput) : false;
    }

    public net.minecraft.world.entity.Entity b(TeleportTransition teleportTransition) {
        if (this.bOs == null || teleportTransition.b().aq().equals(this.ao().aq())) {
            return super.b(teleportTransition);
        }
        return NMSImpl.teleportAcrossWorld((net.minecraft.world.entity.Entity)this, teleportTransition);
    }

    public void g() {
        super.g();
        if (this.bOs != null) {
            NMSImpl.updateMinecraftAIState(this.bOs, (EntityInsentient)this);
            if (this.bOs.ny() && this.cp != this.bOt) {
                this.cp = this.bOt;
            }
            if (!this.bOs.ny() && this.cp == this.bOt) {
                this.cp = new lI((EntityLiving)this);
            }
            this.bOs.update();
        }
    }

    public void m(Vec3D vec3D) {
        if (this.bOs == null || !this.bOs.ns()) {
            super.m(vec3D);
        } else {
            NMSImpl.moveLogic((EntityLiving)this, vec3D);
        }
    }

    public boolean a(TagKey<FluidType> tagKey, double d2) {
        if (this.bOs == null) {
            return super.a(tagKey, d2);
        }
        Vec3D vec3D = this.dN().b(0.0, 0.0, 0.0);
        boolean bl2 = super.a(tagKey, d2);
        if (!this.bOs.nu()) {
            this.k(vec3D);
        }
        return bl2;
    }
}

