/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundAnimatePacket
 *  net.minecraft.network.protocol.game.ClientboundHurtAnimationPacket
 *  net.minecraft.network.protocol.game.ClientboundSetEntityDataPacket
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Pose
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.metadata.FixedMetadataValue
 *  org.bukkit.metadata.MetadataValue
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.Maps;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.nms.v26_1_R1.util.NMSImpl;
import com.sheldera.practicebot.x.lh;
import com.sheldera.practicebot.x.nL;
import java.util.Map;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundAnimatePacket;
import net.minecraft.network.protocol.game.ClientboundHurtAnimationPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityDataPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.metadata.MetadataValue;

public class mV {
    private static final Map<lh, Integer> bWd;
    private static final /* synthetic */ String bWe;

    public static void play(lh lh2, Player player, Iterable<Player> iterable) {
        ServerPlayer serverPlayer = (ServerPlayer)NMSImpl.getHandle((Entity)player);
        if (bWd.containsKey((Object)lh2)) {
            mV.playDefaultAnimation(serverPlayer, iterable, bWd.get((Object)lh2));
            return;
        }
        switch (lh2) {
            case HURT: {
                mV.sendPacketNearby(new ClientboundHurtAnimationPacket((LivingEntity)serverPlayer), iterable);
                break;
            }
            case SNEAK: {
                serverPlayer.setPose(Pose.CROUCHING);
                mV.a(iterable, serverPlayer);
                break;
            }
            case START_ELYTRA: {
                serverPlayer.startFallFlying();
                break;
            }
            case STOP_ELYTRA: {
                serverPlayer.stopFallFlying();
                break;
            }
            case START_USE_MAINHAND_ITEM: {
                serverPlayer.startUsingItem(InteractionHand.MAIN_HAND);
                mV.a(iterable, serverPlayer);
                serverPlayer.getBukkitEntity().setMetadata(bWe, (MetadataValue)new FixedMetadataValue(NexusCoreAPI.im(), (Object)serverPlayer.getUseItemRemainingTicks()));
                break;
            }
            case START_USE_OFFHAND_ITEM: {
                serverPlayer.startUsingItem(InteractionHand.OFF_HAND);
                mV.a(iterable, serverPlayer);
                serverPlayer.getBukkitEntity().setMetadata(bWe, (MetadataValue)new FixedMetadataValue(NexusCoreAPI.im(), (Object)serverPlayer.getUseItemRemainingTicks()));
                break;
            }
            case STOP_SNEAKING: {
                serverPlayer.setPose(Pose.STANDING);
                mV.a(iterable, serverPlayer);
                break;
            }
            case STOP_USE_ITEM: {
                serverPlayer.stopUsingItem();
                mV.a(iterable, serverPlayer);
                break;
            }
            default: {
                throw new UnsupportedOperationException();
            }
        }
    }

    protected static void playDefaultAnimation(ServerPlayer serverPlayer, Iterable<Player> iterable, int n2) {
        ClientboundAnimatePacket clientboundAnimatePacket = new ClientboundAnimatePacket((net.minecraft.world.entity.Entity)serverPlayer, n2);
        mV.sendPacketNearby(clientboundAnimatePacket, iterable);
    }

    private static void a(Iterable<Player> iterable, ServerPlayer serverPlayer) {
        if (!serverPlayer.getEntityData().isDirty()) {
            return;
        }
        mV.sendPacketNearby(new ClientboundSetEntityDataPacket(serverPlayer.getId(), serverPlayer.getEntityData().packDirty()), iterable);
    }

    protected static void sendPacketNearby(Packet<?> packet, Iterable<Player> iterable) {
        for (Player player : iterable) {
            NMSImpl.sendPacket(player, packet);
        }
    }

    static {
        bWe = nL.h("VjlcqAj6UeYC+4SfpaAWzsph1MXDa4KjpbNM3Hj99rOCXU4=", 1854701402);
        bWd = Maps.newEnumMap(lh.class);
        bWd.put(lh.ARM_SWING, 0);
        bWd.put(lh.LEAVE_BED, 2);
        bWd.put(lh.ARM_SWING_OFFHAND, 3);
        bWd.put(lh.CRIT, 4);
        bWd.put(lh.MAGIC_CRIT, 5);
    }
}

