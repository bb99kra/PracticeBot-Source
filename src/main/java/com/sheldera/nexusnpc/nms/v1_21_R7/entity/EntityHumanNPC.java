/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  net.minecraft.core.BlockPosition
 *  net.minecraft.core.BlockPosition$MutableBlockPosition
 *  net.minecraft.network.chat.ComponentContents
 *  net.minecraft.network.chat.IChatBaseComponent
 *  net.minecraft.network.chat.IChatMutableComponent
 *  net.minecraft.network.chat.contents.LiteralContents$a
 *  net.minecraft.network.protocol.EnumProtocolDirection
 *  net.minecraft.server.AdvancementDataPlayer
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.server.level.ClientInformation
 *  net.minecraft.server.level.EntityPlayer
 *  net.minecraft.server.level.PlayerInteractManager
 *  net.minecraft.server.level.WorldServer
 *  net.minecraft.server.network.CommonListenerCookie
 *  net.minecraft.sounds.SoundEffect
 *  net.minecraft.stats.ServerStatisticManager
 *  net.minecraft.tags.TagKey
 *  net.minecraft.tags.TagsFluid
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.entity.Avatar
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.Entity$RemovalReason
 *  net.minecraft.world.entity.EntityLiving
 *  net.minecraft.world.entity.EnumItemSlot
 *  net.minecraft.world.entity.player.EntityHuman
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.EnumGamemode
 *  net.minecraft.world.level.IBlockAccess
 *  net.minecraft.world.level.block.state.IBlockData
 *  net.minecraft.world.level.material.EnumPistonReaction
 *  net.minecraft.world.level.material.Fluid
 *  net.minecraft.world.level.material.FluidType
 *  net.minecraft.world.phys.AxisAlignedBB
 *  net.minecraft.world.phys.Vec3D
 *  org.bukkit.Bukkit
 *  org.bukkit.craftbukkit.v1_21_R7.entity.CraftEntity
 *  org.bukkit.craftbukkit.v1_21_R7.entity.CraftPlayer
 *  org.bukkit.entity.Entity
 *  org.bukkit.permissions.Permissible
 */
package com.sheldera.nexusnpc.nms.v1_21_R7.entity;

import com.mojang.authlib.GameProfile;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.npc.NPC$NPCUpdate;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.core.trait.EntityPoseTrait;
import com.sheldera.nexusnpc.core.trait.Gravity;
import com.sheldera.nexusnpc.nms.v1_21_R7.network.EmptyConnection;
import com.sheldera.nexusnpc.nms.v1_21_R7.util.NMSImpl;
import com.sheldera.practicebot.x.hS;
import com.sheldera.practicebot.x.hZ;
import com.sheldera.practicebot.x.he;
import com.sheldera.practicebot.x.hz;
import com.sheldera.practicebot.x.lC;
import com.sheldera.practicebot.x.lD;
import com.sheldera.practicebot.x.lG;
import com.sheldera.practicebot.x.lQ;
import com.sheldera.practicebot.x.lS;
import com.sheldera.practicebot.x.lT;
import com.sheldera.practicebot.x.lU;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.ln;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.lw;
import com.sheldera.practicebot.x.nL;
import java.io.IOException;
import java.lang.invoke.MethodHandle;
import java.util.Arrays;
import java.util.List;
import net.minecraft.core.BlockPosition;
import net.minecraft.network.chat.ComponentContents;
import net.minecraft.network.chat.IChatBaseComponent;
import net.minecraft.network.chat.IChatMutableComponent;
import net.minecraft.network.chat.contents.LiteralContents;
import net.minecraft.network.protocol.EnumProtocolDirection;
import net.minecraft.server.AdvancementDataPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ClientInformation;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.server.level.PlayerInteractManager;
import net.minecraft.server.level.WorldServer;
import net.minecraft.server.network.CommonListenerCookie;
import net.minecraft.sounds.SoundEffect;
import net.minecraft.stats.ServerStatisticManager;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.TagsFluid;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.EnumItemSlot;
import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.EnumGamemode;
import net.minecraft.world.level.IBlockAccess;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.level.material.EnumPistonReaction;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidType;
import net.minecraft.world.phys.AxisAlignedBB;
import net.minecraft.world.phys.Vec3D;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_21_R7.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_21_R7.entity.CraftPlayer;
import org.bukkit.entity.Entity;
import org.bukkit.permissions.Permissible;

public class EntityHumanNPC
extends EntityPlayer
implements hZ,
hz,
lT {
    private AdvancementDataPlayer bOb;
    private final lQ bOc;
    private int boj = 0;
    public final he bOd;
    private boolean bOe;
    private final hS bOf;
    private lG bOg;
    private boolean bOh;
    private final ItemStack[] bOi = new ItemStack[EnumItemSlot.values().length];
    private boolean bOj;
    private long bOk = Long.MIN_VALUE;
    private boolean bOl;
    private static final float bOm = 0.003f;
    private static final MethodHandle bOn;
    private static final /* synthetic */ String bOo;
    private static final /* synthetic */ String bOp;

    public EntityHumanNPC(MinecraftServer minecraftServer, WorldServer worldServer, GameProfile gameProfile, ClientInformation clientInformation, NPC nPC) {
        super(minecraftServer, worldServer, gameProfile, clientInformation);
        this.bOd = (he)nPC;
        if (nPC != null) {
            this.bOc = new lS((EntityLiving)this);
            this.bOf = new hS(this);
            try {
                bOn.invoke(this.h, EnumGamemode.a, null);
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
            this.a(minecraftServer, clientInformation);
        } else {
            this.bOc = null;
            this.bOf = null;
        }
    }

    @Override
    public void applyTexture(ln ln2) {
        NMSImpl.setProfile(this, ln2.ap(this.gameProfile()));
    }

    public boolean a(EntityPlayer entityPlayer) {
        return lc.a((NPC)this.bOd, () -> super.a(entityPlayer));
    }

    public boolean a(double d2, float f2, DamageSource damageSource) {
        if (this.bOd == null || !this.bOd.ns()) {
            return super.a(d2, f2, damageSource);
        }
        return false;
    }

    protected void a(double d2, boolean bl2, IBlockData iBlockData, BlockPosition blockPosition) {
        if (this.bOd == null || !this.bOd.ns()) {
            super.a(d2, bl2, iBlockData, blockPosition);
        }
    }

    public void a(DamageSource damageSource) {
        if (this.bJ) {
            return;
        }
        super.a(damageSource);
        NexusCoreAPI.in().a((Entity)this.getBukkitEntity(), () -> {
            this.A().p().a((net.minecraft.world.entity.Entity)this);
            this.A().a((EntityPlayer)this, Entity.RemovalReason.a);
        }, 20L);
    }

    public void h() {
        Trait trait;
        CraftPlayer craftPlayer;
        boolean bl2;
        if (!this.A().H(this.dK())) {
            return;
        }
        if (this.bOd == null) {
            super.h();
            return;
        }
        NMSImpl.callNPCMoveEvent(this.bOd, (net.minecraft.world.entity.Entity)this);
        super.aJ();
        this.gD();
        this.bF();
        boolean bl3 = bl2 = this.bOd.jn().isNavigating() || this.bOc.getMoveControl().b();
        if (!bl2) {
            craftPlayer = this.getBukkitEntity();
            trait = this.bOd.n(Gravity.class);
            if (craftPlayer != null && (trait == null || ((Gravity)trait).hasGravity()) && lp.w(craftPlayer.getLocation()) && (!this.bOd.nt() || SpigotUtil.a(this.dR(), craftPlayer.getWorld()))) {
                this.a_(Vec3D.c);
            }
        }
        craftPlayer = this.dN();
        if (Math.abs(craftPlayer.g) < (double)0.003f && Math.abs(craftPlayer.h) < (double)0.003f && Math.abs(craftPlayer.i) < (double)0.003f) {
            this.k(Vec3D.c);
        }
        if (bl2) {
            if (!this.bOc.getNavigation().l()) {
                this.bOc.getNavigation().d();
            }
            this.sY();
        }
        this.tickAI();
        this.aW();
        this.ar = this.au();
        if (this.au()) {
            this.bc = false;
        }
        this.q();
        if (this.bOd.ny() || this.bOd.mU().a(NPC$Metadata.PLAYER_FOOD_TICK, false).booleanValue()) {
            this.co.a((EntityPlayer)this);
        }
        if (this.bOd.mU().a(NPC$Metadata.PICKUP_ITEMS, false).booleanValue()) {
            if (this.cq > 0) {
                --this.cq;
            }
            trait = this.cq() && !this.dz().eh() ? this.dj().b(this.dz().dj()).c(1.0, 0.0, 1.0) : this.dj().c(1.0, 0.5, 1.0);
            for (net.minecraft.world.entity.Entity entity : this.A().a_((net.minecraft.world.entity.Entity)this, (AxisAlignedBB)trait)) {
                entity.a_((EntityHuman)this);
            }
        }
        ++this.bz;
        this.hh().a();
        trait = this.bOd.n(EntityPoseTrait.class);
        if (trait == null || ((EntityPoseTrait)trait).getPose() == null) {
            this.gE();
        }
    }

    @Override
    public GameProfile gameProfile() {
        return this.gI();
    }

    protected AxisAlignedBB c(Vec3D vec3D) {
        return lU.makeBB(this.bOd, super.c(vec3D));
    }

    public AdvancementDataPlayer U() {
        if (this.bOb == null) {
            this.bOb = new lD(this.A().s().aA(), this.A().s().aj(), this);
        }
        return this.bOb;
    }

    @Override
    public lQ getAI() {
        return this.bOc;
    }

    public CraftPlayer getBukkitEntity() {
        if (this.bOd != null && !this.bOe) {
            NMSImpl.setBukkitEntity((net.minecraft.world.entity.Entity)this, (CraftEntity)new lw(this));
            this.bOe = true;
        }
        return super.getBukkitEntity();
    }

    protected SoundEffect fd() {
        return NMSImpl.getSoundEffect(this.bOd, super.fd(), NPC$Metadata.DEATH_SOUND);
    }

    protected SoundEffect h(DamageSource damageSource) {
        return NMSImpl.getSoundEffect(this.bOd, super.h(damageSource), NPC$Metadata.HURT_SOUND);
    }

    public float fF() {
        return lc.a((NPC)this.bOd, super.fF());
    }

    public int cW() {
        return lc.c(this.bOd, super.cW());
    }

    @Override
    public NPC getNPC() {
        return this.bOd;
    }

    public EnumPistonReaction n_() {
        return lp.c0(this.bOd) ? EnumPistonReaction.d : super.n_();
    }

    @Override
    public hS getSkinTracker() {
        return this.bOf;
    }

    public ServerStatisticManager K() {
        return this.bOg == null ? (this.bOg = new lG()) : this.bOg;
    }

    public IChatBaseComponent Q() {
        if (this.bOd != null && this.bOd.nx()) {
            return IChatMutableComponent.a((ComponentContents)new LiteralContents.a(""));
        }
        return this.bOd != null ? (IChatBaseComponent)Messaging.G(this.bOd.nc()) : super.Q();
    }

    public boolean a(WorldServer worldServer, DamageSource damageSource, float f2) {
        boolean bl2 = super.a(worldServer, damageSource, f2);
        if (bl2 && this.ah) {
            this.ah = false;
            NexusCoreAPI.in().b((Entity)this.getBukkitEntity(), () -> {
                this.ah = true;
            });
        }
        return bl2;
    }

    private void a(MinecraftServer minecraftServer, ClientInformation clientInformation) {
        try {
            EmptyConnection emptyConnection = new EmptyConnection(EnumProtocolDirection.b);
            this.g = new lC(minecraftServer, emptyConnection, this, CommonListenerCookie.a((GameProfile)this.gameProfile(), (boolean)false));
            this.bOb = new lD(minecraftServer.aA(), minecraftServer.aj(), this);
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        NMSImpl.markClientLoaded(this.g);
        this.setSkinFlags((byte)-1);
    }

    public boolean cc() {
        if (this.bOd == null || this.ar || this.gr()) {
            return super.cc();
        }
        return lp.z((Entity)this.getBukkitEntity());
    }

    public boolean bY() {
        return this.bOd == null ? super.bY() : this.bOd.mU().a(NPC$Metadata.COLLIDABLE, !this.bOd.nt()).booleanValue();
    }

    public void o(double d2, double d3, double d4) {
        lc.a(this.bOd, (float)d2, d3, d4, nPCKnockbackEvent -> super.o((double)((float)nPCKnockbackEvent.getStrength()), nPCKnockbackEvent.lp().getX(), nPCKnockbackEvent.lp().getZ()));
    }

    private void sY() {
        if (this.bM) {
            if (this.bc && this.boj == 0) {
                this.u();
                this.boj = 10;
            }
        } else {
            this.boj = 0;
        }
        this.bN *= 0.98f;
        this.bP *= 0.98f;
        this.a_(new Vec3D((double)this.bN, (double)this.bO, (double)this.bP));
        lc.setHeadAndBodyYaw((Entity)this.getBukkitEntity(), this.ec());
        if (this.boj > 0) {
            --this.boj;
        }
    }

    private void a_(Vec3D vec3D) {
        double d2 = this.dP();
        double d3 = this.dR();
        double d4 = this.dV();
        this.m(vec3D);
        if (!this.bOd.nt()) {
            this.a(this.dP() - d2, this.dR() - d3, this.dV() - d4, this.bc);
        }
    }

    public boolean fl() {
        if (this.bOd == null || !this.bOd.ns()) {
            return super.fl();
        }
        return false;
    }

    public void h(net.minecraft.world.entity.Entity entity) {
        super.h(entity);
        if (this.bOd != null) {
            lp.d(this.bOd, (Entity)entity.getBukkitEntity());
        }
    }

    protected void F(net.minecraft.world.entity.Entity entity) {
        boolean bl2 = this.sZ();
        super.F(entity);
        if (!bl2) {
            return;
        }
        double d2 = this.dP() - entity.dP();
        double d3 = this.dV() - entity.dV();
        double d4 = Math.max(Math.abs(d2), Math.abs(d3));
        if (d4 < 0.01) {
            return;
        }
        d4 = Math.sqrt(d4);
        double d5 = Math.min(1.0, 1.0 / d4) * 0.05;
        this.i((d2 /= d4) * d5, 0.0, (d3 /= d4) * d5);
    }

    private boolean sZ() {
        for (net.minecraft.world.entity.Entity entity : this.dn()) {
            if (!entity.getBukkitEntity().getScoreboardTags().contains(bOo)) continue;
            return true;
        }
        return false;
    }

    public void a(Entity.RemovalReason removalReason) {
        super.a(removalReason);
        this.U().b();
    }

    @Override
    public void setSkinFlags(byte by2) {
        this.aD().a(Avatar.t, (Object)by2);
    }

    public void g() {
        super.g();
        if (this.bOd == null) {
            return;
        }
        if (this.ta()) {
            if (NMSImpl.PAPER_LIVING_ENTITY_DETECT_EQUIPMENT_UPDATES != null) {
                try {
                    NMSImpl.PAPER_LIVING_ENTITY_DETECT_EQUIPMENT_UPDATES.invoke(this);
                }
                catch (Throwable throwable) {
                    throwable.printStackTrace();
                }
            } else {
                this.detectEquipmentUpdatesPublic();
            }
            this.c(List.of());
        }
        if (!this.bOh) {
            Bukkit.getServer().getPluginManager().unsubscribeFromPermission(bOp, (Permissible)this.getBukkitEntity());
            this.bOh = true;
        }
        this.aw(this.bOd.jn().isNavigating());
        this.bOd.update();
        if (NMSImpl.PAPER_PLAYER_MOB_COUNTS != null && this.bOd.nw()) {
            try {
                int[] nArray = NMSImpl.PAPER_PLAYER_MOB_COUNTS.invoke(this);
                Arrays.fill(nArray, 0);
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
        if (this.fZ()) {
            if (ItemStack.b((ItemStack)this.b(this.ga()), (ItemStack)this.bT)) {
                this.bT = this.b(this.ga());
                this.a_(this.bT);
            } else {
                this.gf();
            }
        }
    }

    @Override
    public void tickAI() {
        this.bOc.getMoveControl().a();
        this.bOc.getJumpControl().b();
    }

    private boolean ta() {
        EnumItemSlot[] enumItemSlotArray;
        boolean bl2 = !this.bOj;
        for (EnumItemSlot enumItemSlot : enumItemSlotArray = EnumItemSlot.values()) {
            ItemStack itemStack;
            ItemStack itemStack2 = this.a(enumItemSlot);
            if (ItemStack.a((ItemStack)itemStack2, (ItemStack)((itemStack = this.bOi[enumItemSlot.ordinal()]) == null ? ItemStack.l : itemStack))) continue;
            bl2 = true;
        }
        if (!bl2) {
            return false;
        }
        for (EnumItemSlot enumItemSlot : enumItemSlotArray) {
            this.bOi[enumItemSlot.ordinal()] = this.a(enumItemSlot).v();
        }
        this.bOj = true;
        return true;
    }

    protected boolean gD() {
        boolean bl2 = this.a(TagsFluid.a);
        if (!bl2 && this.bOd != null) {
            BlockPosition blockPosition = BlockPosition.a((double)this.dP(), (double)this.dT(), (double)this.dV());
            Fluid fluid = this.A().b_(blockPosition);
            bl2 = fluid.a(TagsFluid.a) && this.dT() >= (double)blockPosition.v() && this.dT() <= (double)((float)blockPosition.v() + fluid.a((IBlockAccess)this.A(), blockPosition));
        }
        this.aw = bl2;
        this.cr = bl2;
        return bl2;
    }

    public boolean by() {
        long l2 = this.tb();
        if (l2 == this.bOk) {
            return this.bOl;
        }
        boolean bl2 = super.by();
        if (bl2 || this.bOd == null) {
            this.bOk = l2;
            this.bOl = bl2;
            return bl2;
        }
        AxisAlignedBB axisAlignedBB = this.dj().h(0.001);
        BlockPosition.MutableBlockPosition mutableBlockPosition = new BlockPosition.MutableBlockPosition();
        for (int i2 = (int)Math.floor(axisAlignedBB.a); i2 < (int)Math.ceil(axisAlignedBB.d); ++i2) {
            for (int i3 = (int)Math.floor(axisAlignedBB.b); i3 < (int)Math.ceil(axisAlignedBB.e); ++i3) {
                for (int i4 = (int)Math.floor(axisAlignedBB.c); i4 < (int)Math.ceil(axisAlignedBB.f); ++i4) {
                    mutableBlockPosition.d(i2, i3, i4);
                    Fluid fluid = this.A().b_((BlockPosition)mutableBlockPosition);
                    if (!fluid.a(TagsFluid.a) || !((double)((float)i3 + fluid.a((IBlockAccess)this.A(), (BlockPosition)mutableBlockPosition)) >= axisAlignedBB.b)) continue;
                    this.bOk = l2;
                    this.bOl = true;
                    return true;
                }
            }
        }
        this.bOk = l2;
        this.bOl = false;
        return false;
    }

    private long tb() {
        long l2 = this.at;
        l2 = 31L * l2 + Double.doubleToLongBits(this.dP());
        l2 = 31L * l2 + Double.doubleToLongBits(this.dR());
        l2 = 31L * l2 + Double.doubleToLongBits(this.dV());
        return 31L * l2 + (long)this.aF().ordinal();
    }

    public void m(Vec3D vec3D) {
        if (this.bOd == null || !this.bOd.ns()) {
            super.m(vec3D);
        } else {
            NMSImpl.moveLogic((EntityLiving)this, vec3D);
        }
    }

    public boolean a(TagKey<FluidType> tagKey, double d2) {
        Vec3D vec3D = this.dN().b(0.0, 0.0, 0.0);
        boolean bl2 = super.a(tagKey, d2);
        if (!this.bOd.nu()) {
            this.k(vec3D);
        }
        return bl2;
    }

    private void aw(boolean bl2) {
        if (!this.bOd.a(NPC$NPCUpdate.PACKET)) {
            return;
        }
        this.cr = true;
    }

    static {
        bOo = nL.h("Rek3CAycC/gZF0caTNRDVHW0vrAZ", 1772634623);
        bOp = nL.h("gHepvE2rq3EeSGESi1f18SdoiNgi", -1986719142);
        bOn = lc.a(PlayerInteractManager.class, true, new Class[]{EnumGamemode.class, EnumGamemode.class});
    }
}

