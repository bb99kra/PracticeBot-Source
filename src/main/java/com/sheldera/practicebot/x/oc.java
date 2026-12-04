/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Keyed
 *  org.bukkit.Material
 *  org.bukkit.NamespacedKey
 *  org.bukkit.Registry
 *  org.bukkit.configuration.file.FileConfiguration
 *  org.bukkit.enchantments.Enchantment
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemFlag
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.ArmorMeta
 *  org.bukkit.inventory.meta.ItemMeta
 *  org.bukkit.inventory.meta.PotionMeta
 *  org.bukkit.inventory.meta.trim.ArmorTrim
 *  org.bukkit.inventory.meta.trim.TrimMaterial
 *  org.bukkit.inventory.meta.trim.TrimPattern
 *  org.bukkit.potion.PotionEffect
 *  org.bukkit.potion.PotionEffectType
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.nN;
import com.sheldera.practicebot.x.ob;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.vm;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.bukkit.Keyed;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ArmorMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.inventory.meta.trim.ArmorTrim;
import org.bukkit.inventory.meta.trim.TrimMaterial;
import org.bukkit.inventory.meta.trim.TrimPattern;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class oc {
    private static final List<String> cta = List.of("leather", "copper", "gold", "chain", "iron", "diamond", "netherite");
    private final PracticeBotPlugin ctb;

    public oc(PracticeBotPlugin practiceBotPlugin) {
        this.ctb = practiceBotPlugin;
    }

    public void at(Player player) {
        if (player == null) {
            return;
        }
        if (!oc.c(player.getInventory().getHelmet(), "HELMET")) {
            player.getInventory().setHelmet(null);
        }
        if (!oc.c(player.getInventory().getChestplate(), "CHESTPLATE")) {
            player.getInventory().setChestplate(null);
        }
        if (!oc.c(player.getInventory().getLeggings(), "LEGGINGS")) {
            player.getInventory().setLeggings(null);
        }
        if (!oc.c(player.getInventory().getBoots(), "BOOTS")) {
            player.getInventory().setBoots(null);
        }
    }

    public static boolean c(ItemStack itemStack, String string) {
        if (itemStack == null || itemStack.getType().isAir()) {
            return true;
        }
        String string2 = string == null ? "" : string.trim().toUpperCase(Locale.ROOT);
        String string3 = itemStack.getType().name();
        return switch (string2) {
            case "HELMET" -> string3.endsWith("_HELMET");
            case "CHESTPLATE" -> {
                if (string3.endsWith("_CHESTPLATE") || itemStack.getType() == Material.ELYTRA) {
                    yield true;
                }
                yield false;
            }
            case "LEGGINGS" -> string3.endsWith("_LEGGINGS");
            case "BOOTS" -> string3.endsWith("_BOOTS");
            default -> false;
        };
    }

    public void a(ud ud2, nM nM2) {
        boolean bl2;
        if (!this.ctb.Bf()) {
            return;
        }
        Entity entity = ud2.jw();
        if (!(entity instanceof Player)) {
            return;
        }
        Player player = (Player)entity;
        if (nM2 != null && nM2.tU()) {
            return;
        }
        if (nM2 != null) {
            nM2.ur();
        }
        if (nM2 != null && nM2.us()) {
            this.c(player, nM2);
            return;
        }
        if (nM2 != null && nM2.ut()) {
            this.d(player, nM2);
            return;
        }
        if (nM2 != null && nM2.uu()) {
            this.e(player, nM2);
            return;
        }
        entity = this.a(nM2, nM2.wm(), "helmet");
        TrimMaterial trimMaterial = this.b(nM2, nM2.wn(), "helmet");
        TrimPattern trimPattern = this.a(nM2, nM2.wo(), "chest");
        TrimMaterial trimMaterial2 = this.b(nM2, nM2.wp(), "chest");
        TrimPattern trimPattern2 = this.a(nM2, nM2.wq(), "legs");
        TrimMaterial trimMaterial3 = this.b(nM2, nM2.wr(), "legs");
        TrimPattern trimPattern3 = this.a(nM2, nM2.ws(), "boots");
        TrimMaterial trimMaterial4 = this.b(nM2, nM2.wt(), "boots");
        player.getInventory().setHelmet(this.a(this.a(nM2.vZ(), nM2.wb(), (TrimPattern)entity, trimMaterial), nM2));
        player.getInventory().setChestplate(this.a(this.b(nM2.wa(), nM2.wc(), trimPattern, trimMaterial2), nM2));
        player.getInventory().setLeggings(this.a(this.c(nM2.wf(), nM2.wd(), trimPattern2, trimMaterial3), nM2));
        player.getInventory().setBoots(this.a(this.d(nM2.wg(), nM2.we(), trimPattern3, trimMaterial4), nM2));
        if (nM2.wl() != null) {
            player.getInventory().setItemInMainHand(nM2.wl().clone());
        } else {
            player.getInventory().setItemInMainHand(this.BV());
        }
        boolean bl3 = bl2 = nM2.cdN > 0L;
        if (nM2.ue()) {
            if (!bl2) {
                player.getInventory().setItemInMainHand(this.g(nM2));
            }
            player.getInventory().setItemInOffHand(this.i(nM2));
        } else if ((nM2.tZ() || nM2.ua()) && !bl2) {
            player.getInventory().setItemInOffHand(this.g(nM2));
        } else {
            String string = nM2.wi();
            if (string.equalsIgnoreCase("shield") && !bl2) {
                player.getInventory().setItemInOffHand(this.g(nM2));
            } else {
                player.getInventory().setItemInOffHand(this.i(nM2));
            }
        }
    }

    public void a(Player player, nM nM2) {
        if (player == null) {
            return;
        }
        try {
            player.clearActiveItem();
        }
        catch (Exception exception) {
            // empty catch block
        }
        player.getInventory().clear();
        player.getInventory().setArmorContents(new ItemStack[4]);
        player.getInventory().setItemInOffHand(new ItemStack(Material.AIR));
        player.getInventory().setHeldItemSlot(0);
        if (nM2 != null) {
            nM2.tW();
            nM2.tT();
            nM2.tD();
            nM2.wT();
            nM2.vW();
            nM2.cdG = false;
            nM2.cdH = false;
        }
        player.updateInventory();
    }

    public void b(Player player, nM nM2) {
        ItemStack itemStack;
        if (player == null || nM2 == null) {
            return;
        }
        if (nM2.tU()) {
            return;
        }
        if (nM2.wl() != null) {
            itemStack = nM2.wl().clone();
        } else {
            switch (nM2.tp()) {
                case MACE: {
                    itemStack = this.Cf();
                    break;
                }
                case CART: {
                    itemStack = this.BW();
                    break;
                }
                case UHC: {
                    itemStack = this.Ca();
                    break;
                }
                default: {
                    itemStack = this.BV();
                }
            }
        }
        ItemStack itemStack2 = itemStack;
        itemStack2.setAmount(1);
        if (nM2.tp() == nN.NORMAL || nM2.tp() == nN.DUMMY) {
            player.getInventory().setItemInMainHand(itemStack2);
        } else {
            player.getInventory().setItem(0, itemStack2);
        }
        try {
            player.updateInventory();
        }
        catch (RuntimeException runtimeException) {
            // empty catch block
        }
    }

    public ItemStack a(String string, String string2, TrimPattern trimPattern, TrimMaterial trimMaterial) {
        Material material = this.a(string, "HELMET", Material.NETHERITE_HELMET);
        ItemStack itemStack = new ItemStack(material);
        this.a(itemStack, string2, 4);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setUnbreakable(true);
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ATTRIBUTES});
            if (trimPattern != null && trimMaterial != null && itemMeta instanceof ArmorMeta) {
                ArmorMeta armorMeta = (ArmorMeta)itemMeta;
                armorMeta.setTrim(new ArmorTrim(trimMaterial, trimPattern));
            }
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    public ItemStack b(String string, String string2, TrimPattern trimPattern, TrimMaterial trimMaterial) {
        Material material = this.a(string, "CHESTPLATE", Material.NETHERITE_CHESTPLATE);
        ItemStack itemStack = new ItemStack(material);
        this.a(itemStack, string2, 4);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setUnbreakable(true);
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ATTRIBUTES});
            if (trimPattern != null && trimMaterial != null && itemMeta instanceof ArmorMeta) {
                ArmorMeta armorMeta = (ArmorMeta)itemMeta;
                armorMeta.setTrim(new ArmorTrim(trimMaterial, trimPattern));
            }
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    public ItemStack c(String string, String string2, TrimPattern trimPattern, TrimMaterial trimMaterial) {
        Material material = this.a(string, "LEGGINGS", Material.NETHERITE_LEGGINGS);
        ItemStack itemStack = new ItemStack(material);
        this.a(itemStack, string2, 4);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setUnbreakable(true);
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ATTRIBUTES});
            if (trimPattern != null && trimMaterial != null && itemMeta instanceof ArmorMeta) {
                ArmorMeta armorMeta = (ArmorMeta)itemMeta;
                armorMeta.setTrim(new ArmorTrim(trimMaterial, trimPattern));
            }
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    public ItemStack d(String string, String string2, TrimPattern trimPattern, TrimMaterial trimMaterial) {
        Material material = this.a(string, "BOOTS", Material.NETHERITE_BOOTS);
        ItemStack itemStack = new ItemStack(material);
        this.a(itemStack, string2, 4);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setUnbreakable(true);
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ATTRIBUTES});
            if (trimPattern != null && trimMaterial != null && itemMeta instanceof ArmorMeta) {
                ArmorMeta armorMeta = (ArmorMeta)itemMeta;
                armorMeta.setTrim(new ArmorTrim(trimMaterial, trimPattern));
            }
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    public ItemStack a(ItemStack itemStack, nM nM2) {
        if (itemStack == null || itemStack.getType().isAir()) {
            return itemStack;
        }
        boolean bl2 = nM2 == null || nM2.uk();
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setUnbreakable(!bl2);
            if (bl2) {
                itemMeta.removeItemFlags(new ItemFlag[]{ItemFlag.HIDE_UNBREAKABLE});
            } else {
                itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_UNBREAKABLE});
            }
            itemMeta.removeEnchant(Enchantment.UNBREAKING);
            if (bl2 && nM2 != null && nM2.ul()) {
                itemMeta.addEnchant(Enchantment.UNBREAKING, 3, true);
            }
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    private void a(ItemStack itemStack, String string, int n2) {
        String string2;
        if (itemStack == null) {
            return;
        }
        String string3 = string2 = string == null ? "" : string.trim();
        if (string2.isEmpty()) {
            this.b(itemStack, "protection", n2);
            return;
        }
        if ("none".equalsIgnoreCase(string2)) {
            return;
        }
        boolean bl2 = false;
        for (String string4 : string2.split(",")) {
            String string5 = string4.trim();
            if (string5.isEmpty()) continue;
            String[] stringArray = string5.split(":", 2);
            String string6 = this.cQ(stringArray[0]);
            if ("none".equals(string6)) {
                bl2 = true;
                continue;
            }
            int n3 = n2;
            if (stringArray.length == 2) {
                try {
                    n3 = Math.max(1, Integer.parseInt(stringArray[1].trim()));
                }
                catch (NumberFormatException numberFormatException) {
                    n3 = n2;
                }
            }
            this.b(itemStack, string6, n3);
            bl2 = true;
        }
        if (!bl2) {
            this.b(itemStack, "protection", n2);
        }
    }

    private String cQ(String string) {
        if (string == null || string.isBlank()) {
            return "protection";
        }
        return switch (string.trim().toLowerCase(Locale.ROOT)) {
            case "none", "off", "disabled", "no_enchant" -> "none";
            case "prot", "protection" -> "protection";
            case "blast", "blast_protection" -> "blast_protection";
            case "fire", "fire_protection" -> "fire_protection";
            case "projectile", "projectile_protection" -> "projectile_protection";
            case "sharp", "sharpness" -> "sharpness";
            case "kb", "knockback" -> "knockback";
            case "fireaspect", "fire_aspect" -> "fire_aspect";
            case "eff", "efficiency" -> "efficiency";
            case "unbreaking", "durability" -> "unbreaking";
            case "power" -> "power";
            case "flame" -> "flame";
            case "piercing" -> "piercing";
            default -> string.trim().toLowerCase(Locale.ROOT);
        };
    }

    public ItemStack BV() {
        ItemStack itemStack = new ItemStack(Material.NETHERITE_SWORD);
        this.b(itemStack, "sharpness", 5);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setUnbreakable(true);
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ATTRIBUTES});
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    public void c(Player player, nM nM2) {
        int n2;
        if (player == null) {
            return;
        }
        if (nM2 != null && nM2.tU()) {
            return;
        }
        if (nM2 != null) {
            nM2.ur();
        }
        TrimPattern trimPattern = this.a(nN.MACE, nM2, nM2 == null ? "" : nM2.wm(), "helmet");
        TrimMaterial trimMaterial = this.b(nN.MACE, nM2, nM2 == null ? "" : nM2.wn(), "helmet");
        TrimPattern trimPattern2 = this.a(nN.MACE, nM2, nM2 == null ? "" : nM2.wo(), "chest");
        TrimMaterial trimMaterial2 = this.b(nN.MACE, nM2, nM2 == null ? "" : nM2.wp(), "chest");
        TrimPattern trimPattern3 = this.a(nN.MACE, nM2, nM2 == null ? "" : nM2.wq(), "legs");
        TrimMaterial trimMaterial3 = this.b(nN.MACE, nM2, nM2 == null ? "" : nM2.wr(), "legs");
        TrimPattern trimPattern4 = this.a(nN.MACE, nM2, nM2 == null ? "" : nM2.ws(), "boots");
        TrimMaterial trimMaterial4 = this.b(nN.MACE, nM2, nM2 == null ? "" : nM2.wt(), "boots");
        player.getInventory().clear();
        player.getInventory().setHelmet(this.a(this.a(nM2 == null ? "netherite" : nM2.vZ(), nM2 == null ? "protection" : ob.e(nN.MACE, nM2.wb()), trimPattern, trimMaterial), nM2));
        player.getInventory().setChestplate(this.a(nM2, trimPattern2, trimMaterial2));
        player.getInventory().setLeggings(this.a(this.c(nM2 == null ? "netherite" : nM2.wf(), nM2 == null ? "protection" : ob.e(nN.MACE, nM2.wd()), trimPattern3, trimMaterial3), nM2));
        player.getInventory().setBoots(this.a(this.e(nM2 == null ? "netherite" : nM2.wg(), nM2 == null ? "protection" : ob.e(nN.MACE, nM2.we()), trimPattern4, trimMaterial4), nM2));
        player.getInventory().setItem(0, nM2 != null && nM2.wl() != null ? nM2.wl().clone() : this.Cf());
        player.getInventory().setItem(1, this.Ch());
        player.getInventory().setItem(2, this.Ci());
        player.getInventory().setItem(3, this.Cg());
        player.getInventory().setItem(4, new ItemStack(Material.ENDER_PEARL, 16));
        player.getInventory().setItem(5, new ItemStack(Material.WIND_CHARGE, 64));
        player.getInventory().setItem(6, new ItemStack(Material.GOLDEN_APPLE, 16));
        player.getInventory().setItem(7, this.B(nM2 != null && nM2.uw()));
        if (nM2 == null || nM2.cdN <= 0L) {
            player.getInventory().setItem(8, this.e(nM2));
        }
        for (n2 = 0; n2 < 11; ++n2) {
            player.getInventory().setItem(9 + n2, this.a(PotionEffectType.STRENGTH));
        }
        for (n2 = 0; n2 < 10; ++n2) {
            player.getInventory().setItem(20 + n2, this.a(PotionEffectType.SPEED));
        }
        n2 = nM2 != null && nM2.cfL > System.currentTimeMillis() ? 1 : 0;
        player.getInventory().setItemInOffHand(this.h(nM2));
        if (n2 != 0 && nM2.cdN <= 0L) {
            player.getInventory().setHeldItemSlot(8);
        } else {
            player.getInventory().setHeldItemSlot(0);
        }
    }

    public void d(Player player, nM nM2) {
        int n2;
        if (player == null) {
            return;
        }
        if (nM2 != null && nM2.tU()) {
            return;
        }
        if (nM2 != null) {
            nM2.ur();
        }
        TrimPattern trimPattern = this.a(nN.CART, nM2, nM2 == null ? "" : nM2.wm(), "helmet");
        TrimMaterial trimMaterial = this.b(nN.CART, nM2, nM2 == null ? "" : nM2.wn(), "helmet");
        TrimPattern trimPattern2 = this.a(nN.CART, nM2, nM2 == null ? "" : nM2.wo(), "chest");
        TrimMaterial trimMaterial2 = this.b(nN.CART, nM2, nM2 == null ? "" : nM2.wp(), "chest");
        TrimPattern trimPattern3 = this.a(nN.CART, nM2, nM2 == null ? "" : nM2.wq(), "legs");
        TrimMaterial trimMaterial3 = this.b(nN.CART, nM2, nM2 == null ? "" : nM2.wr(), "legs");
        TrimPattern trimPattern4 = this.a(nN.CART, nM2, nM2 == null ? "" : nM2.ws(), "boots");
        TrimMaterial trimMaterial4 = this.b(nN.CART, nM2, nM2 == null ? "" : nM2.wt(), "boots");
        player.getInventory().clear();
        ItemStack itemStack = this.a(nM2 == null ? "netherite" : nM2.vZ(), nM2 == null ? "protection" : ob.e(nN.CART, nM2.wb()), trimPattern, trimMaterial);
        ItemStack itemStack2 = this.b(nM2 == null ? "netherite" : nM2.wa(), nM2 == null ? "protection" : ob.e(nN.CART, nM2.wc()), trimPattern2, trimMaterial2);
        ItemStack itemStack3 = this.c(nM2 == null ? "netherite" : nM2.wf(), nM2 == null ? "blast_protection" : ob.e(nN.CART, nM2.wd()), trimPattern3, trimMaterial3);
        ItemStack itemStack4 = this.d(nM2 == null ? "netherite" : nM2.wg(), nM2 == null ? "protection" : ob.e(nN.CART, nM2.we()), trimPattern4, trimMaterial4);
        this.a(itemStack, nM2);
        this.a(itemStack2, nM2);
        this.a(itemStack3, nM2);
        this.a(itemStack4, nM2);
        player.getInventory().setHelmet(itemStack);
        player.getInventory().setChestplate(itemStack2);
        player.getInventory().setLeggings(itemStack3);
        player.getInventory().setBoots(itemStack4);
        player.getInventory().setItem(0, nM2 != null && nM2.wl() != null ? nM2.wl().clone() : this.BW());
        player.getInventory().setItem(1, this.BY());
        player.getInventory().setItem(2, this.BZ());
        player.getInventory().setItem(3, new ItemStack(Material.TNT_MINECART));
        player.getInventory().setItem(4, new ItemStack(Material.RAIL, 64));
        player.getInventory().setItem(5, new ItemStack(Material.OBSIDIAN, 64));
        player.getInventory().setItem(6, this.BX());
        player.getInventory().setItem(7, new ItemStack(Material.ENDER_PEARL, 16));
        player.getInventory().setItem(8, new ItemStack(Material.TNT_MINECART));
        for (n2 = 9; n2 <= 17; ++n2) {
            player.getInventory().setItem(n2, new ItemStack(Material.TNT_MINECART));
        }
        player.getInventory().setItem(18, new ItemStack(Material.ARROW, 64));
        player.getInventory().setItem(19, new ItemStack(Material.GOLDEN_APPLE, 32));
        player.getInventory().setItem(20, new ItemStack(Material.RAIL, 64));
        player.getInventory().setItem(21, new ItemStack(Material.OBSIDIAN, 64));
        player.getInventory().setItem(22, new ItemStack(Material.COBWEB, 64));
        player.getInventory().setItem(23, this.b(PotionEffectType.STRENGTH));
        player.getInventory().setItem(24, this.b(PotionEffectType.SPEED));
        player.getInventory().setItem(25, this.b(PotionEffectType.FIRE_RESISTANCE));
        player.getInventory().setItem(27, new ItemStack(Material.ARROW, 64));
        for (n2 = 28; n2 <= 33; ++n2) {
            player.getInventory().setItem(n2, new ItemStack(Material.TNT_MINECART));
        }
        player.getInventory().setItem(34, new ItemStack(Material.GOLDEN_APPLE, 16));
        player.getInventory().setItem(35, new ItemStack(Material.ENDER_PEARL, 16));
        player.getInventory().setItemInOffHand(this.h(nM2));
        player.getInventory().setHeldItemSlot(0);
        player.setLevel(0);
        player.setExp(0.0f);
        player.setTotalExperience(0);
    }

    public ItemStack BW() {
        ItemStack itemStack = new ItemStack(Material.NETHERITE_SWORD);
        this.b(itemStack, "sharpness", 5);
        this.s(itemStack);
        return itemStack;
    }

    public ItemStack BX() {
        ItemStack itemStack = new ItemStack(Material.FLINT_AND_STEEL);
        this.s(itemStack);
        return itemStack;
    }

    public ItemStack BY() {
        ItemStack itemStack = new ItemStack(Material.BOW);
        this.b(itemStack, "power", 5);
        this.b(itemStack, "flame", 1);
        this.s(itemStack);
        return itemStack;
    }

    public ItemStack BZ() {
        ItemStack itemStack = new ItemStack(Material.CROSSBOW);
        this.b(itemStack, "quick_charge", 3);
        this.s(itemStack);
        return itemStack;
    }

    private void s(ItemStack itemStack) {
        if (itemStack == null || itemStack.getType().isAir()) {
            return;
        }
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setUnbreakable(false);
            itemMeta.removeItemFlags(new ItemFlag[]{ItemFlag.HIDE_UNBREAKABLE});
            itemStack.setItemMeta(itemMeta);
        }
        this.b(itemStack, "unbreaking", 3);
        this.b(itemStack, "mending", 1);
    }

    public void e(Player player, nM nM2) {
        if (player == null) {
            return;
        }
        if (nM2 != null && nM2.tU()) {
            return;
        }
        if (nM2 != null) {
            nM2.bl(false);
            nM2.vW();
        }
        player.getInventory().clear();
        this.f(player, nM2);
        player.getInventory().setItem(1, this.Cb());
        player.getInventory().setItem(2, this.Cc());
        player.getInventory().setItem(3, this.Cd());
        player.getInventory().setItem(4, new ItemStack(Material.GOLDEN_APPLE, 12));
        player.getInventory().setItem(5, new ItemStack(Material.COBWEB, 16));
        player.getInventory().setItem(6, new ItemStack(Material.LAVA_BUCKET));
        player.getInventory().setItem(7, new ItemStack(Material.WATER_BUCKET));
        player.getInventory().setItem(8, new ItemStack(Material.OAK_PLANKS, 64));
        player.getInventory().setItem(9, new ItemStack(Material.ARROW, 16));
        player.getInventory().setItem(10, new ItemStack(Material.LAVA_BUCKET));
        player.getInventory().setItem(11, new ItemStack(Material.WATER_BUCKET));
        player.getInventory().setItem(12, new ItemStack(Material.WATER_BUCKET));
        player.getInventory().setItem(13, new ItemStack(Material.WATER_BUCKET));
        player.getInventory().setItem(14, new ItemStack(Material.GOLDEN_APPLE, 12));
        player.getInventory().setItem(15, this.Ce());
        player.getInventory().setItem(16, new ItemStack(Material.COBWEB, 16));
        player.getInventory().setItem(17, new ItemStack(Material.OAK_PLANKS, 64));
        if (nM2 == null || nM2.cdN <= 0L) {
            player.getInventory().setItemInOffHand(this.g(nM2));
        }
        player.getInventory().setHeldItemSlot(0);
    }

    public void f(Player player, nM nM2) {
        ItemStack itemStack;
        if (player == null) {
            return;
        }
        if (nM2 != null && nM2.tU()) {
            return;
        }
        if (nM2 != null) {
            nM2.ur();
        }
        TrimPattern trimPattern = this.a(nN.UHC, nM2, nM2 == null ? "" : nM2.wm(), "helmet");
        TrimMaterial trimMaterial = this.b(nN.UHC, nM2, nM2 == null ? "" : nM2.wn(), "helmet");
        TrimPattern trimPattern2 = this.a(nN.UHC, nM2, nM2 == null ? "" : nM2.wo(), "chest");
        TrimMaterial trimMaterial2 = this.b(nN.UHC, nM2, nM2 == null ? "" : nM2.wp(), "chest");
        TrimPattern trimPattern3 = this.a(nN.UHC, nM2, nM2 == null ? "" : nM2.wq(), "legs");
        TrimMaterial trimMaterial3 = this.b(nN.UHC, nM2, nM2 == null ? "" : nM2.wr(), "legs");
        TrimPattern trimPattern4 = this.a(nN.UHC, nM2, nM2 == null ? "" : nM2.ws(), "boots");
        TrimMaterial trimMaterial4 = this.b(nN.UHC, nM2, nM2 == null ? "" : nM2.wt(), "boots");
        String string = this.cR(nM2 == null ? null : nM2.vZ());
        String string2 = this.cR(nM2 == null ? null : nM2.wa());
        String string3 = this.cR(nM2 == null ? null : nM2.wf());
        String string4 = this.cR(nM2 == null ? null : nM2.wg());
        String string5 = this.cS(nM2 == null ? null : nM2.wb());
        String string6 = this.cS(nM2 == null ? null : nM2.wc());
        String string7 = this.cS(nM2 == null ? null : nM2.wd());
        String string8 = this.cS(nM2 == null ? null : nM2.we());
        player.getInventory().setHelmet(this.a(this.a(string, string5, trimPattern, trimMaterial), nM2));
        player.getInventory().setChestplate(this.a(this.b(string2, string6, trimPattern2, trimMaterial2), nM2));
        player.getInventory().setLeggings(this.a(this.c(string3, string7, trimPattern3, trimMaterial3), nM2));
        player.getInventory().setBoots(this.a(this.d(string4, string8, trimPattern4, trimMaterial4), nM2));
        ItemStack itemStack2 = itemStack = nM2 == null ? null : nM2.wl();
        if (itemStack == null || !this.k(itemStack.getType())) {
            itemStack = this.Ca();
        } else {
            itemStack = itemStack.clone();
            itemStack.setAmount(1);
        }
        player.getInventory().setItem(0, itemStack);
    }

    private String cR(String string) {
        return string == null ? "diamond" : vm.fv(string);
    }

    private String cS(String string) {
        return string == null ? "protection:3" : vm.ft(string);
    }

    public ItemStack Ca() {
        ItemStack itemStack = new ItemStack(Material.DIAMOND_SWORD);
        this.b(itemStack, "sharpness", 4);
        this.t(itemStack);
        return itemStack;
    }

    public ItemStack Cb() {
        ItemStack itemStack = new ItemStack(Material.DIAMOND_AXE);
        this.b(itemStack, "sharpness", 1);
        this.t(itemStack);
        return itemStack;
    }

    public ItemStack Cc() {
        ItemStack itemStack = new ItemStack(Material.BOW);
        this.b(itemStack, "power", 1);
        this.t(itemStack);
        return itemStack;
    }

    public ItemStack Cd() {
        ItemStack itemStack = new ItemStack(Material.CROSSBOW);
        this.b(itemStack, "piercing", 1);
        this.t(itemStack);
        return itemStack;
    }

    public ItemStack Ce() {
        ItemStack itemStack = new ItemStack(Material.DIAMOND_PICKAXE);
        this.b(itemStack, "efficiency", 3);
        this.b(itemStack, "unbreaking", 3);
        this.t(itemStack);
        return itemStack;
    }

    public ItemStack Cf() {
        ItemStack itemStack = new ItemStack(Material.NETHERITE_SWORD);
        this.b(itemStack, "sharpness", 5);
        this.t(itemStack);
        return itemStack;
    }

    public ItemStack Cg() {
        ItemStack itemStack = new ItemStack(Material.NETHERITE_AXE);
        this.b(itemStack, "sharpness", 5);
        this.t(itemStack);
        return itemStack;
    }

    public ItemStack Ch() {
        ItemStack itemStack = new ItemStack(Material.MACE);
        this.b(itemStack, "density", 5);
        this.b(itemStack, "wind_burst", 1);
        this.t(itemStack);
        return itemStack;
    }

    public ItemStack Ci() {
        ItemStack itemStack = new ItemStack(Material.MACE);
        this.b(itemStack, "breach", 4);
        this.t(itemStack);
        return itemStack;
    }

    public ItemStack Cj() {
        return this.e(null);
    }

    public ItemStack e(nM nM2) {
        ItemMeta itemMeta;
        ItemStack itemStack = new ItemStack(Material.SHIELD);
        if (nM2 == null || nM2.ui()) {
            this.b(itemStack, "unbreaking", 3);
        }
        if ((itemMeta = itemStack.getItemMeta()) != null && nM2 != null && nM2.uj()) {
            itemMeta.setUnbreakable(true);
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_UNBREAKABLE});
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    public ItemStack Ck() {
        return this.a((nM)null, (TrimPattern)null, (TrimMaterial)null);
    }

    public ItemStack f(nM nM2) {
        if (nM2 == null) {
            return this.a((nM)null, (TrimPattern)null, (TrimMaterial)null);
        }
        TrimPattern trimPattern = this.a(nN.MACE, nM2, nM2.wo(), "chest");
        TrimMaterial trimMaterial = this.b(nN.MACE, nM2, nM2.wp(), "chest");
        return this.a(nM2, trimPattern, trimMaterial);
    }

    private ItemStack a(nM nM2, TrimPattern trimPattern, TrimMaterial trimMaterial) {
        if (nM2 != null) {
            return this.a(this.b(nM2.wa(), ob.e(nN.MACE, nM2.wc()), trimPattern, trimMaterial), nM2);
        }
        ItemStack itemStack = new ItemStack(Material.NETHERITE_CHESTPLATE);
        this.b(itemStack, "protection", 4);
        this.t(itemStack);
        return itemStack;
    }

    private ItemStack e(String string, String string2, TrimPattern trimPattern, TrimMaterial trimMaterial) {
        ItemStack itemStack = this.d(string, string2, trimPattern, trimMaterial);
        if (!"none".equalsIgnoreCase(string2)) {
            this.b(itemStack, "feather_falling", 4);
        }
        return itemStack;
    }

    public ItemStack B(boolean bl2) {
        ItemStack itemStack = new ItemStack(Material.ELYTRA);
        if (bl2) {
            this.b(itemStack, "unbreaking", 3);
        }
        return itemStack;
    }

    private ItemStack a(PotionEffectType potionEffectType) {
        ItemStack itemStack = new ItemStack(Material.SPLASH_POTION);
        PotionMeta potionMeta = (PotionMeta)itemStack.getItemMeta();
        if (potionMeta != null) {
            potionMeta.addCustomEffect(new PotionEffect(potionEffectType, 3600, 1), true);
            potionMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES});
            itemStack.setItemMeta((ItemMeta)potionMeta);
        }
        return itemStack;
    }

    private ItemStack b(PotionEffectType potionEffectType) {
        ItemStack itemStack = new ItemStack(Material.SPLASH_POTION);
        PotionMeta potionMeta = (PotionMeta)itemStack.getItemMeta();
        if (potionMeta != null) {
            int n2 = potionEffectType.equals(PotionEffectType.FIRE_RESISTANCE) ? 0 : 1;
            int n3 = potionEffectType.equals(PotionEffectType.FIRE_RESISTANCE) ? 9600 : 1800;
            potionMeta.addCustomEffect(new PotionEffect(potionEffectType, n3, n2), true);
            potionMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES});
            itemStack.setItemMeta((ItemMeta)potionMeta);
        }
        return itemStack;
    }

    private void t(ItemStack itemStack) {
        ItemMeta itemMeta;
        ItemMeta itemMeta2 = itemMeta = itemStack == null ? null : itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setUnbreakable(true);
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ATTRIBUTES});
            itemStack.setItemMeta(itemMeta);
        }
    }

    public ItemStack Cl() {
        return this.g(null);
    }

    public ItemStack g(nM nM2) {
        ItemMeta itemMeta;
        ItemStack itemStack = new ItemStack(Material.SHIELD);
        if (nM2 != null && nM2.ui()) {
            this.b(itemStack, "unbreaking", 3);
        }
        if ((itemMeta = itemStack.getItemMeta()) != null) {
            if (nM2 != null && nM2.uj()) {
                itemMeta.setUnbreakable(true);
                itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_UNBREAKABLE});
            }
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    public ItemStack h(nM nM2) {
        if (nM2 == null) {
            return new ItemStack(Material.AIR);
        }
        String string = nM2.wi();
        if ("shield".equalsIgnoreCase(string) && nM2.cdN <= 0L) {
            return this.g(nM2);
        }
        if ("totem".equalsIgnoreCase(string) && nM2.wj() > 0) {
            return new ItemStack(Material.TOTEM_OF_UNDYING);
        }
        return new ItemStack(Material.AIR);
    }

    public List<String> Cm() {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (String string : cta) {
            if (!this.cU(string)) continue;
            arrayList.add(string);
        }
        if (arrayList.isEmpty()) {
            arrayList.add("diamond");
            arrayList.add("netherite");
        }
        return arrayList;
    }

    public String cT(String string) {
        String string2;
        if (string == null || string.isBlank()) {
            return "netherite";
        }
        switch (string2 = string.trim().toLowerCase(Locale.ROOT)) {
            case "golden": {
                String string3 = "gold";
                break;
            }
            case "chainmail": {
                String string3 = "chain";
                break;
            }
            default: {
                String string3 = string2 = string2;
            }
        }
        if ("copper".equals(string2) && !this.cU("copper")) {
            return "iron";
        }
        return this.Cm().contains(string2) ? string2 : "netherite";
    }

    public String e(String string, boolean bl2) {
        String string2;
        List<String> list = this.Cm();
        int n2 = list.indexOf(string2 = this.cT(string));
        if (n2 == -1) {
            return list.get(0);
        }
        int n3 = bl2 ? (n2 - 1 + list.size()) % list.size() : (n2 + 1) % list.size();
        return list.get(n3);
    }

    public Material aa(String string, String string2) {
        return this.a(string, string2, this.cV(string2));
    }

    private boolean cU(String string) {
        return Material.matchMaterial((String)(this.cW(string) + "_HELMET")) != null && Material.matchMaterial((String)(this.cW(string) + "_CHESTPLATE")) != null && Material.matchMaterial((String)(this.cW(string) + "_LEGGINGS")) != null && Material.matchMaterial((String)(this.cW(string) + "_BOOTS")) != null;
    }

    private Material a(String string, String string2, Material material) {
        String string3 = this.cW(this.cT(string));
        Material material2 = Material.matchMaterial((String)(string3 + "_" + string2));
        return material2 != null ? material2 : material;
    }

    private Material cV(String string) {
        return switch (string == null ? "" : string.toUpperCase(Locale.ROOT)) {
            case "HELMET" -> Material.NETHERITE_HELMET;
            case "LEGGINGS" -> Material.NETHERITE_LEGGINGS;
            case "BOOTS" -> Material.NETHERITE_BOOTS;
            default -> Material.NETHERITE_CHESTPLATE;
        };
    }

    private String cW(String string) {
        return switch (string == null ? "" : string.trim().toLowerCase(Locale.ROOT)) {
            case "gold" -> "GOLDEN";
            case "chain" -> "CHAINMAIL";
            default -> string == null ? "NETHERITE" : string.trim().toUpperCase(Locale.ROOT);
        };
    }

    private ItemStack i(nM nM2) {
        if (nM2 == null || nM2.wj() <= 0 || "none".equalsIgnoreCase(nM2.wi()) || "shield".equalsIgnoreCase(nM2.wi())) {
            return new ItemStack(Material.AIR);
        }
        return new ItemStack(Material.TOTEM_OF_UNDYING);
    }

    public void b(ItemStack itemStack, String string, int n2) {
        Object object;
        if (itemStack == null) {
            return;
        }
        try {
            object = (Enchantment)Registry.ENCHANTMENT.get(NamespacedKey.minecraft((String)string));
            if (object != null) {
                itemStack.addUnsafeEnchantment((Enchantment)object, n2);
                return;
            }
        }
        catch (Exception exception) {
            this.ctb.getLogger().warning("Registry method failed for " + string + ": " + exception.getMessage());
        }
        try {
            object = switch (string) {
                case "protection" -> "PROTECTION_ENVIRONMENTAL";
                case "blast_protection" -> "PROTECTION_EXPLOSIONS";
                case "fire_protection" -> "PROTECTION_FIRE";
                case "projectile_protection" -> "PROTECTION_PROJECTILE";
                case "sharpness" -> "DAMAGE_ALL";
                case "knockback" -> "KNOCKBACK";
                case "fire_aspect" -> "FIRE_ASPECT";
                case "unbreaking" -> "DURABILITY";
                case "efficiency" -> "DIG_SPEED";
                case "power" -> "ARROW_DAMAGE";
                case "flame" -> "ARROW_FIRE";
                case "piercing" -> "PIERCING";
                default -> string.toUpperCase();
            };
            String string2 = Enchantment.getByName((String)object);
            if (string2 != null) {
                itemStack.addUnsafeEnchantment((Enchantment)string2, n2);
                return;
            }
        }
        catch (Exception exception) {
            this.ctb.getLogger().warning("Legacy method failed for " + string + ": " + exception.getMessage());
        }
        try {
            for (String string2 : Registry.ENCHANTMENT) {
                NamespacedKey namespacedKey = Registry.ENCHANTMENT.getKey((Keyed)string2);
                if (namespacedKey == null || !namespacedKey.getKey().equalsIgnoreCase(string)) continue;
                itemStack.addUnsafeEnchantment((Enchantment)string2, n2);
                return;
            }
        }
        catch (Exception exception) {
            this.ctb.getLogger().warning("Iteration method failed for " + string + ": " + exception.getMessage());
        }
        this.ctb.getLogger().severe("FAILED to apply enchantment: " + string + " - All methods exhausted!");
    }

    public TrimPattern a(FileConfiguration fileConfiguration, String string) {
        String string2 = fileConfiguration.getString(string, null);
        if (string2 == null || string2.isEmpty()) {
            return null;
        }
        return (TrimPattern)Registry.TRIM_PATTERN.get(NamespacedKey.minecraft((String)string2));
    }

    public TrimMaterial b(FileConfiguration fileConfiguration, String string) {
        String string2 = fileConfiguration.getString(string, null);
        if (string2 == null || string2.isEmpty()) {
            return null;
        }
        return (TrimMaterial)Registry.TRIM_MATERIAL.get(NamespacedKey.minecraft((String)string2));
    }

    public String a(TrimPattern trimPattern) {
        if (trimPattern == null) {
            return null;
        }
        NamespacedKey namespacedKey = Registry.TRIM_PATTERN.getKey((Keyed)trimPattern);
        return namespacedKey != null ? namespacedKey.getKey() : null;
    }

    public String a(TrimMaterial trimMaterial) {
        if (trimMaterial == null) {
            return null;
        }
        NamespacedKey namespacedKey = Registry.TRIM_MATERIAL.getKey((Keyed)trimMaterial);
        return namespacedKey != null ? namespacedKey.getKey() : null;
    }

    public TrimPattern cX(String string) {
        if (string == null || string.isBlank()) {
            return null;
        }
        return (TrimPattern)Registry.TRIM_PATTERN.get(NamespacedKey.minecraft((String)string.trim().toLowerCase()));
    }

    public TrimMaterial cY(String string) {
        if (string == null || string.isBlank()) {
            return null;
        }
        return (TrimMaterial)Registry.TRIM_MATERIAL.get(NamespacedKey.minecraft((String)string.trim().toLowerCase()));
    }

    private TrimPattern a(nM nM2, String string, String string2) {
        return this.a(nM2 == null ? nN.NORMAL : nM2.tp(), nM2, string, string2);
    }

    private TrimPattern a(nN nN2, nM nM2, String string, String string2) {
        TrimPattern trimPattern = this.cX(string);
        return trimPattern != null ? trimPattern : this.cX(this.ctb.b(nN2, string2));
    }

    private TrimMaterial b(nM nM2, String string, String string2) {
        return this.b(nM2 == null ? nN.NORMAL : nM2.tp(), nM2, string, string2);
    }

    private TrimMaterial b(nN nN2, nM nM2, String string, String string2) {
        TrimMaterial trimMaterial = this.cY(string);
        return trimMaterial != null ? trimMaterial : this.cY(this.ctb.c(nN2, string2));
    }

    public boolean k(Material material) {
        if (material == null) {
            return false;
        }
        return material.name().endsWith("_SWORD");
    }

    public String l(Material material) {
        if (material == null) {
            return "Unknown";
        }
        String string = material.name().replace("_", " ");
        StringBuilder stringBuilder = new StringBuilder();
        for (String string2 : string.split(" ")) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append(" ");
            }
            stringBuilder.append(string2.charAt(0)).append(string2.substring(1).toLowerCase());
        }
        return stringBuilder.toString();
    }
}

