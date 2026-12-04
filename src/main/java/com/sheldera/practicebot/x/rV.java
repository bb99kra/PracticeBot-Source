/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Material
 *  org.bukkit.NamespacedKey
 *  org.bukkit.Registry
 *  org.bukkit.enchantments.Enchantment
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemFlag
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.PlayerInventory
 *  org.bukkit.inventory.meta.ArmorMeta
 *  org.bukkit.inventory.meta.ItemMeta
 *  org.bukkit.inventory.meta.trim.ArmorTrim
 *  org.bukkit.inventory.meta.trim.TrimMaterial
 *  org.bukkit.inventory.meta.trim.TrimPattern
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.nN;
import com.sheldera.practicebot.x.rX;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.uk;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.ArmorMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.trim.ArmorTrim;
import org.bukkit.inventory.meta.trim.TrimMaterial;
import org.bukkit.inventory.meta.trim.TrimPattern;

public final class rV {
    private static final int cTS = 36;
    private static final int cTT = 9;
    private static final int cTU = 1;
    private final PracticeBotPlugin cTV;
    private final ThreadLocal<rX> cTW = ThreadLocal.withInitial(rX::new);

    public rV(PracticeBotPlugin practiceBotPlugin) {
        this.cTV = practiceBotPlugin;
    }

    public boolean a(Player player, Material ... materialArray) {
        PlayerInventory playerInventory = player.getInventory();
        for (Material material : materialArray) {
            int n2;
            this.n(player, material);
            for (n2 = 0; n2 < 9; ++n2) {
                ItemStack itemStack = playerInventory.getItem(n2);
                if (itemStack == null || itemStack.getType() != material) continue;
                playerInventory.setHeldItemSlot(n2);
                return true;
            }
            n2 = this.a(playerInventory, material);
            if (n2 < 9) continue;
            int n3 = rV.v(material);
            ItemStack itemStack = playerInventory.getItem(n3);
            playerInventory.setItem(n3, playerInventory.getItem(n2));
            playerInventory.setItem(n2, itemStack);
            playerInventory.setHeldItemSlot(n3);
            return true;
        }
        return false;
    }

    private int a(PlayerInventory playerInventory, Material material) {
        for (int i2 = 9; i2 < this.a(playerInventory); ++i2) {
            ItemStack itemStack = playerInventory.getItem(i2);
            if (itemStack == null || itemStack.getType() != material || itemStack.getAmount() <= 0) continue;
            return i2;
        }
        return -1;
    }

    static int v(Material material) {
        return switch (material) {
            case Material.NETHERITE_SWORD, Material.DIAMOND_SWORD, Material.IRON_SWORD -> 0;
            case Material.MACE -> 1;
            case Material.TOTEM_OF_UNDYING -> 1;
            case Material.OBSIDIAN -> 2;
            case Material.END_CRYSTAL -> 3;
            case Material.RESPAWN_ANCHOR -> 4;
            case Material.GOLDEN_APPLE -> 5;
            case Material.NETHERITE_AXE, Material.DIAMOND_AXE, Material.IRON_AXE, Material.NETHERITE_PICKAXE, Material.DIAMOND_PICKAXE, Material.IRON_PICKAXE -> 6;
            case Material.ENDER_PEARL -> 7;
            case Material.GLOWSTONE -> 8;
            default -> 3;
        };
    }

    public boolean D(Player player) {
        if (this.Q(player)) {
            return this.a(player, Material.NETHERITE_SWORD, Material.DIAMOND_SWORD, Material.IRON_SWORD, Material.STONE_SWORD, Material.GOLDEN_SWORD, Material.WOODEN_SWORD);
        }
        PlayerInventory playerInventory = player.getInventory();
        for (int i2 = 0; i2 < 9; ++i2) {
            ItemStack itemStack = playerInventory.getItem(i2);
            if (!this.y(itemStack)) continue;
            playerInventory.setHeldItemSlot(i2);
            return true;
        }
        ItemStack itemStack = playerInventory.getItem(0);
        if (itemStack == null || itemStack.getType().isAir() || itemStack.getType() == Material.NETHERITE_SWORD || itemStack.getType() == Material.DIAMOND_SWORD || itemStack.getType() == Material.IRON_SWORD || itemStack.getType() == Material.END_CRYSTAL) {
            playerInventory.setItem(0, this.Kg());
            playerInventory.setHeldItemSlot(0);
            return true;
        }
        for (int i3 = 9; i3 < this.a(playerInventory); ++i3) {
            ItemStack itemStack2 = playerInventory.getItem(i3);
            if (itemStack2 != null && !itemStack2.getType().isAir()) continue;
            playerInventory.setItem(i3, itemStack);
            playerInventory.setItem(0, this.Kg());
            playerInventory.setHeldItemSlot(0);
            return true;
        }
        playerInventory.setItem(0, this.Kg());
        playerInventory.setHeldItemSlot(0);
        return true;
    }

    public boolean b(Player player, Material ... materialArray) {
        return this.a(player, materialArray) && this.c(player, materialArray);
    }

    public boolean M(Player player) {
        return this.D(player) && this.O(player);
    }

    public boolean N(Player player) {
        if (player == null) {
            return false;
        }
        if (this.a(player, Material.NETHERITE_AXE, Material.DIAMOND_AXE, Material.IRON_AXE)) {
            return true;
        }
        if (this.Q(player)) {
            return false;
        }
        PlayerInventory playerInventory = player.getInventory();
        int n2 = rV.v(Material.NETHERITE_AXE);
        playerInventory.setItem(n2, this.Ki());
        playerInventory.setHeldItemSlot(n2);
        this.P(player);
        return true;
    }

    public boolean c(Player player, Material ... materialArray) {
        if (player == null) {
            return false;
        }
        ItemStack itemStack = player.getInventory().getItemInMainHand();
        if (itemStack == null || itemStack.getType().isAir()) {
            return false;
        }
        for (Material material : materialArray) {
            if (itemStack.getType() != material) continue;
            return true;
        }
        return false;
    }

    public boolean O(Player player) {
        if (player == null) {
            return false;
        }
        return this.y(player.getInventory().getItemInMainHand());
    }

    public boolean k(Player player, Material material) {
        if (player == null || material == null) {
            return false;
        }
        if (this.w(material) && !this.Q(player)) {
            this.n(player, material);
            return true;
        }
        return this.l(player, material) > 0;
    }

    public int l(Player player, Material material) {
        Integer n2;
        if (player == null || material == null) {
            return 0;
        }
        if (this.w(material) && !this.Q(player)) {
            this.n(player, material);
            return this.x(material);
        }
        rX rX2 = this.Kf();
        UUID uUID = player.getUniqueId();
        EnumMap<Material, Integer> enumMap = rX2.cTY.get(uUID);
        Integer n3 = n2 = enumMap == null ? null : enumMap.get(material);
        if (n2 != null) {
            return n2;
        }
        int n4 = 0;
        for (ItemStack itemStack : player.getInventory().getStorageContents()) {
            if (itemStack == null || itemStack.getType() != material || itemStack.getAmount() <= 0) continue;
            n4 += itemStack.getAmount();
        }
        if (enumMap != null || rX2.cTY.size() < 2048) {
            if (enumMap == null) {
                enumMap = new EnumMap(Material.class);
                rX2.cTY.put(uUID, enumMap);
            }
            enumMap.put(material, n4);
        }
        return n4;
    }

    public void E(Player player) {
        this.a(player, Material.RESPAWN_ANCHOR, 4, 64);
        this.a(player, Material.GLOWSTONE, 8, 64);
    }

    public void m(Player player, Material material) {
        if (this.w(material) && !this.Q(player)) {
            this.n(player, material);
            return;
        }
        PlayerInventory playerInventory = player.getInventory();
        for (int i2 = 0; i2 < this.a(playerInventory); ++i2) {
            ItemStack itemStack = playerInventory.getItem(i2);
            if (itemStack == null || itemStack.getType() != material) continue;
            if (itemStack.getAmount() > 1) {
                itemStack.setAmount(itemStack.getAmount() - 1);
            } else {
                playerInventory.setItem(i2, null);
            }
            this.p(player, material);
            return;
        }
    }

    public void n(Player player, Material material) {
        EnumMap<Material, Integer> enumMap;
        if (player == null || this.Q(player) || !this.w(material)) {
            return;
        }
        rX rX2 = this.Kf();
        UUID uUID = player.getUniqueId();
        EnumSet<Material> enumSet = rX2.cTZ.get(uUID);
        if (enumSet != null && enumSet.contains(material)) {
            return;
        }
        this.a(player, material, rV.v(material), this.x(material));
        if (enumSet != null || rX2.cTZ.size() < 2048) {
            if (enumSet == null) {
                enumSet = EnumSet.noneOf(Material.class);
                rX2.cTZ.put(uUID, enumSet);
            }
            enumSet.add(material);
        }
        if ((enumMap = rX2.cTY.get(uUID)) != null || rX2.cTY.size() < 2048) {
            if (enumMap == null) {
                enumMap = new EnumMap(Material.class);
                rX2.cTY.put(uUID, enumMap);
            }
            enumMap.put(material, this.x(material));
        }
    }

    public void o(Player player, Material material) {
        if (player == null || !this.w(material)) {
            return;
        }
        this.p(player, material);
        this.n(player, material);
    }

    private boolean w(Material material) {
        return material == Material.END_CRYSTAL || material == Material.OBSIDIAN || material == Material.RESPAWN_ANCHOR || material == Material.GLOWSTONE || material == Material.ENDER_PEARL || material == Material.GOLDEN_APPLE;
    }

    private int x(Material material) {
        return material == Material.ENDER_PEARL ? 16 : 64;
    }

    public boolean F(Player player) {
        return player != null && Bukkit.isOwnedByCurrentRegion((Entity)player) && nM.al(player);
    }

    public int G(Player player) {
        ud ud2 = uk.Oa().at((Entity)player);
        return ud2 != null ? ud2.mY() : -1;
    }

    public void r(Player player, nM nM2) {
        if (player == null || nM2 == null || nM2.tU()) {
            return;
        }
        nM2.ur();
        this.P(player);
        PlayerInventory playerInventory = player.getInventory();
        if (!nM2.tS()) {
            nM2.b(this.f(playerInventory.getStorageContents()));
            nM2.c(this.f(playerInventory.getArmorContents()));
            ItemStack itemStack = playerInventory.getItemInOffHand();
            nM2.q(itemStack != null && itemStack.getType() != Material.AIR ? itemStack.clone() : null);
        }
        playerInventory.clear();
        playerInventory.setItem(0, this.q(nM2));
        playerInventory.setItem(2, new ItemStack(Material.OBSIDIAN, 64));
        playerInventory.setItem(3, new ItemStack(Material.END_CRYSTAL, 64));
        playerInventory.setItem(4, new ItemStack(Material.RESPAWN_ANCHOR, 64));
        playerInventory.setItem(5, new ItemStack(Material.GOLDEN_APPLE, 64));
        playerInventory.setItem(6, this.Ki());
        boolean bl2 = "totem".equalsIgnoreCase(nM2.wi());
        int n2 = bl2 ? Math.max(0, nM2.wj()) : 0;
        playerInventory.setItem(7, new ItemStack(Material.ENDER_PEARL, 16));
        playerInventory.setItem(8, new ItemStack(Material.GLOWSTONE, 64));
        boolean bl3 = rV.i(nM2.wi(), n2);
        int n3 = 9;
        if (bl3) {
            playerInventory.setItem(1, new ItemStack(Material.TOTEM_OF_UNDYING));
            playerInventory.setItem(n3++, this.Ci());
        } else {
            playerInventory.setItem(1, this.Ci());
        }
        if (nM2.wQ().HB()) {
            playerInventory.setItem(n3++, this.Kh());
        }
        int n4 = bl3 ? 2 : (bl2 ? 1 : 0);
        this.a(playerInventory, n3, Math.max(0, n2 - n4));
        Material material = this.cTV.BE().Cn().aa(nM2.vZ(), "HELMET");
        playerInventory.setHelmet(this.a(material, nM2.wb(), nM2));
        Material material2 = this.cTV.BE().Cn().aa(nM2.wa(), "CHESTPLATE");
        playerInventory.setChestplate(this.a(material2, nM2.wc(), nM2));
        Material material3 = this.cTV.BE().Cn().aa(nM2.wf(), "LEGGINGS");
        playerInventory.setLeggings(this.a(material3, "blast_protection", nM2));
        Material material4 = this.cTV.BE().Cn().aa(nM2.wg(), "BOOTS");
        playerInventory.setBoots(this.b(material4, nM2.we(), nM2));
        playerInventory.setItemInOffHand(this.cTV.BE().Cn().h(nM2));
        this.cTV.BE().Cn().at(player);
        playerInventory.setHeldItemSlot(bl3 ? 1 : 3);
    }

    public void s(Player player, nM nM2) {
        ItemStack itemStack;
        ItemStack[] itemStackArray;
        if (!nM2.tS()) {
            return;
        }
        if (nM2.tU()) {
            nM2.tT();
            return;
        }
        this.P(player);
        PlayerInventory playerInventory = player.getInventory();
        playerInventory.clear();
        ItemStack[] itemStackArray2 = nM2.tP();
        if (itemStackArray2 != null) {
            playerInventory.setStorageContents(this.e(itemStackArray2));
        }
        if ((itemStackArray = nM2.tQ()) != null) {
            playerInventory.setArmorContents(this.f(itemStackArray));
        }
        if ((itemStack = nM2.tR()) != null) {
            playerInventory.setItemInOffHand(itemStack.clone());
        }
        nM2.tT();
    }

    private rX Kf() {
        int n2 = Bukkit.getCurrentTick();
        rX rX2 = this.cTW.get();
        if (rX2.tick != n2) {
            rX2.tick = n2;
            rX2.cTY.clear();
            rX2.cTZ.clear();
        }
        return rX2;
    }

    private void p(Player player, Material material) {
        EnumSet<Material> enumSet;
        if (player == null || material == null) {
            return;
        }
        rX rX2 = this.Kf();
        UUID uUID = player.getUniqueId();
        EnumMap<Material, Integer> enumMap = rX2.cTY.get(uUID);
        if (enumMap != null) {
            enumMap.remove(material);
        }
        if ((enumSet = rX2.cTZ.get(uUID)) != null) {
            enumSet.remove(material);
        }
    }

    private void P(Player player) {
        if (player == null) {
            return;
        }
        rX rX2 = this.Kf();
        UUID uUID = player.getUniqueId();
        rX2.cTY.remove(uUID);
        rX2.cTZ.remove(uUID);
    }

    private boolean y(ItemStack itemStack) {
        if (itemStack == null) {
            return false;
        }
        Material material = itemStack.getType();
        return material.name().endsWith("_SWORD");
    }

    private ItemStack q(nM nM2) {
        ItemStack itemStack;
        ItemStack itemStack2 = itemStack = nM2 == null ? null : nM2.wl();
        if (itemStack != null && itemStack.getType().name().endsWith("_SWORD")) {
            ItemStack itemStack3 = itemStack.clone();
            itemStack3.setAmount(1);
            return itemStack3;
        }
        return this.Kg();
    }

    private void a(Player player, Material material, int n2, int n3) {
        if (this.Q(player)) {
            return;
        }
        PlayerInventory playerInventory = player.getInventory();
        int n4 = this.a(playerInventory);
        for (int i2 = 0; i2 < n4; ++i2) {
            ItemStack itemStack = playerInventory.getItem(i2);
            if (itemStack == null || itemStack.getType() != material) continue;
            if (itemStack.getAmount() < n3) {
                itemStack.setAmount(n3);
            }
            return;
        }
        ItemStack itemStack = playerInventory.getItem(n2);
        if (itemStack == null || itemStack.getType().isAir() || this.w(itemStack.getType())) {
            playerInventory.setItem(n2, new ItemStack(material, n3));
            return;
        }
        if (this.w(material)) {
            playerInventory.setItem(n2, new ItemStack(material, n3));
            return;
        }
        for (int i3 = 9; i3 < n4; ++i3) {
            ItemStack itemStack2 = playerInventory.getItem(i3);
            if (itemStack2 != null && !itemStack2.getType().isAir()) continue;
            playerInventory.setItem(i3, new ItemStack(material, n3));
            return;
        }
    }

    private void a(PlayerInventory playerInventory, int n2, int n3) {
        int n4 = Math.max(0, n3);
        for (int i2 = Math.max(9, n2); i2 < this.a(playerInventory) && n4 > 0; --n4, ++i2) {
            playerInventory.setItem(i2, new ItemStack(Material.TOTEM_OF_UNDYING));
        }
    }

    static boolean i(String string, int n2) {
        return "totem".equalsIgnoreCase(string) && n2 >= 2;
    }

    private int a(PlayerInventory playerInventory) {
        return Math.min(36, playerInventory.getSize());
    }

    private ItemStack[] e(ItemStack[] itemStackArray) {
        ItemStack[] itemStackArray2 = new ItemStack[36];
        if (itemStackArray == null) {
            return itemStackArray2;
        }
        int n2 = Math.min(itemStackArray2.length, itemStackArray.length);
        for (int i2 = 0; i2 < n2; ++i2) {
            if (itemStackArray[i2] == null) continue;
            itemStackArray2[i2] = itemStackArray[i2].clone();
        }
        return itemStackArray2;
    }

    private boolean Q(Player player) {
        if (player == null || !uk.ir()) {
            return false;
        }
        ud ud2 = uk.Oa().at((Entity)player);
        nM nM2 = ud2 == null ? null : ud2.ah(nM.class);
        return nM2 != null && nM2.tU();
    }

    private ItemStack a(Material material, String string, nM nM2) {
        ItemStack itemStack = new ItemStack(material);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta instanceof ArmorMeta) {
            ArmorMeta armorMeta = (ArmorMeta)itemMeta;
            armorMeta.setUnbreakable(true);
            armorMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ENCHANTS, ItemFlag.HIDE_ARMOR_TRIM});
            Enchantment enchantment = this.dY(string);
            if (enchantment != null) {
                armorMeta.addEnchant(enchantment, 4, true);
            }
            String string2 = this.y(material);
            this.a(armorMeta, nM2, string2);
            itemStack.setItemMeta((ItemMeta)armorMeta);
        } else if (itemMeta != null) {
            itemMeta.setUnbreakable(true);
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ENCHANTS});
            Enchantment enchantment = this.dY(string);
            if (enchantment != null) {
                itemMeta.addEnchant(enchantment, 4, true);
            }
            itemStack.setItemMeta(itemMeta);
        }
        return this.cTV.BE().Cn().a(itemStack, nM2);
    }

    private ItemStack b(Material material, String string, nM nM2) {
        ItemStack itemStack = new ItemStack(material);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta instanceof ArmorMeta) {
            ArmorMeta armorMeta = (ArmorMeta)itemMeta;
            armorMeta.setUnbreakable(true);
            armorMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ENCHANTS, ItemFlag.HIDE_ARMOR_TRIM});
            Enchantment enchantment = this.dY(string);
            if (enchantment != null) {
                armorMeta.addEnchant(enchantment, 4, true);
            }
            armorMeta.addEnchant(Enchantment.FEATHER_FALLING, 4, true);
            this.a(armorMeta, nM2, "boots");
            itemStack.setItemMeta((ItemMeta)armorMeta);
        } else if (itemMeta != null) {
            itemMeta.setUnbreakable(true);
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ENCHANTS});
            Enchantment enchantment = this.dY(string);
            if (enchantment != null) {
                itemMeta.addEnchant(enchantment, 4, true);
            }
            itemMeta.addEnchant(Enchantment.FEATHER_FALLING, 4, true);
            itemStack.setItemMeta(itemMeta);
        }
        return this.cTV.BE().Cn().a(itemStack, nM2);
    }

    private Enchantment dY(String string) {
        if (string == null) {
            return Enchantment.PROTECTION;
        }
        return switch (string) {
            case "none" -> null;
            case "blast_protection" -> Enchantment.BLAST_PROTECTION;
            case "fire_protection" -> Enchantment.FIRE_PROTECTION;
            case "projectile_protection" -> Enchantment.PROJECTILE_PROTECTION;
            default -> Enchantment.PROTECTION;
        };
    }

    private ItemStack Kg() {
        ItemStack itemStack = new ItemStack(Material.NETHERITE_SWORD);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setDisplayName("\u00c3\u201a\u00c2\u00a7c\u00c3\u201a\u00c2\u00a7lCPvP Sword");
            itemMeta.setUnbreakable(true);
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ENCHANTS});
            itemMeta.addEnchant(Enchantment.KNOCKBACK, 1, true);
            itemMeta.addEnchant(Enchantment.SHARPNESS, 5, true);
            itemMeta.addEnchant(Enchantment.UNBREAKING, 3, true);
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    private ItemStack Ci() {
        ItemStack itemStack = new ItemStack(Material.MACE);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setDisplayName("\u00c3\u201a\u00c2\u00a76\u00c3\u201a\u00c2\u00a7lBreach Mace");
            itemMeta.setUnbreakable(true);
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ENCHANTS});
            itemMeta.addEnchant(Enchantment.BREACH, 4, true);
            itemMeta.addEnchant(Enchantment.DENSITY, 5, true);
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    private ItemStack Kh() {
        ItemStack itemStack = new ItemStack(Material.NETHERITE_PICKAXE);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setDisplayName("\u00c3\u0192\u00e2\u20ac\u0161\u00c3\u201a\u00c2\u00a75\u00c3\u0192\u00e2\u20ac\u0161\u00c3\u201a\u00c2\u00a7lBreach Pickaxe");
            itemMeta.setUnbreakable(true);
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ENCHANTS});
            itemMeta.addEnchant(Enchantment.EFFICIENCY, 5, true);
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    private ItemStack Ki() {
        ItemStack itemStack = new ItemStack(Material.NETHERITE_AXE);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setDisplayName("CPvP Shield Breaker");
            itemMeta.setUnbreakable(true);
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ENCHANTS});
            itemMeta.addEnchant(Enchantment.SHARPNESS, 5, true);
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    private String y(Material material) {
        String string = material.name().toLowerCase();
        if (string.contains("helmet")) {
            return "helmet";
        }
        if (string.contains("chestplate")) {
            return "chest";
        }
        if (string.contains("leggings")) {
            return "legs";
        }
        if (string.contains("boots")) {
            return "boots";
        }
        return "";
    }

    private void a(ArmorMeta armorMeta, nM nM2, String string) {
        if (armorMeta == null || string == null || string.isEmpty()) {
            return;
        }
        String string2 = this.b(nM2, string);
        String string3 = this.c(nM2, string);
        if (string2 == null || string2.isEmpty() || string3 == null || string3.isEmpty()) {
            return;
        }
        try {
            TrimPattern trimPattern = (TrimPattern)Registry.TRIM_PATTERN.get(NamespacedKey.minecraft((String)string2.toLowerCase()));
            TrimMaterial trimMaterial = (TrimMaterial)Registry.TRIM_MATERIAL.get(NamespacedKey.minecraft((String)string3.toLowerCase()));
            if (trimPattern != null && trimMaterial != null) {
                ArmorTrim armorTrim = new ArmorTrim(trimMaterial, trimPattern);
                armorMeta.setTrim(armorTrim);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private String b(nM nM2, String string) {
        String string2 = this.cTV.b(nN.CPVP, string);
        if (nM2 != null) {
            return switch (string) {
                case "helmet" -> this.ah(nM2.wm(), string2);
                case "chest" -> this.ah(nM2.wo(), string2);
                case "legs" -> this.ah(nM2.wq(), string2);
                case "boots" -> this.ah(nM2.ws(), string2);
                default -> string2;
            };
        }
        return string2;
    }

    private String c(nM nM2, String string) {
        String string2 = this.cTV.c(nN.CPVP, string);
        if (nM2 != null) {
            return switch (string) {
                case "helmet" -> this.ah(nM2.wn(), string2);
                case "chest" -> this.ah(nM2.wp(), string2);
                case "legs" -> this.ah(nM2.wr(), string2);
                case "boots" -> this.ah(nM2.wt(), string2);
                default -> string2;
            };
        }
        return string2;
    }

    private String ah(String string, String string2) {
        return string != null && !string.isBlank() ? string : string2;
    }

    private ItemStack[] f(ItemStack[] itemStackArray) {
        if (itemStackArray == null) {
            return null;
        }
        ItemStack[] itemStackArray2 = new ItemStack[itemStackArray.length];
        for (int i2 = 0; i2 < itemStackArray.length; ++i2) {
            if (itemStackArray[i2] == null) continue;
            itemStackArray2[i2] = itemStackArray[i2].clone();
        }
        return itemStackArray2;
    }
}

