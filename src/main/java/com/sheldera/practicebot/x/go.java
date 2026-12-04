/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.retrooper.packetevents.event.PacketListener
 *  com.github.retrooper.packetevents.event.PacketSendEvent
 *  com.github.retrooper.packetevents.protocol.packettype.PacketType$Play$Server
 *  com.github.retrooper.packetevents.protocol.player.Equipment
 *  com.github.retrooper.packetevents.protocol.player.EquipmentSlot
 *  com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityEquipment
 *  io.github.retrooper.packetevents.util.SpigotConversionUtil
 *  org.bukkit.World
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.x;

import com.github.retrooper.packetevents.event.PacketListener;
import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.protocol.packettype.PacketType;
import com.github.retrooper.packetevents.protocol.player.EquipmentSlot;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityEquipment;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.trait.Equipment;
import com.sheldera.nexusnpc.api.trait.trait.Equipment$EquipmentSlot;
import com.sheldera.nexusnpc.core.trait.MirrorTrait;
import com.sheldera.practicebot.x.gh;
import com.sheldera.practicebot.x.gn;
import com.sheldera.practicebot.x.nL;
import io.github.retrooper.packetevents.util.SpigotConversionUtil;
import java.util.ArrayList;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

class go
implements PacketListener {
    final /* synthetic */ gh aTL;
    private static final /* synthetic */ String aTM;
    private static final /* synthetic */ String aTN;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    go(gn gn2, gh gh2) {
        this.aTL = gh2;
    }

    private Equipment$EquipmentSlot a(EquipmentSlot equipmentSlot) {
        if (equipmentSlot.name().equals(aTM)) {
            return Equipment$EquipmentSlot.BODY;
        }
        if (equipmentSlot.name().equals(aTN)) {
            return Equipment$EquipmentSlot.SADDLE;
        }
        switch (equipmentSlot) {
            case CHEST_PLATE: {
                return Equipment$EquipmentSlot.CHESTPLATE;
            }
            case BOOTS: {
                return Equipment$EquipmentSlot.BOOTS;
            }
            case HELMET: {
                return Equipment$EquipmentSlot.HELMET;
            }
            case LEGGINGS: {
                return Equipment$EquipmentSlot.LEGGINGS;
            }
            case MAIN_HAND: {
                return Equipment$EquipmentSlot.HAND;
            }
            case OFF_HAND: {
                return Equipment$EquipmentSlot.OFF_HAND;
            }
        }
        return null;
    }

    public void a(PacketSendEvent packetSendEvent) {
        if (packetSendEvent.getPacketType() != PacketType.Play.Server.ENTITY_EQUIPMENT) {
            return;
        }
        WrapperPlayServerEntityEquipment wrapperPlayServerEntityEquipment = new WrapperPlayServerEntityEquipment(packetSendEvent);
        Entity entity = SpigotConversionUtil.getEntityById((World)((Player)packetSendEvent.getPlayer()).getWorld(), (int)wrapperPlayServerEntityEquipment.getEntityId());
        NPC nPC = this.aTL.il().e(entity);
        if (nPC == null) {
            return;
        }
        MirrorTrait mirrorTrait = nPC.n(MirrorTrait.class);
        if (mirrorTrait != null && mirrorTrait.getEquipmentFunction() != null && mirrorTrait.isMirroring((Player)packetSendEvent.getPlayer())) {
            ArrayList<com.github.retrooper.packetevents.protocol.player.Equipment> arrayList = new ArrayList<com.github.retrooper.packetevents.protocol.player.Equipment>();
            arrayList.add(new com.github.retrooper.packetevents.protocol.player.Equipment(EquipmentSlot.CHEST_PLATE, SpigotConversionUtil.fromBukkitItemStack((ItemStack)mirrorTrait.getEquipmentFunction().apply((Player)packetSendEvent.getPlayer(), Equipment$EquipmentSlot.CHESTPLATE))));
            arrayList.add(new com.github.retrooper.packetevents.protocol.player.Equipment(EquipmentSlot.BOOTS, SpigotConversionUtil.fromBukkitItemStack((ItemStack)mirrorTrait.getEquipmentFunction().apply((Player)packetSendEvent.getPlayer(), Equipment$EquipmentSlot.BOOTS))));
            arrayList.add(new com.github.retrooper.packetevents.protocol.player.Equipment(EquipmentSlot.HELMET, SpigotConversionUtil.fromBukkitItemStack((ItemStack)mirrorTrait.getEquipmentFunction().apply((Player)packetSendEvent.getPlayer(), Equipment$EquipmentSlot.HELMET))));
            arrayList.add(new com.github.retrooper.packetevents.protocol.player.Equipment(EquipmentSlot.LEGGINGS, SpigotConversionUtil.fromBukkitItemStack((ItemStack)mirrorTrait.getEquipmentFunction().apply((Player)packetSendEvent.getPlayer(), Equipment$EquipmentSlot.LEGGINGS))));
            arrayList.add(new com.github.retrooper.packetevents.protocol.player.Equipment(EquipmentSlot.MAIN_HAND, SpigotConversionUtil.fromBukkitItemStack((ItemStack)mirrorTrait.getEquipmentFunction().apply((Player)packetSendEvent.getPlayer(), Equipment$EquipmentSlot.HAND))));
            arrayList.add(new com.github.retrooper.packetevents.protocol.player.Equipment(EquipmentSlot.MAIN_HAND, SpigotConversionUtil.fromBukkitItemStack((ItemStack)mirrorTrait.getEquipmentFunction().apply((Player)packetSendEvent.getPlayer(), Equipment$EquipmentSlot.OFF_HAND))));
            wrapperPlayServerEntityEquipment.setEquipment(arrayList);
            wrapperPlayServerEntityEquipment.write();
            return;
        }
        Equipment equipment = nPC.n(Equipment.class);
        if (equipment == null) {
            return;
        }
        boolean bl2 = false;
        for (com.github.retrooper.packetevents.protocol.player.Equipment equipment2 : wrapperPlayServerEntityEquipment.getEquipment()) {
            ItemStack itemStack;
            Equipment$EquipmentSlot equipment$EquipmentSlot = this.a(equipment2.getSlot());
            if (equipment$EquipmentSlot == null || (itemStack = equipment.getCosmetic(equipment$EquipmentSlot)) == null) continue;
            equipment2.setItem(SpigotConversionUtil.fromBukkitItemStack((ItemStack)itemStack));
            bl2 = true;
        }
        if (bl2) {
            wrapperPlayServerEntityEquipment.write();
        }
    }

    static {
        aTM = nL.h("4LWwPg==", 1935012075);
        aTN = nL.h("IZtxJ+14", -121727661);
    }
}

