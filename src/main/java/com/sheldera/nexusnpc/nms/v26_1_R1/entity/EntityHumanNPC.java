/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.BlockPos$MutableBlockPos
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.ComponentContents
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.network.chat.contents.PlainTextContents$LiteralContents
 *  net.minecraft.network.protocol.PacketFlow
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.server.PlayerAdvancements
 *  net.minecraft.server.level.ClientInformation
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.server.level.ServerPlayerGameMode
 *  net.minecraft.server.network.CommonListenerCookie
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.stats.ServerStatsCounter
 *  net.minecraft.tags.FluidTags
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.entity.Avatar
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.Entity$RemovalReason
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.GameType
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.material.FluidState
 *  net.minecraft.world.level.material.PushReaction
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  org.bukkit.Bukkit
 *  org.bukkit.craftbukkit.entity.CraftEntity
 *  org.bukkit.craftbukkit.entity.CraftPlayer
 *  org.bukkit.entity.Entity
 *  org.bukkit.permissions.Permissible
 */
package com.sheldera.nexusnpc.nms.v26_1_R1.entity;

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
import com.sheldera.nexusnpc.nms.v26_1_R1.network.EmptyConnection;
import com.sheldera.nexusnpc.nms.v26_1_R1.util.NMSImpl;
import com.sheldera.practicebot.x.hS;
import com.sheldera.practicebot.x.hZ;
import com.sheldera.practicebot.x.he;
import com.sheldera.practicebot.x.hz;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.ln;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.mD;
import com.sheldera.practicebot.x.mF;
import com.sheldera.practicebot.x.mG;
import com.sheldera.practicebot.x.mH;
import com.sheldera.practicebot.x.mj;
import com.sheldera.practicebot.x.mp;
import com.sheldera.practicebot.x.mq;
import com.sheldera.practicebot.x.mt;
import com.sheldera.practicebot.x.nL;
import java.io.IOException;
import java.lang.invoke.MethodHandle;
import java.util.Arrays;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentContents;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.contents.PlainTextContents;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.PlayerAdvancements;
import net.minecraft.server.level.ClientInformation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerPlayerGameMode;
import net.minecraft.server.network.CommonListenerCookie;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.stats.ServerStatsCounter;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.entity.CraftEntity;
import org.bukkit.craftbukkit.entity.CraftPlayer;
import org.bukkit.entity.Entity;
import org.bukkit.permissions.Permissible;

public class EntityHumanNPC
extends ServerPlayer
implements hZ,
hz,
mG {
    private PlayerAdvancements bRV;
    private final mD bRW;
    private int boj = 0;
    public final he bRX;
    private boolean bOe;
    private final hS bRY;
    private mt bRZ;
    private boolean bOh;
    private final ItemStack[] bSa = new ItemStack[EquipmentSlot.values().length];
    private boolean bOj;
    private long bOk = Long.MIN_VALUE;
    private boolean bOl;
    private static final float bSb = 0.003f;
    private static final MethodHandle bSc;
    private static final /* synthetic */ String bSd;
    private static final /* synthetic */ String bSe;
    private static final /* synthetic */ String bSf;
    private static final /* synthetic */ String bSg;
    private static final /* synthetic */ String bSh;
    private static final /* synthetic */ String bSi;
    private static final /* synthetic */ String bSj;

    public EntityHumanNPC(MinecraftServer minecraftServer, ServerLevel serverLevel, GameProfile gameProfile, ClientInformation clientInformation, NPC nPC) {
        super(minecraftServer, serverLevel, gameProfile, clientInformation);
        this.bRX = (he)nPC;
        if (nPC != null) {
            this.bRW = new mF((LivingEntity)this);
            this.bRY = new hS(this);
            try {
                bSc.invoke(this.gameMode, GameType.SURVIVAL, null);
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
            this.a(minecraftServer, clientInformation);
        } else {
            this.bRW = null;
            this.bRY = null;
        }
    }

    @Override
    public void applyTexture(ln ln2) {
        NMSImpl.setProfile(this, ln2.ap(this.gameProfile()));
    }

    public boolean broadcastToPlayer(ServerPlayer serverPlayer) {
        return lc.a((NPC)this.bRX, () -> super.broadcastToPlayer(serverPlayer));
    }

    public boolean causeFallDamage(double d2, float f2, DamageSource damageSource) {
        if (this.bRX == null || !this.bRX.ns()) {
            return super.causeFallDamage(d2, f2, damageSource);
        }
        return false;
    }

    protected void checkFallDamage(double d2, boolean bl2, BlockState blockState, BlockPos blockPos) {
        if (this.bRX == null || !this.bRX.ns()) {
            super.checkFallDamage(d2, bl2, blockState, blockPos);
        }
    }

    public void die(DamageSource damageSource) {
        if (this.dead) {
            return;
        }
        super.die(damageSource);
        NexusCoreAPI.in().a((Entity)this.getBukkitEntity(), () -> {
            this.level().getChunkSource().removeEntity((net.minecraft.world.entity.Entity)this);
            this.level().removePlayerImmediately((ServerPlayer)this, Entity.RemovalReason.KILLED);
        }, 20L);
    }

    public void doTick() {
        Trait trait;
        CraftPlayer craftPlayer;
        boolean bl2;
        if (!this.level().hasChunkAt(this.blockPosition())) {
            return;
        }
        if (this.bRX == null) {
            super.doTick();
            return;
        }
        NMSImpl.callNPCMoveEvent(this.bRX, (net.minecraft.world.entity.Entity)this);
        super.baseTick();
        this.updateIsUnderwater();
        this.updateSwimming();
        boolean bl3 = bl2 = this.bRX.jn().isNavigating() || this.bRW.getMoveControl().hasWanted();
        if (!bl2) {
            craftPlayer = this.getBukkitEntity();
            trait = this.bRX.n(Gravity.class);
            if (craftPlayer != null && (trait == null || ((Gravity)trait).hasGravity()) && lp.w(craftPlayer.getLocation()) && (!this.bRX.nt() || SpigotUtil.a(this.getY(), craftPlayer.getWorld()))) {
                this.a(Vec3.ZERO);
            }
        }
        craftPlayer = this.getDeltaMovement();
        if (Math.abs(craftPlayer.x) < (double)0.003f && Math.abs(craftPlayer.y) < (double)0.003f && Math.abs(craftPlayer.z) < (double)0.003f) {
            this.setDeltaMovement(Vec3.ZERO);
        }
        if (bl2) {
            if (!this.bRW.getNavigation().isDone()) {
                this.bRW.getNavigation().tick();
            }
            this.sY();
        }
        this.tickAI();
        this.applyEffectsFromBlocks();
        this.noPhysics = this.isSpectator();
        if (this.isSpectator()) {
            this.onGround = false;
        }
        this.tm();
        if (this.bRX.ny() || this.bRX.mU().a(NPC$Metadata.PLAYER_FOOD_TICK, false).booleanValue()) {
            this.foodData.tick((ServerPlayer)this);
        }
        if (this.bRX.mU().a(NPC$Metadata.PICKUP_ITEMS, false).booleanValue()) {
            if (this.takeXpDelay > 0) {
                --this.takeXpDelay;
            }
            trait = this.isPassenger() && !this.getVehicle().isRemoved() ? this.getBoundingBox().minmax(this.getVehicle().getBoundingBox()).inflate(1.0, 0.0, 1.0) : this.getBoundingBox().inflate(1.0, 0.5, 1.0);
            for (net.minecraft.world.entity.Entity entity : this.level().getEntities((net.minecraft.world.entity.Entity)this, (AABB)trait)) {
                entity.playerTouch((Player)this);
            }
        }
        ++this.attackStrengthTicker;
        this.getCooldowns().tick();
        trait = this.bRX.n(EntityPoseTrait.class);
        if (trait == null || ((EntityPoseTrait)trait).getPose() == null) {
            this.updatePlayerPose();
        }
    }

    @Override
    public GameProfile gameProfile() {
        return this.getGameProfile();
    }

    private boolean a(NullPointerException nullPointerException) {
        if (!bSd.equals(Bukkit.getName())) {
            return false;
        }
        String string = nullPointerException.getMessage();
        if (string != null && string.contains(bSe) && string.contains(bSf)) {
            return true;
        }
        for (StackTraceElement stackTraceElement : nullPointerException.getStackTrace()) {
            if (!bSg.equals(stackTraceElement.getClassName()) || !bSh.equals(stackTraceElement.getMethodName())) continue;
            return true;
        }
        return nullPointerException.getStackTrace().length == 0;
    }

    private void tm() {
        block5: {
            try {
                this.pushEntities();
            }
            catch (NullPointerException nullPointerException) {
                if (!this.a(nullPointerException)) {
                    throw nullPointerException;
                }
                NMSImpl.removeCanvasNpcConnection(this);
                try {
                    this.pushEntities();
                }
                catch (NullPointerException nullPointerException2) {
                    if (this.a(nullPointerException2)) break block5;
                    throw nullPointerException2;
                }
            }
        }
    }

    protected AABB makeBoundingBox(Vec3 vec3) {
        return mH.makeBB(this.bRX, super.makeBoundingBox(vec3));
    }

    public PlayerAdvancements getAdvancements() {
        if (this.bRV == null) {
            this.bRV = new mq(this.level().getServer().getFixerUpper(), this.level().getServer().getPlayerList(), this);
        }
        return this.bRV;
    }

    @Override
    public mD getAI() {
        return this.bRW;
    }

    public CraftPlayer getBukkitEntity() {
        if (this.bRX != null && !this.bOe) {
            NMSImpl.setBukkitEntity((net.minecraft.world.entity.Entity)this, (CraftEntity)new mj(this));
            this.bOe = true;
        }
        return super.getBukkitEntity();
    }

    protected SoundEvent getDeathSound() {
        return NMSImpl.getSoundEffect(this.bRX, super.getDeathSound(), NPC$Metadata.DEATH_SOUND);
    }

    protected SoundEvent getHurtSound(DamageSource damageSource) {
        return NMSImpl.getSoundEffect(this.bRX, super.getHurtSound(damageSource), NPC$Metadata.HURT_SOUND);
    }

    public float getJumpPower() {
        return lc.a((NPC)this.bRX, super.getJumpPower());
    }

    public int getMaxFallDistance() {
        return lc.c(this.bRX, super.getMaxFallDistance());
    }

    @Override
    public NPC getNPC() {
        return this.bRX;
    }

    public PushReaction getPistonPushReaction() {
        return lp.c0(this.bRX) ? PushReaction.IGNORE : super.getPistonPushReaction();
    }

    @Override
    public hS getSkinTracker() {
        return this.bRY;
    }

    public ServerStatsCounter getStats() {
        return this.bRZ == null ? (this.bRZ = new mt()) : this.bRZ;
    }

    public Component getTabListDisplayName() {
        if (this.bRX != null && this.bRX.nx()) {
            return MutableComponent.create((ComponentContents)new PlainTextContents.LiteralContents(""));
        }
        return this.bRX != null ? (Component)Messaging.G(this.bRX.nc()) : super.getTabListDisplayName();
    }

    public boolean hurtServer(ServerLevel serverLevel, DamageSource damageSource, float f2) {
        boolean bl2 = super.hurtServer(serverLevel, damageSource, f2);
        if (bl2 && this.hurtMarked) {
            this.hurtMarked = false;
            NexusCoreAPI.in().b((Entity)this.getBukkitEntity(), () -> {
                this.hurtMarked = true;
            });
        }
        return bl2;
    }

    private void a(MinecraftServer minecraftServer, ClientInformation clientInformation) {
        try {
            EmptyConnection emptyConnection = new EmptyConnection(PacketFlow.CLIENTBOUND);
            this.connection = new mp(minecraftServer, emptyConnection, this, CommonListenerCookie.createInitial((GameProfile)this.gameProfile(), (boolean)false));
            this.bRV = new mq(minecraftServer.getFixerUpper(), minecraftServer.getPlayerList(), this);
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        NMSImpl.markClientLoaded(this.connection);
        this.setSkinFlags((byte)-1);
    }

    public boolean isInWall() {
        if (this.bRX == null || this.noPhysics || this.isSleeping()) {
            return super.isInWall();
        }
        return lp.z((Entity)this.getBukkitEntity());
    }

    public boolean isPushable() {
        return this.bRX == null ? super.isPushable() : this.bRX.mU().a(NPC$Metadata.COLLIDABLE, !this.bRX.nt()).booleanValue();
    }

    public void knockback(double d2, double d3, double d4) {
        lc.a(this.bRX, (float)d2, d3, d4, nPCKnockbackEvent -> super.knockback((double)((float)nPCKnockbackEvent.getStrength()), nPCKnockbackEvent.lp().getX(), nPCKnockbackEvent.lp().getZ()));
    }

    private void sY() {
        if (this.jumping) {
            if (this.onGround && this.boj == 0) {
                this.jumpFromGround();
                this.boj = 10;
            }
        } else {
            this.boj = 0;
        }
        this.xxa *= 0.98f;
        this.zza *= 0.98f;
        this.a(new Vec3((double)this.xxa, (double)this.yya, (double)this.zza));
        lc.setHeadAndBodyYaw((Entity)this.getBukkitEntity(), this.getYRot());
        if (this.boj > 0) {
            --this.boj;
        }
    }

    private void a(Vec3 vec3) {
        double d2 = this.getX();
        double d3 = this.getY();
        double d4 = this.getZ();
        this.travel(vec3);
        if (!this.bRX.nt()) {
            this.doCheckFallDamage(this.getX() - d2, this.getY() - d3, this.getZ() - d4, this.onGround);
        }
    }

    public boolean onClimbable() {
        if (this.bRX == null || !this.bRX.ns()) {
            return super.onClimbable();
        }
        return false;
    }

    public void push(net.minecraft.world.entity.Entity entity) {
        super.push(entity);
        if (this.bRX != null) {
            lp.d(this.bRX, (Entity)entity.getBukkitEntity());
        }
    }

    protected void doPush(net.minecraft.world.entity.Entity entity) {
        boolean bl2 = this.sZ();
        super.doPush(entity);
        if (!bl2) {
            return;
        }
        double d2 = this.getX() - entity.getX();
        double d3 = this.getZ() - entity.getZ();
        double d4 = Math.max(Math.abs(d2), Math.abs(d3));
        if (d4 < 0.01) {
            return;
        }
        d4 = Math.sqrt(d4);
        double d5 = Math.min(1.0, 1.0 / d4) * 0.05;
        this.push((d2 /= d4) * d5, 0.0, (d3 /= d4) * d5);
    }

    private boolean sZ() {
        for (net.minecraft.world.entity.Entity entity : this.getPassengers()) {
            if (!entity.getBukkitEntity().getScoreboardTags().contains(bSi)) continue;
            return true;
        }
        return false;
    }

    public void remove(Entity.RemovalReason removalReason) {
        super.remove(removalReason);
        this.getAdvancements().save();
    }

    @Override
    public void setSkinFlags(byte by2) {
        this.getEntityData().set(Avatar.DATA_PLAYER_MODE_CUSTOMISATION, (Object)by2);
    }

    public void tick() {
        super.tick();
        if (this.bRX == null) {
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
            this.onEffectsRemoved(List.of());
        }
        if (!this.bOh) {
            Bukkit.getServer().getPluginManager().unsubscribeFromPermission(bSj, (Permissible)this.getBukkitEntity());
            this.bOh = true;
        }
        this.aw(this.bRX.jn().isNavigating());
        this.bRX.update();
        if (NMSImpl.PAPER_PLAYER_MOB_COUNTS != null && this.bRX.nw()) {
            try {
                int[] nArray = NMSImpl.PAPER_PLAYER_MOB_COUNTS.invoke(this);
                Arrays.fill(nArray, 0);
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
        if (this.isUsingItem()) {
            if (ItemStack.isSameItem((ItemStack)this.getItemInHand(this.getUsedItemHand()), (ItemStack)this.useItem)) {
                this.useItem = this.getItemInHand(this.getUsedItemHand());
                this.updateUsingItem(this.useItem);
            } else {
                this.stopUsingItem();
            }
        }
    }

    @Override
    public void tickAI() {
        this.bRW.getMoveControl().tick();
        this.bRW.getJumpControl().tick();
    }

    private boolean ta() {
        EquipmentSlot[] equipmentSlotArray;
        boolean bl2 = !this.bOj;
        for (EquipmentSlot equipmentSlot : equipmentSlotArray = EquipmentSlot.values()) {
            ItemStack itemStack;
            ItemStack itemStack2 = this.getItemBySlot(equipmentSlot);
            if (ItemStack.matches((ItemStack)itemStack2, (ItemStack)((itemStack = this.bSa[equipmentSlot.ordinal()]) == null ? ItemStack.EMPTY : itemStack))) continue;
            bl2 = true;
        }
        if (!bl2) {
            return false;
        }
        for (EquipmentSlot equipmentSlot : equipmentSlotArray) {
            this.bSa[equipmentSlot.ordinal()] = this.getItemBySlot(equipmentSlot).copy();
        }
        this.bOj = true;
        return true;
    }

    protected boolean updateIsUnderwater() {
        boolean bl2 = this.isEyeInFluid(FluidTags.WATER);
        if (!bl2 && this.bRX != null) {
            BlockPos blockPos = BlockPos.containing((double)this.getX(), (double)this.getEyeY(), (double)this.getZ());
            FluidState fluidState = this.level().getFluidState(blockPos);
            bl2 = fluidState.is(FluidTags.WATER) && this.getEyeY() >= (double)blockPos.getY() && this.getEyeY() <= (double)((float)blockPos.getY() + fluidState.getHeight((BlockGetter)this.level(), blockPos));
        }
        this.wasEyeInWater = bl2;
        this.wasUnderwater = bl2;
        return bl2;
    }

    public boolean isInWater() {
        long l2 = this.tb();
        if (l2 == this.bOk) {
            return this.bOl;
        }
        boolean bl2 = super.isInWater();
        if (bl2 || this.bRX == null) {
            this.bOk = l2;
            this.bOl = bl2;
            return bl2;
        }
        AABB aABB = this.getFluidInteractionBox();
        BlockPos.MutableBlockPos mutableBlockPos = new BlockPos.MutableBlockPos();
        for (int i2 = (int)Math.floor(aABB.minX); i2 < (int)Math.ceil(aABB.maxX); ++i2) {
            for (int i3 = (int)Math.floor(aABB.minY); i3 < (int)Math.ceil(aABB.maxY); ++i3) {
                for (int i4 = (int)Math.floor(aABB.minZ); i4 < (int)Math.ceil(aABB.maxZ); ++i4) {
                    mutableBlockPos.set(i2, i3, i4);
                    FluidState fluidState = this.level().getFluidState((BlockPos)mutableBlockPos);
                    if (!fluidState.is(FluidTags.WATER) || !((double)((float)i3 + fluidState.getHeight((BlockGetter)this.level(), (BlockPos)mutableBlockPos)) >= aABB.minY)) continue;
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
        long l2 = this.tickCount;
        l2 = 31L * l2 + Double.doubleToLongBits(this.getX());
        l2 = 31L * l2 + Double.doubleToLongBits(this.getY());
        l2 = 31L * l2 + Double.doubleToLongBits(this.getZ());
        return 31L * l2 + (long)this.getPose().ordinal();
    }

    public void travel(Vec3 vec3) {
        if (this.bRX == null || !this.bRX.ns()) {
            super.travel(vec3);
        } else {
            NMSImpl.moveLogic((LivingEntity)this, vec3);
        }
    }

    private void aw(boolean bl2) {
        if (!this.bRX.a(NPC$NPCUpdate.PACKET)) {
            return;
        }
        this.effectsDirty = true;
    }

    static {
        bSd = nL.h("qbwtzEG2", 1867093529);
        bSe = nL.h("ENwfWpatRxLJ8fd7y94LIYq/gcb/GdysstBmuSo=", -538653164);
        bSf = nL.h("Y6ansLJjqGH+fkGR93dIrw==", -2143985425);
        bSg = nL.h("+a10Rj1Jha7f3rKmQA/ND8xSLAQ5Jm/cQJv1e44qDw==", -1332155537);
        bSh = nL.h("TDWIQERvzfmAjTAvtWb4Fziy5jFguGOn+6yVgF4=", -145281497);
        bSi = nL.h("Q+Xy7Ewqk2/LGJfvWASpIRKDpM+e", 995168282);
        bSj = nL.h("z7rSw5hGqtzIdNa14rpIEGwKwtR2", -1434189914);
        bSc = lc.a(ServerPlayerGameMode.class, true, new Class[]{GameType.class, GameType.class});
    }
}

