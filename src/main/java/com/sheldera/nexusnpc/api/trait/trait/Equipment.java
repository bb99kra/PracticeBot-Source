/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.Maps
 *  org.bukkit.Bukkit
 *  org.bukkit.Material
 *  org.bukkit.entity.AbstractHorse
 *  org.bukkit.entity.ArmorStand
 *  org.bukkit.entity.Enderman
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Event
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.inventory.EntityEquipment
 *  org.bukkit.inventory.EquipmentSlot
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.nexusnpc.api.trait.trait;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.sheldera.nexusnpc.api.event.NPCSeenByPlayerEvent;
import com.sheldera.nexusnpc.api.npc.NPC$NPCUpdate;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitEventHandler;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.trait.trait.Equipment$EquipmentSlot;
import com.sheldera.nexusnpc.api.trait.trait.Equipment$NPCChangeEquipmentEvent;
import com.sheldera.nexusnpc.api.trait.trait.Inventory;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.ItemStorage;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.nL;
import java.util.EnumMap;
import java.util.Locale;
import java.util.Map;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.AbstractHorse;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Enderman;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.inventory.EntityEquipment;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;

@TraitName(value="equipment")
public class Equipment
extends Trait {
    private final ItemStack[] cosmetic = new ItemStack[8];
    private final ItemStack[] equipment = new ItemStack[8];
    private static final Map<EquipmentSlot, ItemStack> EMPTY_EQUIPMENT_MAP;
    private static boolean SUPPORT_BODY;
    private static boolean SUPPORT_OFFHAND;
    private static boolean SUPPORT_SADDLE;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;
    private static final /* synthetic */ String $e$6;
    private static final /* synthetic */ String $e$7;
    private static final /* synthetic */ String $e$8;
    private static final /* synthetic */ String $e$9;
    private static final /* synthetic */ String $e$a;

    public Equipment() {
        super($e$0);
    }

    private ItemStack clone(ItemStack itemStack) {
        return itemStack == null || itemStack.getType() == Material.AIR ? null : itemStack.clone();
    }

    public ItemStack get(Equipment$EquipmentSlot equipment$EquipmentSlot) {
        int n2 = equipment$EquipmentSlot.getIndex();
        if (this.npc.jw() instanceof Enderman && n2 != 0) {
            throw new IllegalArgumentException($e$1);
        }
        return this.equipment[n2] == null ? null : this.equipment[n2].clone();
    }

    public ItemStack getCosmetic(Equipment$EquipmentSlot equipment$EquipmentSlot) {
        return this.cosmetic[equipment$EquipmentSlot.getIndex()] == null ? null : this.cosmetic[equipment$EquipmentSlot.getIndex()].clone();
    }

    public ItemStack[] getCosmeticEquipment() {
        return this.cosmetic;
    }

    public ItemStack[] getEquipment() {
        return this.equipment;
    }

    public Map<Equipment$EquipmentSlot, ItemStack> getEquipmentBySlot() {
        EnumMap enumMap = Maps.newEnumMap(Equipment$EquipmentSlot.class);
        for (Equipment$EquipmentSlot equipment$EquipmentSlot : Equipment$EquipmentSlot.values()) {
            enumMap.put(equipment$EquipmentSlot, this.equipment[equipment$EquipmentSlot.getIndex()] == null ? null : this.equipment[equipment$EquipmentSlot.getIndex()].clone());
        }
        return enumMap;
    }

    private EntityEquipment getEquipmentFromEntity(Entity entity) {
        if (entity instanceof LivingEntity) {
            return ((LivingEntity)entity).getEquipment();
        }
        throw new IllegalStateException($e$2);
    }

    @Override
    public void load(DataKey dataKey) {
        for (Equipment$EquipmentSlot equipment$EquipmentSlot : Equipment$EquipmentSlot.values()) {
            String string = equipment$EquipmentSlot.name().toLowerCase(Locale.ROOT);
            if (dataKey.A(string)) {
                this.equipment[equipment$EquipmentSlot.getIndex()] = ItemStorage.u(dataKey.z1(string));
            }
            if (!dataKey.A($e$3 + string)) continue;
            this.cosmetic[equipment$EquipmentSlot.getIndex()] = ItemStorage.u(dataKey.z1($e$3 + string));
        }
    }

    @Override
    public void onAttach() {
        this.npc.b(NPC$NPCUpdate.PACKET);
        this.run();
    }

    @TraitEventHandler(nO=@EventHandler(ignoreCancelled=true, priority=EventPriority.MONITOR))
    private void onSeenByPlayer(NPCSeenByPlayerEvent nPCSeenByPlayerEvent) {
        for (ItemStack itemStack : this.equipment) {
            if (itemStack == null || itemStack.getType() == Material.AIR) continue;
            return;
        }
        boolean bl2 = false;
        for (ItemStack itemStack : this.cosmetic) {
            if (itemStack == null || itemStack.getType() == Material.AIR) continue;
            bl2 = true;
            break;
        }
        if (!bl2) {
            return;
        }
        nPCSeenByPlayerEvent.le().sendEquipmentChange((LivingEntity)this.npc.jw(), EMPTY_EQUIPMENT_MAP);
    }

    @Override
    public void onSpawn() {
        if (!(this.npc.jw() instanceof LivingEntity) && !(this.npc.jw() instanceof ArmorStand)) {
            return;
        }
        if (this.npc.jw() instanceof Enderman) {
            Enderman enderman = (Enderman)this.npc.jw();
            if (this.equipment[0] != null) {
                if (SpigotUtil.oG()) {
                    enderman.setCarriedBlock(this.equipment[0].getType().createBlockData());
                } else {
                    enderman.setCarriedMaterial(this.equipment[0].getData());
                }
            }
        } else {
            EntityEquipment entityEquipment = this.getEquipmentFromEntity(this.npc.jw());
            if (this.equipment[0] != null) {
                entityEquipment.setItemInHand(this.equipment[0]);
            }
            entityEquipment.setHelmet(this.equipment[1]);
            entityEquipment.setChestplate(this.equipment[2]);
            entityEquipment.setLeggings(this.equipment[3]);
            entityEquipment.setBoots(this.equipment[4]);
            if (SUPPORT_OFFHAND) {
                entityEquipment.setItemInOffHand(this.equipment[5]);
            }
            if (this.supportsBodySlot()) {
                entityEquipment.setItem(EquipmentSlot.BODY, this.equipment[6]);
            }
        }
        if (this.npc.jw() instanceof Player) {
            ((Player)this.npc.jw()).updateInventory();
        }
    }

    @Override
    public void run() {
        if (!(this.npc.jw() instanceof LivingEntity) || !this.npc.a(NPC$NPCUpdate.PACKET)) {
            return;
        }
        if (this.npc.jw() instanceof Enderman) {
            Enderman enderman = (Enderman)this.npc.jw();
            if (this.equipment[0] != null) {
                this.equipment[0] = SpigotUtil.oG() ? new ItemStack(enderman.getCarriedBlock().getMaterial(), 1) : enderman.getCarriedMaterial().toItemStack(1);
            }
        } else {
            EntityEquipment entityEquipment = this.getEquipmentFromEntity(this.npc.jw());
            this.equipment[0] = this.clone(entityEquipment.getItemInHand());
            this.equipment[1] = this.clone(entityEquipment.getHelmet());
            this.equipment[2] = this.clone(entityEquipment.getChestplate());
            this.equipment[3] = this.clone(entityEquipment.getLeggings());
            this.equipment[4] = this.clone(entityEquipment.getBoots());
            if (SUPPORT_OFFHAND) {
                this.equipment[5] = this.clone(entityEquipment.getItemInOffHand());
            }
            if (SUPPORT_BODY && this.supportsBodySlot()) {
                this.equipment[6] = this.clone(entityEquipment.getItem(EquipmentSlot.BODY));
            }
            if (SUPPORT_SADDLE && this.supportsSaddleSlot()) {
                this.equipment[7] = this.clone(entityEquipment.getItem(EquipmentSlot.SADDLE));
            }
        }
    }

    @Override
    public void save(DataKey dataKey) {
        for (Equipment$EquipmentSlot equipment$EquipmentSlot : Equipment$EquipmentSlot.values()) {
            this.saveOrRemove(dataKey.z1(equipment$EquipmentSlot.name().toLowerCase(Locale.ROOT)), this.equipment[equipment$EquipmentSlot.getIndex()]);
            this.saveOrRemove(dataKey.z1($e$3 + equipment$EquipmentSlot.name().toLowerCase(Locale.ROOT)), this.cosmetic[equipment$EquipmentSlot.getIndex()]);
        }
    }

    private void saveOrRemove(DataKey dataKey, ItemStack itemStack) {
        if (itemStack != null) {
            ItemStorage.a(dataKey, itemStack);
        } else if (dataKey.A("")) {
            dataKey.B("");
        }
    }

    public void set(Equipment$EquipmentSlot equipment$EquipmentSlot, ItemStack itemStack) {
        if (Equipment$NPCChangeEquipmentEvent.getHandlerList().getRegisteredListeners().length > 0) {
            Bukkit.getPluginManager().callEvent((Event)new Equipment$NPCChangeEquipmentEvent(this.npc, equipment$EquipmentSlot, itemStack));
        }
        int n2 = equipment$EquipmentSlot.getIndex();
        if (itemStack != null) {
            itemStack = itemStack.getType() == Material.AIR ? null : itemStack.clone();
        }
        this.equipment[n2] = itemStack;
        if (n2 == 0) {
            this.npc.l(Inventory.class).setItemInHand(itemStack);
        }
        if (!(this.npc.jw() instanceof LivingEntity) && !(this.npc.jw() instanceof ArmorStand)) {
            return;
        }
        if (this.npc.jw() instanceof Enderman) {
            if (n2 != 0) {
                throw new UnsupportedOperationException($e$4);
            }
            if (SpigotUtil.oG()) {
                ((Enderman)this.npc.jw()).setCarriedBlock(itemStack.getType().createBlockData());
            } else {
                ((Enderman)this.npc.jw()).setCarriedMaterial(itemStack.getData());
            }
        } else {
            EntityEquipment entityEquipment = this.getEquipmentFromEntity(this.npc.jw());
            switch (n2) {
                case 0: {
                    entityEquipment.setItemInHand(itemStack);
                    break;
                }
                case 1: {
                    entityEquipment.setHelmet(itemStack);
                    break;
                }
                case 2: {
                    entityEquipment.setChestplate(itemStack);
                    break;
                }
                case 3: {
                    entityEquipment.setLeggings(itemStack);
                    break;
                }
                case 4: {
                    entityEquipment.setBoots(itemStack);
                    break;
                }
                case 5: {
                    if (!SUPPORT_OFFHAND) break;
                    entityEquipment.setItemInOffHand(itemStack);
                    break;
                }
                case 6: {
                    if (!SUPPORT_BODY || !this.supportsBodySlot()) break;
                    entityEquipment.setItem(EquipmentSlot.BODY, itemStack);
                    break;
                }
                case 7: {
                    if (!SUPPORT_SADDLE || !this.supportsSaddleSlot()) break;
                    entityEquipment.setItem(EquipmentSlot.SADDLE, itemStack);
                    break;
                }
                default: {
                    throw new IllegalArgumentException($e$5);
                }
            }
        }
        if (this.npc.jw() instanceof Player) {
            ((Player)this.npc.jw()).updateInventory();
        }
    }

    public void setCosmetic(Equipment$EquipmentSlot equipment$EquipmentSlot, ItemStack itemStack) {
        this.cosmetic[equipment$EquipmentSlot.getIndex()] = itemStack == null ? null : itemStack.clone();
    }

    private boolean supportsBodySlot() {
        return this.npc.jw().getType().name().equals($e$6) || this.npc.jw().getType() == EntityType.WOLF || this.npc.jw() instanceof AbstractHorse;
    }

    private boolean supportsSaddleSlot() {
        return this.npc.jw().getType().name().equals($e$7) || this.npc.jw().getType() == EntityType.PIG || this.npc.jw() instanceof AbstractHorse;
    }

    static {
        $e$0 = nL.h("laCJ3XOCWbbk", 1471440232);
        $e$1 = nL.h("0Vxp2AKHKuh5brv6cnNuizqBKoR3LNZQOI00", -391833115);
        $e$2 = nL.h("edjo7N5Ih7h7KjSm1Qs7JZxxYSG9i2hmA/2Fsg==", -1191685387);
        $e$3 = nL.h("knDZ0SExGQ8A", 460971652);
        $e$4 = nL.h("J6x37AfSEmaQWQc7RHpMnzdQTiZFGtmK+79MjeykYg==", 931395735);
        $e$5 = nL.h("8kTJRlAOjdcX2duuJktwNdV3eL/KRv/hx+z3ug==", -184945204);
        $e$6 = nL.h("jMYB3ZfRQiqm+lM=", -1048739710);
        $e$7 = nL.h("Dcv+NlwmnA==", 1232717044);
        $e$8 = nL.h("6eDn9wUk4NDd5KByu9n+OA==", 684256680);
        $e$9 = nL.h("Z4baEA==", -927077864);
        $e$a = nL.h("dcGE/Ui+", -324786058);
        EMPTY_EQUIPMENT_MAP = ImmutableMap.of((Object)EquipmentSlot.HAND, (Object)new ItemStack(Material.AIR, 1));
        SUPPORT_BODY = false;
        SUPPORT_OFFHAND = true;
        SUPPORT_SADDLE = false;
        try {
            EntityEquipment.class.getMethod($e$8, ItemStack.class);
        }
        catch (Exception exception) {
            SUPPORT_OFFHAND = false;
        }
        for (EquipmentSlot equipmentSlot : EquipmentSlot.values()) {
            if (equipmentSlot.name().equals($e$9)) {
                SUPPORT_BODY = true;
            }
            if (!equipmentSlot.name().equals($e$a)) continue;
            SUPPORT_SADDLE = true;
        }
    }
}

