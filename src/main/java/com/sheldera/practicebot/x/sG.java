/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.World
 *  org.bukkit.attribute.Attribute
 *  org.bukkit.block.Block
 *  org.bukkit.enchantments.Enchantment
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.rl;
import com.sheldera.practicebot.x.sH;
import com.sheldera.practicebot.x.sI;
import com.sheldera.practicebot.x.sJ;
import com.sheldera.practicebot.x.sN;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.attribute.Attribute;
import org.bukkit.block.Block;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public final class sG {
    private static final double[][] cYy = new double[][]{{0.0, 0.1, 0.0}, {-0.3, 0.1, 0.0}, {0.3, 0.1, 0.0}, {0.0, 0.1, -0.3}, {0.0, 0.1, 0.3}, {-0.3, 0.1, -0.3}, {0.3, 0.1, 0.3}, {-0.3, 0.1, 0.3}, {0.3, 0.1, -0.3}, {0.0, 0.9, 0.0}, {-0.3, 0.9, 0.0}, {0.3, 0.9, 0.0}, {0.0, 0.9, -0.3}, {0.0, 0.9, 0.3}, {-0.3, 0.9, -0.3}, {0.3, 0.9, 0.3}, {-0.3, 0.9, 0.3}, {0.3, 0.9, -0.3}, {0.0, 1.7, 0.0}, {-0.3, 1.5, 0.0}, {0.3, 1.5, 0.0}, {0.0, 1.5, -0.3}, {0.0, 1.5, 0.3}, {-0.3, 1.5, -0.3}, {0.3, 1.5, 0.3}, {-0.3, 1.5, 0.3}, {0.3, 1.5, -0.3}};
    private final sN cYz;
    private final rl cYA;
    private final ThreadLocal<sJ> cYB = ThreadLocal.withInitial(sJ::new);

    public sG(sN sN2) {
        this(sN2, null);
    }

    public sG(sN sN2, rl rl2) {
        this.cYz = sN2;
        this.cYA = rl2;
    }

    public sH a(Player player, double d2, double d3) {
        if (player == null) {
            return new sH(false, "NO_BOT", 0.0, 0.0);
        }
        return this.b(d2, player.getHealth(), Math.max(0.0, player.getAbsorptionAmount()), d3);
    }

    public boolean j(double d2, double d3, double d4) {
        return this.b(d2, d3, 0.0, d4).Jh();
    }

    private sH b(double d2, double d3, double d4, double d5) {
        double d6 = Math.max(0.0, d3) + Math.max(0.0, d4);
        double d7 = Math.max(0.0, d6 - 0.01);
        if (d2 >= d7) {
            return new sH(false, "LETHAL_SELF_DAMAGE", d6, d7);
        }
        if (d5 < 1.5 && d2 > 3.0) {
            return new sH(false, "LOW_VALUE_TRADE", d6, Math.min(d7, 3.0));
        }
        if (d5 < 4.0 && d2 > 5.0) {
            return new sH(false, "MEDIUM_VALUE_TRADE", d6, Math.min(d7, 5.0));
        }
        if (d2 > 4.0 && d5 < d2 * 0.75) {
            return new sH(false, "BAD_DAMAGE_TRADE", d6, Math.min(d7, Math.max(3.0, d5 / 0.75)));
        }
        double d8 = Math.max(8.0, d5 / 1.8);
        if (d2 > 8.0 && d5 < d2 * 1.8) {
            return new sH(false, "HIGH_SELF_DAMAGE_RATIO", d6, Math.min(d7, d8));
        }
        return new sH(true, "SELF_DAMAGE_SAFE", d6, Math.min(d7, d8));
    }

    public double c(Location location, Player player) {
        Location location2 = player.getLocation().add(0.0, 1.0, 0.0);
        double d2 = location.distance(location2);
        if (d2 > 12.0) {
            return 0.0;
        }
        double d3 = this.f(location, player);
        if (d3 < 0.1) {
            return 0.0;
        }
        double d4 = (1.0 - d2 / 12.0) * d3;
        double d5 = (d4 * d4 + d4) * 42.0 + 1.0;
        sI sI2 = this.Z(player);
        if (sI2.LB()) {
            double d6 = sI2.Ly();
            double d7 = sI2.Lz();
            double d8 = Math.min(20.0, Math.max(d6 / 5.0, d6 - 4.0 * d5 / (d7 + 8.0)));
            d5 *= 1.0 - d8 / 25.0;
        } else {
            d5 *= 0.5;
        }
        int n2 = sI2.LA();
        if (n2 > 0) {
            double d9 = (double)Math.min(20, n2) * 0.04;
            d5 *= 1.0 - Math.min(0.8, d9);
        }
        return Math.max(0.0, d5 *= 0.52);
    }

    public double b(Location location, Player player) {
        return this.c(location, player) * 0.9;
    }

    public int X(Player player) {
        int n2 = 0;
        for (ItemStack itemStack : player.getInventory().getArmorContents()) {
            if (itemStack == null || !itemStack.hasItemMeta()) continue;
            n2 += itemStack.getEnchantmentLevel(Enchantment.PROTECTION);
            n2 += itemStack.getEnchantmentLevel(Enchantment.BLAST_PROTECTION) * 2;
        }
        return Math.min(20, n2);
    }

    public int Y(Player player) {
        int n2 = 0;
        for (ItemStack itemStack : player.getInventory().getArmorContents()) {
            if (itemStack == null || !itemStack.hasItemMeta()) continue;
            n2 += itemStack.getEnchantmentLevel(Enchantment.BLAST_PROTECTION);
        }
        return n2;
    }

    public boolean k(Player player, Location location) {
        int n2;
        if (player == null || location == null) {
            return false;
        }
        Location location2 = player.getLocation();
        World world = location2.getWorld();
        if (world == null) {
            return false;
        }
        boolean bl2 = false;
        boolean bl3 = false;
        boolean bl4 = false;
        boolean bl5 = false;
        for (n2 = 0; n2 <= 1; ++n2) {
            Block block;
            Block block2;
            Block block3;
            int n3 = (int)Math.floor(location2.getY() + (double)n2);
            Block block4 = this.c(world, (int)Math.floor(location2.getX()), n3, (int)Math.floor(location2.getZ() - 0.6));
            if (block4.getType().isSolid() && this.ab(block4.getType())) {
                bl2 = true;
            }
            if ((block3 = this.c(world, (int)Math.floor(location2.getX()), n3, (int)Math.floor(location2.getZ() + 0.6))).getType().isSolid() && this.ab(block3.getType())) {
                bl3 = true;
            }
            if ((block2 = this.c(world, (int)Math.floor(location2.getX() + 0.6), n3, (int)Math.floor(location2.getZ()))).getType().isSolid() && this.ab(block2.getType())) {
                bl4 = true;
            }
            if (!(block = this.c(world, (int)Math.floor(location2.getX() - 0.6), n3, (int)Math.floor(location2.getZ()))).getType().isSolid() || !this.ab(block.getType())) continue;
            bl5 = true;
        }
        n2 = 0;
        if (bl2) {
            ++n2;
        }
        if (bl3) {
            ++n2;
        }
        if (bl4) {
            ++n2;
        }
        if (bl5) {
            ++n2;
        }
        if (n2 >= 2) {
            double d2 = location.getX() - location2.getX();
            double d3 = location.getZ() - location2.getZ();
            if (d2 > 0.3 && bl4) {
                return true;
            }
            if (d2 < -0.3 && bl5) {
                return true;
            }
            if (d3 > 0.3 && bl3) {
                return true;
            }
            if (d3 < -0.3 && bl2) {
                return true;
            }
            if (d2 > 0.1 && d3 > 0.1 && bl4 && bl3) {
                return true;
            }
            if (d2 > 0.1 && d3 < -0.1 && bl4 && bl2) {
                return true;
            }
            if (d2 < -0.1 && d3 > 0.1 && bl5 && bl3) {
                return true;
            }
            if (d2 < -0.1 && d3 < -0.1 && bl5 && bl2) {
                return true;
            }
        }
        return false;
    }

    private Block c(World world, int n2, int n3, int n4) {
        return this.cYA == null ? world.getBlockAt(n2, n3, n4) : this.cYA.c(world, n2, n3, n4);
    }

    public boolean ab(Material material) {
        return material == Material.OBSIDIAN || material == Material.BEDROCK || material == Material.CRYING_OBSIDIAN || material == Material.ANCIENT_DEBRIS || material == Material.RESPAWN_ANCHOR || material == Material.NETHERITE_BLOCK || material == Material.REINFORCED_DEEPSLATE || material == Material.END_STONE || material == Material.ENDER_CHEST;
    }

    public double f(Location location, Player player) {
        Location location2 = player.getLocation();
        if (location2 == null || location == null) {
            return 0.0;
        }
        if (this.k(player, location)) {
            return 0.0;
        }
        int n2 = 0;
        int n3 = 0;
        for (double[] dArray : cYy) {
            ++n2;
            if (!this.cYz.b(location, location2.getX() + dArray[0], location2.getY() + dArray[1], location2.getZ() + dArray[2])) continue;
            ++n3;
        }
        return n2 > 0 ? (double)n3 / (double)n2 : 0.0;
    }

    private sI Z(Player player) {
        int n2 = Bukkit.getCurrentTick();
        sJ sJ2 = this.cYB.get();
        if (sJ2.tick != n2) {
            sJ2.tick = n2;
            sJ2.cYK.clear();
        }
        return sJ2.cYK.computeIfAbsent(player.getUniqueId(), uUID -> {
            try {
                double d2 = player.getAttribute(Attribute.ARMOR).getValue();
                double d3 = player.getAttribute(Attribute.ARMOR_TOUGHNESS).getValue();
                return new sI(d2, d3, this.X(player), true);
            }
            catch (RuntimeException runtimeException) {
                return new sI(0.0, 0.0, this.X(player), false);
            }
        });
    }
}

