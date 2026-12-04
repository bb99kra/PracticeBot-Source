/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundHurtAnimationPacket
 *  net.minecraft.network.protocol.game.PacketPlayOutAnimation
 *  net.minecraft.network.protocol.game.PacketPlayOutEntityMetadata
 *  net.minecraft.server.level.EntityPlayer
 *  net.minecraft.world.EnumHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityLiving
 *  net.minecraft.world.entity.EntityPose
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.metadata.FixedMetadataValue
 *  org.bukkit.metadata.MetadataValue
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.Maps;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.nms.v1_21_R7.util.NMSImpl;
import com.sheldera.practicebot.x.lh;
import com.sheldera.practicebot.x.nL;
import java.util.Map;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundHurtAnimationPacket;
import net.minecraft.network.protocol.game.PacketPlayOutAnimation;
import net.minecraft.network.protocol.game.PacketPlayOutEntityMetadata;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.EntityPose;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.metadata.MetadataValue;

public class mh {
    private static final Map<lh, Integer> bRS;
    private static final /* synthetic */ String bRT;

    public static void play(lh lh2, Player player, Iterable<Player> iterable) {
        EntityPlayer entityPlayer = (EntityPlayer)NMSImpl.getHandle((Entity)player);
        if (bRS.containsKey((Object)lh2)) {
            mh.playDefaultAnimation(entityPlayer, iterable, bRS.get((Object)lh2));
            return;
        }
        switch (lh2) {
            case HURT: {
                mh.sendPacketNearby(new ClientboundHurtAnimationPacket((EntityLiving)entityPlayer), iterable);
                break;
            }
            case SNEAK: {
                entityPlayer.c(EntityPose.f);
                mh.a(iterable, entityPlayer);
                break;
            }
            case START_ELYTRA: {
                entityPlayer.gS();
                break;
            }
            case STOP_ELYTRA: {
                entityPlayer.fK();
                break;
            }
            case START_USE_MAINHAND_ITEM: {
                entityPlayer.c(EnumHand.a);
                mh.a(iterable, entityPlayer);
                entityPlayer.getBukkitEntity().setMetadata(bRT, (MetadataValue)new FixedMetadataValue(NexusCoreAPI.im(), (Object)entityPlayer.gc()));
                break;
            }
            case START_USE_OFFHAND_ITEM: {
                entityPlayer.c(EnumHand.b);
                mh.a(iterable, entityPlayer);
                entityPlayer.getBukkitEntity().setMetadata(bRT, (MetadataValue)new FixedMetadataValue(NexusCoreAPI.im(), (Object)entityPlayer.gc()));
                break;
            }
            case STOP_SNEAKING: {
                entityPlayer.c(EntityPose.a);
                mh.a(iterable, entityPlayer);
                break;
            }
            case STOP_USE_ITEM: {
                entityPlayer.gf();
                mh.a(iterable, entityPlayer);
                break;
            }
            default: {
                throw new UnsupportedOperationException();
            }
        }
    }

    protected static void playDefaultAnimation(EntityPlayer entityPlayer, Iterable<Player> iterable, int n2) {
        PacketPlayOutAnimation packetPlayOutAnimation = new PacketPlayOutAnimation((net.minecraft.world.entity.Entity)entityPlayer, n2);
        mh.sendPacketNearby(packetPlayOutAnimation, iterable);
    }

    private static void a(Iterable<Player> iterable, EntityPlayer entityPlayer) {
        if (!entityPlayer.aD().a()) {
            return;
        }
        mh.sendPacketNearby(new PacketPlayOutEntityMetadata(entityPlayer.aA(), entityPlayer.aD().b()), iterable);
    }

    protected static void sendPacketNearby(Packet<?> packet, Iterable<Player> iterable) {
        for (Player player : iterable) {
            NMSImpl.sendPacket(player, packet);
        }
    }

    static {
        bRT = nL.h("rSe1VSBv7WE/1iEGBKhueXNIQ0W7EdJwhakMOFN/FLwbKpI=", 1485450512);
        bRS = Maps.newEnumMap(lh.class);
        bRS.put(lh.ARM_SWING, 0);
        bRS.put(lh.LEAVE_BED, 2);
        bRS.put(lh.ARM_SWING_OFFHAND, 3);
        bRS.put(lh.CRIT, 4);
        bRS.put(lh.MAGIC_CRIT, 5);
    }
}

