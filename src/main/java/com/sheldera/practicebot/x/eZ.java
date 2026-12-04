/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.Sound
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.InventoryHolder
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.ItemMeta
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.practicebot.x.fE;
import com.sheldera.practicebot.x.fa;
import com.sheldera.practicebot.x.fb;
import com.sheldera.practicebot.x.fk;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

final class eZ {
    private final Map<UUID, fa> Qv = new ConcurrentHashMap<UUID, fa>();
    private final fk Qw;
    private static final /* synthetic */ String Qx;
    private static final /* synthetic */ String Qy;
    private static final /* synthetic */ String Qz;
    private static final /* synthetic */ String QA;
    private static final /* synthetic */ String QB;
    private static final /* synthetic */ String QC;
    private static final /* synthetic */ String QD;

    eZ(fk fk2) {
        this.Qw = fk2;
    }

    void a(UUID uUID, Inventory inventory) {
        if (uUID == null) {
            return;
        }
        fa fa2 = this.Qv.get(uUID);
        if (fa2 == null || inventory != null && fa2.QE != inventory) {
            return;
        }
        this.Qv.remove(uUID, fa2);
        if (fa2.QF != null) {
            fa2.QF.cancel();
        }
    }

    void fQ() {
        for (fa fa2 : this.Qv.values()) {
            if (fa2.QF == null) continue;
            fa2.QF.cancel();
        }
        this.Qv.clear();
    }

    boolean a(Player player, Inventory inventory) {
        fa fa2 = player == null ? null : this.Qv.get(player.getUniqueId());
        return fa2 != null && fa2.QE == inventory;
    }

    void a(Player player, Inventory inventory, boolean bl2) {
        ItemStack itemStack;
        boolean bl3;
        if (player == null || inventory == null || !player.isOnline()) {
            return;
        }
        InventoryHolder inventoryHolder = player.getOpenInventory().getTopInventory().getHolder();
        boolean bl4 = inventoryHolder instanceof fb || inventoryHolder instanceof fE;
        this.a(player.getUniqueId(), null);
        boolean bl5 = bl3 = bl4 ? this.Qw.gS() : this.Qw.gI();
        if (!bl2 || !bl3) {
            player.openInventory(inventory);
            this.a(player, bl4 ? this.Qw.gY() : this.Qw.gM(), bl4 ? this.Qw.gZ() : this.Qw.gN(), bl4 ? this.Qw.ha() : this.Qw.gO());
            return;
        }
        ItemStack[] itemStackArray = this.a(inventory.getContents());
        ItemStack itemStack2 = bl4 ? this.a(this.Qw.gW()) : null;
        TreeMap<Integer, List> treeMap = new TreeMap<Integer, List>();
        for (int i2 = 0; i2 < itemStackArray.length; ++i2) {
            itemStack = itemStackArray[i2];
            if (itemStack == null || itemStack.getType().isAir()) {
                inventory.setItem(i2, null);
                continue;
            }
            inventory.setItem(i2, itemStack2);
            int n3 = bl4 ? this.b(i2, itemStackArray.length, this.Qw.gT()) : this.a(i2, itemStackArray.length, this.Qw.gJ());
            treeMap.computeIfAbsent(n3, n2 -> new ArrayList()).add(i2);
        }
        player.openInventory(inventory);
        if (treeMap.isEmpty()) {
            return;
        }
        this.a(player, bl4 ? this.Qw.gY() : this.Qw.gM(), bl4 ? this.Qw.gZ() : this.Qw.gN(), bl4 ? this.Qw.ha() : this.Qw.gO());
        ArrayList arrayList = bl4 ? this.a(treeMap.values(), this.Qw.gV()) : new ArrayList(treeMap.values());
        itemStack = this.a(bl4 ? this.Qw.gX() : this.Qw.gL());
        fa fa2 = new fa(inventory);
        this.Qv.put(player.getUniqueId(), fa2);
        int[] nArray = new int[]{0};
        int[] nArray2 = new int[]{-1};
        boolean[] blArray = new boolean[]{false};
        long l2 = bl4 ? this.Qw.gU() : this.Qw.gK();
        fa2.QF = NexusCoreAPI.in().a((Entity)player, () -> {
            if (!player.isOnline() || player.getOpenInventory().getTopInventory() != inventory || this.Qv.get(player.getUniqueId()) != fa2) {
                this.a(player.getUniqueId(), inventory);
                return;
            }
            if (nArray2[0] >= 0) {
                for (Integer n2 : (List)arrayList.get(nArray2[0])) {
                    inventory.setItem(n2.intValue(), itemStackArray[n2]);
                }
                nArray[0] = -1;
            }
            if (nArray[0] < arrayList.size()) {
                for (Integer n2 : (List)arrayList.get(nArray[0])) {
                    inventory.setItem(n2.intValue(), itemStack);
                }
                nArray2[0] = nArray[0] + 1;
                if (bl4 && !blArray[0] && (double)nArray[0] / (double)arrayList.size() >= this.Qw.he()) {
                    blArray[0] = true;
                    this.a(player, this.Qw.hb(), this.Qw.hc(), this.Qw.hd());
                }
                return;
            }
            this.Qv.remove(player.getUniqueId(), fa2);
            if (!bl4) {
                this.a(player, this.Qw.gP(), this.Qw.gQ(), this.Qw.gR());
            }
            if (fa2.QF != null) {
                fa2.QF.cancel();
            }
        }, 1L, l2);
    }

    void a(Player player) {
        this.a(player, this.Qw.hf(), this.Qw.hg(), this.Qw.hh());
    }

    private ItemStack[] a(ItemStack[] itemStackArray) {
        ItemStack[] itemStackArray2 = new ItemStack[itemStackArray.length];
        for (int i2 = 0; i2 < itemStackArray.length; ++i2) {
            itemStackArray2[i2] = itemStackArray[i2] == null ? null : itemStackArray[i2].clone();
        }
        return itemStackArray2;
    }

    private List<List<Integer>> a(Collection<List<Integer>> collection, int n2) {
        int n3;
        ArrayList<List<Integer>> arrayList = new ArrayList<List<Integer>>(collection);
        if (arrayList.size() <= 1) {
            return arrayList;
        }
        int n4 = Math.max(1, Math.min(n2, arrayList.size()));
        ArrayList<List<Integer>> arrayList2 = new ArrayList<List<Integer>>(n4);
        for (n3 = 0; n3 < n4; ++n3) {
            arrayList2.add(new ArrayList());
        }
        for (n3 = 0; n3 < arrayList.size(); ++n3) {
            int n5 = Math.min(n4 - 1, n3 * n4 / arrayList.size());
            ((List)arrayList2.get(n5)).addAll((Collection)arrayList.get(n3));
        }
        return arrayList2;
    }

    private int a(int n2, int n3, String string) {
        String string2;
        String string3 = string2 = string == null ? Qx : string.trim().toUpperCase(Locale.ROOT);
        if (!Qx.equals(string2)) {
            return this.b(n2, n3, string2);
        }
        int n4 = Math.max(1, n3 / 9);
        int n5 = n2 / 9;
        int n6 = n2 % 9;
        return Math.abs(n5 * 2 - (n4 - 1)) + Math.abs(n6 * 2 - 8);
    }

    private ItemStack a(Material material) {
        ItemStack itemStack = new ItemStack(material);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setHideTooltip(true);
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    private void a(Player player, Sound sound, float f2, float f3) {
        if (sound == null || f2 <= 0.0f) {
            return;
        }
        player.playSound(player.getLocation(), sound, f2, f3);
    }

    private int b(int n2, int n3, String string) {
        String string2;
        int n4 = Math.max(1, n3 / 9);
        int n5 = n2 / 9;
        int n6 = n2 % 9;
        String string3 = string2 = string == null ? Qy : string.trim().toUpperCase(Locale.ROOT);
        if (Qz.equals(string2)) {
            return 4 - Math.abs(n6 - 4);
        }
        if (QA.equals(string2)) {
            return 8 - n6;
        }
        if (QB.equals(string2)) {
            return n6;
        }
        if (QC.equals(string2)) {
            return n5;
        }
        if (QD.equals(string2)) {
            return n4 - 1 - n5;
        }
        return Math.abs(n6 - 4);
    }

    static {
        Qx = nL.h("HQB5Pzyo", -245050525);
        Qy = nL.h("+6sQAhNqjpwwkQ==", 556058559);
        Qz = nL.h("jjQjmTE2q1tYnQ==", -1679088064);
        QA = nL.h("9AiyUmyoHTsOtPw+jA==", -1976755059);
        QB = nL.h("usL6k9kgYD7Enw1OVQ==", 1617055269);
        QC = nL.h("rmwOSXwUD3L0NNPOSA==", 845032902);
        QD = nL.h("3H1s9s/U0cqBRY6Z0w==", 1102637244);
    }
}

