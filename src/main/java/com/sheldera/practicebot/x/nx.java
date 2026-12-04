/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundSetEquipmentPacket
 *  net.minecraft.server.level.ServerEntity
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.server.network.ServerPlayerConnection
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.Entity$RemovalReason
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.item.ItemStack
 *  org.bukkit.craftbukkit.entity.CraftPlayer
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.Lists;
import com.mojang.datafixers.util.Pair;
import com.sheldera.nexusnpc.nms.v26_2_R1.util.NMSImpl;
import com.sheldera.practicebot.x.kV;
import com.sheldera.practicebot.x.kW;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundSetEquipmentPacket;
import net.minecraft.server.level.ServerEntity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerPlayerConnection;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import org.bukkit.craftbukkit.entity.CraftPlayer;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

public class nx
implements kV {
    final /* synthetic */ Entity bZz;
    final /* synthetic */ ServerEntity bZA;
    final /* synthetic */ Set bZB;
    final /* synthetic */ kW bZC;
    final /* synthetic */ Map bZD;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public nx(NMSImpl nMSImpl, Entity entity, ServerEntity serverEntity, Set set, kW kW2, Map map) {
        this.bZz = entity;
        this.bZA = serverEntity;
        this.bZB = set;
        this.bZC = kW2;
        this.bZD = map;
    }

    @Override
    public void link(Player player) {
        ServerPlayer serverPlayer = (ServerPlayer)NMSImpl.b((LivingEntity)player);
        this.bZz.unsetRemoved();
        this.bZA.addPairing(serverPlayer);
        this.bZB.add(serverPlayer.connection);
        this.bZC.a(serverPlayer.getUUID(), object -> serverPlayer.connection.send((Packet)object));
    }

    @Override
    public void run() {
        if (this.bZz instanceof net.minecraft.world.entity.LivingEntity) {
            boolean bl2 = false;
            net.minecraft.world.entity.LivingEntity livingEntity = (net.minecraft.world.entity.LivingEntity)this.bZz;
            for (EquipmentSlot equipmentSlot : EquipmentSlot.values()) {
                ItemStack itemStack = this.bZD.getOrDefault(equipmentSlot, ItemStack.EMPTY);
                ItemStack itemStack2 = livingEntity.getItemBySlot(equipmentSlot);
                if (!bl2 && livingEntity.equipmentHasChanged(itemStack, itemStack2)) {
                    bl2 = true;
                }
                this.bZD.put(equipmentSlot, itemStack2);
            }
            if (bl2) {
                ArrayList arrayList = new ArrayList();
                for (EquipmentSlot equipmentSlot : EquipmentSlot.values()) {
                    arrayList.add(Pair.of((Object)equipmentSlot, (Object)((ItemStack)this.bZD.get(equipmentSlot))));
                }
                this.bZC.ao(new ClientboundSetEquipmentPacket(this.bZz.getId(), (List)arrayList));
            }
        }
        this.bZA.sendChanges();
    }

    @Override
    public void unlink(Player player) {
        ServerPlayer serverPlayer = (ServerPlayer)NMSImpl.b((LivingEntity)player);
        this.bZA.removePairing(serverPlayer);
        this.bZB.remove(serverPlayer.connection);
        this.bZC.q(serverPlayer.getUUID());
    }

    @Override
    public void unlinkAll(Consumer<Player> consumer) {
        this.bZz.remove(Entity.RemovalReason.DISCARDED);
        for (ServerPlayerConnection serverPlayerConnection : Lists.newArrayList((Iterable)this.bZB)) {
            CraftPlayer craftPlayer = serverPlayerConnection.getPlayer().getBukkitEntity();
            this.unlink((Player)craftPlayer);
            if (consumer == null) continue;
            consumer.accept((Player)craftPlayer);
        }
        this.bZB.clear();
    }
}

