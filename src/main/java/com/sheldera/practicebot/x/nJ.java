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
import com.sheldera.nexusnpc.nms.v26_2_R1.util.NMSImpl;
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

public class nJ {
    private static final Map<lh, Integer> can;
    private static final /* synthetic */ String cao;

    public static void play(lh lh2, Player player, Iterable<Player> iterable) {
        ServerPlayer serverPlayer = (ServerPlayer)NMSImpl.getHandle((Entity)player);
        if (can.containsKey((Object)lh2)) {
            nJ.playDefaultAnimation(serverPlayer, iterable, can.get((Object)lh2));
            return;
        }
        switch (lh2) {
            case HURT: {
                nJ.sendPacketNearby(new ClientboundHurtAnimationPacket((LivingEntity)serverPlayer), iterable);
                break;
            }
            case SNEAK: {
                serverPlayer.setPose(Pose.CROUCHING);
                nJ.a(iterable, serverPlayer);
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
                nJ.a(iterable, serverPlayer);
                serverPlayer.getBukkitEntity().setMetadata(cao, (MetadataValue)new FixedMetadataValue(NexusCoreAPI.im(), (Object)serverPlayer.getUseItemRemainingTicks()));
                break;
            }
            case START_USE_OFFHAND_ITEM: {
                serverPlayer.startUsingItem(InteractionHand.OFF_HAND);
                nJ.a(iterable, serverPlayer);
                serverPlayer.getBukkitEntity().setMetadata(cao, (MetadataValue)new FixedMetadataValue(NexusCoreAPI.im(), (Object)serverPlayer.getUseItemRemainingTicks()));
                break;
            }
            case STOP_SNEAKING: {
                serverPlayer.setPose(Pose.STANDING);
                nJ.a(iterable, serverPlayer);
                break;
            }
            case STOP_USE_ITEM: {
                serverPlayer.stopUsingItem();
                nJ.a(iterable, serverPlayer);
                break;
            }
            default: {
                throw new UnsupportedOperationException();
            }
        }
    }

    protected static void playDefaultAnimation(ServerPlayer serverPlayer, Iterable<Player> iterable, int n2) {
        ClientboundAnimatePacket clientboundAnimatePacket = new ClientboundAnimatePacket((net.minecraft.world.entity.Entity)serverPlayer, n2);
        nJ.sendPacketNearby(clientboundAnimatePacket, iterable);
    }

    private static void a(Iterable<Player> iterable, ServerPlayer serverPlayer) {
        if (!serverPlayer.getEntityData().isDirty()) {
            return;
        }
        nJ.sendPacketNearby(new ClientboundSetEntityDataPacket(serverPlayer.getId(), serverPlayer.getEntityData().packDirty()), iterable);
    }

    protected static void sendPacketNearby(Packet<?> packet, Iterable<Player> iterable) {
        for (Player player : iterable) {
            NMSImpl.sendPacket(player, packet);
        }
    }

    static {
        cao = nL.h("9dnQMAEGAxFC2WZYxfVJo928yZlerN47jJJq2E/ij8CllU0=", 422945691);
        can = Maps.newEnumMap(lh.class);
        can.put(lh.ARM_SWING, 0);
        can.put(lh.LEAVE_BED, 2);
        can.put(lh.ARM_SWING_OFFHAND, 3);
        can.put(lh.CRIT, 4);
        can.put(lh.MAGIC_CRIT, 5);
    }
}

