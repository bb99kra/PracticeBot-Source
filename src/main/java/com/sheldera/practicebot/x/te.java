/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Material
 *  org.bukkit.NamespacedKey
 *  org.bukkit.Registry
 *  org.bukkit.Sound
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.InventoryHolder
 *  org.bukkit.inventory.ItemFlag
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.ItemMeta
 *  org.bukkit.inventory.meta.trim.TrimMaterial
 *  org.bukkit.inventory.meta.trim.TrimPattern
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.nN;
import com.sheldera.practicebot.x.nO;
import com.sheldera.practicebot.x.nY;
import com.sheldera.practicebot.x.qU;
import com.sheldera.practicebot.x.sV;
import com.sheldera.practicebot.x.sW;
import com.sheldera.practicebot.x.tc;
import com.sheldera.practicebot.x.td;
import com.sheldera.practicebot.x.tg;
import com.sheldera.practicebot.x.th;
import com.sheldera.practicebot.x.ti;
import com.sheldera.practicebot.x.tk;
import com.sheldera.practicebot.x.tl;
import com.sheldera.practicebot.x.tm;
import com.sheldera.practicebot.x.tn;
import com.sheldera.practicebot.x.to;
import com.sheldera.practicebot.x.tp;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.vm;
import com.sheldera.practicebot.x.wc;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.Sound;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.trim.TrimMaterial;
import org.bukkit.inventory.meta.trim.TrimPattern;

public class te {
    private final PracticeBotPlugin diy;
    private final nO diz;
    private final sW diA;
    private final Map<UUID, th> diB = new ConcurrentHashMap<UUID, th>();
    private final Set<UUID> diC = ConcurrentHashMap.newKeySet();
    private static final int diD = 2;
    private static final int diE = 4;
    private static final int diF = 6;
    private static final int diG = 10;
    private static final int diH = 12;
    private static final int diI = 14;
    private static final int diJ = 16;
    private static final int diK = 20;
    private static final int diL = 24;
    private static final int diM = 22;
    private static final int diN = 4;
    private static final int diO = 10;
    private static final int diP = 11;
    private static final int diQ = 12;
    private static final int diR = 13;
    private static final int diS = 14;
    private static final int diT = 15;
    private static final int diU = 16;
    private static final int diV = 19;
    private static final int diW = 20;
    private static final int diX = 21;
    private static final int diY = 22;
    private static final int diZ = 23;
    private static final int dja = 24;
    private static final int djb = 25;
    private static final int djc = 31;
    private static final int djd = 4;
    private static final int dje = 13;
    private static final int djf = 20;
    private static final int djg = 22;
    private static final int djh = 24;
    private static final int dji = 29;
    private static final int djj = 43;
    private static final int djk = 44;
    private static final int djl = 31;
    private static final int djm = 33;
    private static final int djn = 40;
    private static final int djo = 48;
    private static final int djp = 50;
    private static final int djq = 4;
    private static final int djr = 13;
    private static final int djs = 11;
    private static final int djt = 15;
    private static final int dju = 22;
    private static final int djv = 20;
    private static final int djw = 24;
    private static final int djx = 31;
    private static final int djy = 29;
    private static final int djz = 33;
    private static final int djA = 40;
    private static final int djB = 38;
    private static final int djC = 42;
    private static final int djD = 48;
    private static final int djE = 50;

    public te(PracticeBotPlugin practiceBotPlugin) {
        this.diy = practiceBotPlugin;
        this.diz = practiceBotPlugin.Bs();
        this.diA = practiceBotPlugin.Bt();
    }

    public void p(Player player, String string) {
        try {
            player.playSound(player.getLocation(), Sound.valueOf((String)string), 0.8f, 1.1f);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private void a(Player player, String string, float f2, float f3) {
        if (player == null || string == null || string.isBlank()) {
            return;
        }
        try {
            player.playSound(player.getLocation(), Sound.valueOf((String)string), f2, f3);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            // empty catch block
        }
    }

    public void b(Player player, Inventory inventory, boolean bl2) {
        ItemStack itemStack;
        boolean bl3;
        if (player == null || inventory == null) {
            return;
        }
        boolean bl4 = this.b(player.getOpenInventory().getTopInventory().getHolder());
        this.b(player.getUniqueId(), null);
        if (!bl2) {
            player.openInventory(inventory);
            return;
        }
        boolean bl5 = bl3 = bl4 ? this.diz.zf() : this.diz.yV();
        if (!bl3) {
            player.openInventory(inventory);
            if (bl4) {
                this.aJ(player);
            } else {
                this.aG(player);
            }
            return;
        }
        ItemStack[] itemStackArray = this.a(inventory.getContents());
        ItemStack itemStack2 = bl4 ? ti.ae(this.b(this.diz.zk(), Material.BLACK_STAINED_GLASS_PANE)) : null;
        ItemStack[] itemStackArray2 = new ItemStack[itemStackArray.length];
        TreeMap<Integer, List> treeMap = new TreeMap<Integer, List>();
        for (int i2 = 0; i2 < itemStackArray.length; ++i2) {
            itemStack = itemStackArray[i2];
            if (itemStack == null || itemStack.getType().isAir()) {
                itemStackArray2[i2] = null;
                continue;
            }
            itemStackArray2[i2] = itemStack2;
            int n3 = bl4 ? this.d(i2, itemStackArray.length, this.diz.zi()) : this.a(i2, itemStackArray.length, this.diz.yX());
            treeMap.computeIfAbsent(n3, n2 -> new ArrayList()).add(i2);
        }
        inventory.setContents(itemStackArray2);
        player.openInventory(inventory);
        if (treeMap.isEmpty()) {
            if (bl4) {
                this.aJ(player);
            } else {
                this.aG(player);
            }
            return;
        }
        if (bl4) {
            this.aJ(player);
        } else {
            this.a(player, this.diz.yZ(), this.diz.za(), this.diz.zb());
        }
        ArrayList arrayList = bl4 ? this.b(treeMap.values(), this.diz.zh()) : new ArrayList(treeMap.values());
        itemStack = ti.ae(this.b(bl4 ? this.diz.zj() : this.diz.yY(), Material.LIGHT_GRAY_STAINED_GLASS_PANE));
        th th2 = new th(inventory);
        this.diB.put(player.getUniqueId(), th2);
        long l2 = bl4 ? this.diz.zg() : this.diz.yW();
        int[] nArray = new int[]{0};
        int[] nArray2 = new int[]{-1};
        boolean[] blArray = new boolean[]{false};
        th2.aOf = this.diy.BD().b((Entity)player, () -> {
            int n2;
            Iterator iterator;
            if (!player.isOnline() || player.getOpenInventory().getTopInventory() != inventory || this.diB.get(player.getUniqueId()) != th2) {
                this.b(player.getUniqueId(), inventory);
                return;
            }
            boolean bl3 = false;
            if (nArray2[0] >= 0) {
                iterator = ((List)arrayList.get(nArray2[0])).iterator();
                while (iterator.hasNext()) {
                    n2 = (Integer)iterator.next();
                    itemStackArray[n2] = itemStackArray[n2];
                }
                nArray[0] = -1;
                bl3 = true;
            }
            if (nArray[0] < arrayList.size()) {
                if (nArray[0] == 0 && !bl4) {
                    this.aG(player);
                }
                iterator = ((List)arrayList.get(nArray[0])).iterator();
                while (iterator.hasNext()) {
                    n2 = (Integer)iterator.next();
                    itemStackArray[n2] = itemStack;
                }
                nArray2[0] = nArray[0] + 1;
                bl3 = true;
                if (bl4 && !blArray[0] && (double)nArray[0] / (double)arrayList.size() >= this.diz.zr()) {
                    blArray[0] = true;
                    this.a(player, this.diz.zo(), this.diz.zp(), this.diz.zq());
                }
                this.a(player, inventory, itemStackArray2);
                return;
            }
            if (bl3) {
                this.a(player, inventory, itemStackArray2);
            }
            this.diB.remove(player.getUniqueId(), th2);
            if (!bl4) {
                this.a(player, this.diz.zc(), this.diz.zd(), this.diz.ze());
            }
            if (th2.aOf != null) {
                th2.aOf.cancel();
            }
        }, () -> this.diB.remove(player.getUniqueId(), th2), 1L, l2);
    }

    private void a(Player player, Inventory inventory, ItemStack[] itemStackArray) {
        inventory.setContents(itemStackArray);
        player.updateInventory();
    }

    private void aG(Player player) {
        this.a(player, this.diz.yO(), this.diz.yR(), this.diz.yS());
    }

    public void aH(Player player) {
        this.a(player, this.diz.yP(), this.diz.yT(), this.diz.yU());
    }

    public void a(Player player, tg tg2) {
        if (tg2 == null) {
            return;
        }
        this.a(player, this.diz.u(tg2.configKey, tg2.defaultSound), this.diz.e(tg2.configKey, tg2.defaultVolume), this.diz.f(tg2.configKey, tg2.defaultPitch));
    }

    public void aI(Player player) {
        if (player == null) {
            return;
        }
        UUID uUID = player.getUniqueId();
        this.diC.add(uUID);
        player.closeInventory();
        this.diy.BD().c((Entity)player, () -> this.diC.remove(uUID));
    }

    public boolean at(UUID uUID) {
        return uUID != null && this.diC.remove(uUID);
    }

    private void aJ(Player player) {
        this.a(player, this.diz.zl(), this.diz.zm(), this.diz.zn());
    }

    public boolean b(Player player, Inventory inventory) {
        if (player == null || inventory == null) {
            return false;
        }
        th th2 = this.diB.get(player.getUniqueId());
        return th2 != null && th2.djH == inventory;
    }

    public void b(UUID uUID, Inventory inventory) {
        if (uUID == null) {
            return;
        }
        th th2 = this.diB.get(uUID);
        if (th2 == null || inventory != null && th2.djH != inventory) {
            return;
        }
        this.diB.remove(uUID, th2);
        if (th2.aOf != null) {
            th2.aOf.cancel();
        }
    }

    private ItemStack[] a(ItemStack[] itemStackArray) {
        ItemStack[] itemStackArray2 = new ItemStack[itemStackArray.length];
        for (int i2 = 0; i2 < itemStackArray.length; ++i2) {
            itemStackArray2[i2] = itemStackArray[i2] == null ? null : itemStackArray[i2].clone();
        }
        return itemStackArray2;
    }

    private List<List<Integer>> b(Collection<List<Integer>> collection, int n2) {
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

    private int al(int n2, int n3) {
        int n4 = Math.max(1, n3 / 9);
        int n5 = n2 / 9;
        int n6 = n2 % 9;
        int n7 = Math.abs(n5 * 2 - (n4 - 1));
        int n8 = Math.abs(n6 * 2 - 8);
        return n7 + n8;
    }

    private int a(int n2, int n3, String string) {
        String string2 = string == null ? "RADIAL" : string.trim().toUpperCase(Locale.ROOT);
        return "RADIAL".equals(string2) ? this.al(n2, n3) : this.d(n2, n3, string2);
    }

    private int d(int n2, int n3, String string) {
        String string2;
        int n4 = Math.max(1, n3 / 9);
        int n5 = n2 / 9;
        int n6 = n2 % 9;
        return switch (string2 = string == null ? "CENTER_OUT" : string.trim().toUpperCase(Locale.ROOT)) {
            case "CENTER_OUT" -> Math.abs(n6 - 4);
            case "OUTSIDE_IN" -> 4 - Math.abs(n6 - 4);
            case "RIGHT_TO_LEFT" -> 8 - n6;
            case "LEFT_TO_RIGHT" -> n6;
            case "TOP_TO_BOTTOM" -> n5;
            case "BOTTOM_TO_TOP" -> n4 - 1 - n5;
            default -> Math.abs(n6 - 4);
        };
    }

    private Material b(String string, Material material) {
        if (string == null || string.isBlank()) {
            return material;
        }
        try {
            Material material2 = Material.valueOf((String)string.trim().toUpperCase(Locale.ROOT));
            return material2.isItem() && !material2.isAir() ? material2 : material;
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return material;
        }
    }

    private boolean b(InventoryHolder inventoryHolder) {
        return inventoryHolder != null && inventoryHolder.getClass().getName().startsWith("com.sheldera.practicebot.");
    }

    public boolean b(Player player, tc tc2) {
        if (player == null || tc2 == null || tc2.Mv() == null || tc2.Mv().isBlank() || player.hasPermission(tc2.Mv())) {
            return true;
        }
        player.sendMessage(nY.cK("no-permission"));
        return false;
    }

    public void a(Player player, tc tc2, String string) {
        String string2;
        String string3 = tc2 == null ? null : tc2.Mw();
        String string4 = string2 = string3 == null || string3.isBlank() ? string : string3;
        if (string2 != null && !string2.isBlank()) {
            float f2 = string3 == null || string3.isBlank() ? 0.8f : tc2.Mx();
            float f3 = string3 == null || string3.isBlank() ? 1.1f : tc2.My();
            this.a(player, string2, f2, f3);
        }
    }

    public void aK(Player player) {
        this.e(player, false);
    }

    public void aL(Player player) {
        this.e(player, true);
    }

    private void e(Player player, boolean bl2) {
        Object object;
        String string;
        String string2;
        sV sV2;
        int n2;
        if (!this.diy.Bf()) {
            player.sendMessage(this.diy.Bo());
            return;
        }
        boolean bl3 = bl2 || player.hasPermission("practicebot.spawn.normal") || player.hasPermission(this.diz.yK());
        boolean bl4 = bl2 || player.hasPermission("practicebot.spawn.cpvp") || player.hasPermission(this.diz.yK());
        boolean bl5 = bl2 || player.hasPermission("practicebot.spawn.mace") || player.hasPermission(this.diz.yK());
        boolean bl6 = bl2 || player.hasPermission("practicebot.spawn.cart") || player.hasPermission(this.diz.yK());
        boolean bl7 = bl2 || player.hasPermission("practicebot.spawn.uhc") || player.hasPermission(this.diz.yK());
        sV sV3 = this.diA.LO();
        int n3 = n2 = sV3 != null ? sV3.getSize() : 27;
        if (bl2) {
            sV2 = this.diA.LS();
            string2 = sV2 != null && sV2.LK() != null ? sV2.LK().getString("selection-title", "&8&lSelect Bot Trim Profile") : "&8&lSelect Bot Trim Profile";
            string = wc.cO(string2);
        } else {
            string = sV3 != null ? sV3.getTitle() : "\u00a78\u00a7lSelect Bot Type";
        }
        sV2 = Bukkit.createInventory((InventoryHolder)new to(bl2 ? tp.TRIM : tp.SPAWN), (int)n2, (String)string);
        string2 = null;
        if (sV3 != null) {
            if (sV3.LI()) {
                string2 = sV3.LD();
            }
        } else {
            string2 = new ItemStack(Material.GRAY_STAINED_GLASS_PANE);
            object = string2.getItemMeta();
            if (object != null) {
                object.setDisplayName(" ");
                string2.setItemMeta((ItemMeta)object);
            }
        }
        if (string2 != null) {
            for (int i2 = 0; i2 < n2; ++i2) {
                sV2.setItem(i2, (ItemStack)string2);
            }
        }
        if (sV3 != null) {
            object = this.a(bl3, bl4, bl5, bl6, bl7);
            if (bl2) {
                String string3 = this.z("click-to-configure-trims", "&eClick to configure trims!");
                object.put("{normal_click}", string3);
                object.put("{cpvp_click}", string3);
                object.put("{mace_click}", string3);
                object.put("{cart_click}", string3);
                object.put("{uhc_click}", string3);
            }
            for (tc tc2 : sV3.LJ().values()) {
                int n4 = tc2.Mp();
                if (n4 < 0 || n4 >= n2) continue;
                String string4 = this.a(tc2.getKey(), bl3, bl4, bl5, bl6, bl7);
                ItemStack itemStack = sV3.a(tc2, string4, (Map<String, String>)object);
                sV2.setItem(n4, itemStack);
            }
        } else {
            this.a((Inventory)sV2, bl3, bl4, bl5, bl6, bl7);
        }
        ti.f((Inventory)sV2);
        this.b(player, (Inventory)sV2, true);
    }

    private Map<String, String> a(boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("{normal_name}", bl2 ? "\u00a7a\u00a7lNormal PvP Bot" : "\u00a7c\u00a7lNormal PvP Bot");
        hashMap.put("{normal_status}", bl2 ? this.z("available", "&aAvailable") : this.z("locked", "&cLocked"));
        hashMap.put("{normal_permission}", bl2 ? this.z("allowed", "&aAllowed") : this.z("no-permission", "&cNo permission"));
        hashMap.put("{normal_click}", bl2 ? this.z("click-to-spawn", "&eClick to spawn!") : this.z("no-permission-action", "&cYou do not have permission."));
        hashMap.put("{cpvp_name}", bl3 ? "\u00a7d\u00a7lCrystal PvP Bot" : "\u00a7c\u00a7lCrystal PvP Bot");
        hashMap.put("{cpvp_status}", bl3 ? this.z("available", "&aAvailable") : this.z("locked", "&cLocked"));
        hashMap.put("{cpvp_permission}", bl3 ? this.z("allowed", "&aAllowed") : this.z("no-permission", "&cNo permission"));
        hashMap.put("{cpvp_click}", bl3 ? this.z("click-to-spawn", "&eClick to spawn!") : this.z("no-permission-action", "&cYou do not have permission."));
        hashMap.put("{mace_name}", bl4 ? "\u00a76\u00a7lMace PvP Bot" : "\u00a7c\u00a7lMace PvP Bot");
        hashMap.put("{mace_status}", bl4 ? this.z("available", "&aAvailable") : this.z("locked", "&cLocked"));
        hashMap.put("{mace_permission}", bl4 ? this.z("allowed", "&aAllowed") : this.z("no-permission", "&cNo permission"));
        hashMap.put("{mace_click}", bl4 ? this.z("click-to-spawn", "&eClick to spawn!") : this.z("no-permission-action", "&cYou do not have permission."));
        hashMap.put("{cart_name}", bl5 ? "\u00a7c\u00a7lCart PvP Bot" : "\u00a7c\u00a7lCart PvP Bot");
        hashMap.put("{cart_status}", bl5 ? this.z("available", "&aAvailable") : this.z("locked", "&cLocked"));
        hashMap.put("{cart_permission}", bl5 ? this.z("allowed", "&aAllowed") : this.z("no-permission", "&cNo permission"));
        hashMap.put("{cart_click}", bl5 ? this.z("click-to-spawn", "&eClick to spawn!") : this.z("no-permission-action", "&cYou do not have permission."));
        hashMap.put("{uhc_name}", bl6 ? "\u00a7b\u00a7lUHC Bot" : "\u00a7c\u00a7lUHC Bot");
        hashMap.put("{uhc_status}", bl6 ? this.z("available", "&aAvailable") : this.z("locked", "&cLocked"));
        hashMap.put("{uhc_permission}", bl6 ? this.z("allowed", "&aAllowed") : this.z("no-permission", "&cNo permission"));
        hashMap.put("{uhc_click}", bl6 ? this.z("click-to-spawn", "&eClick to spawn!") : this.z("no-permission-action", "&cYou do not have permission."));
        return hashMap;
    }

    private String a(String string, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6) {
        return switch (string) {
            case "normal_bot", "normal" -> {
                if (bl2) {
                    yield "available";
                }
                yield "locked";
            }
            case "cpvp_bot", "cpvp" -> {
                if (bl3) {
                    yield "available";
                }
                yield "locked";
            }
            case "mace_bot", "mace" -> {
                if (bl4) {
                    yield "available";
                }
                yield "locked";
            }
            case "cart_bot", "cart" -> {
                if (bl5) {
                    yield "available";
                }
                yield "locked";
            }
            case "uhc_bot", "uhc" -> {
                if (bl6) {
                    yield "available";
                }
                yield "locked";
            }
            default -> null;
        };
    }

    private void a(Inventory inventory, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6) {
        ItemMeta itemMeta;
        ItemStack itemStack;
        if (bl2) {
            itemStack = new ItemStack(Material.IRON_SWORD);
            itemMeta = itemStack.getItemMeta();
            if (itemMeta != null) {
                itemMeta.setDisplayName("\u00a7a\u00a7lNormal PvP Bot");
                itemMeta.setLore(Arrays.asList("\u00a77A practice bot for standard PvP combat.", " ", "\u00a77Features:", "\u00a78\u2022 \u00a7fStrafe, W-Tap, S-Tap mechanics", "\u00a78\u2022 \u00a7fCritical hits & Shield breaking", "\u00a78\u2022 \u00a7fCustomizable aggression levels", " ", "\u00a7eClick to spawn!"));
                itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES});
                itemStack.setItemMeta(itemMeta);
            }
            this.a(inventory, 11, itemStack);
        } else {
            this.a(inventory, 11, this.ez("\u00a7c\u00a7lNormal PvP Bot"));
        }
        if (bl4) {
            itemStack = new ItemStack(Material.MACE);
            itemMeta = itemStack.getItemMeta();
            if (itemMeta != null) {
                itemMeta.setDisplayName("\u00a76\u00a7lMace PvP Bot");
                itemMeta.setLore(Arrays.asList("\u00a77A practice bot for Mace PvP combat.", " ", "\u00a77Features:", "\u00a78\u2022 \u00a7fWind charge pop and pearl angles", "\u00a78\u2022 \u00a7fDensity/Wind Burst and Breach swaps", "\u00a78\u2022 \u00a7fElytra dive and recovery logic", " ", "\u00a7eClick to spawn!"));
                itemStack.setItemMeta(itemMeta);
            }
            this.a(inventory, 13, itemStack);
        } else {
            this.a(inventory, 13, this.ez("\u00a7c\u00a7lMace PvP Bot"));
        }
        if (bl3) {
            itemStack = new ItemStack(Material.END_CRYSTAL);
            itemMeta = itemStack.getItemMeta();
            if (itemMeta != null) {
                itemMeta.setDisplayName("\u00a7d\u00a7lCrystal PvP Bot");
                itemMeta.setLore(Arrays.asList("\u00a77A practice bot for Crystal PvP combat.", " ", "\u00a77Features:", "\u00a78\u2022 \u00a7fCrystal placement & breaking", "\u00a78\u2022 \u00a7fObsidian placement strategies", "\u00a78\u2022 \u00a7fPearl & Mace combat", "\u00a78\u2022 \u00a7fMultiple skill levels", " ", "\u00a7eClick to spawn!"));
                itemStack.setItemMeta(itemMeta);
            }
            this.a(inventory, 15, itemStack);
        } else {
            this.a(inventory, 15, this.ez("\u00a7c\u00a7lCrystal PvP Bot"));
        }
        if (bl5) {
            itemStack = new ItemStack(Material.TNT_MINECART);
            itemMeta = itemStack.getItemMeta();
            if (itemMeta != null) {
                itemMeta.setDisplayName("\u00a7c\u00a7lCart PvP Bot");
                itemMeta.setLore(Arrays.asList("\u00a77A practice bot for Cart PvP combat.", " ", "\u00a77Features:", "\u00a78\u2022 \u00a7fTNT minecart traps & rail setups", "\u00a78\u2022 \u00a7fTimed flint-and-steel ignitions", "\u00a78\u2022 \u00a7fTotem management & blast dodging", " ", "\u00a7eClick to spawn!"));
                itemStack.setItemMeta(itemMeta);
            }
            this.a(inventory, 10, itemStack);
        } else {
            this.a(inventory, 10, this.ez("\u00a7c\u00a7lCart PvP Bot"));
        }
        if (bl6) {
            itemStack = new ItemStack(Material.GOLDEN_APPLE);
            itemMeta = itemStack.getItemMeta();
            if (itemMeta != null) {
                itemMeta.setDisplayName("\u00a7b\u00a7lUHC Bot");
                itemMeta.setLore(Arrays.asList("\u00a77A practice bot for UHC combat.", " ", "\u00a77Features:", "\u00a78\u2022 \u00a7fPredictive bow & crossbow shots", "\u00a78\u2022 \u00a7fCobweb, lava & water bucket plays", "\u00a78\u2022 \u00a7fShield play & axe disables", " ", "\u00a7eClick to spawn!"));
                itemStack.setItemMeta(itemMeta);
            }
            this.a(inventory, 16, itemStack);
        } else {
            this.a(inventory, 16, this.ez("\u00a7c\u00a7lUHC Bot"));
        }
        itemStack = new ItemStack(Material.BARRIER);
        itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setDisplayName("\u00a7c\u00a7lClose");
            itemStack.setItemMeta(itemMeta);
        }
        this.a(inventory, 22, itemStack);
    }

    private void a(Inventory inventory, int n2, ItemStack itemStack) {
        if (n2 >= 0 && n2 < inventory.getSize()) {
            inventory.setItem(n2, itemStack);
        }
    }

    private ItemStack ez(String string) {
        ItemStack itemStack = new ItemStack(Material.BARRIER);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setDisplayName(string);
            itemMeta.setLore(Arrays.asList("\u00a77You don't have permission", "\u00a77to spawn this bot type."));
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    public void b(Player player, ud ud2, nM nM2) {
        this.a(player, ud2, nM2, true);
    }

    public void a(Player player, ud ud2, nM nM2, boolean bl2) {
        Object object;
        if (!this.diy.Bf()) {
            player.sendMessage(this.diy.Bo());
            return;
        }
        sV sV2 = this.diA.LP();
        int n2 = sV2 != null ? sV2.getSize() : 27;
        String string = sV2 != null ? sV2.getTitle() : this.diz.yL();
        Inventory inventory = Bukkit.createInventory((InventoryHolder)new tm(ud2.mY()), (int)n2, (String)string);
        ItemStack itemStack = null;
        if (sV2 != null) {
            if (sV2.LI()) {
                itemStack = sV2.LD();
            }
        } else {
            itemStack = new ItemStack(Material.GRAY_STAINED_GLASS_PANE);
            object = itemStack.getItemMeta();
            if (object != null) {
                object.setDisplayName(" ");
                itemStack.setItemMeta((ItemMeta)object);
            }
        }
        if (itemStack != null) {
            for (int i2 = 0; i2 < n2; ++i2) {
                inventory.setItem(i2, itemStack);
            }
        }
        object = new HashMap();
        object.put("{player_name}", player.getName());
        object.put("{look_status}", this.Z(nM2.tN()));
        object.put("{pvp_status}", this.Z(nM2.tO()));
        object.put("{follow_status}", this.Z(nM2.tX()));
        object.put("{random_status}", this.Z(nM2.tY()));
        object.put("{shield_status}", this.Z(nM2.tZ()));
        object.put("{use_shield_status}", this.Z(nM2.ua()));
        object.put("{shield_unbreakable_status}", this.Z(nM2.uj()));
        object.put("{resistance_status}", this.Z(nM2.ub()));
        object.put("{shield_hand}", nM2.ue() ? "\u00a76Main Hand" : "\u00a77Off Hand");
        if (sV2 != null) {
            for (tc tc2 : sV2.LJ().values()) {
                int n3 = tc2.Mp();
                if (n3 < 0 || n3 >= n2) continue;
                String string2 = tc2.getKey();
                HashMap<String, String> hashMap = new HashMap<String, String>((Map<String, String>)object);
                String string3 = this.b(string2, nM2);
                hashMap.put("{status}", string3);
                ItemStack itemStack2 = sV2.a(tc2, this.c(string2, nM2), hashMap);
                inventory.setItem(n3, itemStack2);
            }
        } else {
            this.a(inventory, player, nM2);
        }
        ti.f(inventory);
        this.b(player, inventory, bl2);
    }

    private String b(String string, nM nM2) {
        return switch (string) {
            case "look" -> this.Z(nM2.tN());
            case "resistance" -> this.Z(nM2.ub());
            case "pvp_settings" -> {
                if (nM2.tO()) {
                    yield this.z("on-parenthesized", "&a(ON)");
                }
                yield this.z("off-parenthesized", "&c(OFF)");
            }
            case "follow" -> this.Z(nM2.tX());
            case "random" -> this.Z(nM2.tY());
            case "hold_shield" -> {
                if (!nM2.tZ()) {
                    yield this.z("off", "&cOFF");
                }
                if (nM2.ue()) {
                    yield this.z("main-hand-upper", "&6MAIN HAND");
                }
                yield this.z("on", "&aON");
            }
            case "use_shield" -> this.Z(nM2.ua());
            default -> "";
        };
    }

    private String c(String string, nM nM2) {
        return switch (string) {
            case "look" -> te.C(nM2.tN());
            case "resistance" -> te.C(nM2.ub());
            case "pvp_settings" -> te.C(nM2.tO());
            case "follow" -> te.C(nM2.tX());
            case "random" -> te.C(nM2.tY());
            case "use_shield" -> te.C(nM2.ua());
            case "hold_shield" -> {
                if (!nM2.tZ()) {
                    yield "disabled";
                }
                if (nM2.ue()) {
                    yield "main_hand";
                }
                yield "off_hand";
            }
            default -> null;
        };
    }

    public void c(Player player, ud ud2, nM nM2) {
        this.b(player, ud2, nM2, true);
    }

    public void b(Player player, ud ud2, nM nM2, boolean bl2) {
        Object object;
        if (!this.diy.Bf()) {
            player.sendMessage(this.diy.Bo());
            return;
        }
        sV sV2 = this.diA.LQ();
        int n2 = sV2 != null ? sV2.getSize() : 36;
        String string = sV2 != null ? sV2.getTitle() : "\u00a7c\u00a7lPvP Combat Settings";
        Inventory inventory = Bukkit.createInventory((InventoryHolder)new tn(ud2.mY()), (int)n2, (String)string);
        ItemStack itemStack = null;
        if (sV2 != null) {
            if (sV2.LI()) {
                itemStack = sV2.LD();
            }
        } else {
            itemStack = new ItemStack(Material.BLACK_STAINED_GLASS_PANE);
            object = itemStack.getItemMeta();
            if (object != null) {
                object.setDisplayName(" ");
                itemStack.setItemMeta((ItemMeta)object);
            }
        }
        if (itemStack != null) {
            for (int i2 = 0; i2 < n2; ++i2) {
                inventory.setItem(i2, itemStack);
            }
        }
        object = new HashMap();
        object.put("{pvp_status}", this.Z(nM2.tO()));
        object.put("{strafe_status}", this.Z(nM2.wu()));
        object.put("{wtap_status}", this.Z(nM2.wv()));
        object.put("{stap_status}", this.Z(nM2.ww()));
        object.put("{crit_status}", this.Z(nM2.wx()));
        object.put("{shield_breaker_status}", this.Z(nM2.wy()));
        object.put("{retreat_status}", this.Z(nM2.wz()));
        object.put("{gapple_status}", this.Z(nM2.wA()));
        object.put("{gapple_hearts}", String.format(Locale.US, "%.1f", nM2.wC()));
        object.put("{potion_mode}", this.y(nM2));
        object.put("{strength_potion_status}", this.Z(nM2.wE()));
        object.put("{speed_potion_status}", this.Z(nM2.wF()));
        object.put("{fire_potion_status}", this.Z(nM2.wG()));
        if (sV2 != null) {
            for (tc tc2 : sV2.LJ().values()) {
                int n3 = tc2.Mp();
                if (n3 < 0 || n3 >= n2) continue;
                String string2 = tc2.getKey();
                HashMap<String, String> hashMap = new HashMap<String, String>((Map<String, String>)object);
                String string3 = "\u00a77";
                String string4 = "";
                Object object2 = "";
                switch (string2) {
                    case "pvp_enabled": {
                        string3 = nM2.tO() ? "\u00a7a" : "\u00a7c";
                        string4 = this.Z(nM2.tO());
                        break;
                    }
                    case "strafe": {
                        string3 = nM2.wu() ? "\u00a7a" : "\u00a7c";
                        string4 = this.Z(nM2.wu());
                        break;
                    }
                    case "wtap": {
                        string3 = nM2.wv() ? "\u00a7a" : "\u00a7c";
                        string4 = this.Z(nM2.wv());
                        break;
                    }
                    case "stap": {
                        string3 = nM2.ww() ? "\u00a7a" : "\u00a7c";
                        string4 = this.Z(nM2.ww());
                        break;
                    }
                    case "crits": {
                        string3 = nM2.wx() ? "\u00a7a" : "\u00a7c";
                        string4 = this.Z(nM2.wx());
                        break;
                    }
                    case "shield_breaker": {
                        string3 = nM2.wy() ? "\u00a7a" : "\u00a7c";
                        string4 = this.Z(nM2.wy());
                        break;
                    }
                    case "retreat": {
                        string3 = nM2.wz() ? "\u00a7a" : "\u00a7c";
                        string4 = this.Z(nM2.wz());
                        break;
                    }
                    case "gapple_enabled": {
                        string3 = nM2.wA() ? "\u00a7a" : "\u00a7c";
                        string4 = this.Z(nM2.wA());
                        break;
                    }
                    case "gapple_health": {
                        object2 = String.format(Locale.US, "%.1f", nM2.wC());
                        break;
                    }
                    case "potion_effects": {
                        string3 = nM2.wD() == 0 ? "\u00a7c" : "\u00a7a";
                        object2 = this.y(nM2);
                        break;
                    }
                    case "potion_strength": {
                        string3 = nM2.wE() ? "\u00a7a" : "\u00a7c";
                        string4 = this.Z(nM2.wE());
                        break;
                    }
                    case "potion_speed": {
                        string3 = nM2.wF() ? "\u00a7a" : "\u00a7c";
                        string4 = this.Z(nM2.wF());
                        break;
                    }
                    case "potion_fire_resistance": {
                        string3 = nM2.wG() ? "\u00a7a" : "\u00a7c";
                        string4 = this.Z(nM2.wG());
                        break;
                    }
                    case "reach": {
                        object2 = switch (nM2.wL()) {
                            case 0 -> "\u00a772.0";
                            case 1 -> "\u00a7f3.0";
                            case 2 -> "\u00a7e3.5";
                            default -> "\u00a7c4.0";
                        };
                        break;
                    }
                    case "crit_chance": {
                        object2 = switch (nM2.wN()) {
                            case 0 -> "\u00a7a25%";
                            case 1 -> "\u00a7e50%";
                            case 2 -> "\u00a7675%";
                            default -> "\u00a7c100%";
                        };
                        break;
                    }
                    case "crit_speed": {
                        object2 = switch (nM2.wO()) {
                            case 0 -> "\u00a7a" + this.z("pvp.slow", "Slow");
                            case 1 -> "\u00a7e" + this.z("pvp.normal", "Normal");
                            default -> "\u00a7c" + this.z("pvp.fast", "Fast");
                        };
                        break;
                    }
                    case "aggro": {
                        object2 = switch (nM2.wM()) {
                            case 0 -> "\u00a7a" + this.z("pvp.low", "Low");
                            case 1 -> "\u00a7e" + this.z("pvp.medium", "Medium");
                            default -> "\u00a7c" + this.z("pvp.high", "High");
                        };
                    }
                }
                hashMap.put("{color}", string3);
                hashMap.put("{status}", string4);
                hashMap.put("{value}", (String)object2);
                String string5 = sV2.a(tc2, this.d(string2, nM2), hashMap);
                inventory.setItem(n3, (ItemStack)string5);
            }
        } else {
            this.a(inventory, nM2);
        }
        ti.f(inventory);
        this.b(player, inventory, bl2);
    }

    private String d(String string, nM nM2) {
        return switch (string) {
            case "pvp_enabled" -> te.C(nM2.tO());
            case "strafe" -> te.C(nM2.wu());
            case "wtap" -> te.C(nM2.wv());
            case "stap" -> te.C(nM2.ww());
            case "crits" -> te.C(nM2.wx());
            case "shield_breaker" -> te.C(nM2.wy());
            case "retreat" -> te.C(nM2.wz());
            case "gapple_enabled" -> te.C(nM2.wA());
            case "potion_effects" -> {
                switch (nM2.wD()) {
                    case 0: {
                        yield "disabled";
                    }
                    case 1: {
                        yield "strength";
                    }
                    case 2: {
                        yield "strength_speed";
                    }
                }
                yield "all";
            }
            case "potion_strength" -> te.C(nM2.wE());
            case "potion_speed" -> te.C(nM2.wF());
            case "potion_fire_resistance" -> te.C(nM2.wG());
            case "reach" -> "level_" + Math.max(0, Math.min(3, nM2.wL()));
            case "crit_chance" -> "level_" + Math.max(0, Math.min(3, nM2.wN()));
            case "crit_speed" -> {
                switch (nM2.wO()) {
                    case 0: {
                        yield "slow";
                    }
                    case 1: {
                        yield "normal";
                    }
                }
                yield "fast";
            }
            case "aggro" -> {
                switch (nM2.wM()) {
                    case 0: {
                        yield "low";
                    }
                    case 1: {
                        yield "medium";
                    }
                }
                yield "high";
            }
            default -> null;
        };
    }

    private static String C(boolean bl2) {
        return bl2 ? "enabled" : "disabled";
    }

    public void d(Player player, ud ud2, nM nM2) {
        this.c(player, ud2, nM2, true);
    }

    public void c(Player player, ud ud2, nM nM2, boolean bl2) {
        Object object;
        Player player2;
        Object object2;
        Object object3;
        String string;
        String string2;
        String string3;
        String string4;
        if (!this.diy.Bf()) {
            player.sendMessage(this.diy.Bo());
            return;
        }
        sV sV2 = this.diA.LR();
        boolean bl3 = nM2.uu();
        boolean bl4 = this.x(nM2);
        boolean bl5 = !bl4 && "totem".equalsIgnoreCase(nM2.wi()) && nM2.wj() > 0;
        int n2 = sV2 != null ? sV2.getSize() : 54;
        String string5 = sV2 != null ? sV2.getTitle() : this.diz.yM();
        tl tl2 = new tl(ud2.mY());
        Inventory inventory = Bukkit.createInventory((InventoryHolder)tl2, (int)n2, (String)string5);
        ItemStack itemStack = null;
        if (sV2 != null) {
            if (sV2.LI()) {
                itemStack = sV2.LD();
            }
        } else {
            itemStack = new ItemStack(Material.BLACK_STAINED_GLASS_PANE);
            ItemMeta itemMeta = itemStack.getItemMeta();
            if (itemMeta != null) {
                itemMeta.setDisplayName(" ");
                itemStack.setItemMeta(itemMeta);
            }
        }
        if (itemStack != null) {
            for (int i2 = 0; i2 < n2; ++i2) {
                inventory.setItem(i2, itemStack);
            }
        }
        boolean bl6 = !bl3 && nM2.vY().equals("netherite");
        boolean bl7 = !bl3 && nM2.wf().equals("netherite");
        String string6 = bl3 ? this.eB(nM2.wb()) : this.eA(nM2.wb());
        String string7 = bl3 ? this.eB(nM2.wc()) : this.eA(nM2.wc());
        String string8 = bl3 ? this.eB(nM2.wd()) : this.eA(nM2.wd());
        String string9 = string4 = bl3 ? this.eB(nM2.we()) : this.eA(nM2.we());
        String string10 = bl3 ? this.eC(nM2.vZ()) : (string3 = bl6 ? this.z("netherite", "&5Netherite") : this.z("diamond", "&bDiamond"));
        String string11 = bl3 ? this.eC(nM2.wa()) : (string2 = bl6 ? this.z("netherite", "&5Netherite") : this.z("diamond", "&bDiamond"));
        String string12 = bl3 ? this.eC(nM2.wf()) : (string = bl7 ? this.z("netherite", "&5Netherite") : this.z("diamond", "&bDiamond"));
        String string13 = bl3 ? this.eC(nM2.wg()) : (bl6 ? this.z("netherite", "&5Netherite") : this.z("diamond", "&bDiamond"));
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("{armor_type}", bl3 ? this.t(nM2) : (bl6 ? this.z("netherite", "&5Netherite") : this.z("diamond", "&bDiamond")));
        hashMap.put("{helmet_enchant}", string6);
        hashMap.put("{helmet_material}", string3);
        hashMap.put("{chestplate_enchant}", string7);
        hashMap.put("{chestplate_material}", string2);
        hashMap.put("{leggings_material}", string);
        hashMap.put("{leggings_enchant}", string8);
        hashMap.put("{leggings_info}", bl3 ? string + " \u00a77(" + string8 + "\u00a77)" : (bl7 ? this.z("netherite", "&5Netherite") : this.z("diamond", "&bDiamond")) + " \u00a77(" + string8 + "\u00a77)");
        hashMap.put("{boots_enchant}", string4);
        hashMap.put("{boots_material}", string13);
        String string14 = bl3 ? this.diy.BE().Cn().l(this.u(nM2).getType()) : (nM2.wl() != null ? this.diy.BE().Cn().l(nM2.wl().getType()) : this.z("netherite-sword", "Netherite Sword"));
        hashMap.put("{mainhand_type}", string14);
        hashMap.put("{mainhand_item}", string14);
        hashMap.put("{mainhand_name}", "\u00a7f" + string14);
        hashMap.put("{totem_count}", String.valueOf(nM2.wj()));
        hashMap.put("{offhand_count}", String.valueOf(bl4 ? 1 : nM2.wj()));
        hashMap.put("{offhand_type}", bl4 ? this.z("shield", "Shield") : (bl5 ? this.z("totem-of-undying", "Totem of Undying") : this.z("none-plain", "None")));
        hashMap.put("{offhand_amount}", String.valueOf(bl4 ? 1 : nM2.wj()));
        hashMap.put("{mace_elytra_unbreaking}", nM2.uw() ? this.z("unbreaking-iii", "&aUnbreaking III") : this.z("none", "&cNone"));
        if (ud2.nv() && (object3 = ud2.jw()) instanceof Player) {
            object2 = (Player)object3;
            player2 = object2;
        } else {
            player2 = null;
        }
        Player player3 = player2;
        hashMap.put("{uhc_arrows}", String.valueOf(this.q(player3, Material.ARROW)));
        hashMap.put("{uhc_gapples}", String.valueOf(this.q(player3, Material.GOLDEN_APPLE)));
        hashMap.put("{uhc_webs}", String.valueOf(this.q(player3, Material.COBWEB)));
        hashMap.put("{uhc_lava}", String.valueOf(this.q(player3, Material.LAVA_BUCKET)));
        hashMap.put("{uhc_water}", String.valueOf(this.q(player3, Material.WATER_BUCKET)));
        hashMap.put("{uhc_blocks}", String.valueOf(this.q(player3, Material.OAK_PLANKS)));
        object3 = switch (object2 = bl3 ? "uhc" : (nM2.us() ? "mace" : (nM2.ut() ? "cart" : "normal"))) {
            case "uhc" -> "&7UHC: Left = enchant, Right = material";
            case "mace" -> "&7Mace armor supports Protection or no enchant.";
            case "cart" -> "&7Cart armor supports three enchant profiles.";
            default -> "&7Armor pieces toggle protection type.";
        };
        Object object4 = switch (object2) {
            case "uhc" -> "&eLeft-click &7to cycle enchant";
            case "mace", "cart" -> "&eClick &7to cycle enchant";
            default -> "&eClick &7to toggle enchant";
        };
        Object object5 = switch (object2) {
            case "uhc" -> "&7None \u2192 Protection I \u2192 II \u2192 III \u2192 IV";
            case "mace" -> "&7Protection IV \u2192 None";
            case "cart" -> "&7Protection IV \u2192 Blast Protection IV \u2192 None";
            default -> "&7Protection IV \u2194 Blast Protection IV";
        };
        Object object6 = bl3 ? "&7Iron \u2194 Diamond" : "&7Netherite \u2194 Diamond";
        int n3 = "normal".equals(object2) && bl4 ? 1 : 0;
        String string15 = n3 != 0 ? "shield-offhand-" : "offhand-";
        hashMap.put("{equipment_mode_hint}", this.a(sV2, (String)object2, "equipment-mode-hint", (String)object3, hashMap));
        hashMap.put("{armor_primary_action}", this.a(sV2, (String)object2, "armor-primary-action", (String)object4, hashMap));
        hashMap.put("{armor_primary_cycle}", this.a(sV2, (String)object2, "armor-primary-cycle", (String)object5, hashMap));
        hashMap.put("{armor_secondary_action}", this.a(sV2, (String)object2, "armor-secondary-action", bl3 ? "&eRight-click &7to toggle material" : "", hashMap));
        hashMap.put("{armor_secondary_cycle}", this.a(sV2, (String)object2, "armor-secondary-cycle", bl3 ? "&7Iron \u2194 Diamond" : "", hashMap));
        hashMap.put("{armor_material_cycle}", this.a(sV2, (String)object2, "armor-material-cycle", (String)object6, hashMap));
        hashMap.put("{leggings_material_cycle}", this.a(sV2, (String)object2, "leggings-material-cycle", (String)object6, hashMap));
        hashMap.put("{offhand_summary}", this.a(sV2, (String)object2, string15 + "summary", bl4 ? "&fShield" : "&e{totem_count} &7Totem(s)", hashMap));
        hashMap.put("{offhand_title}", this.a(sV2, (String)object2, string15 + "title", bl4 ? "&6&lOff Hand - Shield" : "&6&lOff Hand - Totems", hashMap));
        hashMap.put("{offhand_current}", this.a(sV2, (String)object2, string15 + "current", bl4 ? "&7Current: &fShield" : "&7Totem Count: &e{totem_count}", hashMap));
        hashMap.put("{offhand_action}", this.a(sV2, (String)object2, string15 + "action", bl3 ? "&8Locked by the UHC equipment profile." : (n3 != 0 ? "&eShift + Left-click &7to equip a totem" : "&eClick &7to cycle, &eShift + Left-click &7for shield"), hashMap));
        hashMap.put("{offhand_cycle}", this.a(sV2, (String)object2, string15 + "cycle", bl4 ? "" : "&72 \u2192 4 \u2192 8 \u2192 16 \u2192 32 \u2192 64 \u2192 99", hashMap));
        hashMap.put("{resource_summary}", this.a(sV2, (String)object2, "resource-summary", bl3 ? "&7Resources: &f{uhc_arrows} arrows, &e{uhc_gapples} gapples" : "", hashMap));
        hashMap.put("{utility_summary}", this.a(sV2, (String)object2, "utility-summary", bl3 ? "&7Utility: &f{uhc_webs} webs, &6{uhc_lava} lava, &9{uhc_water} water" : "", hashMap));
        hashMap.put("{restore_kit_name}", bl3 ? "UHC Kit" : "Cart Inventory");
        if (sV2 != null) {
            object = new HashSet();
            for (tc tc2 : sV2.LJ().values()) {
                String string16;
                int n4;
                String string17 = tc2.getKey();
                if (string17.equals("crystal_pvp") || string17.equals("mace_elytra") && !nM2.us() || string17.equals("restore_kit") && !bl3 && !nM2.ut() || string17.equals("uhc_restore_kit") || string17.equals("cart_restore_kit") || (n4 = tc2.Mp()) < 0 || n4 >= n2 || !object.add(n4)) continue;
                HashMap<String, String> hashMap2 = new HashMap<String, String>(hashMap);
                if ("offhand".equals(string17)) {
                    string16 = bl4 ? "shield" : (bl5 ? "totem" : "empty");
                } else {
                    switch (string17) {
                        case "helmet": 
                        case "chestplate": 
                        case "boots": 
                        case "leggings": 
                        case "armor_toggle": 
                        case "leggings_material": 
                        case "mainhand": {
                            string16 = "runtime";
                            break;
                        }
                        default: {
                            string16 = null;
                        }
                    }
                }
                String string18 = string16;
                String string19 = sV2.a(tc2, string18, hashMap2);
                td td2 = tc2.eu(string18);
                boolean bl8 = td2 != null && td2.Mq() != null;
                boolean bl9 = td2 != null && td2.MF() != null;
                switch (string17) {
                    case "helmet": {
                        te.a((ItemStack)string19, bl8, bl3 ? this.aj(nM2.vZ(), "HELMET") : (bl6 ? Material.NETHERITE_HELMET : Material.DIAMOND_HELMET));
                        break;
                    }
                    case "chestplate": {
                        te.a((ItemStack)string19, bl8, bl3 ? this.aj(nM2.wa(), "CHESTPLATE") : (bl6 ? Material.NETHERITE_CHESTPLATE : Material.DIAMOND_CHESTPLATE));
                        break;
                    }
                    case "boots": {
                        te.a((ItemStack)string19, bl8, bl3 ? this.aj(nM2.wg(), "BOOTS") : (bl6 ? Material.NETHERITE_BOOTS : Material.DIAMOND_BOOTS));
                        break;
                    }
                    case "leggings": {
                        te.a((ItemStack)string19, bl8, bl3 ? this.aj(nM2.wf(), "LEGGINGS") : (bl7 ? Material.NETHERITE_LEGGINGS : Material.DIAMOND_LEGGINGS));
                        break;
                    }
                    case "armor_toggle": {
                        te.a((ItemStack)string19, bl8, bl3 ? this.eD(nM2.wa()) : (bl6 ? Material.NETHERITE_INGOT : Material.DIAMOND));
                        break;
                    }
                    case "leggings_material": {
                        te.a((ItemStack)string19, bl8, bl3 ? this.eD(nM2.wf()) : (bl7 ? Material.NETHERITE_INGOT : Material.DIAMOND));
                        break;
                    }
                    case "mainhand": {
                        Material material = bl3 ? this.u(nM2).getType() : (nM2.wl() != null ? nM2.wl().getType() : Material.NETHERITE_SWORD);
                        te.a((ItemStack)string19, bl8, material);
                        break;
                    }
                    case "offhand": {
                        if (bl4) {
                            te.a((ItemStack)string19, bl8, Material.SHIELD);
                            if (bl9) break;
                            string19.setAmount(1);
                            break;
                        }
                        if (!bl5) {
                            te.a((ItemStack)string19, bl8, Material.BARRIER);
                            if (bl9) break;
                            string19.setAmount(1);
                            break;
                        }
                        te.a((ItemStack)string19, bl8, Material.TOTEM_OF_UNDYING);
                        if (bl9) break;
                        string19.setAmount(Math.min(64, nM2.wj()));
                    }
                }
                inventory.setItem(n4, (ItemStack)string19);
            }
        } else {
            this.a(inventory, nM2, player3);
        }
        ti.f(inventory);
        this.b(player, inventory, bl2);
        object = this.diy.Bw();
        if (object != null) {
            ((qU)object).b(player.getUniqueId(), ud2.mY());
        }
        if (nM2.us() && this.diy.By() != null) {
            this.diy.By().b(player.getUniqueId(), ud2.mY());
        }
        if (nM2.ut() && this.diy.BA() != null) {
            this.diy.BA().b(player.getUniqueId(), ud2.mY());
        }
        if (nM2.uu() && this.diy.BC() != null) {
            this.diy.BC().b(player.getUniqueId(), ud2.mY());
        }
    }

    private static void a(ItemStack itemStack, boolean bl2, Material material) {
        if (!bl2 && material != null && material.isItem()) {
            itemStack.setType(material);
        }
    }

    private String eA(String string) {
        if (string == null) {
            return this.z("protection-iv", "&aProtection IV");
        }
        return switch (string) {
            case "blast_protection" -> this.z("blast-protection-iv", "&6Blast Protection IV");
            case "fire_protection" -> this.z("fire-protection-iv", "&cFire Protection IV");
            case "projectile_protection" -> this.z("projectile-protection-iv", "&bProjectile Protection IV");
            case "none" -> this.z("none", "&cNone");
            default -> this.z("protection-iv", "&aProtection IV");
        };
    }

    private void a(ItemStack itemStack, String string, Map<String, String> map) {
        List<String> list;
        if (itemStack == null || string == null) {
            return;
        }
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta == null) {
            return;
        }
        switch (string) {
            case "info": {
                list = Arrays.asList("\u00a77Modern UHC equipment profile", " ", "\u00a77Helmet: " + map.getOrDefault("{helmet_material}", "\u00a7bDiamond") + " \u00a77/ " + map.getOrDefault("{helmet_enchant}", "\u00a7aProtection III"), "\u00a77Chestplate: " + map.getOrDefault("{chestplate_material}", "\u00a7bDiamond") + " \u00a77/ " + map.getOrDefault("{chestplate_enchant}", "\u00a7aProtection III"), "\u00a77Leggings: " + map.getOrDefault("{leggings_material}", "\u00a7bDiamond") + " \u00a77/ " + map.getOrDefault("{leggings_enchant}", "\u00a7aProtection III"), "\u00a77Boots: " + map.getOrDefault("{boots_material}", "\u00a7bDiamond") + " \u00a77/ " + map.getOrDefault("{boots_enchant}", "\u00a7aProtection III"), "\u00a77Main Hand: \u00a7f" + map.getOrDefault("{mainhand_type}", "Diamond Sword"), "\u00a77Off Hand: \u00a7fShield", " ", "\u00a77Resources: \u00a7f" + map.getOrDefault("{uhc_arrows}", "0") + " arrows, \u00a7e" + map.getOrDefault("{uhc_gapples}", "0") + " gapples", "\u00a77Utility: \u00a7f" + map.getOrDefault("{uhc_webs}", "0") + " webs, \u00a76" + map.getOrDefault("{uhc_lava}", "0") + " lava, \u00a79" + map.getOrDefault("{uhc_water}", "0") + " water", "\u00a77Blocks: \u00a7f" + map.getOrDefault("{uhc_blocks}", "0") + " oak planks", " ", "\u00a78Shield and utility slots remain mode-controlled.");
                break;
            }
            case "helmet": {
                list = this.ai(map.get("{helmet_material}"), map.get("{helmet_enchant}"));
                break;
            }
            case "chestplate": {
                list = this.ai(map.get("{chestplate_material}"), map.get("{chestplate_enchant}"));
                break;
            }
            case "leggings": {
                list = this.ai(map.get("{leggings_material}"), map.get("{leggings_enchant}"));
                break;
            }
            case "boots": {
                list = this.ai(map.get("{boots_material}"), map.get("{boots_enchant}"));
                break;
            }
            case "armor_toggle": {
                list = Arrays.asList("\u00a77Helmet/Chest/Boots: " + map.getOrDefault("{armor_type}", "\u00a7bDiamond"), " ", "\u00a7eClick \u00a77to toggle these three pieces", "\u00a77Iron \u2194 Diamond");
                break;
            }
            case "leggings_material": {
                list = Arrays.asList("\u00a77Current: " + map.getOrDefault("{leggings_material}", "\u00a7bDiamond"), " ", "\u00a7eClick \u00a77to toggle material", "\u00a77Iron \u2194 Diamond");
                break;
            }
            case "mainhand": {
                list = Arrays.asList("\u00a77Current: \u00a7f" + map.getOrDefault("{mainhand_type}", "Diamond Sword"), " ", "\u00a7eClick with a sword to replace", "\u00a77Uses your cursor, selected hotbar slot", "\u00a77or currently held sword.");
                break;
            }
            case "offhand": {
                itemMeta.setDisplayName("\u00a76\u00a7lOff Hand - Shield");
                list = Arrays.asList("\u00a77Current: \u00a7fShield", " ", "\u00a78Locked by the UHC equipment profile.");
                break;
            }
            default: {
                return;
            }
        }
        itemMeta.setLore(list);
        itemStack.setItemMeta(itemMeta);
    }

    private List<String> ai(String string, String string2) {
        return Arrays.asList("\u00a77Material: " + (string == null ? "\u00a7bDiamond" : string), "\u00a77Enchant: " + (string2 == null ? "\u00a7aProtection III" : string2), " ", "\u00a7eLeft-click \u00a77to cycle enchant", "\u00a77None \u2192 Protection I \u2192 II \u2192 III \u2192 IV", "\u00a7eRight-click \u00a77to toggle material", "\u00a77Iron \u2194 Diamond");
    }

    private String eB(String string) {
        int n2 = vm.fs(string);
        return switch (n2) {
            case 1 -> "\u00a7aProtection I";
            case 2 -> "\u00a7aProtection II";
            case 3 -> "\u00a7aProtection III";
            case 4 -> "\u00a7aProtection IV";
            default -> "\u00a7cNo Enchant";
        };
    }

    private String eC(String string) {
        return "iron".equals(vm.fv(string)) ? "\u00a7fIron" : "\u00a7bDiamond";
    }

    private String t(nM nM2) {
        String string = vm.fv(nM2.vZ());
        String string2 = vm.fv(nM2.wa());
        String string3 = vm.fv(nM2.wg());
        return string.equals(string2) && string2.equals(string3) ? this.eC(string2) : "\u00a7eMixed";
    }

    private Material aj(String string, String string2) {
        return this.diy.BE().Cn().aa(vm.fv(string), string2);
    }

    private Material eD(String string) {
        return "iron".equals(vm.fv(string)) ? Material.IRON_INGOT : Material.DIAMOND;
    }

    private ItemStack u(nM nM2) {
        ItemStack itemStack = nM2 == null ? null : nM2.wl();
        return itemStack != null && this.diy.BE().Cn().k(itemStack.getType()) ? itemStack : this.diy.BE().Cn().Ca();
    }

    public void aM(Player player) {
        this.aL(player);
    }

    public void e(Player player, nN nN2) {
        if (!this.diy.Bf()) {
            player.sendMessage(this.diy.Bo());
            return;
        }
        nN nN3 = nN2 == null || nN2 == nN.DUMMY ? nN.NORMAL : nN2;
        sV sV2 = this.diA.LS();
        int n2 = sV2 != null ? sV2.getSize() : 54;
        String string = sV2 != null ? sV2.getTitle() : this.diz.yN();
        string = string.replace("{bot_type}", this.j(nN3));
        Inventory inventory = Bukkit.createInventory((InventoryHolder)new tk(nN3), (int)n2, (String)string);
        ItemStack itemStack = null;
        if (sV2 != null) {
            if (sV2.LI()) {
                itemStack = sV2.LD();
            }
        } else {
            itemStack = new ItemStack(Material.GRAY_STAINED_GLASS_PANE);
            ItemMeta itemMeta = itemStack.getItemMeta();
            if (itemMeta != null) {
                itemMeta.setDisplayName(" ");
                itemStack.setItemMeta(itemMeta);
            }
        }
        if (itemStack != null) {
            for (int i2 = 0; i2 < n2; ++i2) {
                inventory.setItem(i2, itemStack);
            }
        }
        this.a(inventory, nN3);
        ti.f(inventory);
        this.b(player, inventory, true);
    }

    @Deprecated(forRemoval=false)
    public void aN(Player player) {
        this.aM(player);
    }

    public String Z(boolean bl2) {
        return bl2 ? this.z("on", "&aON") : this.z("off", "&cOFF");
    }

    private String z(String string, String string2) {
        return nY.z(string, string2);
    }

    private String a(sV sV2, String string, String string2, String string3, Map<String, String> map) {
        String string4 = string3;
        if (sV2 != null && sV2.LK() != null) {
            string4 = sV2.LK().getString("placeholders." + string + "." + string2, string3);
        }
        if (string4 == null || string4.isEmpty()) {
            return "";
        }
        String string5 = string4;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                string5 = string5.replace(entry.getKey(), Objects.toString(entry.getValue(), ""));
            }
        }
        return wc.cO(string5);
    }

    public ItemStack v(nM nM2) {
        ItemStack itemStack = nM2.uu() ? this.u(nM2).clone() : (nM2.wl() != null ? nM2.wl().clone() : this.diy.BE().Cn().BV());
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setDisplayName("\u00a7c\u00a7lMain Hand");
            ArrayList<Object> arrayList = new ArrayList<Object>();
            arrayList.add("\u00a77Current: \u00a7f" + this.diy.BE().Cn().l(itemStack.getType()));
            if (nM2.uu()) {
                arrayList.add(" ");
                arrayList.add("\u00a7eClick with a sword to replace");
                arrayList.add("\u00a77Uses your cursor, selected hotbar slot");
                arrayList.add("\u00a77or currently held sword.");
            } else {
                arrayList.add(" ");
                arrayList.add("\u00a7eClick with a sword to replace");
                arrayList.add("\u00a77Pick up a sword from your inventory,");
                arrayList.add("\u00a77then click here to set it.");
            }
            itemMeta.setLore(arrayList);
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ENCHANTS});
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    public ItemStack w(nM nM2) {
        boolean bl2;
        boolean bl3 = this.x(nM2);
        boolean bl4 = bl2 = !bl3 && "totem".equalsIgnoreCase(nM2.wi()) && nM2.wj() > 0;
        ItemStack itemStack = new ItemStack(bl3 ? Material.SHIELD : (bl2 ? Material.TOTEM_OF_UNDYING : Material.BARRIER));
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setDisplayName(bl3 ? "\u00a76\u00a7lOff Hand - Shield" : "\u00a76\u00a7lOff Hand - Totems");
            ArrayList<Object> arrayList = new ArrayList<Object>();
            if (nM2.uu()) {
                arrayList.add("\u00a77Current: \u00a7fShield");
                arrayList.add(" ");
                arrayList.add("\u00a78Locked by the UHC equipment profile.");
            } else if (bl3) {
                arrayList.add("\u00a77Current: \u00a7fShield");
                arrayList.add(" ");
                arrayList.add("\u00a7eShift + Left-click \u00a77to equip a totem");
            } else {
                arrayList.add("\u00a77Totem Count: \u00a7e" + nM2.wj());
                arrayList.add(" ");
                arrayList.add("\u00a7eClick \u00a77to cycle count");
                if (nM2.tp() == nN.NORMAL) {
                    arrayList.add("\u00a7eShift + Left-click \u00a77to equip a shield");
                }
                arrayList.add("\u00a772 \u2192 4 \u2192 8 \u2192 16 \u2192 32 \u2192 64 \u2192 99");
            }
            itemMeta.setLore(arrayList);
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES});
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    private boolean x(nM nM2) {
        if (nM2 == null || nM2.ue()) {
            return false;
        }
        return nM2.uu() || "shield".equalsIgnoreCase(nM2.wi()) || nM2.tZ() || nM2.ua();
    }

    public int dh(int n2) {
        return switch (n2) {
            case 0 -> 1;
            case 1 -> 2;
            case 2 -> 4;
            case 4 -> 8;
            case 8 -> 16;
            case 16 -> 32;
            case 32 -> 64;
            case 64 -> 99;
            default -> 0;
        };
    }

    private void a(Inventory inventory, Player player, nM nM2) {
        ItemStack itemStack = new ItemStack(Material.NETHERITE_HELMET);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setDisplayName("\u00a7b" + player.getName() + "'s Practice Bot");
            itemMeta.setLore(Arrays.asList("\u00a77A personal PvP practice bot.", " ", "\u00a77Look At You: " + this.Z(nM2.tN()), "\u00a77Bot PvP: " + this.Z(nM2.tO()), "\u00a77Follow: " + this.Z(nM2.tX()), "\u00a77Random Walk: " + this.Z(nM2.tY()), "\u00a77Hold Shield: " + this.Z(nM2.tZ()), "\u00a77Use Shield: " + this.Z(nM2.ua()), "\u00a77Resistance: " + this.Z(nM2.ub())));
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ENCHANTS, ItemFlag.HIDE_ATTRIBUTES});
            itemStack.setItemMeta(itemMeta);
        }
        inventory.setItem(13, itemStack);
        inventory.setItem(2, this.a("Look At You", "Bot looks at you.", nM2.tN()));
        inventory.setItem(4, this.aA(nM2.ub()));
        inventory.setItem(6, this.c(Material.IRON_SWORD, "\u00a7cBot PvP Settings " + (nM2.tO() ? "\u00a7a(ON)" : "\u00a7c(OFF)"), Arrays.asList("\u00a77Configure PvP settings.", " ", "\u00a7eClick to open.")));
        inventory.setItem(10, this.a("Follow You", "Bot follows you.", nM2.tX()));
        inventory.setItem(12, this.a("Random Walk", "Bot wanders randomly.", nM2.tY()));
        inventory.setItem(14, this.g(nM2.tZ(), nM2.ue()));
        inventory.setItem(16, this.h(nM2.ua(), nM2.uj()));
        inventory.setItem(20, this.c(Material.CHEST, "\u00a76Bot Inventory", Arrays.asList("\u00a77Open bot inventory.")));
        inventory.setItem(24, this.c(Material.REDSTONE_BLOCK, "\u00a7cDespawn Bot", Collections.singletonList("\u00a77Remove this bot.")));
        inventory.setItem(22, this.c(Material.BARRIER, "\u00a7cClose", Collections.singletonList("\u00a77Close this menu.")));
    }

    private void a(Inventory inventory, nM nM2) {
        ItemStack itemStack = new ItemStack(Material.DIAMOND_SWORD);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setDisplayName("\u00a7c\u00a7lPvP Combat Settings");
            itemMeta.setLore(Arrays.asList("\u00a77Configure bot combat behavior.", " ", "\u00a77PvP: " + this.Z(nM2.tO()), "\u00a77Strafe: " + this.Z(nM2.wu()), "\u00a77W-Tap: " + this.Z(nM2.wv()), "\u00a77S-Tap: " + this.Z(nM2.ww()), "\u00a77Crits: " + this.Z(nM2.wx()), "\u00a77Shield Breaker: " + this.Z(nM2.wy()), "\u00a77Retreat: " + this.Z(nM2.wz()), "\u00a77Golden Apple: " + this.Z(nM2.wA()), "\u00a77Gapple Health: \u00a7e" + String.format(Locale.US, "%.1f", nM2.wC()) + " hearts", "\u00a77Potions: " + this.y(nM2)));
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES});
            itemStack.setItemMeta(itemMeta);
        }
        inventory.setItem(4, itemStack);
        inventory.setItem(10, this.b("PvP Enabled", "Enable combat AI.", nM2.tO()));
        inventory.setItem(11, this.b("Strafe", "Circle-strafe around target.", nM2.wu()));
        inventory.setItem(12, this.b("W-Tap", "Sprint reset for extra KB.", nM2.wv()));
        inventory.setItem(13, this.b("S-Tap", "Reduce KB when hit.", nM2.ww()));
        inventory.setItem(14, this.b("Critical Hits", "Jump for crit damage.", nM2.wx()));
        inventory.setItem(15, this.b("Shield Breaker", "Auto axe switch.", nM2.wy()));
        inventory.setItem(16, this.b("Retreat", "Move back after taking hits.", nM2.wz()));
        String string = switch (nM2.wL()) {
            case 0 -> "\u00a772.0";
            case 1 -> "\u00a7f3.0";
            case 2 -> "\u00a7e3.5";
            default -> "\u00a7c4.0";
        };
        inventory.setItem(19, this.a(Material.ENDER_PEARL, "\u00a7bReach", string, Arrays.asList("\u00a772.0", "\u00a7f3.0", "\u00a7e3.5", "\u00a7c4.0")));
        String string2 = switch (nM2.wN()) {
            case 0 -> "\u00a7a25%";
            case 1 -> "\u00a7e50%";
            case 2 -> "\u00a7675%";
            default -> "\u00a7c100%";
        };
        inventory.setItem(20, this.a(Material.NETHER_STAR, "\u00a7eCrit Chance", string2, Arrays.asList("\u00a7a25%", "\u00a7e50%", "\u00a7675%", "\u00a7c100%")));
        String string3 = switch (nM2.wO()) {
            case 0 -> "\u00a7aSlow";
            case 1 -> "\u00a7eNormal";
            default -> "\u00a7cFast";
        };
        inventory.setItem(21, this.a(Material.SUGAR, "\u00a7dCrit Speed", string3, Arrays.asList("\u00a7aSlow", "\u00a7eNormal", "\u00a7cFast")));
        String string4 = switch (nM2.wM()) {
            case 0 -> "\u00a7aLow";
            case 1 -> "\u00a7eMedium";
            default -> "\u00a7cHigh";
        };
        inventory.setItem(22, this.a(Material.BLAZE_POWDER, "\u00a7cAggression", string4, Arrays.asList("\u00a7aLow", "\u00a7eMedium", "\u00a7cHigh")));
        inventory.setItem(23, this.b("Golden Apple", "Eat while slowly backpedaling.", nM2.wA()));
        String string5 = String.format(Locale.US, "\u00a7f%.1f hearts", nM2.wC());
        inventory.setItem(24, this.a(Material.APPLE, "\u00a7cGapple Health", string5, Arrays.asList("\u00a77Left: +0.5", "\u00a77Right: -0.5", "\u00a77Shift: reset")));
        inventory.setItem(25, this.a(Material.SPLASH_POTION, "\u00a7dPotion Effects", this.y(nM2), Arrays.asList("\u00a77Off > STR > STR+SPD > All")));
        ItemStack itemStack2 = new ItemStack(Material.ARROW);
        ItemMeta itemMeta2 = itemStack2.getItemMeta();
        if (itemMeta2 != null) {
            itemMeta2.setDisplayName("\u00a7c\u00ab Back");
            itemStack2.setItemMeta(itemMeta2);
        }
        inventory.setItem(31, itemStack2);
    }

    private String y(nM nM2) {
        return switch (nM2.wD()) {
            case 1 -> "\u00a7cSTR II";
            case 2 -> "\u00a7cSTR II \u00a77+ \u00a7bSPD II";
            case 3 -> "\u00a7cSTR II \u00a77+ \u00a7bSPD II \u00a77+ \u00a76FIRE";
            default -> "\u00a7cDisabled";
        };
    }

    private void a(Inventory inventory, nM nM2, Player player) {
        ItemMeta itemMeta;
        ItemStack itemStack;
        boolean bl2 = nM2.uu();
        boolean bl3 = !bl2 && nM2.vY().equals("netherite");
        boolean bl4 = !bl2 && nM2.wf().equals("netherite");
        boolean bl5 = nM2.wd().equals("protection");
        ItemStack itemStack2 = new ItemStack(Material.BOOK);
        ItemMeta itemMeta2 = itemStack2.getItemMeta();
        if (itemMeta2 != null) {
            itemMeta2.setDisplayName("\u00a7b\u00a7lBot Equipment");
            itemMeta2.setLore(bl2 ? Arrays.asList("\u00a77Modern UHC equipment profile", " ", "\u00a77Helmet: " + this.eC(nM2.vZ()) + " \u00a77/ " + this.eB(nM2.wb()), "\u00a77Chestplate: " + this.eC(nM2.wa()) + " \u00a77/ " + this.eB(nM2.wc()), "\u00a77Leggings: " + this.eC(nM2.wf()) + " \u00a77/ " + this.eB(nM2.wd()), "\u00a77Boots: " + this.eC(nM2.wg()) + " \u00a77/ " + this.eB(nM2.we()), "\u00a77Main Hand: \u00a7f" + this.diy.BE().Cn().l(this.u(nM2).getType()), "\u00a77Off Hand: \u00a7fShield", " ", "\u00a77Resources: \u00a7f" + this.q(player, Material.ARROW) + " arrows, \u00a7e" + this.q(player, Material.GOLDEN_APPLE) + " gapples", "\u00a77Utility: \u00a7f" + this.q(player, Material.COBWEB) + " webs, \u00a76" + this.q(player, Material.LAVA_BUCKET) + " lava, \u00a79" + this.q(player, Material.WATER_BUCKET) + " water") : Arrays.asList("\u00a77Configure your bot's equipment", " ", "\u00a77Armor: " + (bl3 ? "\u00a75Netherite" : "\u00a7bDiamond"), "\u00a77Leggings: " + (bl4 ? "\u00a75Netherite" : "\u00a7bDiamond") + " \u00a77(" + (bl5 ? "Protection" : "Blast Protection") + " IV)", "\u00a77Main Hand: \u00a7f" + (nM2.wl() != null ? this.diy.BE().Cn().l(nM2.wl().getType()) : "Netherite Sword"), "\u00a77Off Hand: " + (String)(this.x(nM2) ? "\u00a7fShield" : (nM2.wj() > 0 && "totem".equalsIgnoreCase(nM2.wi()) ? "\u00a7e" + nM2.wj() + " Totem(s)" : "\u00a77None"))));
            itemStack2.setItemMeta(itemMeta2);
        }
        inventory.setItem(4, itemStack2);
        inventory.setItem(20, this.v(nM2));
        inventory.setItem(29, this.w(nM2));
        if (bl2) {
            inventory.setItem(13, this.d(nM2, "helmet"));
            inventory.setItem(22, this.d(nM2, "chestplate"));
            inventory.setItem(31, this.d(nM2, "leggings"));
            inventory.setItem(40, this.d(nM2, "boots"));
            inventory.setItem(24, this.c(this.eD(nM2.wa()), "\u00a7e\u00a7lArmor Material", Arrays.asList("\u00a77Helmet/Chest/Boots: " + this.t(nM2), " ", "\u00a7eClick \u00a77to toggle these three pieces", "\u00a77Iron \u2194 Diamond")));
            inventory.setItem(33, this.c(this.eD(nM2.wf()), "\u00a76\u00a7lLeggings Material", Arrays.asList("\u00a77Current: " + this.eC(nM2.wf()), " ", "\u00a7eClick \u00a77to toggle material", "\u00a77Iron \u2194 Diamond")));
        }
        if (nM2.us()) {
            itemStack = new ItemStack(Material.ELYTRA);
            itemMeta = itemStack.getItemMeta();
            if (itemMeta != null) {
                itemMeta.setDisplayName("\u00a76\u00a7lMace Elytra");
                itemMeta.setLore(Arrays.asList("\u00a77Unbreaking: " + (nM2.uw() ? "\u00a7aIII" : "\u00a7cOFF"), " ", "\u00a7eClick to toggle Unbreaking III"));
                itemStack.setItemMeta(itemMeta);
            }
            inventory.setItem(35, itemStack);
        }
        if (bl2) {
            inventory.setItem(44, this.c(Material.CHEST, "\u00a7a\u00a7lRestore UHC Kit", Arrays.asList("\u00a77Restore the complete default UHC loadout", "\u00a77and reset all finite utility resources.", " ", "\u00a7eClick to restore")));
        } else if (nM2.ut()) {
            inventory.setItem(43, this.c(Material.CHEST, "\u00a7a\u00a7lRestore Cart Inventory", Arrays.asList("\u00a77Restore the complete default Cart loadout", "\u00a77and all finite combat resources.", " ", "\u00a7eClick to restore")));
        }
        itemStack = new ItemStack(Material.ARROW);
        itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setDisplayName("\u00a7c\u00a7l\u00ab Back");
            itemMeta.setLore(Collections.singletonList("\u00a77Return to settings menu"));
            itemStack.setItemMeta(itemMeta);
        }
        inventory.setItem(48, itemStack);
        ItemStack itemStack3 = new ItemStack(Material.BARRIER);
        ItemMeta itemMeta3 = itemStack3.getItemMeta();
        if (itemMeta3 != null) {
            itemMeta3.setDisplayName("\u00a7c\u00a7lClose");
            itemMeta3.setLore(Collections.singletonList("\u00a77Close this menu"));
            itemStack3.setItemMeta(itemMeta3);
        }
        inventory.setItem(50, itemStack3);
    }

    private ItemStack d(nM nM2, String string) {
        String string2;
        String string3;
        String string4;
        String string5 = switch (string) {
            case "helmet" -> {
                string4 = nM2.vZ();
                string3 = nM2.wb();
                string2 = "HELMET";
                yield "Helmet";
            }
            case "chestplate" -> {
                string4 = nM2.wa();
                string3 = nM2.wc();
                string2 = "CHESTPLATE";
                yield "Chestplate";
            }
            case "leggings" -> {
                string4 = nM2.wf();
                string3 = nM2.wd();
                string2 = "LEGGINGS";
                yield "Leggings";
            }
            default -> {
                string4 = nM2.wg();
                string3 = nM2.we();
                string2 = "BOOTS";
                yield "Boots";
            }
        };
        String string6 = new ItemStack(this.aj(string4, string2));
        ItemMeta itemMeta = string6.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setDisplayName("\u00a7b\u00a7l" + string5);
            itemMeta.setLore(this.ai(this.eC(string4), this.eB(string3)));
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ENCHANTS, ItemFlag.HIDE_ARMOR_TRIM});
            string6.setItemMeta(itemMeta);
        }
        return string6;
    }

    private int q(Player player, Material material) {
        if (player == null || material == null) {
            return 0;
        }
        int n2 = 0;
        for (ItemStack itemStack : player.getInventory().getContents()) {
            if (itemStack == null || itemStack.getType() != material) continue;
            n2 += itemStack.getAmount();
        }
        return n2;
    }

    public void a(Inventory inventory, nN nN2) {
        sV sV2 = this.diA.LS();
        TrimPattern trimPattern = this.diy.BE().Cn().cX(this.diy.b(nN2, "helmet"));
        TrimMaterial trimMaterial = this.diy.BE().Cn().cY(this.diy.c(nN2, "helmet"));
        TrimPattern trimPattern2 = this.diy.BE().Cn().cX(this.diy.b(nN2, "chest"));
        TrimMaterial trimMaterial2 = this.diy.BE().Cn().cY(this.diy.c(nN2, "chest"));
        TrimPattern trimPattern3 = this.diy.BE().Cn().cX(this.diy.b(nN2, "legs"));
        TrimMaterial trimMaterial3 = this.diy.BE().Cn().cY(this.diy.c(nN2, "legs"));
        TrimPattern trimPattern4 = this.diy.BE().Cn().cX(this.diy.b(nN2, "boots"));
        TrimMaterial trimMaterial4 = this.diy.BE().Cn().cY(this.diy.c(nN2, "boots"));
        if (sV2 != null) {
            this.a(inventory, sV2, nN2, trimPattern, trimMaterial, trimPattern2, trimMaterial2, trimPattern3, trimMaterial3, trimPattern4, trimMaterial4);
            return;
        }
        ItemStack itemStack = new ItemStack(Material.BOOK);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setDisplayName("\u00a76\u00a7l" + this.j(nN2) + " Armor Trims");
            itemMeta.setLore(Arrays.asList("\u00a77Configure trims for new " + this.j(nN2) + " bots", " ", "\u00a7e\u00a7lHow to add trims:", "\u00a77\u2022 Pick up a \u00a7fSmithing Template \u00a77from your inventory", "\u00a77\u2022 Click on a \u00a7eTrim Pattern Slot \u00a77(left of armor)", "\u00a77\u2022 Pick up a \u00a7fMaterial (ingot/ore) \u00a77from your inventory", "\u00a77\u2022 Click on a \u00a76Trim Material Slot \u00a77(right of armor)", " ", "\u00a7c\u00a7lTo remove:", "\u00a77\u2022 \u00a7cRight-Click \u00a77on any trim slot to remove it"));
            itemStack.setItemMeta(itemMeta);
        }
        inventory.setItem(4, itemStack);
        inventory.setItem(11, this.i("pattern", trimPattern));
        inventory.setItem(13, this.a(this.diy.BE().Cn().a(this.d(nN2, "armor.helmet.material", "netherite"), this.d(nN2, "armor.helmet.enchant", "protection"), trimPattern, trimMaterial), "\u00a7b\u00a7lHelmet", trimPattern, trimMaterial));
        inventory.setItem(15, this.i("material", trimMaterial));
        inventory.setItem(20, this.i("pattern", trimPattern2));
        inventory.setItem(22, this.a(this.diy.BE().Cn().b(this.d(nN2, "armor.chestplate.material", "netherite"), this.d(nN2, "armor.chestplate.enchant", "protection"), trimPattern2, trimMaterial2), "\u00a7b\u00a7lChestplate", trimPattern2, trimMaterial2));
        inventory.setItem(24, this.i("material", trimMaterial2));
        inventory.setItem(29, this.i("pattern", trimPattern3));
        inventory.setItem(31, this.a(this.diy.BE().Cn().c(this.d(nN2, "armor.leggings.material", "netherite"), this.d(nN2, "armor.leggings.enchant", "protection"), trimPattern3, trimMaterial3), "\u00a7b\u00a7lLeggings", trimPattern3, trimMaterial3));
        inventory.setItem(33, this.i("material", trimMaterial3));
        inventory.setItem(38, this.i("pattern", trimPattern4));
        inventory.setItem(40, this.a(this.diy.BE().Cn().d(this.d(nN2, "armor.boots.material", "netherite"), this.d(nN2, "armor.boots.enchant", "protection"), trimPattern4, trimMaterial4), "\u00a7b\u00a7lBoots", trimPattern4, trimMaterial4));
        inventory.setItem(42, this.i("material", trimMaterial4));
        ItemStack itemStack2 = new ItemStack(Material.ARROW);
        ItemMeta itemMeta2 = itemStack2.getItemMeta();
        if (itemMeta2 != null) {
            itemMeta2.setDisplayName("\u00a7e\u00a7lBack & Save");
            itemMeta2.setLore(Arrays.asList("\u00a77Save this trim profile and", "\u00a77return to bot selection"));
            itemStack2.setItemMeta(itemMeta2);
        }
        inventory.setItem(48, itemStack2);
        ItemStack itemStack3 = new ItemStack(Material.BARRIER);
        ItemMeta itemMeta3 = itemStack3.getItemMeta();
        if (itemMeta3 != null) {
            itemMeta3.setDisplayName("\u00a7c\u00a7lClose & Save");
            itemMeta3.setLore(Collections.singletonList("\u00a77Save and close this menu"));
            itemStack3.setItemMeta(itemMeta3);
        }
        inventory.setItem(50, itemStack3);
    }

    private void a(Inventory inventory, sV sV2, nN nN2, TrimPattern trimPattern, TrimMaterial trimMaterial, TrimPattern trimPattern2, TrimMaterial trimMaterial2, TrimPattern trimPattern3, TrimMaterial trimMaterial3, TrimPattern trimPattern4, TrimMaterial trimMaterial4) {
        for (int i2 = 0; i2 < inventory.getSize(); ++i2) {
            inventory.setItem(i2, null);
        }
        if (sV2.LI()) {
            ItemStack itemStack = sV2.LD();
            for (int i3 = 0; i3 < inventory.getSize(); ++i3) {
                inventory.setItem(i3, itemStack);
            }
        }
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("{bot_type}", this.j(nN2));
        hashMap.put("{helmet_trim_pattern}", this.az(trimPattern));
        hashMap.put("{helmet_trim_material}", this.az(trimMaterial));
        hashMap.put("{helmet_trim}", this.a(trimPattern, trimMaterial));
        hashMap.put("{chest_trim_pattern}", this.az(trimPattern2));
        hashMap.put("{chest_trim_material}", this.az(trimMaterial2));
        hashMap.put("{chest_trim}", this.a(trimPattern2, trimMaterial2));
        hashMap.put("{legs_trim_pattern}", this.az(trimPattern3));
        hashMap.put("{legs_trim_material}", this.az(trimMaterial3));
        hashMap.put("{legs_trim}", this.a(trimPattern3, trimMaterial3));
        hashMap.put("{boots_trim_pattern}", this.az(trimPattern4));
        hashMap.put("{boots_trim_material}", this.az(trimMaterial4));
        hashMap.put("{boots_trim}", this.a(trimPattern4, trimMaterial4));
        String string = this.d(nN2, "armor.helmet.material", "netherite");
        String string2 = this.d(nN2, "armor.chestplate.material", string);
        String string3 = this.d(nN2, "armor.leggings.material", string);
        String string4 = this.d(nN2, "armor.boots.material", string);
        String string5 = this.d(nN2, "armor.helmet.enchant", "protection");
        String string6 = this.d(nN2, "armor.chestplate.enchant", "protection");
        String string7 = this.d(nN2, "armor.leggings.enchant", "protection");
        String string8 = this.d(nN2, "armor.boots.enchant", "protection");
        for (Map.Entry<String, tc> entry : sV2.LJ().entrySet()) {
            String string9 = entry.getKey();
            tc tc2 = entry.getValue();
            int n2 = tc2.Mp();
            if (n2 < 0 || n2 >= inventory.getSize()) continue;
            ItemStack itemStack = sV2.a(tc2, "runtime", hashMap);
            td td2 = tc2.eu("runtime");
            boolean bl2 = td2 != null && td2.Mq() != null;
            switch (string9) {
                case "helmet_trim_pattern": {
                    itemStack = this.a(itemStack, "pattern", (Object)trimPattern, bl2);
                    break;
                }
                case "helmet_trim_material": {
                    itemStack = this.a(itemStack, "material", trimMaterial, bl2);
                    break;
                }
                case "chest_trim_pattern": {
                    itemStack = this.a(itemStack, "pattern", (Object)trimPattern2, bl2);
                    break;
                }
                case "chest_trim_material": {
                    itemStack = this.a(itemStack, "material", trimMaterial2, bl2);
                    break;
                }
                case "legs_trim_pattern": {
                    itemStack = this.a(itemStack, "pattern", (Object)trimPattern3, bl2);
                    break;
                }
                case "legs_trim_material": {
                    itemStack = this.a(itemStack, "material", trimMaterial3, bl2);
                    break;
                }
                case "boots_trim_pattern": {
                    itemStack = this.a(itemStack, "pattern", (Object)trimPattern4, bl2);
                    break;
                }
                case "boots_trim_material": {
                    itemStack = this.a(itemStack, "material", trimMaterial4, bl2);
                    break;
                }
                case "helmet": {
                    itemStack = this.a(this.diy.BE().Cn().a(string, string5, trimPattern, trimMaterial), itemStack, bl2);
                    break;
                }
                case "chestplate": {
                    itemStack = this.a(this.diy.BE().Cn().b(string2, string6, trimPattern2, trimMaterial2), itemStack, bl2);
                    break;
                }
                case "leggings": {
                    itemStack = this.a(this.diy.BE().Cn().c(string3, string7, trimPattern3, trimMaterial3), itemStack, bl2);
                    break;
                }
                case "boots": {
                    itemStack = this.a(this.diy.BE().Cn().d(string4, string8, trimPattern4, trimMaterial4), itemStack, bl2);
                    break;
                }
            }
            inventory.setItem(n2, itemStack);
        }
    }

    private ItemStack a(ItemStack itemStack, String string, Object object, boolean bl2) {
        if (itemStack == null || object == null || bl2) {
            return itemStack;
        }
        ItemStack itemStack2 = this.i(string, object);
        if (itemStack2 != null && itemStack2.getType() != Material.AIR) {
            itemStack.setType(itemStack2.getType());
        }
        return itemStack;
    }

    private String d(nN nN2, String string, String string2) {
        return this.diy.a(nN2, string, string2);
    }

    private ItemStack a(ItemStack itemStack, ItemStack itemStack2, boolean bl2) {
        if (itemStack == null || itemStack2 == null) {
            return itemStack2;
        }
        if (bl2) {
            return itemStack2;
        }
        ItemMeta itemMeta = itemStack.getItemMeta();
        ItemMeta itemMeta2 = itemStack2.getItemMeta();
        if (itemMeta == null || itemMeta2 == null) {
            return itemStack;
        }
        itemMeta.setDisplayName(itemMeta2.getDisplayName());
        itemMeta.setLore(itemMeta2.getLore());
        itemMeta.addItemFlags((ItemFlag[])itemMeta2.getItemFlags().toArray(ItemFlag[]::new));
        itemMeta2.getEnchants().forEach((enchantment, n2) -> itemMeta.addEnchant(enchantment, n2.intValue(), true));
        if (itemMeta2.hasCustomModelData()) {
            itemMeta.setCustomModelData(Integer.valueOf(itemMeta2.getCustomModelData()));
        }
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    private String j(nN nN2) {
        return switch (nN2 == null ? nN.NORMAL : nN2) {
            case nN.CPVP -> "Crystal PvP";
            case nN.MACE -> "Mace PvP";
            case nN.CART -> "Cart PvP";
            case nN.UHC -> "UHC";
            default -> "Normal PvP";
        };
    }

    private String az(Object object) {
        if (object instanceof TrimPattern) {
            TrimPattern trimPattern = (TrimPattern)object;
            String string = this.diy.BE().Cn().a(trimPattern);
            return string == null ? "\u00a78None" : "\u00a7f" + this.eE(string);
        }
        if (object instanceof TrimMaterial) {
            TrimMaterial trimMaterial = (TrimMaterial)object;
            String string = this.diy.BE().Cn().a(trimMaterial);
            return string == null ? "\u00a78None" : "\u00a7f" + this.eE(string);
        }
        return "\u00a78None";
    }

    private String a(TrimPattern trimPattern, TrimMaterial trimMaterial) {
        if (trimPattern == null && trimMaterial == null) {
            return "\u00a78None";
        }
        String string = this.az(trimPattern) + " \u00a77+ " + this.az(trimMaterial);
        return trimPattern == null || trimMaterial == null ? "\u00a7eIncomplete: " + string : string;
    }

    private ItemStack a(String string, String string2, boolean bl2) {
        ItemStack itemStack = new ItemStack(bl2 ? Material.LIME_DYE : Material.RED_DYE);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setDisplayName("\u00a7e" + string + ": " + this.Z(bl2));
            itemMeta.setLore(Arrays.asList("\u00a77" + string2, " ", "\u00a78Click to toggle."));
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    private ItemStack aA(boolean bl2) {
        ItemStack itemStack = new ItemStack(Material.TOTEM_OF_UNDYING);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setDisplayName("\u00a76Resistance: " + this.Z(bl2));
            itemMeta.setLore(Arrays.asList("\u00a77Bot cannot die.", " ", "\u00a78Click to toggle."));
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES});
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    private ItemStack g(boolean bl2, boolean bl3) {
        ItemStack itemStack = new ItemStack(bl2 ? Material.SHIELD : Material.RED_DYE);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            String string = bl2 ? (bl3 ? "\u00a76MAIN HAND" : "\u00a7aON") : "\u00a7cOFF";
            itemMeta.setDisplayName("\u00a7eHold Shield: " + string);
            itemMeta.setLore(Arrays.asList("\u00a77Bot holds a shield.", " ", "\u00a78Left-Click: Toggle on/off", "\u00a78Right-Click: Switch hand", " ", "\u00a77Current: " + (bl3 ? "\u00a76Main Hand" : "\u00a77Off Hand")));
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES});
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    private ItemStack h(boolean bl2, boolean bl3) {
        ItemStack itemStack = new ItemStack(bl2 ? Material.SHIELD : Material.RED_DYE);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setDisplayName("\u00a7eUse Shield: " + this.Z(bl2));
            itemMeta.setLore(Arrays.asList("\u00a77Bot blocks hits.", " ", "\u00a78Left-Click: Toggle on/off", "\u00a78Right-Click: Toggle unbreakable", " ", "\u00a77Unbreakable: " + this.Z(bl3)));
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES});
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    private ItemStack c(Material material, String string, List<String> list) {
        ItemStack itemStack = new ItemStack(material);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setDisplayName(string);
            if (list != null) {
                itemMeta.setLore(list);
            }
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES});
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    private ItemStack b(String string, String string2, boolean bl2) {
        ItemStack itemStack = new ItemStack(bl2 ? Material.LIME_DYE : Material.RED_DYE);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setDisplayName("\u00a7e" + string + ": " + this.Z(bl2));
            itemMeta.setLore(Arrays.asList("\u00a77" + string2, " ", "\u00a7eClick to toggle"));
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES});
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    private ItemStack a(Material material, String string, String string2, List<String> list) {
        ItemStack itemStack = new ItemStack(material);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setDisplayName(string + ": " + string2);
            ArrayList<String> arrayList = new ArrayList<String>();
            arrayList.add(" ");
            arrayList.addAll(list);
            arrayList.add(" ");
            arrayList.add("\u00a7eClick to cycle");
            itemMeta.setLore(arrayList);
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES});
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    private ItemStack a(ItemStack itemStack, String string, TrimPattern trimPattern, TrimMaterial trimMaterial) {
        ItemStack itemStack2 = itemStack.clone();
        ItemMeta itemMeta = itemStack2.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setDisplayName(string);
            ArrayList<Object> arrayList = new ArrayList<Object>();
            arrayList.add("\u00a77Applied to newly spawned bots");
            if (trimPattern != null && trimMaterial != null) {
                String string2 = this.diy.BE().Cn().a(trimPattern);
                String string3 = this.diy.BE().Cn().a(trimMaterial);
                arrayList.add("\u00a77Trim: \u00a7f" + this.eE(string2 != null ? string2 : "unknown") + " \u00a77+ \u00a7f" + this.eE(string3 != null ? string3 : "unknown"));
            } else {
                arrayList.add("\u00a77Trim: \u00a78None");
            }
            arrayList.add(" ");
            arrayList.add("\u00a7e\u00a7lShift+Right-Click \u00a77to reset trim");
            itemMeta.setLore(arrayList);
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ENCHANTS, ItemFlag.HIDE_ARMOR_TRIM});
            itemStack2.setItemMeta(itemMeta);
        }
        return itemStack2;
    }

    public ItemStack i(String string, Object object) {
        if (string.equals("pattern")) {
            if (object != null) {
                TrimPattern trimPattern = (TrimPattern)object;
                Material material = this.b(trimPattern);
                ItemStack itemStack = new ItemStack(material);
                ItemMeta itemMeta = itemStack.getItemMeta();
                if (itemMeta != null) {
                    String string2 = this.diy.BE().Cn().a(trimPattern);
                    itemMeta.setDisplayName("\u00a7e\u00a7lTrim Pattern");
                    itemMeta.setLore(Arrays.asList("\u00a77Current: \u00a7f" + this.eE(string2 != null ? string2 : "unknown"), " ", "\u00a7eClick to change", "\u00a7cRight-click to remove"));
                    itemStack.setItemMeta(itemMeta);
                }
                return itemStack;
            }
            ItemStack itemStack = new ItemStack(Material.LIGHT_GRAY_STAINED_GLASS_PANE);
            ItemMeta itemMeta = itemStack.getItemMeta();
            if (itemMeta != null) {
                itemMeta.setDisplayName("\u00a7e\u00a7lTrim Pattern Slot");
                itemMeta.setLore(Arrays.asList("\u00a77Place a \u00a7fSmithing Template \u00a77here", "\u00a77to add armor trim pattern"));
                itemStack.setItemMeta(itemMeta);
            }
            return itemStack;
        }
        if (object != null) {
            TrimMaterial trimMaterial = (TrimMaterial)object;
            Material material = this.b(trimMaterial);
            ItemStack itemStack = new ItemStack(material);
            ItemMeta itemMeta = itemStack.getItemMeta();
            if (itemMeta != null) {
                String string3 = this.diy.BE().Cn().a(trimMaterial);
                itemMeta.setDisplayName("\u00a76\u00a7lTrim Material");
                itemMeta.setLore(Arrays.asList("\u00a77Current: \u00a7f" + this.eE(string3 != null ? string3 : "unknown"), " ", "\u00a7eClick to change", "\u00a7cRight-click to remove"));
                itemStack.setItemMeta(itemMeta);
            }
            return itemStack;
        }
        ItemStack itemStack = new ItemStack(Material.LIGHT_GRAY_STAINED_GLASS_PANE);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setDisplayName("\u00a76\u00a7lTrim Material Slot");
            itemMeta.setLore(Arrays.asList("\u00a77Place an \u00a7fIngot/Material \u00a77here", "\u00a77to set trim color"));
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    public String eE(String string) {
        if (string == null || string.isEmpty()) {
            return "Unknown";
        }
        return string.substring(0, 1).toUpperCase() + string.substring(1).replace("_", " ");
    }

    public Material b(TrimPattern trimPattern) {
        String string = this.diy.BE().Cn().a(trimPattern);
        if (string == null) {
            return Material.SENTRY_ARMOR_TRIM_SMITHING_TEMPLATE;
        }
        return switch (string) {
            case "coast" -> Material.COAST_ARMOR_TRIM_SMITHING_TEMPLATE;
            case "dune" -> Material.DUNE_ARMOR_TRIM_SMITHING_TEMPLATE;
            case "eye" -> Material.EYE_ARMOR_TRIM_SMITHING_TEMPLATE;
            case "host" -> Material.HOST_ARMOR_TRIM_SMITHING_TEMPLATE;
            case "raiser" -> Material.RAISER_ARMOR_TRIM_SMITHING_TEMPLATE;
            case "rib" -> Material.RIB_ARMOR_TRIM_SMITHING_TEMPLATE;
            case "sentry" -> Material.SENTRY_ARMOR_TRIM_SMITHING_TEMPLATE;
            case "shaper" -> Material.SHAPER_ARMOR_TRIM_SMITHING_TEMPLATE;
            case "silence" -> Material.SILENCE_ARMOR_TRIM_SMITHING_TEMPLATE;
            case "snout" -> Material.SNOUT_ARMOR_TRIM_SMITHING_TEMPLATE;
            case "spire" -> Material.SPIRE_ARMOR_TRIM_SMITHING_TEMPLATE;
            case "tide" -> Material.TIDE_ARMOR_TRIM_SMITHING_TEMPLATE;
            case "vex" -> Material.VEX_ARMOR_TRIM_SMITHING_TEMPLATE;
            case "ward" -> Material.WARD_ARMOR_TRIM_SMITHING_TEMPLATE;
            case "wayfinder" -> Material.WAYFINDER_ARMOR_TRIM_SMITHING_TEMPLATE;
            case "wild" -> Material.WILD_ARMOR_TRIM_SMITHING_TEMPLATE;
            case "bolt" -> Material.BOLT_ARMOR_TRIM_SMITHING_TEMPLATE;
            case "flow" -> Material.FLOW_ARMOR_TRIM_SMITHING_TEMPLATE;
            default -> Material.SENTRY_ARMOR_TRIM_SMITHING_TEMPLATE;
        };
    }

    public Material b(TrimMaterial trimMaterial) {
        String string = this.diy.BE().Cn().a(trimMaterial);
        if (string == null) {
            return Material.IRON_INGOT;
        }
        return switch (string) {
            case "amethyst" -> {
                Material var5_5;
                yield var5_5 = Material.AMETHYST_SHARD;
            }
            case "copper" -> {
                Material var5_6;
                yield var5_6 = Material.COPPER_INGOT;
            }
            case "diamond" -> {
                Material var5_7;
                yield var5_7 = Material.DIAMOND;
            }
            case "emerald" -> {
                Material var5_8;
                yield var5_8 = Material.EMERALD;
            }
            case "gold" -> {
                Material var5_9;
                yield var5_9 = Material.GOLD_INGOT;
            }
            case "iron" -> {
                Material var5_10;
                yield var5_10 = Material.IRON_INGOT;
            }
            case "lapis" -> {
                Material var5_11;
                yield var5_11 = Material.LAPIS_LAZULI;
            }
            case "netherite" -> {
                Material var5_12;
                yield var5_12 = Material.NETHERITE_INGOT;
            }
            case "quartz" -> {
                Material var5_13;
                yield var5_13 = Material.QUARTZ;
            }
            case "redstone" -> {
                Material var5_14;
                yield var5_14 = Material.REDSTONE;
            }
            case "resin" -> {
                try {
                    Material var5_15;
                    yield var5_15 = Material.valueOf((String)"RESIN_BRICK");
                }
                catch (IllegalArgumentException var6_18) {
                    Material var5_16;
                    yield var5_16 = Material.IRON_INGOT;
                }
            }
            default -> {
                Material var5_17;
                yield var5_17 = Material.IRON_INGOT;
            }
        };
    }

    public TrimPattern ab(ItemStack itemStack) {
        String string;
        if (itemStack == null) {
            return null;
        }
        Material material = itemStack.getType();
        switch (material) {
            case COAST_ARMOR_TRIM_SMITHING_TEMPLATE: {
                String string2 = "coast";
                break;
            }
            case DUNE_ARMOR_TRIM_SMITHING_TEMPLATE: {
                String string2 = "dune";
                break;
            }
            case EYE_ARMOR_TRIM_SMITHING_TEMPLATE: {
                String string2 = "eye";
                break;
            }
            case HOST_ARMOR_TRIM_SMITHING_TEMPLATE: {
                String string2 = "host";
                break;
            }
            case RAISER_ARMOR_TRIM_SMITHING_TEMPLATE: {
                String string2 = "raiser";
                break;
            }
            case RIB_ARMOR_TRIM_SMITHING_TEMPLATE: {
                String string2 = "rib";
                break;
            }
            case SENTRY_ARMOR_TRIM_SMITHING_TEMPLATE: {
                String string2 = "sentry";
                break;
            }
            case SHAPER_ARMOR_TRIM_SMITHING_TEMPLATE: {
                String string2 = "shaper";
                break;
            }
            case SILENCE_ARMOR_TRIM_SMITHING_TEMPLATE: {
                String string2 = "silence";
                break;
            }
            case SNOUT_ARMOR_TRIM_SMITHING_TEMPLATE: {
                String string2 = "snout";
                break;
            }
            case SPIRE_ARMOR_TRIM_SMITHING_TEMPLATE: {
                String string2 = "spire";
                break;
            }
            case TIDE_ARMOR_TRIM_SMITHING_TEMPLATE: {
                String string2 = "tide";
                break;
            }
            case VEX_ARMOR_TRIM_SMITHING_TEMPLATE: {
                String string2 = "vex";
                break;
            }
            case WARD_ARMOR_TRIM_SMITHING_TEMPLATE: {
                String string2 = "ward";
                break;
            }
            case WAYFINDER_ARMOR_TRIM_SMITHING_TEMPLATE: {
                String string2 = "wayfinder";
                break;
            }
            case WILD_ARMOR_TRIM_SMITHING_TEMPLATE: {
                String string2 = "wild";
                break;
            }
            case BOLT_ARMOR_TRIM_SMITHING_TEMPLATE: {
                String string2 = "bolt";
                break;
            }
            case FLOW_ARMOR_TRIM_SMITHING_TEMPLATE: {
                String string2 = "flow";
                break;
            }
            default: {
                String string2 = string = null;
            }
        }
        if (string == null) {
            return null;
        }
        return (TrimPattern)Registry.TRIM_PATTERN.get(NamespacedKey.minecraft((String)string));
    }

    public TrimMaterial ac(ItemStack itemStack) {
        String string;
        if (itemStack == null) {
            return null;
        }
        Material material = itemStack.getType();
        switch (material) {
            case AMETHYST_SHARD: {
                String string2 = "amethyst";
                break;
            }
            case COPPER_INGOT: {
                String string2 = "copper";
                break;
            }
            case DIAMOND: {
                String string2 = "diamond";
                break;
            }
            case EMERALD: {
                String string2 = "emerald";
                break;
            }
            case GOLD_INGOT: {
                String string2 = "gold";
                break;
            }
            case IRON_INGOT: {
                String string2 = "iron";
                break;
            }
            case LAPIS_LAZULI: {
                String string2 = "lapis";
                break;
            }
            case NETHERITE_INGOT: {
                String string2 = "netherite";
                break;
            }
            case QUARTZ: {
                String string2 = "quartz";
                break;
            }
            case REDSTONE: {
                String string2 = "redstone";
                break;
            }
            default: {
                String string2 = string = material.name().equals("RESIN_BRICK") ? "resin" : null;
            }
        }
        if (string == null) {
            return null;
        }
        return (TrimMaterial)Registry.TRIM_MATERIAL.get(NamespacedKey.minecraft((String)string));
    }

    private int k(String string, int n2) {
        tc tc2;
        sV sV2 = this.diA.LS();
        tc tc3 = tc2 = sV2 == null ? null : sV2.ee(string);
        if (tc2 == null || tc2.Mp() < 0 || tc2.Mp() >= sV2.getSize()) {
            return n2;
        }
        return tc2.Mp();
    }

    public int MI() {
        return this.k("helmet_trim_pattern", 11);
    }

    public int MJ() {
        return this.k("chest_trim_pattern", 20);
    }

    public int MK() {
        return this.k("legs_trim_pattern", 29);
    }

    public int ML() {
        return this.k("boots_trim_pattern", 38);
    }

    public int MM() {
        return this.k("helmet_trim_material", 15);
    }

    public int MN() {
        return this.k("chest_trim_material", 24);
    }

    public int MO() {
        return this.k("legs_trim_material", 33);
    }

    public int MP() {
        return this.k("boots_trim_material", 42);
    }

    public int MQ() {
        return this.k("helmet", 13);
    }

    public int MR() {
        return this.k("chestplate", 22);
    }

    public int MS() {
        return this.k("leggings", 31);
    }

    public int MT() {
        return this.k("boots", 40);
    }

    public int MU() {
        return this.k("back", 48);
    }

    public int MV() {
        return this.k("close", 50);
    }

    public int MW() {
        return 50;
    }

    public int MX() {
        return 48;
    }

    public int MY() {
        return 24;
    }

    public int MZ() {
        return 31;
    }

    public int Na() {
        return 33;
    }

    public int Nb() {
        return 20;
    }

    public int Nc() {
        return 29;
    }
}

