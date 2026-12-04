/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Queues
 *  org.bukkit.Bukkit
 *  org.bukkit.Material
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.HandlerList
 *  org.bukkit.event.Listener
 *  org.bukkit.event.inventory.InventoryAction
 *  org.bukkit.event.inventory.InventoryClickEvent
 *  org.bukkit.event.inventory.InventoryCloseEvent
 *  org.bukkit.event.inventory.InventoryDragEvent
 *  org.bukkit.event.inventory.InventoryType
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.InventoryView
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.PlayerInventory
 */
package com.sheldera.nexusnpc.api.gui;

import com.google.common.collect.Lists;
import com.google.common.collect.Queues;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.gui.ClickHandler;
import com.sheldera.nexusnpc.api.gui.ForwardingInventory;
import com.sheldera.nexusnpc.api.gui.InventoryMenu$Bindable;
import com.sheldera.nexusnpc.api.gui.InventoryMenu$InventoryMenuInfo;
import com.sheldera.nexusnpc.api.gui.InventoryMenu$Invokable;
import com.sheldera.nexusnpc.api.gui.InventoryMenu$PageContext;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPattern;
import com.sheldera.nexusnpc.api.gui.InventoryMenuSlot;
import com.sheldera.nexusnpc.api.gui.InventoryMenuTransition;
import com.sheldera.nexusnpc.api.gui.Menu;
import com.sheldera.nexusnpc.api.gui.MenuContext;
import com.sheldera.nexusnpc.api.gui.MenuPattern;
import com.sheldera.nexusnpc.api.gui.MenuSlot;
import com.sheldera.nexusnpc.api.gui.MenuTransition;
import com.sheldera.nexusnpc.api.gui.NexusInventoryClickEvent;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil$InventoryViewAPI;
import com.sheldera.practicebot.x.nL;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;

public class InventoryMenu
implements Runnable,
Listener {
    private final List<Runnable> aBN = new ArrayList<Runnable>();
    private boolean aBO;
    private boolean aBP;
    private HumanEntity aBQ;
    private InventoryMenu$PageContext aBR;
    private final Deque<InventoryMenu$PageContext> aBS = Queues.newArrayDeque();
    private boolean aBT;
    private Collection<SpigotUtil$InventoryViewAPI> aBU = new ArrayList<SpigotUtil$InventoryViewAPI>();
    private static final Map<Class<? extends InventoryMenuPage>, InventoryMenu$InventoryMenuInfo> aBV;
    private static final /* synthetic */ String aBW;
    private static final /* synthetic */ String aBX;
    private static final /* synthetic */ String aBY;
    private static final /* synthetic */ String aBZ;

    public InventoryMenu(InventoryMenu$InventoryMenuInfo inventoryMenu$InventoryMenuInfo, InventoryMenuPage inventoryMenuPage) {
        this.a(inventoryMenu$InventoryMenuInfo, inventoryMenuPage, new HashMap<String, Object>());
    }

    private InventoryMenu(InventoryMenu$InventoryMenuInfo inventoryMenu$InventoryMenuInfo, Map<String, Object> map) {
        this.a(inventoryMenu$InventoryMenuInfo, inventoryMenu$InventoryMenuInfo.md(), map);
    }

    private boolean a(InventoryAction inventoryAction, InventoryAction[] inventoryActionArray) {
        for (InventoryAction inventoryAction2 : inventoryActionArray) {
            if (inventoryAction != inventoryAction2) continue;
            return true;
        }
        return inventoryActionArray.length == 0;
    }

    private void e(Runnable runnable) {
        this.aBN.add(runnable);
    }

    public void close() {
        HandlerList.unregisterAll((Listener)this);
        this.aBO = true;
        this.f(() -> {
            for (SpigotUtil$InventoryViewAPI spigotUtil$InventoryViewAPI : this.aBU) {
                if (this.aBR != null) {
                    this.aBR.aCp.a((HumanEntity)spigotUtil$InventoryViewAPI.le());
                }
                spigotUtil$InventoryViewAPI.close();
            }
            this.aBU.clear();
            this.aBO = false;
        });
    }

    public void b(HumanEntity humanEntity) {
        this.aBO = true;
        this.f(() -> {
            Iterator<SpigotUtil$InventoryViewAPI> iterator = this.aBU.iterator();
            while (iterator.hasNext()) {
                SpigotUtil$InventoryViewAPI spigotUtil$InventoryViewAPI = iterator.next();
                if (spigotUtil$InventoryViewAPI.le() != humanEntity) continue;
                spigotUtil$InventoryViewAPI.close();
                iterator.remove();
            }
            this.aBO = false;
        });
    }

    private InventoryMenuSlot a(int n2, MenuSlot menuSlot) {
        InventoryMenuSlot inventoryMenuSlot = this.aBR.aBH.K(n2);
        inventoryMenuSlot.a(menuSlot);
        return inventoryMenuSlot;
    }

    private InventoryMenuTransition a(int n2, MenuTransition menuTransition) {
        return new InventoryMenuTransition(this.aBR.aBH.K(n2), menuTransition.mC());
    }

    private int a(InventoryType inventoryType, int[] nArray) {
        switch (inventoryType) {
            case CHEST: {
                int n2 = nArray[0] * nArray[1];
                if (n2 % 9 != 0) {
                    n2 += 9 - n2 % 9;
                }
                nArray[0] = Math.min(54, n2) / 9;
                nArray[1] = 9;
                return Math.max(9, Math.min(54, n2));
            }
            case ANVIL: 
            case BLAST_FURNACE: 
            case CARTOGRAPHY: 
            case FURNACE: 
            case GRINDSTONE: 
            case SMITHING: 
            case SMOKER: {
                nArray[0] = 0;
                nArray[1] = 3;
                return 3;
            }
            case BARREL: 
            case ENDER_CHEST: 
            case SHULKER_BOX: {
                nArray[0] = 3;
                nArray[1] = 9;
                return 27;
            }
            case BEACON: 
            case LECTERN: {
                nArray[0] = 0;
                nArray[1] = 1;
                return 1;
            }
            case BREWING: 
            case HOPPER: {
                nArray[0] = 0;
                nArray[1] = 5;
                return 5;
            }
            case DISPENSER: 
            case DROPPER: {
                nArray[0] = 0;
                nArray[1] = 9;
                return 9;
            }
            case ENCHANTING: 
            case STONECUTTER: {
                nArray[0] = 0;
                nArray[1] = 2;
                return 2;
            }
            case LOOM: {
                nArray[0] = 0;
                nArray[1] = 4;
                return 4;
            }
            case PLAYER: {
                nArray[0] = 4;
                nArray[1] = 9;
                return 41;
            }
            case WORKBENCH: {
                nArray[0] = 0;
                nArray[1] = 10;
                return 10;
            }
        }
        throw new UnsupportedOperationException();
    }

    private void a(InventoryClickEvent inventoryClickEvent) {
        Inventory inventory;
        Inventory inventory2 = inventory = inventoryClickEvent.getClickedInventory() != null ? inventoryClickEvent.getClickedInventory() : inventoryClickEvent.getInventory();
        if (inventoryClickEvent.getAction() == InventoryAction.MOVE_TO_OTHER_INVENTORY) {
            if (!this.aBU.stream().anyMatch(spigotUtil$InventoryViewAPI -> inventoryClickEvent.getWhoClicked().equals((Object)spigotUtil$InventoryViewAPI.le()))) {
                return;
            }
            inventoryClickEvent.setCancelled(true);
            PlayerInventory playerInventory = inventoryClickEvent.getInventory() == inventoryClickEvent.getClickedInventory() ? inventoryClickEvent.getWhoClicked().getInventory() : this.aBR.aBH.getInventory();
            boolean bl2 = playerInventory == this.aBR.aBH.getInventory();
            this.a(inventoryClickEvent, (Inventory)playerInventory, bl2);
            return;
        }
        if (!this.c(inventory)) {
            return;
        }
        switch (inventoryClickEvent.getAction()) {
            case COLLECT_TO_CURSOR: 
            case DROP_ONE_SLOT: 
            case DROP_ALL_SLOT: {
                inventoryClickEvent.setCancelled(true);
            }
            case DROP_ONE_CURSOR: 
            case DROP_ALL_CURSOR: 
            case UNKNOWN: {
                return;
            }
        }
        if (inventoryClickEvent.getSlot() < 0) {
            return;
        }
        this.b(new NexusInventoryClickEvent(inventoryClickEvent, -1));
    }

    private void b(NexusInventoryClickEvent nexusInventoryClickEvent) {
        InventoryMenuSlot inventoryMenuSlot = this.aBR.aBH.K(nexusInventoryClickEvent.getSlot());
        InventoryMenu$PageContext inventoryMenu$PageContext = this.aBR;
        inventoryMenuSlot.c(nexusInventoryClickEvent);
        inventoryMenu$PageContext.aCp.a(inventoryMenuSlot, nexusInventoryClickEvent);
        if (inventoryMenu$PageContext != this.aBR) {
            nexusInventoryClickEvent.setCancelled(true);
        }
        if (nexusInventoryClickEvent.isCancelled()) {
            return;
        }
        for (InventoryMenuTransition inventoryMenuTransition : this.aBR.aCr) {
            Class<? extends InventoryMenuPage> clazz = inventoryMenuTransition.a(inventoryMenuSlot);
            if (clazz == null) continue;
            nexusInventoryClickEvent.setCancelled(true);
            this.e(clazz);
            break;
        }
    }

    private void a(InventoryClickEvent inventoryClickEvent, Inventory inventory, boolean bl2) {
        if (inventoryClickEvent.getCurrentItem() == null) {
            return;
        }
        int n2 = inventoryClickEvent.getCurrentItem().getAmount();
        ItemStack itemStack = new ItemStack(inventoryClickEvent.getCurrentItem().clone());
        ItemStack[] itemStackArray = inventory.getContents();
        InventoryMenu$PageContext inventoryMenu$PageContext = this.aBR;
        for (int i2 = 0; i2 < itemStackArray.length && inventoryMenu$PageContext == this.aBR; ++i2) {
            InventoryAction inventoryAction;
            Object object;
            if (itemStackArray[i2] == null || itemStackArray[i2].getType() == Material.AIR) {
                itemStack.setAmount(n2);
                if (bl2) {
                    inventoryClickEvent.getView().setCursor(itemStack);
                }
                object = new NexusInventoryClickEvent(new InventoryClickEvent(inventoryClickEvent.getView(), inventoryClickEvent.getSlotType(), bl2 ? i2 : inventoryClickEvent.getRawSlot(), inventoryClickEvent.getClick(), bl2 ? InventoryAction.PLACE_ALL : InventoryAction.PICKUP_ALL), -1);
                this.b((NexusInventoryClickEvent)((Object)object));
                if (bl2) {
                    inventoryClickEvent.getView().setCursor(null);
                }
                if (!((NexusInventoryClickEvent)((Object)object)).isCancelled()) {
                    inventory.setItem(i2, itemStack);
                    inventoryClickEvent.setCurrentItem(null);
                    break;
                }
                if (bl2) continue;
                break;
            }
            if (!itemStackArray[i2].isSimilar(inventoryClickEvent.getCurrentItem())) continue;
            object = itemStackArray[i2].clone();
            itemStack.setAmount(Math.min(n2, object.getType().getMaxStackSize() - object.getAmount()));
            if (bl2) {
                inventoryClickEvent.getView().setCursor(itemStack);
                inventoryAction = n2 - itemStack.getAmount() <= 0 ? InventoryAction.PLACE_ALL : InventoryAction.PLACE_SOME;
            } else {
                inventoryAction = n2 - itemStack.getAmount() <= 0 ? InventoryAction.PICKUP_ALL : InventoryAction.PICKUP_SOME;
            }
            NexusInventoryClickEvent nexusInventoryClickEvent = new NexusInventoryClickEvent(new InventoryClickEvent(inventoryClickEvent.getView(), inventoryClickEvent.getSlotType(), bl2 ? i2 : inventoryClickEvent.getRawSlot(), inventoryClickEvent.getClick(), inventoryAction), bl2 ? -1 : itemStack.getAmount());
            this.b(nexusInventoryClickEvent);
            if (bl2) {
                inventoryClickEvent.getView().setCursor(null);
            }
            if (!nexusInventoryClickEvent.isCancelled()) {
                object.setAmount(object.getAmount() + itemStack.getAmount());
                inventory.setItem(i2, (ItemStack)object);
                inventoryClickEvent.getCurrentItem().setAmount(n2 -= itemStack.getAmount());
                if (n2 > 0) continue;
                break;
            }
            if (!bl2) break;
        }
    }

    private boolean c(Inventory inventory) {
        if (inventory instanceof ForwardingInventory && ((ForwardingInventory)inventory).getWrapped().equals((Object)this.aBR.aBH.getInventory())) {
            return true;
        }
        return inventory.equals((Object)this.aBR.aBH.getInventory());
    }

    @EventHandler(ignoreCancelled=true)
    public void onInventoryClick(InventoryClickEvent inventoryClickEvent) {
        if (this.aBR == null || this.aBT || this.aBO) {
            if (this.aBT && this.c(inventoryClickEvent.getClickedInventory() != null ? inventoryClickEvent.getClickedInventory() : inventoryClickEvent.getInventory())) {
                inventoryClickEvent.setCancelled(true);
            }
            return;
        }
        this.aBP = true;
        this.aBQ = inventoryClickEvent.getWhoClicked();
        try {
            this.a(inventoryClickEvent);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            inventoryClickEvent.getWhoClicked().closeInventory();
        }
        finally {
            this.aBP = false;
            this.aBQ = null;
        }
    }

    @EventHandler(ignoreCancelled=true)
    public void onInventoryClose(InventoryCloseEvent inventoryCloseEvent) {
        if (this.aBR == null || !this.c(inventoryCloseEvent.getInventory()) || this.aBO) {
            return;
        }
        this.aBP = true;
        this.aBQ = inventoryCloseEvent.getPlayer();
        try {
            this.mb();
        }
        finally {
            this.aBP = false;
            this.aBQ = null;
        }
    }

    @EventHandler(ignoreCancelled=true)
    public void onInventoryDrag(InventoryDragEvent inventoryDragEvent) {
        if (this.aBR != null && this.c(inventoryDragEvent.getInventory())) {
            inventoryDragEvent.setCancelled(true);
        }
    }

    private SpigotUtil$InventoryViewAPI a(HumanEntity humanEntity, Inventory inventory, String string) {
        InventoryView inventoryView = inventory.getType() == InventoryType.ANVIL ? NexusCoreAPI.ij().a((Player)humanEntity, inventory, string).oI() : humanEntity.openInventory(inventory);
        if (inventoryView == null) {
            throw new RuntimeException(aBW + humanEntity + aBX + inventory + aBX + string);
        }
        return new SpigotUtil$InventoryViewAPI(inventoryView);
    }

    private InventoryMenuPattern a(int[] nArray, List<InventoryMenuTransition> list, InventoryMenu$Bindable<MenuPattern> inventoryMenu$Bindable) {
        String string = ((MenuPattern)inventoryMenu$Bindable.aCd).value();
        HashMap<Character, MenuSlot> hashMap = new HashMap<Character, MenuSlot>();
        for (MenuSlot menuSlot : ((MenuPattern)inventoryMenu$Bindable.aCd).ms()) {
            hashMap.put(Character.valueOf(menuSlot.mz()), menuSlot);
        }
        HashMap hashMap2 = new HashMap();
        for (MenuTransition menuTransition : ((MenuPattern)inventoryMenu$Bindable.aCd).mt()) {
            hashMap2.put(Character.valueOf(menuTransition.mz()), menuTransition);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList<InventoryMenuTransition> arrayList2 = new ArrayList<InventoryMenuTransition>();
        int n2 = 0;
        int n3 = 0;
        for (int i2 = 0; i2 < string.length(); ++i2) {
            MenuTransition menuTransition;
            char c2 = string.charAt(i2);
            if (c2 == '\n' || c2 == '\\' && i2 + 1 < string.length() && string.charAt(i2 + 1) == 'n') {
                if (c2 != '\n') {
                    ++i2;
                }
                ++n2;
                n3 = 0;
                continue;
            }
            int[] nArray2 = ((MenuPattern)inventoryMenu$Bindable.aCd).mr();
            nArray2[0] = nArray2[0] + n2;
            nArray2[1] = nArray2[1] + n3;
            MenuSlot menuSlot = (MenuSlot)hashMap.get(Character.valueOf(c2));
            if (menuSlot != null) {
                arrayList.add(this.a(this.a(nArray, nArray2), menuSlot));
            }
            if ((menuTransition = (MenuTransition)hashMap2.get(Character.valueOf(c2))) != null) {
                InventoryMenuTransition inventoryMenuTransition = this.a(this.a(nArray, nArray2), menuTransition);
                arrayList2.add(inventoryMenuTransition);
                list.add(inventoryMenuTransition);
            }
            ++n3;
        }
        return new InventoryMenuPattern((MenuPattern)inventoryMenu$Bindable.aCd, arrayList, arrayList2);
    }

    private int a(int[] nArray, int[] nArray2) {
        return nArray2[0] * nArray[1] + nArray2[1];
    }

    public void c(HumanEntity humanEntity) {
        this.aBU.add(this.a(humanEntity, this.aBR.aBH.getInventory(), this.aBR.aBH.getTitle()));
    }

    @Override
    public void run() {
        if (this.aBR == null || this.aBT) {
            return;
        }
        this.aBR.aCp.run();
    }

    private void f(Runnable runnable) {
        if (this.aBP) {
            HumanEntity humanEntity = this.aBQ;
            if (humanEntity != null) {
                NexusCoreAPI.in().a((Entity)humanEntity, runnable, 1L);
            } else {
                NexusCoreAPI.in().i(runnable);
            }
        } else {
            runnable.run();
        }
    }

    public void e(Class<? extends InventoryMenuPage> clazz) {
        this.a(clazz, new HashMap<String, Object>());
    }

    public void a(Class<? extends InventoryMenuPage> clazz, Map<String, Object> map) {
        if (!aBV.containsKey(clazz)) {
            InventoryMenu.f(clazz);
        }
        InventoryMenu$InventoryMenuInfo inventoryMenu$InventoryMenuInfo = aBV.get(clazz);
        this.a(inventoryMenu$InventoryMenuInfo, inventoryMenu$InventoryMenuInfo.md(), map);
    }

    private void a(InventoryMenu$InventoryMenuInfo inventoryMenu$InventoryMenuInfo, InventoryMenuPage inventoryMenuPage, Map<String, Object> map) {
        InventoryMenu$Invokable<ClickHandler> inventoryMenu$Invokable2;
        int n2;
        InventoryMenu$Bindable<Annotation> inventoryMenu$Bindable;
        int n3;
        if (this.aBR != null) {
            for (Map.Entry<String, Object> entry : this.aBR.aBH.mp().entrySet()) {
                map.putIfAbsent(entry.getKey(), entry.getValue());
            }
            this.aBR.aBH.mp().clear();
            this.aBS.addLast(this.aBR);
        }
        this.aBR = new InventoryMenu$PageContext();
        this.aBR.aCp = inventoryMenuPage;
        Object object = inventoryMenu$InventoryMenuInfo.aCh.mk();
        String string = Messaging.H(Messaging.ab(map.containsKey(aBY) ? (String)map.get(aBY) : inventoryMenu$InventoryMenuInfo.aCh.mm()));
        Inventory inventory = inventoryMenuPage.q1(string);
        if (inventory == null) {
            var6_9 = inventoryMenu$InventoryMenuInfo.aCh.mn();
            var5_6 = this.a(var6_9, (int[])object);
            inventory = var6_9 == InventoryType.CHEST || var6_9 == null ? Bukkit.createInventory(null, (int)var5_6, (String)string) : Bukkit.createInventory(null, (InventoryType)var6_9, (String)string);
        } else {
            var6_9 = inventory.getType();
            var5_6 = this.a(var6_9, (int[])object);
        }
        ArrayList<InventoryMenuTransition> arrayList = new ArrayList<InventoryMenuTransition>();
        InventoryMenuSlot[] inventoryMenuSlotArray = new InventoryMenuSlot[inventory.getSize()];
        this.aBR.aCq = new InventoryMenuPattern[inventoryMenu$InventoryMenuInfo.aCi.length];
        this.aBR.aBH = new MenuContext(this, inventoryMenuSlotArray, inventory, string, map);
        for (n3 = 0; n3 < inventoryMenu$InventoryMenuInfo.aCj.length; ++n3) {
            inventoryMenu$Bindable = inventoryMenu$InventoryMenuInfo.aCj[n3];
            n2 = this.a((int[])object, ((MenuSlot)inventoryMenu$Bindable.aCd).lX());
            inventoryMenu$Invokable2 = this.a(n2, (MenuSlot)inventoryMenu$Bindable.aCd);
            inventoryMenu$Bindable.a(this.aBR.aCp, inventoryMenu$Invokable2);
        }
        for (n3 = 0; n3 < inventoryMenu$InventoryMenuInfo.aCk.length; ++n3) {
            inventoryMenu$Bindable = inventoryMenu$InventoryMenuInfo.aCk[n3];
            n2 = this.a((int[])object, ((MenuTransition)inventoryMenu$Bindable.aCd).mB());
            inventoryMenu$Invokable2 = this.a(n2, (MenuTransition)inventoryMenu$Bindable.aCd);
            inventoryMenu$Bindable.a(this.aBR.aCp, inventoryMenu$Invokable2);
            arrayList.add((InventoryMenuTransition)((Object)inventoryMenu$Invokable2));
        }
        for (n3 = 0; n3 < inventoryMenu$InventoryMenuInfo.aCi.length; ++n3) {
            inventoryMenu$Bindable = inventoryMenu$InventoryMenuInfo.aCi[n3];
            InventoryMenuPattern inventoryMenuPattern = this.a((int[])object, arrayList, inventoryMenu$Bindable);
            inventoryMenu$Bindable.a(this.aBR.aCp, inventoryMenuPattern);
            this.aBR.aCq[n3] = inventoryMenuPattern;
        }
        this.aBR.aCr = arrayList.toArray(new InventoryMenuTransition[0]);
        inventoryMenu$InventoryMenuInfo.a(this.aBR.aCp, this.aBR.aBH.mp());
        this.aBR.aCp.a(this.aBR.aBH);
        for (InventoryMenu$Invokable<ClickHandler> inventoryMenu$Invokable2 : inventoryMenu$InventoryMenuInfo.aCe) {
            int n4 = this.a((int[])object, ((ClickHandler)inventoryMenu$Invokable2.aCn).lX());
            InventoryMenuSlot inventoryMenuSlot = this.aBR.aBH.K(n4);
            inventoryMenuSlot.a((NexusInventoryClickEvent nexusInventoryClickEvent) -> {
                if (nexusInventoryClickEvent.getSlot() != n4) {
                    return;
                }
                if (this.a(nexusInventoryClickEvent.getAction(), ((ClickHandler)inventoryMenu$Invokable.aCn).lW())) {
                    try {
                        inventoryMenu$Invokable.aCo.invoke(this.aBR.aCp, inventoryMenuSlot, (NexusInventoryClickEvent)((Object)nexusInventoryClickEvent));
                    }
                    catch (Throwable throwable) {
                        throwable.printStackTrace();
                    }
                } else {
                    nexusInventoryClickEvent.setCancelled(true);
                    return;
                }
            });
        }
        this.d(inventory);
    }

    public void a(InventoryMenuPage inventoryMenuPage) {
        this.a(inventoryMenuPage, new HashMap<String, Object>());
    }

    public void a(InventoryMenuPage inventoryMenuPage, Map<String, Object> map) {
        Class<?> clazz = inventoryMenuPage.getClass();
        if (!aBV.containsKey(clazz)) {
            InventoryMenu.f(clazz);
        }
        InventoryMenu$InventoryMenuInfo inventoryMenu$InventoryMenuInfo = aBV.get(clazz);
        this.a(inventoryMenu$InventoryMenuInfo, inventoryMenuPage, map);
    }

    public void mb() {
        if (this.aBR == null) {
            return;
        }
        for (SpigotUtil$InventoryViewAPI object : this.aBU) {
            this.aBR.aCp.a((HumanEntity)object.le());
        }
        Map<String, Object> map = this.aBR.aBH.mp();
        this.aBR = this.aBS.pollLast();
        if (this.aBR != null) {
            this.aBR.aBH.mp().putAll(map);
            this.aBR.aCp.a(this.aBR.aBH);
        }
        map.clear();
        this.d(this.aBR == null ? null : this.aBR.aBH.getInventory());
        if (this.aBR == null) {
            for (Runnable runnable : this.aBN) {
                runnable.run();
            }
        }
    }

    private void d(Inventory inventory) {
        if (this.aBU.size() == 0) {
            return;
        }
        this.aBT = true;
        this.f(() -> {
            Collection<SpigotUtil$InventoryViewAPI> collection = this.aBU;
            this.aBU = Lists.newArrayListWithExpectedSize((int)collection.size());
            for (SpigotUtil$InventoryViewAPI spigotUtil$InventoryViewAPI : collection) {
                spigotUtil$InventoryViewAPI.close();
                if (!spigotUtil$InventoryViewAPI.le().isValid() || inventory == null) continue;
                this.aBU.add(this.a((HumanEntity)spigotUtil$InventoryViewAPI.le(), inventory, this.aBR.aBH.getTitle()));
            }
            this.aBT = false;
        });
    }

    void r0(String string) {
        for (SpigotUtil$InventoryViewAPI spigotUtil$InventoryViewAPI : this.aBU) {
            NexusCoreAPI.ij().updateInventoryTitle(spigotUtil$InventoryViewAPI.le(), spigotUtil$InventoryViewAPI, string);
        }
    }

    private static void f(Class<? extends InventoryMenuPage> clazz) {
        InventoryMenu$InventoryMenuInfo inventoryMenu$InventoryMenuInfo = new InventoryMenu$InventoryMenuInfo(clazz);
        inventoryMenu$InventoryMenuInfo.aCh = clazz.getAnnotation(Menu.class);
        if (inventoryMenu$InventoryMenuInfo.aCh == null) {
            throw new IllegalArgumentException(aBZ);
        }
        try {
            Constructor<? extends InventoryMenuPage> constructor = clazz.getDeclaredConstructor(new Class[0]);
            constructor.setAccessible(true);
            inventoryMenu$InventoryMenuInfo.aCf = constructor;
        }
        catch (NoSuchMethodException noSuchMethodException) {
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
        aBV.put(clazz, inventoryMenu$InventoryMenuInfo);
    }

    public static InventoryMenu g(Class<? extends InventoryMenuPage> clazz) {
        return InventoryMenu.b(clazz, new HashMap<String, Object>());
    }

    public static InventoryMenu b(InventoryMenuPage inventoryMenuPage) {
        Class<?> clazz = inventoryMenuPage.getClass();
        if (!aBV.containsKey(clazz)) {
            InventoryMenu.f(clazz);
        }
        return new InventoryMenu(aBV.get(clazz), inventoryMenuPage);
    }

    public static InventoryMenu h(Class<? extends InventoryMenuPage> clazz) {
        InventoryMenu inventoryMenu = InventoryMenu.g(clazz);
        Bukkit.getPluginManager().registerEvents((Listener)inventoryMenu, NexusCoreAPI.im());
        inventoryMenu.e(() -> HandlerList.unregisterAll((Listener)inventoryMenu));
        return inventoryMenu;
    }

    public static InventoryMenu c(InventoryMenuPage inventoryMenuPage) {
        InventoryMenu inventoryMenu = InventoryMenu.b(inventoryMenuPage);
        Bukkit.getPluginManager().registerEvents((Listener)inventoryMenu, NexusCoreAPI.im());
        inventoryMenu.e(() -> HandlerList.unregisterAll((Listener)inventoryMenu));
        return inventoryMenu;
    }

    public static InventoryMenu b(Class<? extends InventoryMenuPage> clazz, Map<String, Object> map) {
        if (!aBV.containsKey(clazz)) {
            InventoryMenu.f(clazz);
        }
        return new InventoryMenu(aBV.get(clazz), map);
    }

    static {
        aBW = nL.h("MNjjVjDOX2KL/bJCUgL8jRJmIkIMaw==", -1897453289);
        aBX = nL.h("Pw==", -131419930);
        aBY = nL.h("A7z4PYQ=", -2094390147);
        aBZ = nL.h("Mdm2u5SEdXIFe/IF97PIt7+TRTXWoIM=", -680562690);
        aBV = new WeakHashMap<Class<? extends InventoryMenuPage>, InventoryMenu$InventoryMenuInfo>();
    }
}

