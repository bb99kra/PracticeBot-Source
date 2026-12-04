/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.entity.AbstractHorse
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Horse
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Player
 *  org.bukkit.entity.minecart.StorageMinecart
 *  org.bukkit.event.Listener
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.InventoryHolder
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.PlayerInventory
 */
package com.sheldera.nexusnpc.api.trait.trait;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.trait.trait.Equipment;
import com.sheldera.nexusnpc.api.trait.trait.Equipment$EquipmentSlot;
import com.sheldera.nexusnpc.api.trait.trait.Inventory$1;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.ItemStorage;
import com.sheldera.nexusnpc.api.util.SpigotUtil$InventoryViewAPI;
import com.sheldera.practicebot.x.nL;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.bukkit.Bukkit;
import org.bukkit.entity.AbstractHorse;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Horse;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.minecart.StorageMinecart;
import org.bukkit.event.Listener;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;

@TraitName(value="inventory")
public class Inventory
extends Trait {
    ItemStack[] contents;
    private boolean registeredListener;
    private org.bukkit.inventory.Inventory view;
    final Set<SpigotUtil$InventoryViewAPI> viewers = new HashSet<SpigotUtil$InventoryViewAPI>();
    private static boolean SUPPORT_ABSTRACT_HORSE;
    static boolean SUPPORT_GET_STORAGE_CONTENTS;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;
    private static final /* synthetic */ String $e$6;

    public Inventory() {
        super($e$0);
        this.contents = new ItemStack[72];
    }

    public ItemStack[] getContents() {
        if (this.view != null && !this.viewers.isEmpty()) {
            return this.view.getContents();
        }
        this.saveContents(this.npc.jw());
        return this.contents;
    }

    public org.bukkit.inventory.Inventory getInventoryView() {
        return this.view;
    }

    @Override
    public void load(DataKey dataKey) {
        this.contents = this.parseContents(dataKey);
    }

    @Override
    public void onDespawn() {
        this.saveContents(this.npc.jw());
    }

    @Override
    public void onSpawn() {
        this.setContents(this.contents);
        int n2 = this.npc.jw() instanceof Player ? 36 : (this.npc.jw() instanceof InventoryHolder ? ((InventoryHolder)this.npc.jw()).getInventory().getSize() : this.contents.length);
        int n3 = n2 % 9;
        if (n3 != 0) {
            n2 += 9 - n3;
        }
        if (n2 > 54) {
            n2 = 54;
        }
        if (n2 < 9) {
            n2 = 9;
        }
        String string = this.npc.jx().length() >= 19 ? this.npc.jx().substring(0, 19) + $e$1 : this.npc.jx();
        this.view = Bukkit.createInventory((InventoryHolder)(this.npc.jw() instanceof InventoryHolder ? (InventoryHolder)this.npc.jw() : null), (int)n2, (String)(string + $e$2));
        for (int i2 = 0; i2 < this.view.getSize(); ++i2) {
            this.view.setItem(i2, this.contents[i2]);
        }
    }

    public void openInventory(Player player) {
        this.saveContents(this.npc.jw());
        if (!this.registeredListener) {
            this.registeredListener = true;
            Bukkit.getPluginManager().registerEvents((Listener)new Inventory$1(this), NexusCoreAPI.im());
        }
        for (int i2 = 0; i2 < this.view.getSize() && i2 < this.contents.length; ++i2) {
            this.view.setItem(i2, this.contents[i2]);
        }
        this.viewers.add(new SpigotUtil$InventoryViewAPI(player.openInventory(this.view)));
    }

    private ItemStack[] parseContents(DataKey dataKey) {
        ItemStack[] itemStackArray = new ItemStack[72];
        for (DataKey dataKey2 : dataKey.ok()) {
            itemStackArray[Integer.parseInt((String)dataKey2.name())] = ItemStorage.u(dataKey2);
        }
        return itemStackArray;
    }

    @Override
    public void run() {
        if (this.viewers.isEmpty()) {
            return;
        }
        Iterator<SpigotUtil$InventoryViewAPI> iterator = this.viewers.iterator();
        while (iterator.hasNext()) {
            SpigotUtil$InventoryViewAPI spigotUtil$InventoryViewAPI = iterator.next();
            if (spigotUtil$InventoryViewAPI.le().isValid()) continue;
            spigotUtil$InventoryViewAPI.close();
            iterator.remove();
        }
    }

    @Override
    public void save(DataKey dataKey) {
        if (this.npc.nv()) {
            this.saveContents(this.npc.jw());
        }
        int n2 = 0;
        for (ItemStack itemStack : this.contents) {
            dataKey.B(String.valueOf(n2));
            if (itemStack != null) {
                ItemStorage.a(dataKey.z1(String.valueOf(n2)), itemStack);
            }
            ++n2;
        }
    }

    private void saveContents(Entity entity) {
        if (entity == null) {
            return;
        }
        if (this.view != null && !this.viewers.isEmpty()) {
            this.contents = this.view.getContents();
        } else if (entity instanceof InventoryHolder) {
            this.contents = SUPPORT_GET_STORAGE_CONTENTS ? ((InventoryHolder)entity).getInventory().getStorageContents() : ((InventoryHolder)entity).getInventory().getContents();
        }
    }

    public void setContents(ItemStack[] itemStackArray) {
        int n2;
        this.contents = Arrays.copyOf(itemStackArray, 72);
        PlayerInventory playerInventory = null;
        int n3 = -1;
        if (this.npc.jw() instanceof Player) {
            playerInventory = ((Player)this.npc.jw()).getInventory();
            n3 = 36;
        } else if (this.npc.jw() instanceof StorageMinecart) {
            playerInventory = ((StorageMinecart)this.npc.jw()).getInventory();
        }
        if (SUPPORT_ABSTRACT_HORSE && this.npc.jw() instanceof AbstractHorse) {
            playerInventory = ((AbstractHorse)this.npc.jw()).getInventory();
        } else if (!SUPPORT_ABSTRACT_HORSE && this.npc.jw() instanceof Horse) {
            playerInventory = ((Horse)this.npc.jw()).getInventory();
        }
        if (playerInventory == null) {
            return;
        }
        if (n3 == -1) {
            n3 = playerInventory.getSize();
        }
        for (n2 = 0; n2 < n3; ++n2) {
            if (n2 >= itemStackArray.length) continue;
            playerInventory.setItem(n2, itemStackArray[n2]);
        }
        if (this.view == null) {
            return;
        }
        for (n2 = 0; n2 < n3; ++n2) {
            if (n2 >= itemStackArray.length || n2 >= this.view.getSize()) continue;
            this.view.setItem(n2, itemStackArray[n2]);
        }
    }

    public void setItem(int n2, ItemStack itemStack) {
        if (itemStack != null) {
            itemStack = itemStack.clone();
        }
        if (this.view != null && this.view.getSize() > n2) {
            this.view.setItem(n2, itemStack);
        } else if (this.contents.length > n2) {
            this.contents[n2] = itemStack;
        } else {
            throw new IndexOutOfBoundsException();
        }
        if (this.npc.jw() instanceof InventoryHolder) {
            ((InventoryHolder)this.npc.jw()).getInventory().setItem(n2, itemStack);
        }
        if (n2 == 0 && this.npc.jw() instanceof LivingEntity) {
            this.npc.l(Equipment.class).set(Equipment$EquipmentSlot.HAND, itemStack);
        }
    }

    void setItemInHand(ItemStack itemStack) {
        if (itemStack != null) {
            itemStack = itemStack.clone();
        }
        if (this.view != null && this.view.getSize() > 0) {
            this.view.setItem(0, itemStack);
        } else if (this.contents.length > 0) {
            this.contents[0] = itemStack;
        }
    }

    public String toString() {
        return $e$3 + Arrays.toString(this.contents) + $e$4;
    }

    static /* synthetic */ NPC access$000(Inventory inventory) {
        return inventory.npc;
    }

    static /* synthetic */ NPC access$100(Inventory inventory) {
        return inventory.npc;
    }

    static /* synthetic */ NPC access$200(Inventory inventory) {
        return inventory.npc;
    }

    static /* synthetic */ NPC access$300(Inventory inventory) {
        return inventory.npc;
    }

    static /* synthetic */ NPC access$400(Inventory inventory) {
        return inventory.npc;
    }

    static /* synthetic */ NPC access$500(Inventory inventory) {
        return inventory.npc;
    }

    static /* synthetic */ NPC access$600(Inventory inventory) {
        return inventory.npc;
    }

    static {
        $e$0 = nL.h("nakcuYrNpsCx", 783531591);
        $e$1 = nL.h("bw==", 920981488);
        $e$2 = nL.h("HKljFcswkHP04gfq", -172254727);
        $e$3 = nL.h("BQsE7pnLuewu1g==", 862010965);
        $e$4 = nL.h("/w==", -35053133);
        $e$5 = nL.h("01ZOlgugfV2BLrTDlgUwou8656a88NZsz7ksHcrrQQ==", -1740674306);
        $e$6 = nL.h("kWWWYRX8J+kJWe4KagY8WzWW", -790022599);
        SUPPORT_ABSTRACT_HORSE = false;
        SUPPORT_GET_STORAGE_CONTENTS = false;
        try {
            SUPPORT_ABSTRACT_HORSE = Class.forName($e$5) != null;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            SUPPORT_GET_STORAGE_CONTENTS = org.bukkit.inventory.Inventory.class.getMethod($e$6, new Class[0]) != null;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

