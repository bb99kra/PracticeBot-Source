/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.event.Event$Result
 *  org.bukkit.event.inventory.InventoryType
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.InjectContext;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.gui.Menu;
import com.sheldera.nexusnpc.api.gui.MenuContext;
import com.sheldera.nexusnpc.api.gui.MenuPattern;
import com.sheldera.nexusnpc.api.gui.MenuSlot;
import com.sheldera.nexusnpc.api.gui.MenuSlots;
import com.sheldera.nexusnpc.api.gui.NexusInventoryClickEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.trait.Equipment;
import com.sheldera.nexusnpc.api.trait.trait.Equipment$EquipmentSlot;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.function.Function;
import org.bukkit.Material;
import org.bukkit.event.Event;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.ItemStack;

@Menu(mm="NPC Equipment", mn=InventoryType.CHEST, mk={3, 9})
@MenuSlots(mA={@MenuSlot(lX={0, 0}, my=Material.DIAMOND_SWORD, mx="Place in hand item below", mv=1), @MenuSlot(lX={0, 1}, mw={"SHIELD", "BARRIER", "FIRE"}, mx="Place offhand item below", mv=1), @MenuSlot(lX={0, 2}, my=Material.DIAMOND_HELMET, mx="Place helmet below", mv=1), @MenuSlot(lX={0, 3}, my=Material.DIAMOND_CHESTPLATE, mx="Place chestplate below", mv=1), @MenuSlot(lX={0, 4}, my=Material.DIAMOND_LEGGINGS, mx="Place leggings below", mv=1), @MenuSlot(lX={0, 5}, my=Material.DIAMOND_BOOTS, mx="Place boots below", mv=1), @MenuSlot(lX={0, 6}, my=Material.ELYTRA, mx="Place body item below", mv=1), @MenuSlot(lX={0, 7}, my=Material.SADDLE, mx="Place saddle item below", mv=1)})
@MenuPattern(mr={0, 8}, ms={@MenuSlot(mz=120, mw={"BARRIER", "FIRE"}, mm="<4>Unused")}, value="x\nx\nx")
public class gV
extends InventoryMenuPage {
    @InjectContext
    private NPC npc;
    private static final /* synthetic */ String bfB;
    private static final /* synthetic */ String bfC;
    private static final /* synthetic */ String bfD;
    private static final /* synthetic */ String bfE;

    @Override
    public void a(MenuContext menuContext) {
        Equipment equipment = this.npc.l(Equipment.class);
        Equipment$EquipmentSlot[] equipment$EquipmentSlotArray = new Equipment$EquipmentSlot[]{Equipment$EquipmentSlot.HAND, Equipment$EquipmentSlot.OFF_HAND, Equipment$EquipmentSlot.HELMET, Equipment$EquipmentSlot.CHESTPLATE, Equipment$EquipmentSlot.LEGGINGS, Equipment$EquipmentSlot.BOOTS, Equipment$EquipmentSlot.BODY, Equipment$EquipmentSlot.SADDLE};
        for (int i2 = 0; i2 < equipment$EquipmentSlotArray.length; ++i2) {
            Equipment$EquipmentSlot equipment$EquipmentSlot = equipment$EquipmentSlotArray[i2];
            menuContext.K(9 + i2).c(equipment.get(equipment$EquipmentSlot));
            if (equipment.getCosmetic(equipment$EquipmentSlot) != null) {
                menuContext.K(18 + i2).c(equipment.getCosmetic(equipment$EquipmentSlot));
            } else {
                menuContext.K(18 + i2).c(lp.c(lp.c(bfB, bfC), bfD, bfE));
            }
            Function<ItemStack, Boolean> function = itemStack -> true;
            switch (equipment$EquipmentSlot) {
                case BOOTS: 
                case LEGGINGS: {
                    function = itemStack -> lp.a(itemStack, equipment$EquipmentSlot) || itemStack.getType().name().endsWith(equipment$EquipmentSlot.name());
                    break;
                }
                case CHESTPLATE: {
                    function = itemStack -> lp.a(itemStack, equipment$EquipmentSlot) || itemStack.getType() == Material.ELYTRA || itemStack.getType().name().endsWith(equipment$EquipmentSlot.name());
                }
            }
            Function<ItemStack, Boolean> function2 = function;
            menuContext.K(9 + i2).a((NexusInventoryClickEvent nexusInventoryClickEvent) -> this.a(equipment$EquipmentSlot, (NexusInventoryClickEvent)((Object)nexusInventoryClickEvent), function2));
            menuContext.K(18 + i2).a((NexusInventoryClickEvent nexusInventoryClickEvent) -> this.b(equipment$EquipmentSlot, (NexusInventoryClickEvent)((Object)nexusInventoryClickEvent), function2));
        }
    }

    private void a(Equipment$EquipmentSlot equipment$EquipmentSlot, NexusInventoryClickEvent nexusInventoryClickEvent, Function<ItemStack, Boolean> function) {
        ItemStack itemStack = nexusInventoryClickEvent.mH();
        if (nexusInventoryClickEvent.isCancelled() || itemStack.getType() != Material.AIR && !function.apply(itemStack).booleanValue()) {
            nexusInventoryClickEvent.setResult(Event.Result.DENY);
            return;
        }
        this.npc.l(Equipment.class).set(equipment$EquipmentSlot, itemStack);
    }

    private void b(Equipment$EquipmentSlot equipment$EquipmentSlot, NexusInventoryClickEvent nexusInventoryClickEvent, Function<ItemStack, Boolean> function) {
        if (nexusInventoryClickEvent.mF().getType() == Material.AIR) {
            if (nexusInventoryClickEvent.mE().getType() == lp.c(bfB, bfC)) {
                nexusInventoryClickEvent.setCurrentItem(null);
                this.npc.l(Equipment.class).setCosmetic(equipment$EquipmentSlot, new ItemStack(Material.AIR, 1));
            } else if (nexusInventoryClickEvent.getCurrentItem() == null) {
                nexusInventoryClickEvent.setCurrentItem(lp.c(lp.c(bfB, bfC), bfD, bfE));
                this.npc.l(Equipment.class).setCosmetic(equipment$EquipmentSlot, null);
            } else if (nexusInventoryClickEvent.getCurrentItem() != null) {
                this.npc.l(Equipment.class).setCosmetic(equipment$EquipmentSlot, new ItemStack(Material.AIR, 1));
                return;
            }
            nexusInventoryClickEvent.setResult(Event.Result.DENY);
            return;
        }
        ItemStack itemStack = nexusInventoryClickEvent.mH();
        if (nexusInventoryClickEvent.isCancelled() || itemStack.getType() != Material.AIR && !function.apply(itemStack).booleanValue()) {
            nexusInventoryClickEvent.setResult(Event.Result.DENY);
            return;
        }
        this.npc.l(Equipment.class).setCosmetic(equipment$EquipmentSlot, itemStack);
    }

    static {
        bfB = nL.h("SDaOHr5BHA==", -1110663746);
        bfC = nL.h("V9bUbg==", -696890772);
        bfD = nL.h("cexliT+2/GCgXqE=", 364514108);
        bfE = nL.h("rbzRBXSJrfZE7O8/xb00qQyVLTaifmsmT4NywFwRTaonxKN4+IMqG76JBg==", 908456504);
    }
}

