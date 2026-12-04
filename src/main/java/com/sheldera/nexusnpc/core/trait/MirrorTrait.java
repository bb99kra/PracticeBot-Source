/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  org.bukkit.Material
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.inventory.EquipmentSlot
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.nexusnpc.core.trait;

import com.google.common.collect.ImmutableMap;
import com.sheldera.nexusnpc.api.event.DespawnReason;
import com.sheldera.nexusnpc.api.event.NPCSeenByPlayerEvent;
import com.sheldera.nexusnpc.api.event.SpawnReason;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitEventHandler;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.trait.trait.Equipment;
import com.sheldera.nexusnpc.api.trait.trait.Equipment$EquipmentSlot;
import com.sheldera.practicebot.x.nL;
import java.util.Map;
import java.util.function.BiFunction;
import org.bukkit.Material;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;

@TraitName(value="mirrortrait")
public class MirrorTrait
extends Trait {
    @Persist
    private volatile boolean enabled;
    private volatile BiFunction<Player, Equipment$EquipmentSlot, ItemStack> equipmentFunction;
    @Persist
    private volatile boolean mirrorEquipment;
    @Persist
    private volatile boolean mirrorName;
    private static final Map<EquipmentSlot, ItemStack> EMPTY_EQUIPMENT_MAP;
    private static final BiFunction<Player, Equipment$EquipmentSlot, ItemStack> MIRROR_EQUIPMENT;
    private static final /* synthetic */ String $e$0;

    public MirrorTrait() {
        super($e$0);
    }

    public BiFunction<Player, Equipment$EquipmentSlot, ItemStack> getEquipmentFunction() {
        return this.mirrorEquipment && this.equipmentFunction == null ? MIRROR_EQUIPMENT : this.equipmentFunction;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public boolean isMirroring(Player player) {
        return this.enabled;
    }

    public boolean isMirroringEquipment() {
        return this.mirrorEquipment;
    }

    public boolean mirrorName() {
        return this.mirrorName;
    }

    @TraitEventHandler(nO=@EventHandler(ignoreCancelled=true, priority=EventPriority.MONITOR))
    private void onSeenByPlayer(NPCSeenByPlayerEvent nPCSeenByPlayerEvent) {
        if (!this.isMirroringEquipment() || !this.npc.o(Equipment.class)) {
            return;
        }
        for (ItemStack itemStack : this.npc.l(Equipment.class).getEquipment()) {
            if (itemStack == null || itemStack.getType() == Material.AIR) continue;
            return;
        }
        nPCSeenByPlayerEvent.le().sendEquipmentChange((LivingEntity)this.npc.jw(), EMPTY_EQUIPMENT_MAP);
    }

    public void setEnabled(boolean bl2) {
        if (this.enabled == bl2) {
            return;
        }
        this.enabled = bl2;
        if (this.npc.nv()) {
            this.npc.a(DespawnReason.PENDING_RESPAWN);
            this.npc.a(this.npc.nr(), SpawnReason.RESPAWN);
        }
    }

    public void setEquipmentFunction(BiFunction<Player, Equipment$EquipmentSlot, ItemStack> biFunction) {
        this.equipmentFunction = biFunction;
    }

    public void setMirrorEquipment(boolean bl2) {
        this.mirrorEquipment = bl2;
    }

    public void setMirrorName(boolean bl2) {
        this.mirrorName = bl2;
    }

    static {
        $e$0 = nL.h("IjQP6GIP46Ab58o=", -1905755671);
        EMPTY_EQUIPMENT_MAP = ImmutableMap.of((Object)EquipmentSlot.HAND, (Object)new ItemStack(Material.AIR, 1));
        MIRROR_EQUIPMENT = (player, equipment$EquipmentSlot) -> player.getInventory().getItem(equipment$EquipmentSlot.toBukkit());
    }
}

