/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.PacketPlayOutEntityEquipment
 *  net.minecraft.server.level.EntityPlayer
 *  net.minecraft.server.level.EntityTrackerEntry
 *  net.minecraft.server.network.ServerPlayerConnection
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.Entity$RemovalReason
 *  net.minecraft.world.entity.EntityLiving
 *  net.minecraft.world.entity.EnumItemSlot
 *  net.minecraft.world.item.ItemStack
 *  org.bukkit.craftbukkit.v1_21_R7.entity.CraftPlayer
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.Lists;
import com.mojang.datafixers.util.Pair;
import com.sheldera.nexusnpc.nms.v1_21_R7.util.NMSImpl;
import com.sheldera.practicebot.x.kV;
import com.sheldera.practicebot.x.kW;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.PacketPlayOutEntityEquipment;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.server.level.EntityTrackerEntry;
import net.minecraft.server.network.ServerPlayerConnection;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.EnumItemSlot;
import net.minecraft.world.item.ItemStack;
import org.bukkit.craftbukkit.v1_21_R7.entity.CraftPlayer;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

public class lW
implements kV {
    final /* synthetic */ Entity bRb;
    final /* synthetic */ EntityTrackerEntry bRc;
    final /* synthetic */ Set bRd;
    final /* synthetic */ kW bRe;
    final /* synthetic */ Map bRf;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public lW(NMSImpl nMSImpl, Entity entity, EntityTrackerEntry entityTrackerEntry, Set set, kW kW2, Map map) {
        this.bRb = entity;
        this.bRc = entityTrackerEntry;
        this.bRd = set;
        this.bRe = kW2;
        this.bRf = map;
    }

    @Override
    public void link(Player player) {
        EntityPlayer entityPlayer = (EntityPlayer)NMSImpl.a((LivingEntity)player);
        this.bRb.ej();
        this.bRc.b(entityPlayer);
        this.bRd.add(entityPlayer.g);
        this.bRe.a(entityPlayer.cY(), object -> entityPlayer.g.b((Packet)object));
    }

    @Override
    public void run() {
        if (this.bRb instanceof EntityLiving) {
            boolean bl2 = false;
            EntityLiving entityLiving = (EntityLiving)this.bRb;
            for (EnumItemSlot enumItemSlot : EnumItemSlot.values()) {
                ItemStack itemStack = this.bRf.getOrDefault(enumItemSlot, ItemStack.l);
                ItemStack itemStack2 = entityLiving.a(enumItemSlot);
                if (!bl2 && entityLiving.a(itemStack, itemStack2)) {
                    bl2 = true;
                }
                this.bRf.put(enumItemSlot, itemStack2);
            }
            if (bl2) {
                ArrayList arrayList = new ArrayList();
                for (EnumItemSlot enumItemSlot : EnumItemSlot.values()) {
                    arrayList.add(Pair.of((Object)enumItemSlot, (Object)((ItemStack)this.bRf.get(enumItemSlot))));
                }
                this.bRe.ao(new PacketPlayOutEntityEquipment(this.bRb.aA(), (List)arrayList));
            }
        }
        this.bRc.a();
    }

    @Override
    public void unlink(Player player) {
        EntityPlayer entityPlayer = (EntityPlayer)NMSImpl.a((LivingEntity)player);
        this.bRc.a(entityPlayer);
        this.bRd.remove(entityPlayer.g);
        this.bRe.q(entityPlayer.cY());
    }

    @Override
    public void unlinkAll(Consumer<Player> consumer) {
        this.bRb.a(Entity.RemovalReason.b);
        for (ServerPlayerConnection serverPlayerConnection : Lists.newArrayList((Iterable)this.bRd)) {
            CraftPlayer craftPlayer = serverPlayerConnection.p().getBukkitEntity();
            this.unlink((Player)craftPlayer);
            if (consumer == null) continue;
            consumer.accept((Player)craftPlayer);
        }
        this.bRd.clear();
    }
}

